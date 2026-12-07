# Tahajjud Salat (Web)

Interactive web application guiding the Tahajjud night prayer, ported from the original Academy for Learning Islam Android application (`org.AcademyOfIslam.TahajjudSalat`) to React, TypeScript, and Vite.

## Features

- **Time-based prayer flows**: Less than 5 minutes, Shorter Method (~15 minutes), and full Step-by-Step Tahajjud Salat
- **Original Arabic & English content**: Complete supplications, Surahs, and guidance extracted from the bundled SQLite database and original screens, rendered with the bundled Quranic and transliteration fonts
- **Built-in Tasbih / Dhikr Counter**: Track repetitions directly inside any prayer screen (saved in `localStorage`)
- **Bookmarks & Live Search**: Bookmark pages and search sections by English title
- **40 Believers' Names Notebook**: Create, edit, and delete believer name lists (up to 40 names per list) for the Qunut of Salat of Witr
- **Audio & Info Pages**: MP3 streaming/download links from the original database, plus About This App, About Tahajjud, How To Use This App, About A.L.I., and Contact Us

## Development

```bash
npm install
npm run dev
```

Runs on `http://0.0.0.0:3000`.
