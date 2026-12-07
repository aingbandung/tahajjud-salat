import React, { useState } from 'react';
import { AppHeader } from './components/AppHeader';
import { ContentScreen } from './components/ContentScreen';
import { LanguageToggle, LocalizedButton } from './components/LocalizedButton';
import {
  AboutTahajjudScreen,
  BookMarkListScreen,
  CategoryStepByStepScreen,
  DownloadScreen,
  InfoHtmlScreen,
  SearchScreen,
} from './components/ListScreens';
import {
  BelieversAddScreen,
  BelieversEditScreen,
  BelieversListScreen,
  BelieversSubListScreen,
} from './components/BelieversScreens';
import {
  loadBookmarks,
  loadCounts,
  loadNameGroups,
  saveBookmarks,
  saveCounts,
  saveNameGroups,
} from './store';
import { loadLanguage, saveLanguage, UI_STRINGS, type Language } from './i18n';
import type { ModalDialogState, NameGroup, ScreenRoute } from './types';

export default function App() {
  const [lang, setLang] = useState<Language>(() => loadLanguage());
  const [stack, setStack] = useState<ScreenRoute[]>([{ name: 'home' }]);
  const [bookmarkIds, setBookmarkIds] = useState<number[]>(() => loadBookmarks());
  const [counts, setCounts] = useState<Record<number, number>>(() => loadCounts());
  const [nameGroups, setNameGroups] = useState<NameGroup[]>(() => loadNameGroups());
  const [dialog, setDialog] = useState<ModalDialogState | null>(null);

  const ui = UI_STRINGS[lang];
  const current = stack[stack.length - 1];

  const handleChangeLang = (nextLang: Language) => {
    setLang(nextLang);
    saveLanguage(nextLang);
  };

  const push = (route: ScreenRoute) => {
    setStack((prev) => [...prev, route]);
  };

  const pop = () => {
    setStack((prev) => (prev.length > 1 ? prev.slice(0, -1) : prev));
  };

  const resetToMenu = () => {
    setStack([{ name: 'menu' }]);
  };

  const handleAddBookmark = (detailId: number): boolean => {
    if (bookmarkIds.includes(detailId)) return false;
    const next = [...bookmarkIds, detailId];
    setBookmarkIds(next);
    saveBookmarks(next);
    return true;
  };

  const handleRemoveBookmark = (detailId: number) => {
    const next = bookmarkIds.filter((id) => id !== detailId);
    setBookmarkIds(next);
    saveBookmarks(next);
  };

  const handleUpdateCount = (detailId: number, newCount: number) => {
    setCounts((prev) => {
      const next = { ...prev, [detailId]: newCount };
      saveCounts(next);
      return next;
    });
  };

  const handleSaveBelievers = (
    groupId: number | undefined,
    title: string,
    newNames: string[],
  ) => {
    const now = Date.now();
    const mapped = newNames.map((n, idx) => ({ id: now + idx, title: n }));
    let next: NameGroup[];
    if (groupId !== undefined) {
      next = nameGroups.map((g) =>
        g.id === groupId ? { ...g, names: [...g.names, ...mapped] } : g,
      );
    } else {
      next = [...nameGroups, { id: now, title, names: mapped }];
    }
    setNameGroups(next);
    saveNameGroups(next);
  };

  const handleDeleteGroup = (groupId: number) => {
    const next = nameGroups.filter((g) => g.id !== groupId);
    setNameGroups(next);
    saveNameGroups(next);
  };

  const handleDeleteSubName = (groupId: number, subId: number) => {
    const next = nameGroups.map((g) =>
      g.id === groupId ? { ...g, names: g.names.filter((s) => s.id !== subId) } : g,
    );
    setNameGroups(next);
    saveNameGroups(next);
  };

  const handleEditSubName = (groupId: number, subId: number, newTitle: string) => {
    const next = nameGroups.map((g) =>
      g.id === groupId
        ? {
            ...g,
            names: g.names.map((s) => (s.id === subId ? { ...s, title: newTitle } : s)),
          }
        : g,
    );
    setNameGroups(next);
    saveNameGroups(next);
  };

  const renderScreen = () => {
    switch (current.name) {
      case 'home':
        return (
          <div className="home-bg relative flex h-full flex-col items-center justify-end pb-14">
            <LanguageToggle lang={lang} onChange={handleChangeLang} floating />
            <LocalizedButton
              lang={lang}
              enImageSrc="/assets/images/btn_enter.png"
              label={ui.enter}
              onClick={() => setStack([{ name: 'menu' }])}
              size="action"
              imgClassName="h-12 w-auto drop-shadow-lg"
            />
          </div>
        );

      case 'menu':
        return (
          <div className="app-bg relative flex h-full flex-col">
            <LanguageToggle lang={lang} onChange={handleChangeLang} floating />
            <div className="flex flex-1 flex-col items-center justify-center gap-2.5 overflow-y-auto px-6 py-12">
              <LocalizedButton
                lang={lang}
                enImageSrc="/assets/images/btn_tahajjud_salat.png"
                label={ui.menuTahajjud}
                size="menu"
                imgClassName="h-12 w-auto object-contain"
                onClick={() => push({ name: 'question_time' })}
              />
              <LocalizedButton
                lang={lang}
                enImageSrc="/assets/images/btn_about_this_app.png"
                label={ui.menuAboutApp}
                size="menu"
                imgClassName="h-12 w-auto object-contain"
                onClick={() =>
                  push({ name: 'info', pageKey: 'about_this_app', title: ui.menuAboutApp })
                }
              />
              <LocalizedButton
                lang={lang}
                enImageSrc="/assets/images/btn_about_tahajjud.png"
                label={ui.menuAboutTahajjud}
                size="menu"
                imgClassName="h-12 w-auto object-contain"
                onClick={() => push({ name: 'about_tahajjud' })}
              />
              <LocalizedButton
                lang={lang}
                enImageSrc="/assets/images/btn_how_to_use_app.png"
                label={ui.menuHowToUse}
                size="menu"
                imgClassName="h-12 w-auto object-contain"
                onClick={() =>
                  push({
                    name: 'info',
                    pageKey: 'how_to_use_this_app',
                    title: ui.menuHowToUse,
                  })
                }
              />
              <LocalizedButton
                lang={lang}
                enImageSrc="/assets/images/btn_about_ali.png"
                label={ui.menuAboutAli}
                size="menu"
                imgClassName="h-12 w-auto object-contain"
                onClick={() => push({ name: 'info', pageKey: 'about_ali', title: ui.menuAboutAli })}
              />
              <LocalizedButton
                lang={lang}
                enImageSrc="/assets/images/btn_contact_us.png"
                label={ui.menuContactUs}
                size="menu"
                imgClassName="h-12 w-auto object-contain"
                onClick={() =>
                  push({ name: 'info', pageKey: 'contact_us', title: ui.menuContactUs })
                }
              />
              <LocalizedButton
                lang={lang}
                enImageSrc="/assets/images/btn_download.png"
                label={ui.menuDownloads}
                size="menu"
                imgClassName="h-12 w-auto object-contain"
                onClick={() => push({ name: 'downloads' })}
              />
            </div>
          </div>
        );

      case 'question_time':
        return (
          <div className="question-bg flex h-full flex-col">
            <AppHeader title={ui.appTitle} lang={lang} onChangeLang={handleChangeLang} onBack={pop} />
            <div className="flex flex-1 flex-col items-center justify-end gap-3 overflow-y-auto px-6 pb-14">
              {lang === 'id' ? (
                <div className="paper-panel mb-2 px-4 py-2 text-center text-base font-bold text-[#106922]">
                  {ui.questionPrompt}
                </div>
              ) : null}
              <LocalizedButton
                lang={lang}
                enImageSrc="/assets/images/btn_less_than_5_minutes.png"
                label={ui.lessThan5Min}
                size="menu"
                imgClassName="h-12 w-auto object-contain"
                onClick={() => push({ name: 'content', categoryId: 1, index: 0 })}
              />
              <LocalizedButton
                lang={lang}
                enImageSrc="/assets/images/btn_15_minutes.png"
                label={ui.about15Min}
                size="menu"
                imgClassName="h-12 w-auto object-contain"
                onClick={() => push({ name: 'content', categoryId: 2, index: 0 })}
              />
              <LocalizedButton
                lang={lang}
                enImageSrc="/assets/images/btn_more_than_15_minutes.png"
                label={ui.moreThan15Min}
                size="menu"
                imgClassName="h-12 w-auto object-contain"
                onClick={() => push({ name: 'step_by_step_intro' })}
              />
            </div>
          </div>
        );

      case 'step_by_step_intro':
        return (
          <div className="app-bg flex h-full flex-col">
            <AppHeader title={ui.appTitle} lang={lang} onChangeLang={handleChangeLang} onBack={pop} />
            <div className="flex flex-1 flex-col items-center justify-between px-6 pt-10 pb-12">
              <div className="text-center font-sans">
                <p className="text-[26px] leading-tight font-bold text-white drop-shadow-[0_2px_4px_rgba(0,0,0,0.75)]">
                  Step-by-step method of praying
                </p>
                <h1 className="mt-1 text-[42px] leading-tight font-extrabold text-[#f7ee24] drop-shadow-[0_2px_5px_rgba(0,0,0,0.8)]">
                  Tahajjud Salat
                </h1>
                <p className="mt-2 text-xs font-medium tracking-wide text-white/85 drop-shadow-[0_1px_2px_rgba(0,0,0,0.75)]">
                  modified by firdaus
                </p>
              </div>
              <div className="flex flex-col items-center gap-3">
                <LocalizedButton
                  lang={lang}
                  enImageSrc="/assets/images/start.png"
                  label={ui.stepStartNow}
                  size="menu"
                  imgClassName="h-11 w-auto"
                  onClick={() => push({ name: 'content', categoryId: 3, index: 0 })}
                />
                <LocalizedButton
                  lang={lang}
                  enImageSrc="/assets/images/view_menu.png"
                  label={ui.stepViewMenu}
                  size="menu"
                  variant="secondary"
                  imgClassName="h-11 w-auto"
                  onClick={() => push({ name: 'step_by_step_menu' })}
                />
              </div>
            </div>
            <footer className="header-bar flex h-14 shrink-0 items-center justify-around px-4">
              <button
                type="button"
                onClick={() => push({ name: 'bookmarks' })}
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
                onClick={() => push({ name: 'search' })}
                title={ui.tooltipSearch}
                className="cursor-pointer p-1 transition-transform active:scale-90"
              >
                <img src="/assets/images/search.png" alt={ui.tooltipSearch} className="h-9 w-auto" />
              </button>
              <button
                type="button"
                onClick={() => push({ name: 'believers_list' })}
                title={ui.tooltipBelievers}
                className="cursor-pointer p-1 transition-transform active:scale-90"
              >
                <img
                  src="/assets/images/list.png"
                  alt={ui.tooltipBelievers}
                  className="h-9 w-auto"
                />
              </button>
            </footer>
          </div>
        );

      case 'step_by_step_menu':
        return (
          <CategoryStepByStepScreen
            lang={lang}
            onChangeLang={handleChangeLang}
            onNavigate={push}
            onBack={pop}
          />
        );

      case 'about_tahajjud':
        return (
          <AboutTahajjudScreen
            lang={lang}
            onChangeLang={handleChangeLang}
            onNavigate={push}
            onBack={pop}
          />
        );

      case 'content': {
        const counterKey = current.categoryId * 100 + current.index;
        return (
          <ContentScreen
            lang={lang}
            onChangeLang={handleChangeLang}
            categoryId={current.categoryId}
            index={current.index}
            specialScreen={current.specialScreen}
            count={counts[counterKey] ?? 0}
            onUpdateCount={(_detailId, newCount) => handleUpdateCount(counterKey, newCount)}
            onAddBookmark={handleAddBookmark}
            onNavigate={push}
            onBack={pop}
            onExitToMenu={resetToMenu}
            onShowDialog={setDialog}
          />
        );
      }

      case 'bookmarks':
        return (
          <BookMarkListScreen
            lang={lang}
            onChangeLang={handleChangeLang}
            bookmarkIds={bookmarkIds}
            onRemoveBookmark={handleRemoveBookmark}
            onNavigate={push}
            onBack={pop}
          />
        );

      case 'search':
        return (
          <SearchScreen
            lang={lang}
            onChangeLang={handleChangeLang}
            onNavigate={push}
            onBack={pop}
          />
        );

      case 'downloads':
        return (
          <DownloadScreen
            lang={lang}
            onChangeLang={handleChangeLang}
            onBack={pop}
            onShowDialog={setDialog}
          />
        );

      case 'info':
        return (
          <InfoHtmlScreen
            lang={lang}
            onChangeLang={handleChangeLang}
            pageKey={current.pageKey}
            onBack={pop}
          />
        );

      case 'believers_list':
        return (
          <BelieversListScreen
            lang={lang}
            onChangeLang={handleChangeLang}
            groups={nameGroups}
            onDeleteGroup={handleDeleteGroup}
            onNavigate={push}
            onBack={pop}
          />
        );

      case 'believers_sub_list': {
        const group = nameGroups.find((g) => g.id === current.groupId);
        return (
          <BelieversSubListScreen
            lang={lang}
            onChangeLang={handleChangeLang}
            group={group}
            onDeleteSubName={handleDeleteSubName}
            onNavigate={push}
            onBack={pop}
          />
        );
      }

      case 'believers_add': {
        const existingGroup =
          current.groupId !== undefined
            ? nameGroups.find((g) => g.id === current.groupId)
            : undefined;
        return (
          <BelieversAddScreen
            lang={lang}
            onChangeLang={handleChangeLang}
            existingGroup={existingGroup}
            onSave={handleSaveBelievers}
            onBack={pop}
            onShowDialog={setDialog}
          />
        );
      }

      case 'believers_edit': {
        const group = nameGroups.find((g) => g.id === current.groupId);
        const sub = group?.names.find((s) => s.id === current.subId);
        return (
          <BelieversEditScreen
            lang={lang}
            onChangeLang={handleChangeLang}
            initialValue={sub?.title ?? ''}
            onSave={(newTitle) => handleEditSubName(current.groupId, current.subId, newTitle)}
            onBack={pop}
          />
        );
      }
    }
  };

  return (
    <div className="flex h-screen w-screen items-center justify-center bg-[#142214]">
      <main className="relative h-full w-full max-w-[460px] overflow-hidden bg-black shadow-2xl sm:h-[94vh] sm:max-h-[860px] sm:rounded-2xl sm:border-2 sm:border-[#536b3c]">
        {renderScreen()}

        {dialog ? (
          <div className="absolute inset-0 z-50 flex items-center justify-center bg-black/60 p-6">
            <div className="paper-panel w-full max-w-xs p-5 text-center shadow-2xl">
              <h3 className="mb-2 text-lg font-bold text-[#106922]">{dialog.title}</h3>
              <p className="mb-4 text-sm leading-relaxed text-black">{dialog.message}</p>
              <button
                type="button"
                onClick={() => setDialog(null)}
                className="cursor-pointer rounded-md bg-[#106922] px-6 py-2 text-sm font-bold text-white shadow hover:bg-[#0d541b]"
              >
                {ui.okBtn}
              </button>
            </div>
          </div>
        ) : null}
      </main>
    </div>
  );
}
