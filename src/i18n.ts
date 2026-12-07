import rawTranslationsId from './data/translationsId.json';
import rawInfoPagesId from './data/infoPagesId.json';

export type Language = 'en' | 'id';

const LANG_KEY = 'tahajjud_lang_v1';
const translationsId = rawTranslationsId as Record<string, string>;
const infoPagesId = rawInfoPagesId as Record<
  'about_this_app' | 'how_to_use_this_app' | 'about_ali' | 'contact_us',
  string
>;

export function loadLanguage(): Language {
  try {
    const saved = localStorage.getItem(LANG_KEY);
    return saved === 'id' ? 'id' : 'en';
  } catch {
    return 'en';
  }
}

export function saveLanguage(lang: Language): void {
  try {
    localStorage.setItem(LANG_KEY, lang);
  } catch {
    // ignore storage errors
  }
}

export function translateContent(text: string | null | undefined, lang: Language): string {
  if (!text) return '';
  if (lang === 'en') return text;
  if (translationsId[text]) return translationsId[text];
  const trimmed = text.trim();
  if (translationsId[trimmed]) return translationsId[trimmed];
  return text;
}

export function getLocalizedInfoHtml(
  pageKey: 'about_this_app' | 'how_to_use_this_app' | 'about_ali' | 'contact_us',
  fallbackEn: string,
  lang: Language,
): string {
  if (lang === 'id' && infoPagesId[pageKey]) {
    return infoPagesId[pageKey];
  }
  return fallbackEn;
}

