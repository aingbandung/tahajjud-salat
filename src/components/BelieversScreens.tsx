import React, { useState } from 'react';
import { AppHeader } from './AppHeader';
import { LocalizedButton } from './LocalizedButton';
import { UI_STRINGS, type Language } from '../i18n';
import type { ModalDialogState, NameGroup, ScreenRoute } from '../types';

export const BelieversListScreen: React.FC<{
  lang: Language;
  onChangeLang: (lang: Language) => void;
  groups: NameGroup[];
  onDeleteGroup: (groupId: number) => void;
  onNavigate: (route: ScreenRoute) => void;
  onBack: () => void;
}> = ({ lang, onChangeLang, groups, onDeleteGroup, onNavigate, onBack }) => {
  const ui = UI_STRINGS[lang];
  const [deleteMode, setDeleteMode] = useState(false);

  return (
    <div className="app-bg flex h-full flex-col">
      <AppHeader
        title={ui.believersTitle}
        lang={lang}
        onChangeLang={onChangeLang}
        onBack={onBack}
        rightSlot={
          deleteMode ? (
            <LocalizedButton
              lang={lang}
              enImageSrc="/assets/images/button_done.png"
              label={ui.doneBtn}
              size="small"
              variant="secondary"
              imgClassName="h-7 w-auto"
              onClick={() => setDeleteMode(false)}
            />
          ) : (
            <div className="flex items-center gap-1">
              <button
                type="button"
                onClick={() => onNavigate({ name: 'believers_add' })}
                title={ui.believersAddNamesTitle}
                className="cursor-pointer transition-transform active:scale-95"
              >
                <img src="/assets/images/btn_adds.png" alt="+" className="h-7 w-auto" />
              </button>
              {groups.length > 0 ? (
                <button
                  type="button"
                  onClick={() => setDeleteMode(true)}
                  title="Delete"
                  className="cursor-pointer transition-transform active:scale-95"
                >
                  <img
                    src="/assets/images/btn_delete_name.png"
                    alt="Delete"
                    className="h-7 w-auto"
                  />
                </button>
              ) : null}
            </div>
          )
        }
      />

      <div className="flex-1 overflow-hidden p-3">
        <div className="paper-panel h-full overflow-y-auto divide-y divide-[#b8c49a]">
          {groups.length === 0 ? (
            <div className="flex h-full flex-col items-center justify-center gap-3 p-6 text-center text-neutral-700">
              <p>{ui.believersEmptyMsg}</p>
              <button
                type="button"
                onClick={() => onNavigate({ name: 'believers_add' })}
                className="cursor-pointer rounded-md bg-[#106922] px-4 py-2 text-sm font-bold text-white shadow hover:bg-[#0d541b]"
              >
                {ui.believersAddCta}
              </button>
            </div>
          ) : (
            groups.map((group) => (
              <div
                key={group.id}
                className="flex items-center justify-between px-4 py-3 hover:bg-[#e5ebd0]"
              >
                <button
                  type="button"
                  onClick={() => onNavigate({ name: 'believers_sub_list', groupId: group.id })}
                  className="flex-1 cursor-pointer pr-3 text-left"
                >
                  <div className="text-[16px] font-semibold text-black">{group.title}</div>
                  <div className="text-xs text-neutral-600">
                    {group.names.length}{' '}
                    {group.names.length === 1 ? ui.nameSingular : ui.namePlural}
                  </div>
                </button>
                {deleteMode ? (
                  <button
                    type="button"
                    onClick={() => onDeleteGroup(group.id)}
                    className="cursor-pointer transition-transform active:scale-90"
                  >
                    <img
                      src="/assets/images/btn_delete_show.png"
                      alt="Delete"
                      className="h-7 w-auto"
                    />
                  </button>
                ) : (
                  <img src="/assets/images/item_icon.png" alt="" className="h-5 w-auto" />
                )}
              </div>
            ))
          )}
        </div>
      </div>
    </div>
  );
};

