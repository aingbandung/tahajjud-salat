import React from 'react';
import { UI_STRINGS, type Language } from '../i18n';
import { LanguageToggle, LocalizedButton } from './LocalizedButton';

interface AppHeaderProps {
  title: string;
  lang: Language;
  onChangeLang: (lang: Language) => void;
  onBack?: () => void;
  rightSlot?: React.ReactNode;
  useArabicFont?: boolean;
}

export const AppHeader: React.FC<AppHeaderProps> = ({
  title,
  lang,
  onChangeLang,
  onBack,
  rightSlot,
  useArabicFont = false,
}) => {
  const ui = UI_STRINGS[lang];
  return (
    <header className="header-bar flex h-12 shrink-0 items-center justify-between gap-1 px-2 shadow-sm">
      <div className="flex shrink-0 items-center justify-start">
        {onBack ? (
          <LocalizedButton
            lang={lang}
            enImageSrc="/assets/images/btn_back.png"
            label={ui.back}
            onClick={onBack}
            size="small"
            variant="secondary"
            imgClassName="h-7 w-auto object-contain"
          />
        ) : null}
      </div>

      <h1
        className={`min-w-0 flex-1 truncate px-1 text-center text-base font-bold text-black ${
          useArabicFont ? 'font-arabic-saleem text-2xl' : ''
        }`}
      >
        {title}
      </h1>

      <div className="flex shrink-0 items-center justify-end gap-1.5">
        <LanguageToggle lang={lang} onChange={onChangeLang} />
        {rightSlot ?? null}
      </div>
    </header>
  );
};
