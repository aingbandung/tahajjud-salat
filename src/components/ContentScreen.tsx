import React, { useCallback, useEffect, useMemo, useRef, useState } from 'react';
import { AppHeader } from './AppHeader';
import { LocalizedButton } from './LocalizedButton';
import { useArabicReciter, type ArabicSegment } from '../hooks/useArabicReciter';
import {
  getButtonById,
  getComponentsByDetailId,
  getDetailById,
  getDetailsByCategoryId,
  getDownloadById,
  hardcodedScreens,
  resolveFontClass,
} from '../store';
import { translateContent, UI_STRINGS, type Language } from '../i18n';
import type { ComponentItem, HardcodedItem, ModalDialogState, ScreenRoute } from '../types';

interface ContentScreenProps {
  lang: Language;
  onChangeLang: (lang: Language) => void;
  categoryId: number;
  index: number;
  specialScreen?: string;
  count: number;
  onUpdateCount: (detailId: number, newCount: number) => void;
  onAddBookmark: (detailId: number) => boolean;
  onNavigate: (route: ScreenRoute) => void;
  onBack: () => void;
  onExitToMenu: () => void;
  onShowDialog: (dialog: ModalDialogState) => void;
}

export const ContentScreen: React.FC<ContentScreenProps> = ({
  lang,
  onChangeLang,
  categoryId,
  index,
  specialScreen,
  count,
  onUpdateCount,
  onAddBookmark,
  onNavigate,
  onBack,
  onExitToMenu,
  onShowDialog,
}) => {
  const ui = UI_STRINGS[lang];
  const [showCounter, setShowCounter] = useState(false);
  const [isPlaying, setIsPlaying] = useState(false);
  const audioRef = useRef<HTMLAudioElement | null>(null);
  const scrollRef = useRef<HTMLDivElement | null>(null);
  const reciteBarRef = useRef<HTMLDivElement | null>(null);
  const segmentRefs = useRef<Map<string, HTMLDivElement>>(new Map());

  const registerSegmentRef = useCallback((id: string) => {
    return (node: HTMLDivElement | null) => {
      if (node) {
        segmentRefs.current.set(id, node);
      } else {
        segmentRefs.current.delete(id);
      }
    };
  }, []);

  const detailList = getDetailsByCategoryId(categoryId);
  const activeDetail = detailList[index] ?? detailList[0];
  const detailId = activeDetail?.id ?? 0;
  const details = getDetailById(detailId) ?? activeDetail;

  const handleReciteError = useCallback(
    (message: string) => {
      onShowDialog({
        title: UI_STRINGS[lang].reciteErrorTitle,
        message,
      });
    },
    [lang, onShowDialog],
  );

  const reciter = useArabicReciter(handleReciteError);

  const stopLegacyAudio = useCallback(() => {
    if (audioRef.current) {
      audioRef.current.pause();
      audioRef.current = null;
    }
    setIsPlaying(false);
  }, []);

  useEffect(() => {
    scrollRef.current?.scrollTo({ top: 0 });
    reciter.stop();
    stopLegacyAudio();
    return () => {
      reciter.stop();
      stopLegacyAudio();
    };
  }, [categoryId, index, specialScreen, reciter.stop, stopLegacyAudio]);

  // Smoothly keep the currently recited du'a centered vertically inside the reading panel
  useEffect(() => {
    if (!reciter.activeId || reciter.status === 'idle') return;
    const container = scrollRef.current;
    const targetEl = segmentRefs.current.get(reciter.activeId);
    if (!container || !targetEl) return;

    const raf = window.requestAnimationFrame(() => {
      const containerRect = container.getBoundingClientRect();
      const targetRect = targetEl.getBoundingClientRect();
      const stickyBarHeight = reciteBarRef.current?.offsetHeight ?? 0;
      const visibleHeight = Math.max(120, container.clientHeight - stickyBarHeight);
      const elementTopInScroll = targetRect.top - containerRect.top + container.scrollTop;
      const centeredTop =
        elementTopInScroll - stickyBarHeight - (visibleHeight - targetRect.height) / 2;

      container.scrollTo({
        top: Math.max(0, centeredTop),
        behavior: 'smooth',
      });
    });

    return () => window.cancelAnimationFrame(raf);
  }, [reciter.activeId, reciter.status]);

  const isDetail32 = !specialScreen && detailId === 32;
  const activeHardcodedKey = specialScreen || (isDetail32 ? 'Detail32' : undefined);
  const activeHardcoded = activeHardcodedKey ? hardcodedScreens[activeHardcodedKey] : undefined;
  const components = useMemo<ComponentItem[]>(
    () => (activeHardcoded || !details ? [] : getComponentsByDetailId(detailId)),
    [activeHardcoded, details, detailId],
  );

  const arabicSegments = useMemo<ArabicSegment[]>(() => {
    if (!details) return [];
    if (activeHardcoded) {
      const list: ArabicSegment[] = [];
      activeHardcoded.items.forEach((item, idx) => {
        if (item.kind === 'text' && item.isArabic && item.text.trim()) {
          list.push({ id: `hc-${idx}`, text: item.text.trim() });
        }
      });
      return list;
    }
    const list: ArabicSegment[] = [];
    for (const comp of components) {
      if (comp.button_id && comp.button_id > 0) continue;
      if ((comp.type || '').toUpperCase() !== 'A') continue;
      const base = (comp.content || '').trim();
      if (!base) continue;
      const after = (comp.after_word || '').trim();
      const afterLower = after.toLowerCase();
      const isThreeTimes = afterLower === 'three times.' || afterLower === 'three times';
      const combined = after && !isThreeTimes ? `${base} ${after}` : base;
      list.push({ id: `comp-${comp.id}`, text: combined });
    }
    return list;
  }, [activeHardcoded, components, details]);

  if (!details) {
    return (
      <div className="app-bg flex h-full flex-col">
        <AppHeader title={ui.appTitle} lang={lang} onChangeLang={onChangeLang} onBack={onBack} />
        <div className="flex flex-1 items-center justify-center p-4">
          <div className="paper-panel p-6 text-center">
            <p className="mb-4 text-lg text-black">{ui.tutorialDoneMsg}</p>
            <LocalizedButton
              lang={lang}
              enImageSrc="/assets/images/btn_exit.png"
              label={ui.exitBtn}
              onClick={onExitToMenu}
              variant="secondary"
            />
          </div>
        </div>
      </div>
    );
  }

  const buttonImageMap: Record<string, { src: string; label: string }> = {
    time: { src: '/assets/images/btn_no_time.png', label: ui.noTimeBtn },
    nexts: { src: '/assets/images/btn_continue.png', label: ui.continueBtn },
    suras: { src: '/assets/images/btn_surahs.png', label: ui.surahsBtn },
    duas: { src: '/assets/images/btn_duas.png', label: ui.duasBtn },
    prev: { src: '/assets/images/prev.png', label: ui.prevBtn },
  };

  const rawTitle = activeHardcoded?.titleOverride || details.name;
  const titleText = translateContent(rawTitle, lang);

  const getNextRoute = (fromContinue: boolean): ScreenRoute | null => {
    if (isDetail32) {
      return { name: 'content', categoryId, index: 17, specialScreen: 'Screen1' };
    }
    if (specialScreen?.startsWith('Screen')) {
      const num = parseInt(specialScreen.replace('Screen', ''), 10);
      if (num >= 1 && num < 13) {
        return { name: 'content', categoryId, index: 17, specialScreen: `Screen${num + 1}` };
      }
      if (num === 13) {
        return { name: 'content', categoryId, index: 22 };
      }
    }
    if (specialScreen?.startsWith('EndScreen')) {
      const num = parseInt(specialScreen.replace('EndScreen', ''), 10);
      if (num >= 1 && num < 4) {
        return { name: 'content', categoryId, index: 23, specialScreen: `EndScreen${num + 1}` };
      }
      return null;
    }
    if (!specialScreen && detailId === 38) {
      return { name: 'content', categoryId, index: 23, specialScreen: 'EndScreen1' };
    }

    let nextIdx = index;
    if (fromContinue && nextIdx === 17) nextIdx = 21;
    if (detailId === 17) nextIdx = 7;
    if (detailId === 26) nextIdx = 12;
    const targetIdx = nextIdx + 1;
    if (targetIdx < detailList.length) {
      return { name: 'content', categoryId, index: targetIdx };
    }
    return null;
  };

  const nextRouteForHeader = getNextRoute(false);
  const nextRouteForContinue = getNextRoute(true);

  const hideContinue =
    specialScreen === 'EndScreen4' ||
    (!specialScreen &&
      (detailId === 18 ||
        detailId === 19 ||
        detailId === 22 ||
        detailId === 27 ||
        detailId > 38 ||
        !nextRouteForContinue));

  const hideHeaderNext =
    specialScreen === 'EndScreen4' ||
    (!specialScreen && (detailId > 38 || !nextRouteForHeader));

  const handleBookmarkClick = () => {
    const added = onAddBookmark(details.id);
    onShowDialog({
      title: ui.bookmarkAddedTitle,
      message: added ? ui.bookmarkAddedMsg : ui.bookmarkExistsMsg,
    });
  };

  const handleReciteAll = () => {
    stopLegacyAudio();
    reciter.reciteAll(arabicSegments);
  };

  const handleReciteSingle = (seg: ArabicSegment) => {
    stopLegacyAudio();
    reciter.reciteSingle(seg);
  };

  const handleAudioClick = () => {
    if (reciter.status !== 'idle') {
      reciter.stop();
      return;
    }
    if (isPlaying && audioRef.current) {
      stopLegacyAudio();
      return;
    }
    const dl = getDownloadById(details.download_id);
    if (!dl || !dl.url) {
      if (arabicSegments.length > 0) {
        handleReciteAll();
        return;
      }
      onShowDialog({ title: ui.noMp3Title, message: ui.noMp3Msg });
      return;
    }
    const audio = new Audio(dl.url.trim());
    audioRef.current = audio;
    audio.onended = () => setIsPlaying(false);
    audio.onerror = () => {
      setIsPlaying(false);
      if (arabicSegments.length > 0) {
        handleReciteAll();
      } else {
        onShowDialog({ title: ui.noMp3Title, message: ui.audioStreamErrMsg });
      }
    };
    audio
      .play()
      .then(() => setIsPlaying(true))
      .catch(() => {
        setIsPlaying(false);
        if (arabicSegments.length > 0) {
          handleReciteAll();
        } else {
          onShowDialog({ title: ui.noMp3Title, message: ui.audioOfflineMsg });
        }
      });
  };

  const renderHardcodedItem = (item: HardcodedItem, idx: number) => {
    if (item.kind === 'button') {
      return (
        <div key={idx} className="my-2 flex justify-center">
          <LocalizedButton
            lang={lang}
            enImageSrc="/assets/images/btn_duas.png"
            label={ui.duasBtn}
            onClick={() =>
              onNavigate({
                name: 'content',
                categoryId: item.gotoCategoryId,
                index: item.gotoIndex,
              })
            }
          />
        </div>
      );
    }
    const fontClass = resolveFontClass(item.font, item.isArabic);
    if (item.isArabic) {
      const segId = `hc-${idx}`;
      const isThisActive = reciter.activeId === segId && reciter.status !== 'idle';
      const isThisLoading = isThisActive && reciter.status === 'loading';
      return (
        <div
          key={idx}
          ref={registerSegmentRef(segId)}
          className={`my-2.5 rounded-xl px-3 py-2 transition-all duration-300 ${
            isThisActive
              ? 'bg-[#eaf4e6] ring-2 ring-[#106922]/55 shadow-sm'
              : ''
          }`}
        >
          {isThisActive ? (
            <div className="mb-1 flex items-center justify-center gap-1.5 text-[11px] font-bold tracking-wide text-[#106922]">
              <span className="h-2 w-2 animate-pulse rounded-full bg-[#106922]" />
              <span>{isThisLoading ? ui.reciteLoading : ui.reciteNowPlaying}</span>
            </div>
          ) : null}
          <p
            dir="rtl"
            className={`${fontClass} text-center leading-relaxed text-black ${
              item.bold ? 'font-bold' : ''
            }`}
            style={{ fontSize: `${Math.max(26, item.size)}px` }}
          >
            {item.text}
          </p>
          <div className="mt-1.5 flex justify-center">
            <button
              type="button"
              onClick={() => handleReciteSingle({ id: segId, text: item.text.trim() })}
              className={`inline-flex cursor-pointer items-center gap-1.5 rounded-md border px-2.5 py-0.5 text-xs font-semibold transition-colors ${
                isThisActive
                  ? 'border-[#106922] bg-[#106922] text-white'
                  : 'border-[#106922]/35 bg-[#106922]/5 text-[#106922] hover:bg-[#106922]/15'
              }`}
            >
              <SpeakerIcon playing={isThisActive && !isThisLoading} loading={isThisLoading} />
              <span>
                {isThisLoading
                  ? ui.reciteLoading
                  : isThisActive
                    ? ui.stopBtn
                    : ui.reciteOneBtn}
              </span>
            </button>
          </div>
        </div>
      );
    }
    return (
      <p
        key={idx}
        className={`${fontClass} my-1.5 whitespace-pre-line leading-relaxed text-black`}
        style={{ fontSize: '17px' }}
      >
        {translateContent(item.text, lang)}
      </p>
    );
  };

  const renderComponentItem = (comp: ComponentItem) => {
    if (comp.button_id && comp.button_id > 0) {
      const btn = getButtonById(comp.button_id);
      if (!btn || btn.name.toLowerCase() === 'next') return null;
      const meta = buttonImageMap[btn.name.toLowerCase()];
      if (!meta) return null;
      return (
        <div key={comp.id} className="my-2 flex justify-center">
          <LocalizedButton
            lang={lang}
            enImageSrc={meta.src}
            label={meta.label}
            variant={btn.name.toLowerCase() === 'prev' ? 'secondary' : 'primary'}
            onClick={() => {
              if (btn.name.toLowerCase() === 'prev') {
                onBack();
              } else {
                onNavigate({
                  name: 'content',
                  categoryId: btn.goto,
                  index: btn.goto_index ?? 0,
                });
              }
            }}
          />
        </div>
      );
    }

    const isArabic = (comp.type || '').toUpperCase() === 'A';
    const isTitle = (comp.title || '').toLowerCase() === 'title';

    let contentNode: React.ReactNode;
    if (isArabic) {
      const mainFont = resolveFontClass(comp.font, true);
      const segId = `comp-${comp.id}`;
      const isThisActive = reciter.activeId === segId && reciter.status !== 'idle';
      const isThisLoading = isThisActive && reciter.status === 'loading';
      const afterRaw = (comp.after_word || '').trim();
      const afterTrim = afterRaw.toLowerCase();
      const isThreeTimes = afterTrim === 'three times.' || afterTrim === 'three times';
      const baseContent = (comp.content || '').trim();
      const reciteText =
        afterRaw && !isThreeTimes ? `${baseContent} ${afterRaw}`.trim() : baseContent;

      if (comp.after_word && afterRaw !== '') {
        const afterFontClass = isThreeTimes
          ? 'font-translit text-[17px] font-normal'
          : `${resolveFontClass(comp.after_font, true)} text-[28px] font-bold`;
        const afterText = isThreeTimes
          ? translateContent(comp.after_word, lang)
          : comp.after_word;
        contentNode = (
          <div
            ref={registerSegmentRef(segId)}
            className={`my-2.5 rounded-xl px-3 py-2 transition-all duration-300 ${
              isThisActive
                ? 'bg-[#eaf4e6] ring-2 ring-[#106922]/55 shadow-sm'
                : ''
            }`}
          >
            {isThisActive ? (
              <div className="mb-1 flex items-center justify-center gap-1.5 text-[11px] font-bold tracking-wide text-[#106922]">
                <span className="h-2 w-2 animate-pulse rounded-full bg-[#106922]" />
                <span>{isThisLoading ? ui.reciteLoading : ui.reciteNowPlaying}</span>
              </div>
            ) : null}
            <div className="flex flex-wrap items-center justify-center gap-2 text-center">
              <span dir="rtl" className={`${mainFont} text-[28px] font-bold leading-relaxed text-black`}>
                {comp.content}
              </span>
              <span
                dir={isThreeTimes ? 'ltr' : 'rtl'}
                className={`${afterFontClass} leading-relaxed text-black`}
              >
                {afterText}
              </span>
            </div>
            {reciteText ? (
              <div className="mt-1.5 flex justify-center">
                <button
                  type="button"
                  onClick={() => handleReciteSingle({ id: segId, text: reciteText })}
                  className={`inline-flex cursor-pointer items-center gap-1.5 rounded-md border px-2.5 py-0.5 text-xs font-semibold transition-colors ${
                    isThisActive
                      ? 'border-[#106922] bg-[#106922] text-white'
                      : 'border-[#106922]/35 bg-[#106922]/5 text-[#106922] hover:bg-[#106922]/15'
                  }`}
                >
                  <SpeakerIcon playing={isThisActive && !isThisLoading} loading={isThisLoading} />
                  <span>
                    {isThisLoading
                      ? ui.reciteLoading
                      : isThisActive
                        ? ui.stopBtn
                        : ui.reciteOneBtn}
                  </span>
                </button>
              </div>
            ) : null}
          </div>
        );
      } else {
        contentNode = (
          <div
            ref={registerSegmentRef(segId)}
            className={`my-2.5 rounded-xl px-3 py-2 transition-all duration-300 ${
              isThisActive
                ? 'bg-[#eaf4e6] ring-2 ring-[#106922]/55 shadow-sm'
                : ''
            }`}
          >
            {isThisActive ? (
              <div className="mb-1 flex items-center justify-center gap-1.5 text-[11px] font-bold tracking-wide text-[#106922]">
                <span className="h-2 w-2 animate-pulse rounded-full bg-[#106922]" />
                <span>{isThisLoading ? ui.reciteLoading : ui.reciteNowPlaying}</span>
              </div>
            ) : null}
            <p
              dir="rtl"
              className={`${mainFont} text-center text-[29px] font-bold leading-relaxed text-black`}
            >
              {comp.content}
            </p>
            {reciteText ? (
              <div className="mt-1.5 flex justify-center">
                <button
                  type="button"
                  onClick={() => handleReciteSingle({ id: segId, text: reciteText })}
                  className={`inline-flex cursor-pointer items-center gap-1.5 rounded-md border px-2.5 py-0.5 text-xs font-semibold transition-colors ${
                    isThisActive
                      ? 'border-[#106922] bg-[#106922] text-white'
                      : 'border-[#106922]/35 bg-[#106922]/5 text-[#106922] hover:bg-[#106922]/15'
                  }`}
                >
                  <SpeakerIcon playing={isThisActive && !isThisLoading} loading={isThisLoading} />
                  <span>
                    {isThisLoading
                      ? ui.reciteLoading
                      : isThisActive
                        ? ui.stopBtn
                        : ui.reciteOneBtn}
                  </span>
                </button>
              </div>
            ) : null}
          </div>
        );
      }
    } else if (isTitle) {
      contentNode = (
        <h3 className="font-translit my-2 text-lg font-bold text-[#106922]">
          {translateContent(comp.content, lang)}
        </h3>
      );
    } else {
      contentNode = (
        <p className="font-translit my-1.5 whitespace-pre-line text-[17px] leading-relaxed text-black">
          {translateContent(comp.content, lang)}
        </p>
      );
    }

    return (
      <React.Fragment key={comp.id}>
        {contentNode}
        {comp.id === 171 ? (
          <div className="my-2 flex justify-center">
            <LocalizedButton
              lang={lang}
              enImageSrc="/assets/images/btn_duas.png"
              label={ui.duasBtn}
              onClick={() => onNavigate({ name: 'content', categoryId, index: 12 })}
            />
          </div>
        ) : null}
      </React.Fragment>
    );
  };

  return (
    <div className="app-bg flex h-full flex-col">
      <AppHeader
        title={ui.appTitle}
        lang={lang}
        onChangeLang={onChangeLang}
        onBack={onBack}
        rightSlot={
          !hideHeaderNext && nextRouteForHeader ? (
            <LocalizedButton
              lang={lang}
              enImageSrc="/assets/images/btn_next.png"
              label={ui.next}
              onClick={() => onNavigate(nextRouteForHeader)}
              size="small"
              variant="secondary"
              imgClassName="h-7 w-auto object-contain"
            />
          ) : null
        }
      />

      <div className="flex-1 overflow-hidden p-3">
        <div
          ref={scrollRef}
          className="paper-panel flex h-full flex-col overflow-y-auto px-4 py-3"
        >
          <h2 className="mb-2 text-lg font-bold text-[#106922]">{titleText}</h2>

          {arabicSegments.length > 0 ? (
            <div
              ref={reciteBarRef}
              className="sticky -top-3 z-10 -mx-4 mb-3 flex flex-wrap items-center justify-between gap-2 border-b border-[#106922]/25 bg-[#f4f2e1]/95 px-4 py-2 shadow-xs backdrop-blur-xs"
            >
              <button
                type="button"
                onClick={handleReciteAll}
                className={`inline-flex cursor-pointer items-center gap-2 rounded-md px-3 py-1.5 text-sm font-bold shadow-sm transition-colors ${
                  reciter.isPlayingAll && reciter.status !== 'idle'
                    ? 'bg-[#8b2626] text-white hover:bg-[#751f1f]'
                    : 'bg-[#106922] text-white hover:bg-[#0c531b]'
                }`}
              >
                <SpeakerIcon
                  playing={reciter.isPlayingAll && reciter.status === 'playing'}
                  loading={reciter.isPlayingAll && reciter.status === 'loading'}
                />
                <span>
                  {reciter.isPlayingAll && reciter.status === 'loading'
                    ? ui.reciteLoading
                    : reciter.isPlayingAll && reciter.status === 'playing'
                      ? ui.reciteStopBtn
                      : ui.reciteAllBtn}
                </span>
              </button>

              <div className="flex flex-wrap items-center gap-1.5 text-xs">
                <div className="inline-flex overflow-hidden rounded-md border border-[#106922]/30 bg-white">
                  <button
                    type="button"
                    onClick={() => reciter.setVoice('Charon')}
                    className={`cursor-pointer px-2 py-1 font-semibold transition-colors ${
                      reciter.voice === 'Charon'
                        ? 'bg-[#106922] text-white'
                        : 'text-[#106922] hover:bg-[#106922]/10'
                    }`}
                  >
                    {ui.reciteVoiceCalm}
                  </button>
                  <button
                    type="button"
                    onClick={() => reciter.setVoice('Fenrir')}
                    className={`cursor-pointer border-l border-[#106922]/30 px-2 py-1 font-semibold transition-colors ${
                      reciter.voice === 'Fenrir'
                        ? 'bg-[#106922] text-white'
                        : 'text-[#106922] hover:bg-[#106922]/10'
                    }`}
                  >
                    {ui.reciteVoiceDeep}
                  </button>
                </div>

                <div className="inline-flex overflow-hidden rounded-md border border-[#106922]/30 bg-white">
                  {(
                    [
                      { rate: 0.85, label: '0.85×', title: ui.reciteSpeedSlow },
                      { rate: 1, label: '1.0×', title: ui.reciteSpeedNormal },
                      { rate: 1.25, label: '1.25×', title: ui.reciteSpeedFast },
                    ] as const
                  ).map((opt, i) => (
                    <button
                      key={opt.rate}
                      type="button"
                      title={opt.title}
                      onClick={() => reciter.setPlaybackRate(opt.rate)}
                      className={`cursor-pointer px-2 py-1 font-semibold transition-colors ${
                        i > 0 ? 'border-l border-[#106922]/30' : ''
                      } ${
                        reciter.playbackRate === opt.rate
                          ? 'bg-[#106922] text-white'
                          : 'text-[#106922] hover:bg-[#106922]/10'
                      }`}
                    >
                      {opt.label}
                    </button>
                  ))}
                </div>
              </div>
            </div>
          ) : null}

          <div className="flex-1">
            {activeHardcoded
              ? activeHardcoded.items.map(renderHardcodedItem)
              : components.map(renderComponentItem)}

            {!specialScreen && detailId === 19 ? (
              <div className="my-2 flex flex-col items-center gap-2">
                <LocalizedButton
                  lang={lang}
                  enImageSrc="/assets/images/btn_duas.png"
                  label={ui.duasBtn}
                  onClick={() => onNavigate({ name: 'content', categoryId, index: 5 })}
                />
                <LocalizedButton
                  lang={lang}
                  enImageSrc="/assets/images/prev.png"
                  label={ui.prevBtn}
                  variant="secondary"
                  onClick={onBack}
                />
              </div>
            ) : null}

            {!specialScreen &&
            (detailId === 18 || detailId === 20 || detailId === 21 || detailId === 22) ? (
              <div className="my-2 flex justify-center">
                <LocalizedButton
                  lang={lang}
                  enImageSrc="/assets/images/prev.png"
                  label={ui.prevBtn}
                  variant="secondary"
                  onClick={onBack}
                />
              </div>
            ) : null}
          </div>

          <div
            className={`mt-4 flex flex-col items-center gap-2 ${
              arabicSegments.length > 0 ? 'pb-28' : 'mb-2'
            }`}
          >
            {!hideContinue && nextRouteForContinue ? (
              <LocalizedButton
                lang={lang}
                enImageSrc="/assets/images/btn_continue.png"
                label={ui.continueBtn}
                onClick={() => onNavigate(nextRouteForContinue)}
              />
            ) : null}
            <LocalizedButton
              lang={lang}
              enImageSrc="/assets/images/btn_exit.png"
              label={ui.exitBtn}
              variant="secondary"
              onClick={onExitToMenu}
            />
          </div>
        </div>
      </div>

      {!showCounter ? (
        <footer className="header-bar flex h-14 shrink-0 items-center justify-around px-2">
          <button
            type="button"
            onClick={handleBookmarkClick}
            title={ui.tooltipBookmark}
            className="cursor-pointer p-1 transition-transform active:scale-90"
          >
            <img src="/assets/images/bookmark.png" alt={ui.tooltipBookmark} className="h-9 w-auto" />
          </button>
          <button
            type="button"
            onClick={() => onNavigate({ name: 'bookmarks' })}
            title={ui.tooltipBookmarks}
            className="cursor-pointer p-1 transition-transform active:scale-90"
          >
            <img
              src="/assets/images/bookmark_list.png"
              alt={ui.tooltipBookmarks}
              className="h-9 w-auto"
            />
          </button>
          <button
            type="button"
            onClick={handleAudioClick}
            title={isPlaying || reciter.status !== 'idle' ? ui.tooltipAudioStop : ui.tooltipAudioPlay}
            className={`cursor-pointer rounded p-1 transition-transform active:scale-90 ${
              isPlaying || reciter.status !== 'idle' ? 'ring-2 ring-[#106922]' : ''
            }`}
          >
            <img src="/assets/images/audio.png" alt={ui.tooltipAudioPlay} className="h-9 w-auto" />
          </button>
          <button
            type="button"
            onClick={() => onNavigate({ name: 'search' })}
            title={ui.tooltipSearch}
            className="cursor-pointer p-1 transition-transform active:scale-90"
          >
            <img src="/assets/images/search.png" alt={ui.tooltipSearch} className="h-9 w-auto" />
          </button>
          <button
            type="button"
            onClick={() => onNavigate({ name: 'believers_list' })}
            title={ui.tooltipBelievers}
            className="cursor-pointer p-1 transition-transform active:scale-90"
          >
            <img src="/assets/images/list.png" alt={ui.tooltipBelievers} className="h-9 w-auto" />
          </button>
          <button
            type="button"
            onClick={() => setShowCounter(true)}
            title={ui.tooltipCounter}
            className="cursor-pointer p-1 transition-transform active:scale-90"
          >
            <img src="/assets/images/counter.png" alt={ui.tooltipCounter} className="h-9 w-auto" />
          </button>
        </footer>
      ) : (
        <footer className="header-bar flex h-14 shrink-0 items-center justify-around px-3">
          <button
            type="button"
            onClick={() => onUpdateCount(details.id, count + 1)}
            title="+1"
            className="cursor-pointer p-1 transition-transform active:scale-90"
          >
            <img src="/assets/images/btn_add.png" alt="+1" className="h-10 w-auto" />
          </button>
          <div
            className="flex h-10 min-w-[64px] items-center justify-center rounded-md bg-contain bg-center bg-no-repeat px-3 text-lg font-bold text-[#106922]"
            style={{ backgroundImage: 'url("/assets/images/count.png")' }}
          >
            {count}
          </div>
          <LocalizedButton
            lang={lang}
            enImageSrc="/assets/images/reset.png"
            label={ui.resetBtn}
            size="small"
            variant="secondary"
            onClick={() => onUpdateCount(details.id, 0)}
            imgClassName="h-10 w-auto"
          />
          <LocalizedButton
            lang={lang}
            enImageSrc="/assets/images/done.png"
            label={ui.doneBtn}
            size="small"
            onClick={() => setShowCounter(false)}
            imgClassName="h-10 w-auto"
          />
        </footer>
      )}
    </div>
  );
};

