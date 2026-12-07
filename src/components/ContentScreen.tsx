import React, { useEffect, useRef, useState } from 'react';
import { AppHeader } from './AppHeader';
import { LocalizedButton } from './LocalizedButton';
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

  const detailList = getDetailsByCategoryId(categoryId);
  const activeDetail = detailList[index] ?? detailList[0];
  const detailId = activeDetail?.id ?? 0;
  const details = getDetailById(detailId) ?? activeDetail;

  useEffect(() => {
    scrollRef.current?.scrollTo({ top: 0 });
    return () => {
      if (audioRef.current) {
        audioRef.current.pause();
        audioRef.current = null;
      }
      setIsPlaying(false);
    };
  }, [categoryId, index, specialScreen]);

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

  const isDetail32 = !specialScreen && detailId === 32;
  const activeHardcodedKey = specialScreen || (isDetail32 ? 'Detail32' : undefined);
  const activeHardcoded = activeHardcodedKey ? hardcodedScreens[activeHardcodedKey] : undefined;
  const components: ComponentItem[] = activeHardcoded ? [] : getComponentsByDetailId(detailId);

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

  const handleAudioClick = () => {
    if (isPlaying && audioRef.current) {
      audioRef.current.pause();
      audioRef.current = null;
      setIsPlaying(false);
      return;
    }
    const dl = getDownloadById(details.download_id);
    if (!dl || !dl.url) {
      onShowDialog({ title: ui.noMp3Title, message: ui.noMp3Msg });
      return;
    }
    const audio = new Audio(dl.url.trim());
    audioRef.current = audio;
    audio.onended = () => setIsPlaying(false);
    audio.onerror = () => {
      setIsPlaying(false);
      onShowDialog({ title: ui.noMp3Title, message: ui.audioStreamErrMsg });
    };
    audio
      .play()
      .then(() => setIsPlaying(true))
      .catch(() => {
        setIsPlaying(false);
        onShowDialog({ title: ui.noMp3Title, message: ui.audioOfflineMsg });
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
      return (
        <p
          key={idx}
          dir="rtl"
          className={`${fontClass} my-2 text-center leading-relaxed text-black ${
            item.bold ? 'font-bold' : ''
          }`}
          style={{ fontSize: `${Math.max(26, item.size)}px` }}
        >
          {item.text}
        </p>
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
      if (comp.after_word && comp.after_word.trim() !== '') {
        const afterTrim = comp.after_word.trim().toLowerCase();
        const isThreeTimes = afterTrim === 'three times.' || afterTrim === 'three times';
        const afterFontClass = isThreeTimes
          ? 'font-translit text-[17px] font-normal'
          : `${resolveFontClass(comp.after_font, true)} text-[28px] font-bold`;
        const afterText = isThreeTimes
          ? translateContent(comp.after_word, lang)
          : comp.after_word;
        contentNode = (
          <div className="my-2 flex flex-wrap items-center justify-center gap-2 text-center">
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
        );
      } else {
        contentNode = (
          <p
            dir="rtl"
            className={`${mainFont} my-2 text-center text-[29px] font-bold leading-relaxed text-black`}
          >
            {comp.content}
          </p>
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

          <div className="mt-4 mb-2 flex flex-col items-center gap-2">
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
            title={isPlaying ? ui.tooltipAudioStop : ui.tooltipAudioPlay}
            className={`cursor-pointer rounded p-1 transition-transform active:scale-90 ${
              isPlaying ? 'ring-2 ring-[#106922]' : ''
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