export const UI_STRINGS: Record<Language, {
  appTitle: string;
  enter: string;
  menuTahajjud: string;
  menuAboutApp: string;
  menuAboutTahajjud: string;
  menuHowToUse: string;
  menuAboutAli: string;
  menuContactUs: string;
  menuDownloads: string;
  questionPrompt: string;
  lessThan5Min: string;
  about15Min: string;
  moreThan15Min: string;
  stepStartNow: string;
  stepViewMenu: string;
  stepByStepTitle: string;
  aboutTahajjudTitle: string;
  bookmarksTitle: string;
  searchTitle: string;
  downloadsTitle: string;
  believersTitle: string;
  believersNewTitle: string;
  believersAddNamesTitle: string;
  believersEditTitle: string;
  back: string;
  next: string;
  continueBtn: string;
  exitBtn: string;
  duasBtn: string;
  surahsBtn: string;
  noTimeBtn: string;
  prevBtn: string;
  saveBtn: string;
  editBtn: string;
  doneBtn: string;
  allBtn: string;
  okBtn: string;
  playBtn: string;
  stopBtn: string;
  resetBtn: string;
  bookmarkAddedTitle: string;
  bookmarkAddedMsg: string;
  bookmarkExistsMsg: string;
  noMp3Title: string;
  noMp3Msg: string;
  audioStreamErrMsg: string;
  audioOfflineMsg: string;
  tutorialDoneMsg: string;
  noBookmarksMsg: string;
  searchPlaceholder: string;
  searchPromptMsg: string;
  searchEmptyPrefix: string;
  downloadAllInfoMsg: string;
  connectionErrTitle: string;
  connectionErrPlay: (name: string) => string;
  connectionErrLoad: (name: string) => string;
  believersEmptyMsg: string;
  believersAddCta: string;
  believersNotFound: string;
  believersSubEmpty: string;
  tapToEdit: string;
  nameSingular: string;
  namePlural: string;
  listTitleRequiredTitle: string;
  listTitleRequiredMsg: string;
  listTitleLabel: string;
  listTitlePlaceholder: string;
  namesSectionLabel: string;
  believerPlaceholder: (n: number) => string;
  believerNameLabel: string;
  tooltipBookmark: string;
  tooltipBookmarks: string;
  tooltipAudioPlay: string;
  tooltipAudioStop: string;
  tooltipSearch: string;
  tooltipBelievers: string;
  tooltipCounter: string;
  reciteAllBtn: string;
  reciteOneBtn: string;
  reciteLoading: string;
  reciteStopBtn: string;
  reciteVoiceCalm: string;
  reciteVoiceDeep: string;
  reciteSpeedSlow: string;
  reciteSpeedNormal: string;
  reciteSpeedFast: string;
  reciteErrorTitle: string;
  reciteNowPlaying: string;
}> = {
  en: {
    appTitle: 'Tahajjud Salat',
    enter: 'Enter',
    menuTahajjud: 'Tahajjud Salat',
    menuAboutApp: 'About This App',
    menuAboutTahajjud: 'About Tahajjud',
    menuHowToUse: 'How To Use This App',
    menuAboutAli: 'About ALI',
    menuContactUs: 'Contact Us',
    menuDownloads: 'Download MP3s',
    questionPrompt: 'How much time do you have?',
    lessThan5Min: 'Less than 5 minutes',
    about15Min: 'About 15 minutes',
    moreThan15Min: 'More than 15 minutes',
    stepStartNow: 'Start Now',
    stepViewMenu: 'View Menu',
    stepByStepTitle: 'Step-by-Step Method',
    aboutTahajjudTitle: 'About Tahajjud',
    bookmarksTitle: 'Bookmarks',
    searchTitle: 'Search',
    downloadsTitle: 'Download MP3s',
    believersTitle: 'Names of Believers',
    believersNewTitle: 'New Believers List',
    believersAddNamesTitle: 'Add Names',
    believersEditTitle: 'Edit Name',
    back: 'Back',
    next: 'Next',
    continueBtn: 'Continue',
    exitBtn: 'Exit',
    duasBtn: 'Du‘as',
    surahsBtn: 'Surahs',
    noTimeBtn: 'Short on Time',
    prevBtn: 'Previous',
    saveBtn: 'Save',
    editBtn: 'Edit',
    doneBtn: 'Done',
    allBtn: 'All',
    okBtn: 'Ok',
    playBtn: 'Play',
    stopBtn: 'Stop',
    resetBtn: 'Reset',
    bookmarkAddedTitle: 'Marked as Bookmark',
    bookmarkAddedMsg:
      'This page was marked as Bookmark. You can access it from under "Bookmark" menu.',
    bookmarkExistsMsg:
      'This page was already marked as Bookmark. You can access it from under "Bookmark" menu.',
    noMp3Title: 'Salat of Tahajjud',
    noMp3Msg: 'No MP3 file available',
    audioStreamErrMsg:
      'Unable to play audio stream. The legacy audio server may be unavailable or offline.',
    audioOfflineMsg:
      'No MP3 file available or audio server unreachable. You can view the MP3 URLs in Download MP3s.',
    tutorialDoneMsg: 'Tutorial Completed! Tap on Exit to Return to Menu.',
    noBookmarksMsg:
      'No bookmarks saved yet. Tap the bookmark icon on any prayer page to save it here.',
    searchPlaceholder: "Search titles (e.g., Witr, Qunut, Du'a)...",
    searchPromptMsg: 'Type a keyword above to search across all Tahajjud Salat sections.',
    searchEmptyPrefix: 'No matching sections found for',
    downloadAllInfoMsg:
      'Select any recitation below to stream or download its MP3 directly. Note: some legacy academyofislam.org audio URLs may no longer be active.',
    connectionErrTitle: 'Connection Error',
    connectionErrPlay: (name) =>
      `Could not reach audio server for "${name}". The original Academy of Islam MP3 host may no longer be online.`,
    connectionErrLoad: (name) =>
      `Unable to load "${name}". Please check your connection or note that the original MP3 server may be offline.`,
    believersEmptyMsg:
      'No lists of believers yet. Tap + to add up to 40 believers to pray for in the Qunut of Salat of Witr.',
    believersAddCta: 'Add Believers List',
    believersNotFound: 'List not found.',
    believersSubEmpty: "No names in this list yet. Tap + to add believers' names.",
    tapToEdit: 'Tap to edit',
    nameSingular: 'name',
    namePlural: 'names',
    listTitleRequiredTitle: 'List Title Required',
    listTitleRequiredMsg: 'Please enter a title for your list of believers.',
    listTitleLabel: 'List Title',
    listTitlePlaceholder: 'e.g., Family & Friends',
    namesSectionLabel: 'Names of Believers (up to 40)',
    believerPlaceholder: (n) => `Believer ${n}`,
    believerNameLabel: "Believer's Name",
    tooltipBookmark: 'Bookmark this page',
    tooltipBookmarks: 'Bookmarks',
    tooltipAudioPlay: 'Play Audio',
    tooltipAudioStop: 'Stop Audio',
    tooltipSearch: 'Search',
    tooltipBelievers: 'Names of Believers',
    tooltipCounter: 'Dhikr Counter',
    reciteAllBtn: 'Recite Arabic Du‘a',
    reciteOneBtn: 'Recite',
    reciteLoading: 'Preparing voice...',
    reciteStopBtn: 'Stop Recitation',
    reciteVoiceCalm: 'Calm Voice',
    reciteVoiceDeep: 'Deep Voice',
    reciteSpeedSlow: '0.85× Slow',
    reciteSpeedNormal: '1.0× Normal',
    reciteSpeedFast: '1.25× Fast',
    reciteErrorTitle: 'Arabic Recitation',
    reciteNowPlaying: 'Reciting now',
  },
  id: {
    appTitle: 'Salat Tahajjud',
    enter: 'Masuk',
    menuTahajjud: 'Salat Tahajjud',
    menuAboutApp: 'Tentang Aplikasi Ini',
    menuAboutTahajjud: 'Tentang Tahajjud',
    menuHowToUse: 'Cara Menggunakan Aplikasi',
    menuAboutAli: 'Tentang A.L.I.',
    menuContactUs: 'Hubungi Kami',
    menuDownloads: 'Unduh MP3',
    questionPrompt: 'Berapa banyak waktu yang Anda miliki?',
    lessThan5Min: 'Kurang dari 5 menit',
    about15Min: 'Sekitar 15 menit',
    moreThan15Min: 'Lebih dari 15 menit',
    stepStartNow: 'Mulai Sekarang',
    stepViewMenu: 'Lihat Menu',
    stepByStepTitle: 'Panduan Langkah demi Langkah',
    aboutTahajjudTitle: 'Tentang Tahajjud',
    bookmarksTitle: 'Penanda (Bookmark)',
    searchTitle: 'Pencarian',
    downloadsTitle: 'Unduh MP3',
    believersTitle: 'Nama Kaum Mukminin',
    believersNewTitle: 'Daftar Mukminin Baru',
    believersAddNamesTitle: 'Tambah Nama',
    believersEditTitle: 'Ubah Nama',
    back: 'Kembali',
    next: 'Lanjut',
    continueBtn: 'Lanjutkan',
    exitBtn: 'Keluar',
    duasBtn: 'Doa-doa',
    surahsBtn: 'Surah Pilihan',
    noTimeBtn: 'Waktu Terbatas',
    prevBtn: 'Sebelumnya',
    saveBtn: 'Simpan',
    editBtn: 'Ubah',
    doneBtn: 'Selesai',
    allBtn: 'Semua',
    okBtn: 'Oke',
    playBtn: 'Putar',
    stopBtn: 'Henti',
    resetBtn: 'Atur Ulang',
    bookmarkAddedTitle: 'Ditandai sebagai Bookmark',
    bookmarkAddedMsg:
      'Halaman ini telah ditandai sebagai Bookmark. Anda dapat membukanya dari menu "Bookmark".',
    bookmarkExistsMsg:
      'Halaman ini sudah ditandai sebagai Bookmark. Anda dapat membukanya dari menu "Bookmark".',
    noMp3Title: 'Salat Tahajjud',
    noMp3Msg: 'Berkas MP3 tidak tersedia',
    audioStreamErrMsg:
      'Tidak dapat memutar audio. Server audio lama mungkin tidak aktif atau sedang luring.',
    audioOfflineMsg:
      'Berkas MP3 tidak tersedia atau server audio tidak dapat dijangkau. Anda dapat melihat tautan MP3 di menu Unduh MP3.',
    tutorialDoneMsg: 'Panduan selesai! Ketuk Keluar untuk kembali ke Menu.',
    noBookmarksMsg:
      'Belum ada bookmark tersimpan. Ketuk ikon bookmark di halaman bacaan mana saja untuk menyimpannya di sini.',
    searchPlaceholder: 'Cari judul (mis. Witir, Qunut, Doa)...',
    searchPromptMsg: 'Ketik kata kunci di atas untuk mencari seluruh bagian Salat Tahajjud.',
    searchEmptyPrefix: 'Tidak ada bagian yang cocok untuk',
    downloadAllInfoMsg:
      'Pilih bacaan di bawah ini untuk memutar atau mengunduh MP3 secara langsung. Catatan: sebagian tautan audio lama academyofislam.org mungkin sudah tidak aktif.',
    connectionErrTitle: 'Kesalahan Koneksi',
    connectionErrPlay: (name) =>
      `Tidak dapat menjangkau server audio untuk "${name}". Host MP3 asli Academy of Islam mungkin sudah tidak aktif.`,
    connectionErrLoad: (name) =>
      `Gagal memuat "${name}". Periksa koneksi Anda atau server MP3 asli mungkin sedang tidak aktif.`,
    believersEmptyMsg:
      'Belum ada daftar nama kaum mukminin. Ketuk + untuk menambahkan hingga 40 nama mukminin untuk didoakan dalam Qunut Salat Witir.',
    believersAddCta: 'Tambah Daftar Mukminin',
    believersNotFound: 'Daftar tidak ditemukan.',
    believersSubEmpty: 'Belum ada nama dalam daftar ini. Ketuk + untuk menambahkan nama mukminin.',
    tapToEdit: 'Ketuk untuk ubah',
    nameSingular: 'nama',
    namePlural: 'nama',
    listTitleRequiredTitle: 'Judul Daftar Diperlukan',
    listTitleRequiredMsg: 'Silakan masukkan judul untuk daftar kaum mukminin Anda.',
    listTitleLabel: 'Judul Daftar',
    listTitlePlaceholder: 'mis. Keluarga & Sahabat',
    namesSectionLabel: 'Nama-nama Kaum Mukminin (maks. 40)',
    believerPlaceholder: (n) => `Mukmin ${n}`,
    believerNameLabel: 'Nama Mukmin',
    tooltipBookmark: 'Tandai halaman ini',
    tooltipBookmarks: 'Daftar Bookmark',
    tooltipAudioPlay: 'Putar Audio',
    tooltipAudioStop: 'Hentikan Audio',
    tooltipSearch: 'Cari',
    tooltipBelievers: 'Daftar Nama Mukminin',
    tooltipCounter: 'Penghitung Tasbih',
    reciteAllBtn: 'Bacakan Doa Arab',
    reciteOneBtn: 'Bacakan',
    reciteLoading: 'Menyiapkan suara...',
    reciteStopBtn: 'Hentikan Bacaan',
    reciteVoiceCalm: 'Suara Tenang',
    reciteVoiceDeep: 'Suara Dalam',
    reciteSpeedSlow: '0.85× Pelan',
    reciteSpeedNormal: '1.0× Normal',
    reciteSpeedFast: '1.25× Cepat',
    reciteErrorTitle: 'Bacaan Doa Arab',
    reciteNowPlaying: 'Sedang dibacakan',
  },
};