export const BelieversSubListScreen: React.FC<{
  lang: Language;
  onChangeLang: (lang: Language) => void;
  group: NameGroup | undefined;
  onDeleteSubName: (groupId: number, subId: number) => void;
  onNavigate: (route: ScreenRoute) => void;
  onBack: () => void;
}> = ({ lang, onChangeLang, group, onDeleteSubName, onNavigate, onBack }) => {
  const ui = UI_STRINGS[lang];
  const [deleteMode, setDeleteMode] = useState(false);

  if (!group) {
    return (
      <div className="app-bg flex h-full flex-col">
        <AppHeader
          title={ui.believersTitle}
          lang={lang}
          onChangeLang={onChangeLang}
          onBack={onBack}
        />
        <div className="flex flex-1 items-center justify-center p-4">
          <div className="paper-panel p-6 text-center text-black">{ui.believersNotFound}</div>
        </div>
      </div>
    );
  }

  return (
    <div className="app-bg flex h-full flex-col">
      <AppHeader
        title={group.title}
        lang={lang}
        onChangeLang={onChangeLang}
        onBack={onBack}
        rightSlot={
          deleteMode ? (
            <LocalizedButton
              lang={lang}
              enImageSrc="/assets/images/button_done.png"
              label={ui.doneBtn}
              size="small"
              variant="secondary"
              imgClassName="h-7 w-auto"
              onClick={() => setDeleteMode(false)}
            />
          ) : (
            <div className="flex items-center gap-1">
              <button
                type="button"
                onClick={() => onNavigate({ name: 'believers_add', groupId: group.id })}
                title={ui.believersAddNamesTitle}
                className="cursor-pointer transition-transform active:scale-95"
              >
                <img src="/assets/images/btn_adds.png" alt="+" className="h-7 w-auto" />
              </button>
              {group.names.length > 0 ? (
                <button
                  type="button"
                  onClick={() => setDeleteMode(true)}
                  title="Delete"
                  className="cursor-pointer transition-transform active:scale-95"
                >
                  <img
                    src="/assets/images/btn_delete_name.png"
                    alt="Delete"
                    className="h-7 w-auto"
                  />
                </button>
              ) : null}
            </div>
          )
        }
      />

      <div className="flex-1 overflow-hidden p-3">
        <div className="paper-panel h-full overflow-y-auto divide-y divide-[#b8c49a]">
          {group.names.length === 0 ? (
            <div className="flex h-full items-center justify-center p-6 text-center text-neutral-700">
              {ui.believersSubEmpty}
            </div>
          ) : (
            group.names.map((sub, idx) => (
              <div
                key={sub.id}
                className="flex items-center justify-between px-4 py-3 hover:bg-[#e5ebd0]"
              >
                <button
                  type="button"
                  onClick={() =>
                    onNavigate({ name: 'believers_edit', groupId: group.id, subId: sub.id })
                  }
                  className="flex-1 cursor-pointer pr-3 text-left text-[16px] text-black"
                >
                  <span className="mr-2 font-bold text-[#106922]">{idx + 1}.</span>
                  {sub.title}
                </button>
                {deleteMode ? (
                  <button
                    type="button"
                    onClick={() => onDeleteSubName(group.id, sub.id)}
                    className="cursor-pointer transition-transform active:scale-90"
                  >
                    <img
                      src="/assets/images/btn_delete_show.png"
                      alt="Delete"
                      className="h-7 w-auto"
                    />
                  </button>
                ) : (
                  <span className="text-xs text-neutral-500">{ui.tapToEdit}</span>
                )}
              </div>
            ))
          )}
        </div>
      </div>
    </div>
  );
};

