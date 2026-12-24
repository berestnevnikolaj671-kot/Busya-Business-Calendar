<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · **🇧🇾 Беларуская** · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** — натыўнае Android-прыкладанне на **Kotlin (Jetpack Compose / Material 3)**, аўтаномны бізнес-каляндар з **Zero-Knowledge скразным шыфраваннем (E2EE)**, дакладнымі сістэмнымі апавяшчэннямі і віджэтам на галоўны экран.

## Ключавыя магчымасці

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — усе падзеі, задачы, кліенты і білінг шыфруюцца проста на прыладзе. Фармат кантэйнера `busya-cal-e2ee-v2` (`.bcal`) цалкам сумяшчальны з аўтаномнай вэб-версіяй.
- **Схаваны контур («двайное дно»)** — другі незалежны пароль для ўтойвання сакрэтных календароў.
- **Гасцявы пакет `.bcal-ro`** — перадача календара «толькі для чытання» з аўтаматычным утойваннем назваў асабістых падзей.
- **Надзейныя сістэмныя апавяшчэнні (`AlarmManager`)** — дакладныя будзільнікі `setExactAndAllowWhileIdle()`, канал `IMPORTANCE_HIGH`, гук, вібрацыя, кнопка **«Адкласці 10 хв» (Snooze)**, аўтаматычнае аднаўленне пасля перазагрузкі (`BootReceiver`), запыт `POST_NOTIFICATIONS` (Android 13+). Схаваныя календары ніколі не трапляюць у апавяшчэнні.
- **Віджэт на галоўны экран (`4×2`, маштабуемы)** — цёмна-залаты віджэт са спісам бліжэйшых падзей на 7 дзён з пракруткай, кнопкамі **`+ Новое`** (хуткі ўвод фразай) і **`⟳`** (абнаўленне), наладамі прыватнасці (маскіроўка асабістых падзей, поўнае выключэнне схаваных календароў).
- **5 відаў календара**: Месяц, Тыдзень, Дзень (з падтрымкай другога гадзіннага пояса), Парадак дня, Год (цеплавая карта нагрузкі) + KPI-панэль.
- **Хуткі ўвод на рускай мове**: распазнае `сегодня`, `завтра`, `послезавтра`, дні тыдня (`пн..вс`), даты (`25.12`), час (`в 15:30`), працягласць (`на 1.5ч`, `на 45м`), `#тэгі`.
- **Паўторы (RRULE)** — штодня, па буднях, па днях тыдня, штомесяц, штогод, `COUNT`/`UNTIL`, выключэнне асобных дзён (`exdates`).
- **Бізнес і прадуктыўнасць**:
  - задачы (To-Do) з пераводам у падзеі календара;
  - жывы трэкер часу (захоўваецца пры перазапуску праграмы);
  - кліенты CRM, білінг, экспарт **CSV (Excel)** і генератар **HTML-акта/рахунку**;
  - пошук свабодных вокнаў (**Free-Busy**) з буферамі;
  - аналітыка часу і нагрузкі з дыяграмай;
  - рэсурсы / перагаворныя з праверкай канфліктаў;
  - пратакол сустрэчы (MoM), Markdown-чэк-ліст і канвертацыя пунктаў у задачы.
- **Воблачная сінхранізацыя E2EE**: **GitHub REST API** (у тым ліку файлы > 1 МБ праз Git Blobs API) і **WebDAV** (Nextcloud, Disroot, Яндэкс), код падключэння, дыягностыка сеткі.
- **Імпарт і экспарт**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 тэмы афармлення**: Золата (па змаўчанні), Цёмная, AMOLED, Светлая + 7 акцэнтных колераў.

## Устаноўка гатовага APK

1. Спампуйце **`BusyaCalendar-debug.apk`** з раздзела [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest).
2. Адкрыйце файл на Android 8.0+ (API 26+) і пацвердзіце ўстаноўку.
3. У **Наладах → Агульныя** выдайце дазвол на апавяшчэнні (і пры жаданні на дакладныя будзільнікі).
4. На галоўным экране абярыце **Віджэты → Busya Calendar**.

## Зборка з зыходнікаў

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Адкрыйце ў Android Studio (JDK 17, Android SDK 34) і выканайце:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Структура праекта

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Ініцыялізацыя канала апавяшчэнняў
├── MainActivity.kt              # Compose UI, правы доступу, SAF імпарт/экспарт
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Мадэлі даных і серыялізацыя org.json
├── data/
│   ├── VaultStore.kt            # Лакальны сейф і LWW-зліццё
│   ├── RecurrenceEngine.kt      # Разгортванне паўтораў (DST-safe)
│   ├── QuickAddParser.kt        # Рускамоўны парсер хуткага ўводу
│   ├── IcsCodec.kt              # Імпарт/экспарт RFC 5545 (.ics)
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) і WebDAV
│   ├── BusinessLogic.kt         # CRM, білінг, акты, Free-Busy, канфлікты
│   └── DateUtils.kt             # Праца з датамі і гадзіннымі паясамі
├── notifications/
│   ├── ReminderScheduler.kt     # Дакладныя будзільнікі AlarmManager
│   ├── ReminderReceiver.kt      # Дастаўка апавяшчэнняў і Snooze 10 хв
│   └── BootReceiver.kt          # Аднаўленне пасля перазагрузкі
├── widget/
│   ├── WidgetSnapshotStore.kt   # Бяспечны здымак падзей для віджэта
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (спіс падзей)
└── ui/                          # Экраны Jetpack Compose і тэмы
```

## Ліцэнзія

Праект перададзены ў грамадскі набытак па ліцэнзіі **[The UNLICENSE](../../LICENSE)**.
