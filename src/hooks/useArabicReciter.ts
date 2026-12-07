import { useCallback, useEffect, useRef, useState } from 'react';
import { Capacitor } from '@capacitor/core';
import { TextToSpeech } from '@capacitor-community/text-to-speech';

export type ReciterVoice = 'Charon' | 'Fenrir';

export interface ArabicSegment {
  id: string;
  text: string;
}

const VOICE_STORAGE_KEY = 'tahajjud_reciter_voice_v1';
const SPEED_STORAGE_KEY = 'tahajjud_reciter_speed_v1';
const MAX_CHUNK_CHARS = 1200;
const INTER_SEGMENT_PAUSE_MS = 650;

const API_BASE_URL =
  (import.meta.env.VITE_API_BASE_URL as string | undefined)?.replace(/\/+$/, '') || '';

// In-memory cache of generated audio Blob URLs keyed by `${voice}:${text}`
const clientAudioCache = new Map<string, string>();
let cachedNativeArabicVoiceIdx: number | undefined | null = null;

function loadSavedVoice(): ReciterVoice {
  try {
    const v = localStorage.getItem(VOICE_STORAGE_KEY);
    return v === 'Fenrir' ? 'Fenrir' : 'Charon';
  } catch {
    return 'Charon';
  }
}

function loadSavedSpeed(): number {
  try {
    const raw = localStorage.getItem(SPEED_STORAGE_KEY);
    const parsed = raw ? Number(raw) : 1;
    if (parsed === 0.85 || parsed === 1.25) return parsed;
    return 1;
  } catch {
    return 1;
  }
}

function splitArabicText(text: string, maxChars: number): string[] {
  const cleaned = text.replace(/[ \t]+/g, ' ').trim();
  if (!cleaned) return [];
  if (cleaned.length <= maxChars) return [cleaned];

  const chunks: string[] = [];
  let remaining = cleaned;

  while (remaining.length > maxChars) {
    const slice = remaining.slice(0, maxChars);
    let cut = Math.max(
      slice.lastIndexOf('\n'),
      slice.lastIndexOf('۔'),
      slice.lastIndexOf('.'),
      slice.lastIndexOf('،'),
      slice.lastIndexOf('؛'),
      slice.lastIndexOf('؟'),
    );
    if (cut < maxChars * 0.4) {
      cut = slice.lastIndexOf(' ');
    }
    if (cut <= 0) {
      cut = maxChars;
    } else {
      cut += 1;
    }
    chunks.push(remaining.slice(0, cut).trim());
    remaining = remaining.slice(cut).trim();
  }
  if (remaining) {
    chunks.push(remaining);
  }
  return chunks;
}

/**
 * Generates a gentle, warm quiet-room impulse response so neural recitation sounds
 * natural, intimate, and deeply reverent rather than dry/close-mic.
 */
function createWarmRoomImpulse(ctx: AudioContext, durationSec = 1.15): AudioBuffer {
  const sampleRate = ctx.sampleRate;
  const length = Math.floor(sampleRate * durationSec);
  const impulse = ctx.createBuffer(2, length, sampleRate);

  for (let ch = 0; ch < 2; ch++) {
    const data = impulse.getChannelData(ch);
    let smooth = 0;
    for (let i = 0; i < length; i++) {
      const t = i / length;
      // Exponential natural room tail with gentle low-pass smoothing for warmth
      const decay = Math.pow(1 - t, 3.2);
      const white = Math.random() * 2 - 1;
      smooth = smooth * 0.84 + white * 0.16;
      data[i] = smooth * decay;
    }
  }
  return impulse;
}

interface DevotionalAudioGraph {
  ctx: AudioContext;
}

