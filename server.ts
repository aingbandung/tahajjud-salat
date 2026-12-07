import express from 'express';
import type { Request, Response } from 'express';
import fs from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';
import { GoogleGenAI } from '@google/genai';
import { MsEdgeTTS, OUTPUT_FORMAT } from 'msedge-tts';

const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);

// Load .env if present before initializing Gemini client
const envPath = path.join(__dirname, '.env');
if (fs.existsSync(envPath) && typeof process.loadEnvFile === 'function') {
  try {
    process.loadEnvFile(envPath);
  } catch {
    // ignore malformed .env
  }
}

const PORT = 3000;
const IS_PROD = process.env.NODE_ENV === 'production';

const ALLOWED_VOICES = new Set(['Charon', 'Fenrir']);
const MAX_TEXT_LENGTH = 3000;
const MAX_CACHE_ENTRIES = 80;

const GEMINI_KEY = process.env.GEMINI_API_KEY || process.env.API_KEY || '';

// Dedicated module-scope TTS client using v1beta (required for speechMetadata & speechConfig)
const ttsAi = new GoogleGenAI({
  apiKey: GEMINI_KEY || 'unconfigured',
  apiVersion: 'v1beta',
  httpOptions: {
    headers: {
      'User-Agent': 'aistudio-build',
    },
  },
});

interface CachedAudio {
  buffer: Buffer;
  contentType: string;
}

const audioCache = new Map<string, CachedAudio>();

function getCachedAudio(key: string): CachedAudio | undefined {
  const hit = audioCache.get(key);
  if (!hit) return undefined;
  audioCache.delete(key);
  audioCache.set(key, hit);
  return hit;
}

function setCachedAudio(key: string, entry: CachedAudio): void {
  if (audioCache.has(key)) {
    audioCache.delete(key);
  } else if (audioCache.size >= MAX_CACHE_ENTRIES) {
    const oldestKey = audioCache.keys().next().value;
    if (oldestKey !== undefined) {
      audioCache.delete(oldestKey);
    }
  }
  audioCache.set(key, entry);
}

function escapeXml(str: string): string {
  return str
    .replace(/&/g, '&amp;')
    .replace(/</g, '&lt;')
    .replace(/>/g, '&gt;');
}

/**
 * Adds gentle, natural prayer pauses (waqf) using Arabic punctuation so neural TTS
 * recites with solemn human breath pacing instead of rushing straight through long duas.
 */
function formatDevotionalArabicForTts(rawText: string, allowBreathTags: boolean): string {
  // Normalize newlines into full solemn sentence stops
  let text = rawText
    .replace(/\r\n/g, '\n')
    .replace(/\s*\n+\s*/g, '. ')
    .replace(/[ \t]+/g, ' ')
    .trim();

  // Turn decorative Quranic/Arabic verse markers or repeated dots into gentle full stops
  text = text.replace(/[﴿﴾()[\]۝۞]+/g, '، ');

  // Add a reverent pause right after opening divine invocations when not already punctuated
  text = text.replace(
    /(بِسْمِ\s+اللّ?[َٰهٍُِ]+\s+الرَّ?حْم[َٰنِ]+\s+الرَّ?حِيمِ?)(?!\s*[،؛.۔!؟])/gu,
    '$1. ',
  );
  text = text.replace(
    /(اَللّ?[ُٰهَ]+مَّ?|اللّ?[ُٰهَ]+مَّ?|إِلٰهِي|إِلَهِي|يَا\s+رَبِّ|رَبِّ|سُبْحَانَ\s+اللَّ?هِ)(?!\s*[،؛.۔!؟])/gu,
    '$1، ',
  );

  // Break up long unbroken clauses (> 65 chars without punctuation) before natural supplication pivots
  const segments = text.split(/(?<=[.۔؟!؛،])\s+/);
  const pacedSegments = segments.map((seg) => {
    if (seg.length <= 68) return seg;
    // Insert a gentle breath comma before classic du'a conjunctions/invocations
    return seg.replace(
      /\s+(وَاغْفِرْ|وَارْحَمْ|وَصَلِّ|وَبَارِكْ|وَاجْعَلْ|وَارْزُقْنِي|وَتُبْ|وَتَجَاوَزْ|وَلَا\s+تَ|وَأَنْتَ|إِنَّكَ|فَإِنَّكَ|يَا\s+أَرْحَمَ|يَا\s+ذَا|يَا\s+مَنْ|يَا\s+أَللّ?هُ|يَا\s+اللّ?هُ|سُبْحَانَكَ)/gu,
      '، $1',
    );
  });

  text = pacedSegments
    .join(' ')
    .replace(/\s*،(\s*،)+/g, '،')
    .replace(/\s*\.(\s*\.)+/g, '.')
    .replace(/\s+([،؛.۔])/g, '$1')
    .replace(/([،؛.۔])([^\s])/g, '$1 $2')
    .trim();

  if (!/[.۔؟!]$/.test(text)) {
    text += '.';
  }

  // Gemini 3.8 Flash TTS supports natural soft <breath> cues on sentence boundaries
  if (allowBreathTags) {
    let sentenceIdx = 0;
    text = text.replace(/\.\s+/g, () => {
      sentenceIdx += 1;
      return sentenceIdx % 2 === 1 ? '. <breath> ' : '. ';
    });
  }

  return text;
}