const SpeakerIcon: React.FC<{ playing?: boolean; loading?: boolean }> = ({
  playing = false,
  loading = false,
}) => {
  if (loading) {
    return (
      <svg className="h-3.5 w-3.5 animate-spin" viewBox="0 0 24 24" fill="none" aria-hidden="true">
        <circle
          className="opacity-30"
          cx="12"
          cy="12"
          r="9"
          stroke="currentColor"
          strokeWidth="2.5"
        />
        <path
          d="M21 12a9 9 0 0 0-9-9"
          stroke="currentColor"
          strokeWidth="2.5"
          strokeLinecap="round"
        />
      </svg>
    );
  }
  if (playing) {
    return (
      <svg className="h-3.5 w-3.5" viewBox="0 0 24 24" fill="currentColor" aria-hidden="true">
        <rect x="6" y="6" width="12" height="12" rx="2" />
      </svg>
    );
  }
  return (
    <svg className="h-3.5 w-3.5" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round" aria-hidden="true">
      <polygon points="11 5 6 9 2 9 2 15 6 15 11 19 11 5" fill="currentColor" />
      <path d="M15.54 8.46a5 5 0 0 1 0 7.07" />
      <path d="M19.07 4.93a10 10 0 0 1 0 14.14" />
    </svg>
  );
};
