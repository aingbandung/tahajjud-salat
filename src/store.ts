import rawDb from './data/tahajjudData.json';
import rawHardcoded from './data/hardcodedScreens.json';
import rawInfoPages from './data/infoPages.json';
import type {
  ButtonItem,
  Category,
  ComponentItem,
  DetailItem,
  DownloadItem,
  HardcodedScreen,
  NameGroup,
} from './types';
import { translateContent, type Language } from './i18n';

interface RawDb {
  categories: Category[];
  details: DetailItem[];
  components: ComponentItem[];
  buttons: ButtonItem[];
  downloads: DownloadItem[];
}

const db = rawDb as RawDb;
export const hardcodedScreens = rawHardcoded as Record<string, HardcodedScreen>;
export const infoPages = rawInfoPages as Record<
  'about_this_app' | 'how_to_use_this_app' | 'about_ali' | 'contact_us',
  string
>;

const BOOKMARKS_KEY = 'tahajjud_bookmarks_v1';
const COUNTS_KEY = 'tahajjud_counts_v1';
const BELIEVERS_KEY = 'tahajjud_believers_v1';

export function getAllCategories(): Category[] {
  return db.categories;
}

export function getDetailById(detailId: number): DetailItem | undefined {
  return db.details.find((d) => d.id === detailId);
}

export function getDetailsByCategoryId(categoryId: number): DetailItem[] {
  return db.details.filter((d) => d.category_id === categoryId);
}

export function getStepByStepDetails(): DetailItem[] {
  return db.details.filter((d) => d.category_id === 3);
}

export function getAboutTahajjudDetails(): DetailItem[] {
  return db.details.filter((d) => d.category_id > 3);
}

export function getComponentsByDetailId(detailId: number): ComponentItem[] {
  return db.components.filter((c) => c.detail_id === detailId);
}

export function getButtonById(buttonId: number): ButtonItem | undefined {
  return db.buttons.find((b) => b.id === buttonId);
}

export function getAllDownloads(): DownloadItem[] {
  return db.downloads;
}

export function getDownloadById(downloadId: number | null | undefined): DownloadItem | undefined {
  if (!downloadId) return undefined;
  return db.downloads.find((d) => d.id === downloadId);
}

export function getDetailIndexInCategory(detail: DetailItem): number {
  const list = getDetailsByCategoryId(detail.category_id);
  const idx = list.findIndex((d) => d.id === detail.id);
  return idx >= 0 ? idx : 0;
}

/** Matches DatabaseUtils.searchCategory logic, supporting both English and Bahasa Indonesia queries. */
export function searchDetails(query: string, lang: Language = 'en'): DetailItem[] {
  const q = query.trim().toLowerCase();
  if (!q) return [];
  const results: DetailItem[] = [];
  let addedCat2 = false;
  for (const detail of db.details) {
    const enMatch = detail.name.toLowerCase().includes(q);
    const idMatch = translateContent(detail.name, 'id').toLowerCase().includes(q);
    if (enMatch || (lang === 'id' && idMatch) || idMatch) {
      if (detail.category_id === 2) {
        if (addedCat2) continue;
        addedCat2 = true;
      }
      results.push(detail);
    }
  }
  return results;
}

export function loadBookmarks(): number[] {
  try {
    const raw = localStorage.getItem(BOOKMARKS_KEY);
    if (!raw) return [];
    const parsed = JSON.parse(raw);
    return Array.isArray(parsed) ? parsed.filter((x): x is number => typeof x === 'number') : [];
  } catch {
    return [];
  }
}

export function saveBookmarks(ids: number[]): void {
  try {
    localStorage.setItem(BOOKMARKS_KEY, JSON.stringify(ids));
  } catch {
    // ignore storage quota errors
  }
}

export function loadCounts(): Record<number, number> {
  try {
    const raw = localStorage.getItem(COUNTS_KEY);
    if (!raw) return {};
    return JSON.parse(raw) as Record<number, number>;
  } catch {
    return {};
  }
}

export function saveCounts(counts: Record<number, number>): void {
  try {
    localStorage.setItem(COUNTS_KEY, JSON.stringify(counts));
  } catch {
    // ignore storage quota errors
  }
}

export function loadNameGroups(): NameGroup[] {
  try {
    const raw = localStorage.getItem(BELIEVERS_KEY);
    if (!raw) return [];
    const parsed = JSON.parse(raw);
    return Array.isArray(parsed) ? (parsed as NameGroup[]) : [];
  } catch {
    return [];
  }
}

export function saveNameGroups(groups: NameGroup[]): void {
  try {
    localStorage.setItem(BELIEVERS_KEY, JSON.stringify(groups));
  } catch {
    // ignore storage quota errors
  }
}

export function resolveFontClass(fontName: string | null | undefined, isArabic: boolean): string {
  const f = (fontName || '').toLowerCase();
  if (f.includes('me_quran')) return 'font-arabic-mequran';
  if (f.includes('mshq')) return 'font-arabic-mshq';
  if (f.includes('saleem') || isArabic) return 'font-arabic-saleem';
  return 'font-translit';
}
