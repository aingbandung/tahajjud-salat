export interface Category {
  id: number;
  parent_id: number | null;
  name: string;
  is_bookmark: string | null;
}

export interface DetailItem {
  id: number;
  category_id: number;
  name: string;
  count: number;
  is_bookmark: string | null;
  download_id: number | null;
}

export interface ComponentItem {
  id: number;
  detail_id: number;
  type: string | null;
  content: string | null;
  button_id: number | null;
  title: string | null;
  font: string | null;
  after_word: string | null;
  after_font: string | null;
}

export interface ButtonItem {
  id: number;
  name: string;
  goto: number;
  goto_index: number | null;
}

export interface DownloadItem {
  id: number;
  name: string;
  file_name: string | null;
  url: string;
  is_download: string | null;
}

export interface HardcodedTextItem {
  kind: 'text';
  text: string;
  font: string;
  isArabic: boolean;
  size: number;
  bold: boolean;
}

export interface HardcodedButtonItem {
  kind: 'button';
  buttonType: 'duas';
  gotoCategoryId: number;
  gotoIndex: number;
}

export type HardcodedItem = HardcodedTextItem | HardcodedButtonItem;

export interface HardcodedScreen {
  titleOverride: string | null;
  items: HardcodedItem[];
}

export interface SubNameItem {
  id: number;
  title: string;
}

export interface NameGroup {
  id: number;
  title: string;
  names: SubNameItem[];
}

export type ScreenRoute =
  | { name: 'home' }
  | { name: 'menu' }
  | { name: 'question_time' }
  | { name: 'step_by_step_intro' }
  | { name: 'step_by_step_menu' }
  | { name: 'about_tahajjud' }
  | { name: 'content'; categoryId: number; index: number; specialScreen?: string }
  | { name: 'bookmarks' }
  | { name: 'search' }
  | { name: 'downloads' }
  | { name: 'info'; pageKey: 'about_this_app' | 'how_to_use_this_app' | 'about_ali' | 'contact_us'; title: string }
  | { name: 'believers_list' }
  | { name: 'believers_sub_list'; groupId: number }
  | { name: 'believers_add'; groupId?: number }
  | { name: 'believers_edit'; groupId: number; subId: number };

export interface ModalDialogState {
  title: string;
  message: string;
}