function attachWarmDevotionalAcousticChain(audioEl: HTMLAudioElement): DevotionalAudioGraph | null {
  try {
    const AudioCtx =
      window.AudioContext ||
      (window as unknown as { webkitAudioContext?: typeof AudioContext }).webkitAudioContext;
    if (!AudioCtx) return null;

    const ctx = new AudioCtx();
    const source = ctx.createMediaElementSource(audioEl);

    // Subtle vocal warmth (+2.5dB low body) & gentle de-harshing (-3dB upper-mid sibilance)
    const warmthFilter = ctx.createBiquadFilter();
    warmthFilter.type = 'lowshelf';
    warmthFilter.frequency.value = 160;
    warmthFilter.gain.value = 2.5;

    const softnessFilter = ctx.createBiquadFilter();
    softnessFilter.type = 'highshelf';
    softnessFilter.frequency.value = 4200;
    softnessFilter.gain.value = -3.0;

    // Delicate quiet prayer-room reverb blend (88% dry, 14% warm room presence)
    const dryGain = ctx.createGain();
    dryGain.gain.value = 0.9;

    const convolver = ctx.createConvolver();
    convolver.buffer = createWarmRoomImpulse(ctx, 1.15);

    const wetGain = ctx.createGain();
    wetGain.gain.value = 0.14;

    source.connect(warmthFilter);
    warmthFilter.connect(softnessFilter);

    softnessFilter.connect(dryGain);
    dryGain.connect(ctx.destination);

    softnessFilter.connect(convolver);
    convolver.connect(wetGain);
    wetGain.connect(ctx.destination);

    return { ctx };
  } catch {
    return null;
  }
}

async function resolveNativeArabicVoice(): Promise<number | undefined> {
  if (cachedNativeArabicVoiceIdx !== null) return cachedNativeArabicVoiceIdx;
  try {
    const { voices } = await TextToSpeech.getSupportedVoices();
    const arabicEntries = voices
      .map((v, idx) => ({ v, idx }))
      .filter(({ v }) => (v.lang || '').toLowerCase().startsWith('ar'));

    const maleCandidate =
      arabicEntries.find(({ v }) =>
        /male|hamed|hamdan|maged|naayf|tarik|shakir|bassel|omar|salman|ard|are|arm|man/i.test(
          `${v.name} ${v.voiceURI}`,
        ),
      ) ??
      arabicEntries.find(({ v }) => (v.lang || '').toLowerCase() === 'ar-sa') ??
      arabicEntries[0];

    cachedNativeArabicVoiceIdx = maleCandidate ? maleCandidate.idx : undefined;
    return cachedNativeArabicVoiceIdx;
  } catch {
    cachedNativeArabicVoiceIdx = undefined;
    return undefined;
  }
}

async function fetchRecitationUrl(
  text: string,
  voice: ReciterVoice,
  signal?: AbortSignal,
): Promise<string> {
  const normalized = text.replace(/[ \t]+/g, ' ').trim();
  const cacheKey = `${voice}:${normalized}`;
  const cached = clientAudioCache.get(cacheKey);
  if (cached) return cached;

  const response = await fetch(`${API_BASE_URL}/api/recite`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ text: normalized, voice }),
    signal,
  });

  const contentType = (response.headers.get('content-type') || '').toLowerCase();

  if (!response.ok) {
    let errorMessage = `Recitation failed (${response.status})`;
    if (contentType.includes('application/json')) {
      try {
        const payload = (await response.json()) as { error?: string };
        if (payload?.error) errorMessage = payload.error;
      } catch {
        // ignore json parse error
      }
    }
    throw new Error(errorMessage);
  }

  if (!contentType.includes('audio/')) {
    throw new Error('The recitation server returned an unexpected response instead of audio.');
  }

  const blob = await response.blob();
  if (blob.size === 0) {
    throw new Error('Received empty audio clip.');
  }
  const url = URL.createObjectURL(blob);
  clientAudioCache.set(cacheKey, url);
  return url;
}

