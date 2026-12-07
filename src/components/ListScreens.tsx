import React, { useState } from 'react';
import { AppHeader } from './AppHeader';
import { LocalizedButton } from './LocalizedButton';
import {
  getAboutTahajjudDetails,
  getAllDownloads,
  getDetailById,
  getDetailIndexInCategory,
  getStepByStepDetails,
  infoPages,
  searchDetails,
} from '../store';
import {
  getLocalizedInfoHtml,
  translateContent,
  UI_STRINGS,
  type Language,
} from '../i18n';
import type { DetailItem, ModalDialogState, ScreenRoute } from '../types';

interface DetailListScreenProps {
  title: string;
  lang: Language;
  onChangeLang: (lang: Language) => void;
  items: DetailItem[];
  onSelect: (detail: DetailItem) => void;
  onBack: () => void;
}

export const DetailListScreen: React.FC<DetailListScreenProps> = ({
  title,
  lang,
  onChangeLang,
  items,
  onSelect,
  onBack,
}) => {
  return (
    <div className="app-bg flex h-full flex-col">
      <AppHeader title={title} lang={lang} onChangeLang={onChangeLang} onBack={onBack} />
      <div className="flex-1 overflow-hidden p-3">
        <div className="paper-panel h-full overflow-y-auto divide-y divide-[#b8c49a]">
          {items.map((item) => (
            <button
              key={item.id}
              type="button"
              onClick={() => onSelect(item)}
              className="flex w-full cursor-pointer items-center justify-between px-4 py-3 text-left transition-colors hover:bg-[#e5ebd0]"
            >
              <span className="pr-3 text-[16px] font-medium text-black">
                {translateContent(item.name, lang)}
              </span>
              <img
                src="/assets/images/item_icon.png"
                alt=""
                className="h-5 w-auto shrink-0 object-contain"
              />
            </button>
          ))}
        </div>
      </div>
    </div>
  );
};

export const CategoryStepByStepScreen: React.FC<{
  lang: Language;
  onChangeLang: (lang: Language) => void;
  onNavigate: (route: ScreenRoute) => void;
  onBack: () => void;
}> = ({ lang, onChangeLang, onNavigate, onBack }) => {
  const ui = UI_STRINGS[lang];
  const items = getStepByStepDetails();
  return (
    <DetailListScreen
      title={ui.stepByStepTitle}
      lang={lang}
      onChangeLang={onChangeLang}
      items={items}
      onBack={onBack}
      onSelect={(detail) =>
        onNavigate({
          name: 'content',
          categoryId: detail.category_id,
          index: getDetailIndexInCategory(detail),
        })
      }
    />
  );
};

export const AboutTahajjudScreen: React.FC<{
  lang: Language;
  onChangeLang: (lang: Language) => void;
  onNavigate: (route: ScreenRoute) => void;
  onBack: () => void;
}> = ({ lang, onChangeLang, onNavigate, onBack }) => {
  const ui = UI_STRINGS[lang];
  const items = getAboutTahajjudDetails();
  return (
    <DetailListScreen
      title={ui.aboutTahajjudTitle}
      lang={lang}
      onChangeLang={onChangeLang}
      items={items}
      onBack={onBack}
      onSelect={(detail) =>
        onNavigate({
          name: 'content',
          categoryId: detail.category_id,
          index: getDetailIndexInCategory(detail),
        })
      }
    />
  );
};

