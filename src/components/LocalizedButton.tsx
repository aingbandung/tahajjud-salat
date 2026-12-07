import React from 'react';
import type { Language } from '../i18n';

interface LocalizedButtonProps {
  lang: Language;
  enImageSrc: string;
  label: string;
  onClick?: () => void;
  type?: 'button' | 'submit';
  size?: 'menu' | 'action' | 'small';
  variant?: 'primary' | 'secondary' | 'danger';
  imgClassName?: string;
}

export const LocalizedButton: React.FC<LocalizedButtonProps> = ({
  lang,
  enImageSrc,
  label,
  onClick,
  type = 'button',
  size = 'action',
  variant = 'primary',
  imgClassName = 'h-10 w-auto object-contain',
}) => {
  if (lang === 'en') {
    return (
      <button
        type={type}
        onClick={onClick}
        className="cursor-pointer transition-transform hover:scale-[1.02] active:scale-95"
      >
        <img src={enImageSrc} alt={label} className={imgClassName} />
      </button>
    );
  }

  const sizeClass =
    size === 'menu'
      ? 'min-w-[240px] px-5 py-2.5 text-[16px]'
      : size === 'small'
        ? 'px-2.5 py-1 text-xs'
        : 'min-w-[170px] px-5 py-2 text-[15px]';

  const variantClass =
    variant === 'danger'
      ? 'border-[#8f3422] bg-gradient-to-b from-[#b94a36] to-[#872c1c] text-white'
      : variant === 'secondary'
        ? 'border-[#7c8c59] bg-gradient-to-b from-[#f4f7e4] to-[#d9e4b8] text-[#17461d]'
        : 'border-[#c5b358] bg-gradient-to-b from-[#2c7d36] via-[#1b5e24] to-[#114218] text-[#fdfbe8]';

  return (
    <button
      type={type}
      onClick={onClick}
      className={`cursor-pointer rounded-lg border-2 font-bold tracking-wide shadow-md transition-transform hover:brightness-105 active:scale-95 ${sizeClass} ${variantClass}`}
    >
      {label}
    </button>
  );
};

export const LanguageToggle: React.FC<{
  lang: Language;
  onChange: (lang: Language) => void;
  floating?: boolean;
}> = ({ lang, onChange, floating = false }) => {
  return (
    <div
      role="group"
      aria-label="Language"
      className={`inline-flex overflow-hidden rounded-md border border-[#5f7342] bg-[#f4f7e6]/95 text-[11px] font-bold shadow-sm ${
        floating ? 'absolute top-3 right-3 z-20' : ''
      }`}
    >
      <button
        type="button"
        onClick={() => onChange('en')}
        className={`cursor-pointer px-2 py-1 transition-colors ${
          lang === 'en' ? 'bg-[#106922] text-white' : 'text-[#1c3d1e] hover:bg-[#dfe8c5]'
        }`}
      >
        EN
      </button>
      <button
        type="button"
        onClick={() => onChange('id')}
        className={`cursor-pointer px-2 py-1 transition-colors ${
          lang === 'id' ? 'bg-[#106922] text-white' : 'text-[#1c3d1e] hover:bg-[#dfe8c5]'
        }`}
      >
        ID
      </button>
    </div>
  );
};