async function generateGeminiRecitation(text: string, voiceName: string): Promise<CachedAudio> {
  const pacedText = formatDevotionalArabicForTts(text, true);
  let lastError: unknown;
  const maxAttempts = 2;

  for (let attempt = 1; attempt <= maxAttempts; attempt++) {
    try {
      const response = await ttsAi.models.generateContent({
        model: 'gemini-3.8-flash-tts',
        contents: [
          {
            role: 'user',
            parts: [
              {
                text: pacedText,
                speechMetadata: {
                  style:
                    'Deeply solemn, heartfelt, intimate late-night Tahajjud prayer recitation by a warm, humble male human voice; slow unhurried devotional cadence, gentle hushed reverence, tender natural breaths and reflective pauses between phrases, authentic classical Arabic pronunciation',
                },
              },
            ],
          },
        ],
        config: {
          responseModalities: ['AUDIO'],
          speechConfig: {
            voiceConfig: {
              prebuiltVoiceConfig: { voiceName },
            },
          },
        },
      });

      const base64Audio =
        response.candidates?.[0]?.content?.parts?.[0]?.inlineData?.data;

      if (!base64Audio) {
        throw new Error('No audio data returned by Gemini TTS.');
      }

      // Unary gemini-3.8-flash-tts returns a complete 24kHz mono 16-bit WAV file
      return {
        buffer: Buffer.from(base64Audio, 'base64'),
        contentType: 'audio/wav',
      };
    } catch (err) {
      lastError = err;
      const status = (err as { status?: number })?.status;
      if (status && status >= 400 && status < 500 && status !== 408) {
        throw err;
      }
      if (attempt < maxAttempts) {
        await new Promise((resolve) => setTimeout(resolve, 600 * attempt));
      }
    }
  }

  throw lastError;
}

async function generateNeuralArabicRecitation(
  text: string,
  voiceName: string,
): Promise<CachedAudio> {
  // Warm, reverent male Arabic neural voices at 96kbps studio clarity with gentle solemn pacing:
  // - Charon (Calm Voice): ar-SA-HamedNeural (serene, clear Saudi classical Arabic male)
  // - Fenrir (Deep Voice): ar-AE-HamdanNeural (warm, soft, deeply solemn Khaliji male)
  const neuralVoice = voiceName === 'Fenrir' ? 'ar-AE-HamdanNeural' : 'ar-SA-HamedNeural';
  const prosody =
    voiceName === 'Fenrir'
      ? { rate: '-22%', pitch: '-3Hz' }
      : { rate: '-20%', pitch: '-2Hz' };

  const pacedText = formatDevotionalArabicForTts(text, false);

  let lastError: unknown;
  const maxAttempts = 2;

  for (let attempt = 1; attempt <= maxAttempts; attempt++) {
    const tts = new MsEdgeTTS();
    try {
      await tts.setMetadata(neuralVoice, OUTPUT_FORMAT.AUDIO_24KHZ_96KBITRATE_MONO_MP3);
      const { audioStream } = tts.toStream(escapeXml(pacedText), prosody);
      const chunks: Buffer[] = [];
      for await (const chunk of audioStream) {
        chunks.push(Buffer.isBuffer(chunk) ? chunk : Buffer.from(chunk));
      }
      const buffer = Buffer.concat(chunks);
      if (buffer.length === 0) {
        throw new Error('Empty audio stream returned by Arabic neural voice service.');
      }
      return {
        buffer,
        contentType: 'audio/mpeg',
      };
    } catch (err) {
      lastError = err;
      if (attempt < maxAttempts) {
        await new Promise((resolve) => setTimeout(resolve, 500 * attempt));
      }
    } finally {
      try {
        tts.close();
      } catch {
        // ignore close errors
      }
    }
  }

  throw lastError;
}