export function useArabicReciter(onError?: (message: string) => void) {
  const [activeId, setActiveId] = useState<string | null>(null);
  const [isPlayingAll, setIsPlayingAll] = useState(false);
  const [status, setStatus] = useState<'idle' | 'loading' | 'playing'>('idle');
  const [voice, setVoiceState] = useState<ReciterVoice>(loadSavedVoice);
  const [playbackRate, setPlaybackRateState] = useState<number>(loadSavedSpeed);

  const audioElRef = useRef<HTMLAudioElement | null>(null);
  const audioGraphRef = useRef<DevotionalAudioGraph | null>(null);
  const abortRef = useRef<AbortController | null>(null);
  const sessionRef = useRef(0);
  const rateRef = useRef(playbackRate);
  rateRef.current = playbackRate;

  const useOfflineNativeTts = Capacitor.isNativePlatform() && !API_BASE_URL;

  const ensureAudioElement = useCallback((): HTMLAudioElement => {
    if (!audioElRef.current) {
      const el = new Audio();
      el.preload = 'auto';
      el.crossOrigin = 'anonymous';
      audioElRef.current = el;
      audioGraphRef.current = attachWarmDevotionalAcousticChain(el);
    }
    if (audioGraphRef.current && audioGraphRef.current.ctx.state === 'suspended') {
      audioGraphRef.current.ctx.resume().catch(() => {
        // ignore resume errors
      });
    }
    return audioElRef.current;
  }, []);

  const stop = useCallback(() => {
    sessionRef.current += 1;
    if (abortRef.current) {
      abortRef.current.abort();
      abortRef.current = null;
    }
    if (audioElRef.current) {
      audioElRef.current.pause();
      audioElRef.current.onended = null;
      audioElRef.current.onerror = null;
      audioElRef.current.removeAttribute('src');
      audioElRef.current.load();
    }
    if (Capacitor.isNativePlatform()) {
      TextToSpeech.stop().catch(() => {
        // ignore native stop error if not speaking
      });
    }
    setActiveId(null);
    setIsPlayingAll(false);
    setStatus('idle');
  }, []);

  useEffect(() => {
    return () => {
      stop();
      if (audioGraphRef.current) {
        audioGraphRef.current.ctx.close().catch(() => {
          // ignore
        });
        audioGraphRef.current = null;
      }
    };
  }, [stop]);

  const setVoice = useCallback(
    (nextVoice: ReciterVoice) => {
      stop();
      setVoiceState(nextVoice);
      try {
        localStorage.setItem(VOICE_STORAGE_KEY, nextVoice);
      } catch {
        // ignore storage errors
      }
    },
    [stop],
  );

  const setPlaybackRate = useCallback((nextRate: number) => {
    setPlaybackRateState(nextRate);
    rateRef.current = nextRate;
    if (audioElRef.current) {
      audioElRef.current.playbackRate = nextRate;
    }
    try {
      localStorage.setItem(SPEED_STORAGE_KEY, String(nextRate));
    } catch {
      // ignore storage errors
    }
  }, []);

  const playQueue = useCallback(
    async (segments: ArabicSegment[], playingAll: boolean) => {
      const validSegments = segments.filter((s) => s.text.trim().length > 0);
      if (validSegments.length === 0) return;

      stop();
      const mySession = sessionRef.current;
      const controller = new AbortController();
      abortRef.current = controller;
      setIsPlayingAll(playingAll);

      // 1. Offline native Android APK path using Android device TextToSpeech
      if (useOfflineNativeTts) {
        try {
          const voiceIndex = await resolveNativeArabicVoice();
          const pitch = voice === 'Fenrir' ? 0.8 : 0.88;

          for (let sIdx = 0; sIdx < validSegments.length; sIdx++) {
            const seg = validSegments[sIdx];
            const chunks = splitArabicText(seg.text, MAX_CHUNK_CHARS);
            for (const chunk of chunks) {
              if (sessionRef.current !== mySession) return;
              setActiveId(seg.id);
              setStatus('playing');

              const rate =
                rateRef.current === 0.85 ? 0.72 : rateRef.current === 1.25 ? 1.05 : 0.82;
              await TextToSpeech.speak({
                text: chunk,
                lang: 'ar-SA',
                rate,
                pitch,
                volume: 1.0,
                ...(voiceIndex !== undefined ? { voice: voiceIndex } : {}),
              });
            }
            if (sIdx + 1 < validSegments.length && sessionRef.current === mySession) {
              await new Promise((r) => setTimeout(r, INTER_SEGMENT_PAUSE_MS));
            }
          }

          if (sessionRef.current === mySession) {
            setActiveId(null);
            setIsPlayingAll(false);
            setStatus('idle');
          }
        } catch (err) {
          if (sessionRef.current !== mySession) return;
          const msg =
            err instanceof Error
              ? err.message
              : 'Arabic text-to-speech is not available on this device.';
          setActiveId(null);
          setIsPlayingAll(false);
          setStatus('idle');
          onError?.(msg);
        }
        return;
      }

      // 2. Web / hosted server path playing warm 96kbps neural MP3 / Gemini Flash TTS WAV
      const audio = ensureAudioElement();

      const expanded: { id: string; text: string }[] = [];
      for (const seg of validSegments) {
        const chunks = splitArabicText(seg.text, MAX_CHUNK_CHARS);
        for (const chunk of chunks) {
          expanded.push({ id: seg.id, text: chunk });
        }
      }

      const prefetched = new Map<number, Promise<string>>();
      const getChunkUrl = (idx: number) => {
        if (!prefetched.has(idx)) {
          prefetched.set(
            idx,
            fetchRecitationUrl(expanded[idx].text, voice, controller.signal),
          );
        }
        return prefetched.get(idx)!;
      };

      try {
        for (let i = 0; i < expanded.length; i++) {
          if (sessionRef.current !== mySession) return;

          setActiveId(expanded[i].id);
          setStatus('loading');

          const url = await getChunkUrl(i);
          if (sessionRef.current !== mySession) return;

          if (i + 1 < expanded.length) {
            getChunkUrl(i + 1).catch(() => {
              // handled when advancing to i + 1
            });
          }

          await new Promise<void>((resolve, reject) => {
            if (sessionRef.current !== mySession) {
              resolve();
              return;
            }
            audio.onended = () => resolve();
            audio.onerror = () => reject(new Error('Failed to play recitation audio.'));
            audio.src = url;
            audio.playbackRate = rateRef.current;

            setStatus('playing');
            audio.play().catch((playErr) => {
              reject(
                playErr instanceof Error
                  ? playErr
                  : new Error('Audio playback was blocked by the browser.'),
              );
            });
          });

          // Gentle contemplative breath between distinct du'a blocks during Recite All
          const nextItem = expanded[i + 1];
          if (
            nextItem &&
            nextItem.id !== expanded[i].id &&
            sessionRef.current === mySession
          ) {
            await new Promise((r) => setTimeout(r, INTER_SEGMENT_PAUSE_MS));
          }
        }

        if (sessionRef.current === mySession) {
          setActiveId(null);
          setIsPlayingAll(false);
          setStatus('idle');
        }
      } catch (err) {
        if (sessionRef.current !== mySession) return;
        if (err instanceof DOMException && err.name === 'AbortError') return;
        const msg =
          err instanceof Error ? err.message : 'Unable to recite Arabic du‘a right now.';
        setActiveId(null);
        setIsPlayingAll(false);
        setStatus('idle');
        onError?.(msg);
      }
    },
    [ensureAudioElement, onError, stop, useOfflineNativeTts, voice],
  );

  const reciteSingle = useCallback(
    (segment: ArabicSegment) => {
      if (activeId === segment.id && !isPlayingAll && status !== 'idle') {
        stop();
        return;
      }
      void playQueue([segment], false);
    },
    [activeId, isPlayingAll, playQueue, status, stop],
  );

  const reciteAll = useCallback(
    (segments: ArabicSegment[]) => {
      if (isPlayingAll && status !== 'idle') {
        stop();
        return;
      }
      void playQueue(segments, true);
    },
    [isPlayingAll, playQueue, status, stop],
  );

  return {
    activeId,
    isPlayingAll,
    status,
    voice,
    setVoice,
    playbackRate,
    setPlaybackRate,
    reciteSingle,
    reciteAll,
    stop,
  };
}