export const BelieversAddScreen: React.FC<{
  lang: Language;
  onChangeLang: (lang: Language) => void;
  existingGroup?: NameGroup;
  onSave: (groupId: number | undefined, title: string, names: string[]) => void;
  onBack: () => void;
  onShowDialog: (dialog: ModalDialogState) => void;
}> = ({ lang, onChangeLang, existingGroup, onSave, onBack, onShowDialog }) => {
  const ui = UI_STRINGS[lang];
  const [title, setTitle] = useState(existingGroup?.title ?? '');
  const [names, setNames] = useState<string[]>(() => Array(40).fill(''));

  const handleSave = (e: React.FormEvent) => {
    e.preventDefault();
    if (!title.trim()) {
      onShowDialog({
        title: ui.listTitleRequiredTitle,
        message: ui.listTitleRequiredMsg,
      });
      return;
    }
    const nonEmpty = names.map((n) => n.trim()).filter(Boolean);
    onSave(existingGroup?.id, title.trim(), nonEmpty);
    onBack();
  };

  return (
    <div className="app-bg flex h-full flex-col">
      <AppHeader
        title={existingGroup ? ui.believersAddNamesTitle : ui.believersNewTitle}
        lang={lang}
        onChangeLang={onChangeLang}
        onBack={onBack}
      />
      <form onSubmit={handleSave} className="flex flex-1 flex-col overflow-hidden p-3">
        <div className="paper-panel flex-1 overflow-y-auto p-4">
          <label className="mb-1 block text-sm font-bold text-[#106922]">{ui.listTitleLabel}</label>
          <input
            type="text"
            value={title}
            disabled={Boolean(existingGroup)}
            onChange={(e) => setTitle(e.target.value)}
            placeholder={ui.listTitlePlaceholder}
            className="mb-4 w-full rounded border border-[#8a9b68] bg-white px-3 py-2 text-base text-black disabled:bg-neutral-100"
          />

          <p className="mb-2 text-sm font-bold text-[#106922]">{ui.namesSectionLabel}</p>
          <div className="space-y-2">
            {names.map((val, i) => (
              <div key={i} className="flex items-center gap-2">
                <span className="w-7 text-right text-xs font-bold text-neutral-600">{i + 1}.</span>
                <input
                  type="text"
                  value={val}
                  onChange={(e) => {
                    const next = [...names];
                    next[i] = e.target.value;
                    setNames(next);
                  }}
                  placeholder={ui.believerPlaceholder(i + 1)}
                  className="flex-1 rounded border border-[#b8c49a] bg-white px-2.5 py-1.5 text-sm text-black"
                />
              </div>
            ))}
          </div>
        </div>

        <div className="mt-3 flex justify-center">
          <LocalizedButton
            lang={lang}
            type="submit"
            enImageSrc="/assets/images/btn_save.png"
            label={ui.saveBtn}
          />
        </div>
      </form>
    </div>
  );
};

export const BelieversEditScreen: React.FC<{
  lang: Language;
  onChangeLang: (lang: Language) => void;
  initialValue: string;
  onSave: (newName: string) => void;
  onBack: () => void;
}> = ({ lang, onChangeLang, initialValue, onSave, onBack }) => {
  const ui = UI_STRINGS[lang];
  const [value, setValue] = useState(initialValue);

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    if (value.trim()) {
      onSave(value.trim());
      onBack();
    }
  };

  return (
    <div className="app-bg flex h-full flex-col">
      <AppHeader
        title={ui.believersEditTitle}
        lang={lang}
        onChangeLang={onChangeLang}
        onBack={onBack}
      />
      <form onSubmit={handleSubmit} className="flex flex-1 flex-col p-3">
        <div className="paper-panel p-4">
          <label className="mb-2 block text-sm font-bold text-[#106922]">
            {ui.believerNameLabel}
          </label>
          <input
            type="text"
            value={value}
            onChange={(e) => setValue(e.target.value)}
            autoFocus
            className="w-full rounded border border-[#8a9b68] bg-white px-3 py-2 text-base text-black"
          />
          <div className="mt-4 flex justify-center">
            <LocalizedButton
              lang={lang}
              type="submit"
              enImageSrc="/assets/images/btn_save.png"
              label={ui.saveBtn}
            />
          </div>
        </div>
      </form>
    </div>
  );
};