async function startServer() {
  const app = express();
  app.use(express.json({ limit: '64kb' }));

  app.post('/api/recite', async (req: Request, res: Response) => {
    const rawText = typeof req.body?.text === 'string' ? req.body.text : '';
    const text = rawText.replace(/[ \t]+/g, ' ').trim();
    const requestedVoice = typeof req.body?.voice === 'string' ? req.body.voice : 'Charon';
    const voiceName = ALLOWED_VOICES.has(requestedVoice) ? requestedVoice : 'Charon';

    if (!text) {
      res.status(400).json({ code: 'INVALID_TEXT', error: 'Arabic text is required for recitation.' });
      return;
    }

    if (text.length > MAX_TEXT_LENGTH) {
      res.status(400).json({
        code: 'TEXT_TOO_LONG',
        error: `Text is too long to recite in a single segment (max ${MAX_TEXT_LENGTH} characters).`,
      });
      return;
    }

    const engine = GEMINI_KEY ? 'gemini-v2' : 'neural-96k-v2';
    const cacheKey = `${engine}:${voiceName}:${text}`;
    const cached = getCachedAudio(cacheKey);
    if (cached) {
      res.setHeader('Content-Type', cached.contentType);
      res.setHeader('Cache-Control', 'public, max-age=86400');
      res.send(cached.buffer);
      return;
    }

    try {
      const result = GEMINI_KEY
        ? await generateGeminiRecitation(text, voiceName)
        : await generateNeuralArabicRecitation(text, voiceName);

      setCachedAudio(cacheKey, result);
      res.setHeader('Content-Type', result.contentType);
      res.setHeader('Cache-Control', 'public, max-age=86400');
      res.send(result.buffer);
    } catch (err) {
      const status = (err as { status?: number })?.status;
      const message = err instanceof Error ? err.message : 'Failed to generate recitation audio.';
      console.error('[POST /api/recite] Error:', message);

      if (
        GEMINI_KEY &&
        (status === 400 ||
          status === 401 ||
          status === 403 ||
          /API_KEY_INVALID|PERMISSION_DENIED/i.test(message))
      ) {
        res.status(400).json({
          code: 'API_KEY_INVALID',
          error:
            'Unable to authenticate with Gemini TTS. Please check your GEMINI_API_KEY in Settings > Secrets.',
        });
        return;
      }

      if (GEMINI_KEY && (status === 429 || /RESOURCE_EXHAUSTED/i.test(message))) {
        res.status(429).json({
          code: 'QUOTA_EXCEEDED',
          error:
            'Voice recitation quota reached. Please wait a moment or check your billing-enabled API key in Settings > Secrets.',
        });
        return;
      }

      res.status(500).json({
        code: 'TTS_UPSTREAM_ERROR',
        error: 'Could not generate Arabic recitation audio right now. Please try again.',
      });
    }
  });

  if (IS_PROD) {
    const distDir = path.join(__dirname, 'dist');
    app.use(express.static(distDir));
    app.use((_req: Request, res: Response) => {
      res.sendFile(path.join(distDir, 'index.html'));
    });
  } else {
    const { createServer: createViteServer } = await import('vite');
    const vite = await createViteServer({
      server: { middlewareMode: true },
      appType: 'spa',
    });
    app.use(vite.middlewares);

    app.use(async (req: Request, res: Response, next) => {
      if (req.originalUrl.startsWith('/api/')) {
        next();
        return;
      }
      try {
        const indexPath = path.join(__dirname, 'index.html');
        const template = fs.readFileSync(indexPath, 'utf-8');
        const html = await vite.transformIndexHtml(req.originalUrl, template);
        res.status(200).set({ 'Content-Type': 'text/html' }).end(html);
      } catch (e) {
        next(e);
      }
    });
  }

  app.listen(PORT, '0.0.0.0', () => {
    console.log(
      `Tahajjud Salat server running on http://0.0.0.0:${PORT} (Arabic TTS engine: ${GEMINI_KEY ? 'Gemini 3.8 Flash TTS' : 'Neural Arabic 96kbps TTS'})`,
    );
  });
}

startServer().catch((err) => {
  console.error('Failed to start server:', err);
  process.exit(1);
});