export const BookMarkListScreen: React.FC<{
  lang: Language;
  onChangeLang: (lang: Language) => void;
  bookmarkIds: number[];
  onRemoveBookmark: (detailId: number) => void;
  onNavigate: (route: ScreenRoute) => void;
  onBack: () => void;
}> = ({ lang, onChangeLang, bookmarkIds, onRemoveBookmark, onNavigate, onBack }) => {
  const ui = UI_STRINGS[lang];
  const [editMode, setEditMode] = useState(false);
  const items = bookmarkIds
    .map((id) => getDetailById(id))
    .filter((d): d is DetailItem => Boolean(d));

  return (
    <div className="app-bg flex h-full flex-col">
      <AppHeader
        title={ui.bookmarksTitle}
        lang={lang}
        onChangeLang={onChangeLang}
        onBack={onBack}
        rightSlot={
          items.length > 0 ? (
            <LocalizedButton
              lang={lang}
              enImageSrc={
                editMode ? '/assets/images/button_done.png' : '/assets/images/button_edit.png'
              }
              label={editMode ? ui.doneBtn : ui.editBtn}
              onClick={() => setEditMode((prev) => !prev)}
              size="small"
              variant="secondary"
              imgClassName="h-7 w-auto object-contain"
            />
          ) : null
        }
      />
      <div className="flex-1 overflow-hidden p-3">
        <div className="paper-panel h-full overflow-y-auto divide-y divide-[#b8c49a]">
          {items.length === 0 ? (
            <div className="flex h-full items-center justify-center p-6 text-center text-base text-neutral-700">
              {ui.noBookmarksMsg}
            </div>
          ) : (
            items.map((item) => (
              <div
                key={item.id}
                className="flex items-center justify-between px-4 py-3 hover:bg-[#e5ebd0]"
              >
                <button
                  type="button"
                  onClick={() =>
                    onNavigate({
                      name: 'content',
                      categoryId: item.category_id,
                      index: getDetailIndexInCategory(item),
                    })
                  }
                  className="flex-1 cursor-pointer pr-3 text-left text-[16px] font-medium text-black"
                >
                  {translateContent(item.name, lang)}
                </button>
                {editMode ? (
                  <button
                    type="button"
                    onClick={() => onRemoveBookmark(item.id)}
                    aria-label={`Delete ${item.name}`}
                    className="cursor-pointer transition-transform active:scale-90"
                  >
                    <img
                      src="/assets/images/btn_delete_show.png"
                      alt="Delete"
                      className="h-7 w-auto"
                    />
                  </button>
                ) : (
                  <img
                    src="/assets/images/item_icon.png"
                    alt=""
                    className="h-5 w-auto shrink-0 object-contain"
                  />
                )}
              </div>
            ))
          )}
        </div>
      </div>
    </div>
  );
};

export const SearchScreen: React.FC<{
  lang: Language;
  onChangeLang: (lang: Language) => void;
  onNavigate: (route: ScreenRoute) => void;
  onBack: () => void;
}> = ({ lang, onChangeLang, onNavigate, onBack }) => {
  const ui = UI_STRINGS[lang];
  const [query, setQuery] = useState('');
  const results = searchDetails(query, lang);

  return (
    <div className="app-bg flex h-full flex-col">
      <AppHeader title={ui.searchTitle} lang={lang} onChangeLang={onChangeLang} onBack={onBack} />
      <div className="px-3 pt-3">
        <input
          type="text"
          value={query}
          onChange={(e) => setQuery(e.target.value)}
          placeholder={ui.searchPlaceholder}
          autoFocus
          className="w-full rounded-lg border-2 border-[#8a9b68] bg-white px-3.5 py-2.5 text-base text-black shadow-inner focus:border-[#106922] focus:outline-none"
        />
      </div>
      <div className="flex-1 overflow-hidden p-3">
        <div className="paper-panel h-full overflow-y-auto divide-y divide-[#b8c49a]">
          {query.trim() === '' ? (
            <div className="flex h-full items-center justify-center p-6 text-center text-neutral-700">
              {ui.searchPromptMsg}
            </div>
          ) : results.length === 0 ? (
            <div className="flex h-full items-center justify-center p-6 text-center text-neutral-700">
              {ui.searchEmptyPrefix} "{query}".
            </div>
          ) : (
            results.map((item) => (
              <button
                key={item.id}
                type="button"
                onClick={() =>
                  onNavigate({
                    name: 'content',
                    categoryId: item.category_id,
                    index: getDetailIndexInCategory(item),
                  })
                }
                className="flex w-full cursor-pointer items-center justify-between px-4 py-3 text-left hover:bg-[#e5ebd0]"
              >
                <span className="pr-3 text-[16px] font-medium text-black">
                  {translateContent(item.name, lang)}
                </span>
                <img
                  src="/assets/images/item_icon.png"
                  alt=""
                  className="h-5 w-auto shrink-0 object-contain"
                />
              </button>
            ))
          )}
        </div>
      </div>
    </div>
  );
};

export const DownloadScreen: React.FC<{
  lang: Language;
  onChangeLang: (lang: Language) => void;
  onBack: () => void;
  onShowDialog: (dialog: ModalDialogState) => void;
}> = ({ lang, onChangeLang, onBack, onShowDialog }) => {
  const ui = UI_STRINGS[lang];
  const downloads = getAllDownloads();
  const [playingId, setPlayingId] = useState<number | null>(null);
  const [audioObj, setAudioObj] = useState<HTMLAudioElement | null>(null);

  const handlePlay = (id: number, url: string, displayName: string) => {
    if (audioObj) {
      audioObj.pause();
      setAudioObj(null);
      if (playingId === id) {
        setPlayingId(null);
        return;
      }
    }
    const audio = new Audio(url.trim());
    audio.onended = () => setPlayingId(null);
    audio.onerror = () => {
      setPlayingId(null);
      onShowDialog({
        title: ui.connectionErrTitle,
        message: ui.connectionErrPlay(displayName),
      });
    };
    setAudioObj(audio);
    audio
      .play()
      .then(() => setPlayingId(id))
      .catch(() => {
        setPlayingId(null);
        onShowDialog({
          title: ui.connectionErrTitle,
          message: ui.connectionErrLoad(displayName),
        });
      });
  };

  return (
    <div className="app-bg flex h-full flex-col">
      <AppHeader
        title={ui.downloadsTitle}
        lang={lang}
        onChangeLang={onChangeLang}
        onBack={() => {
          audioObj?.pause();
          onBack();
        }}
        rightSlot={
          <LocalizedButton
            lang={lang}
            enImageSrc="/assets/images/all.png"
            label={ui.allBtn}
            size="small"
            variant="secondary"
            imgClassName="h-7 w-auto object-contain"
            onClick={() =>
              onShowDialog({
                title: ui.downloadsTitle,
                message: ui.downloadAllInfoMsg,
              })
            }
          />
        }
      />
      <div className="flex-1 overflow-hidden p-3">
        <div className="paper-panel h-full overflow-y-auto divide-y divide-[#b8c49a]">
          {downloads.map((dl) => {
            const displayName = translateContent(dl.name, lang);
            return (
              <div
                key={dl.id}
                className="flex items-center justify-between gap-2 px-4 py-3 hover:bg-[#e5ebd0]"
              >
                <div className="min-w-0 flex-1">
                  <p className="text-[15px] font-semibold text-black">{displayName}</p>
                  <p className="truncate text-xs text-neutral-600">{dl.url.trim()}</p>
                </div>
                <div className="flex shrink-0 items-center gap-2">
                  <button
                    type="button"
                    onClick={() => handlePlay(dl.id, dl.url, displayName)}
                    className={`cursor-pointer rounded border px-2.5 py-1 text-xs font-bold ${
                      playingId === dl.id
                        ? 'border-[#106922] bg-[#106922] text-white'
                        : 'border-[#106922] bg-white text-[#106922]'
                    }`}
                  >
                    {playingId === dl.id ? ui.stopBtn : ui.playBtn}
                  </button>
                  <a
                    href={dl.url.trim()}
                    download
                    target="_blank"
                    rel="noreferrer"
                    className="rounded border border-[#6e7d4f] bg-[#e9efd6] px-2.5 py-1 text-xs font-semibold text-black hover:bg-[#dce5c2]"
                  >
                    MP3
                  </a>
                </div>
              </div>
            );
          })}
        </div>
      </div>
    </div>
  );
};

export const InfoHtmlScreen: React.FC<{
  lang: Language;
  onChangeLang: (lang: Language) => void;
  pageKey: 'about_this_app' | 'how_to_use_this_app' | 'about_ali' | 'contact_us';
  onBack: () => void;
}> = ({ lang, onChangeLang, pageKey, onBack }) => {
  const ui = UI_STRINGS[lang];
  const titleMap: Record<typeof pageKey, string> = {
    about_this_app: ui.menuAboutApp,
    how_to_use_this_app: ui.menuHowToUse,
    about_ali: ui.menuAboutAli,
    contact_us: ui.menuContactUs,
  };
  const htmlContent = getLocalizedInfoHtml(pageKey, infoPages[pageKey] || '', lang);
  return (
    <div className="app-bg flex h-full flex-col">
      <AppHeader
        title={titleMap[pageKey]}
        lang={lang}
        onChangeLang={onChangeLang}
        onBack={onBack}
      />
      <div className="flex-1 overflow-hidden p-3">
        <div className="paper-panel h-full overflow-y-auto px-5 py-4 text-[16px] leading-relaxed text-black">
          <div
            className="info-html text-justify"
            dangerouslySetInnerHTML={{ __html: htmlContent }}
          />
        </div>
      </div>
    </div>
  );
};
