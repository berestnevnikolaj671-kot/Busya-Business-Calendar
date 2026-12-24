# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](../../releases/tag/v2.0.0)

**[🇷🇺 Русский](#русский)** | **[🇬🇧 English](#english)**

<!-- busya-lang-switcher:start -->
### 🌐 Languages / Языки (34)

[🇷🇺 Русский](docs/i18n/README.ru.md) · [🇬🇧 English](docs/i18n/README.en.md) · [🇹🇼 繁體中文](docs/i18n/README.zh-Hant.md) · [🇨🇳 简体中文](docs/i18n/README.zh-Hans.md) · [🇸🇦 العربية](docs/i18n/README.ar.md) · [🇧🇾 Беларуская](docs/i18n/README.be.md) · [🇩🇪 Deutsch](docs/i18n/README.de.md) · [🇫🇮 Suomi](docs/i18n/README.fi.md) · [🇵🇹 Português](docs/i18n/README.pt.md) · [🇪🇸 Español](docs/i18n/README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](docs/i18n/README.cy.md) · [🇺🇦 Українська](docs/i18n/README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](docs/i18n/README.gd.md) · [🇫🇴 Føroyskt](docs/i18n/README.fo.md) · [🇲🇰 Македонски](docs/i18n/README.mk.md) · [🇷🇺 Татарча](docs/i18n/README.tt.md) · [🇷🇺 Башҡортса](docs/i18n/README.ba.md) · [🇷🇺 Саха тыла](docs/i18n/README.sah.md) · [🇰🇿 Қазақша](docs/i18n/README.kk.md) · [🇦🇿 Azərbaycanca](docs/i18n/README.az.md) · [🇲🇳 Монгол](docs/i18n/README.mn.md) · [🇮🇪 Gaeilge](docs/i18n/README.ga.md) · [🇪🇬 مصري](docs/i18n/README.ar-EG.md) · [🇮🇹 Italiano](docs/i18n/README.it.md) · [🇮🇷 فارسی](docs/i18n/README.fa.md) · [🇰🇵 조선말](docs/i18n/README.ko-KP.md) · [🇰🇷 한국어](docs/i18n/README.ko-KR.md) · [🇯🇵 日本語](docs/i18n/README.ja.md) · [🇸🇪 Svenska](docs/i18n/README.sv.md) · [🇵🇱 Polski](docs/i18n/README.pl.md) · [🇸🇮 Slovenščina](docs/i18n/README.sl.md) · [🇷🇸 Српски](docs/i18n/README.sr.md) · [🇸🇰 Slovenčina](docs/i18n/README.sk.md) · [🇹🇷 Türkçe](docs/i18n/README.tr.md)
<!-- busya-lang-switcher:end -->

---

<a name="русский"></a>
## 🇷🇺 Русский

**Busya Business Calendar** — нативное Android-приложение на **Kotlin (Jetpack Compose / Material 3)**, автономный бизнес-календарь с **Zero-Knowledge сквозным шифрованием (E2EE)**, точными системными уведомлениями и виджетом на рабочий стол.

### Ключевые возможности
- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — все события, задачи, клиенты и биллинг шифруются прямо на устройстве. Формат контейнера `busya-cal-e2ee-v2` (`.bcal`) полностью совместим с автономной веб-версией.
- **Скрытый контур («двойное дно»)** — второй независимый пароль для скрытия секретных календарей.
- **Гостевой пакет `.bcal-ro`** — передача календаря «только для чтения» с автоматическим скрытием названий личных событий.
- **Надёжные системные уведомления (`AlarmManager`)** — точные будильники `setExactAndAllowWhileIdle()`, канал `IMPORTANCE_HIGH`, звук, вибрация, кнопка **«Отложить 10 мин» (Snooze)**, автоматическое восстановление после перезагрузки (`BootReceiver`), запрос `POST_NOTIFICATIONS` (Android 13+). Скрытые календари никогда не попадают в уведомления.
- **Виджет на рабочий стол (`4×2`, масштабируемый)** — тёмно-золотой виджет с прокручиваемым списком ближайших событий на 7 дней, кнопками **`+ Новое`** (быстрый ввод фразой) и **`⟳`** (обновление), настройкой приватности (маскировка личных событий, полное исключение скрытых календарей).
- **5 представлений календаря**: Месяц, Неделя, День (с поддержкой второго часового пояса), Повестка, Год (тепловая карта загрузки) + KPI-панель.
- **Быстрый ввод на русском языке**: распознаёт `сегодня`, `завтра`, `послезавтра`, дни недели (`пн..вс`), даты (`25.12`), время (`в 15:30`), длительность (`на 1.5ч`, `на 45м`), `#теги`.
- **Повторы (RRULE)** — ежедневно, по будням, по дням недели, ежемесячно, ежегодно, `COUNT`/`UNTIL`, исключение отдельных дней (`exdates`).
- **Бизнес и продуктивность**:
  - задачи (To-Do) с переводом в события календаря;
  - живой трекер времени (сохраняется при перезапуске приложения);
  - клиенты CRM, биллинг, экспорт **CSV (Excel)** и генератор **HTML-акта/счёта**;
  - поиск свободных окон (**Free-Busy**) с буферами;
  - аналитика времени и загрузки с диаграммой;
  - ресурсы / переговорные с проверкой конфликтов;
  - протокол встречи (MoM), Markdown-чек-лист и конвертация пунктов в задачи.
- **Облачная синхронизация E2EE**: **GitHub REST API** (включая файлы > 1 МБ через Git Blobs API) и **WebDAV** (Nextcloud, Disroot, Яндекс), код подключения, диагностика сети.
- **Импорт и экспорт**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 темы оформления**: Золото (по умолчанию), Тёмная, AMOLED, Светлая + 7 акцентных цветов.

### Установка готового APK
1. Скачайте **`BusyaCalendar-debug.apk`** из раздела [Releases](../../releases/latest).
2. Откройте файл на Android 8.0+ (API 26+) и подтвердите установку.
3. В **Настройках → Общие** выдайте разрешение на уведомления (и при желании на точные будильники).
4. На рабочем столе выберите **Виджеты → Busya Calendar**.

### Сборка из исходников
```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Откройте в Android Studio (JDK 17, Android SDK 34) и выполните:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

### Структура проекта
```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Инициализация канала уведомлений
├── MainActivity.kt              # Compose UI, права доступа, SAF импорт/экспорт
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Модели данных и сериализация org.json
├── data/
│   ├── VaultStore.kt            # Локальный сейф и LWW-слияние
│   ├── RecurrenceEngine.kt      # Развёртывание повторов (DST-safe)
│   ├── QuickAddParser.kt        # Русскоязычный парсер быстрого ввода
│   ├── IcsCodec.kt              # Импорт/экспорт RFC 5545 (.ics)
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) и WebDAV
│   ├── BusinessLogic.kt         # CRM, биллинг, акты, Free-Busy, конфликты
│   └── DateUtils.kt             # Работа с датами и часовыми поясами
├── notifications/
│   ├── ReminderScheduler.kt     # Точные будильники AlarmManager
│   ├── ReminderReceiver.kt      # Доставка уведомлений и Snooze 10 мин
│   └── BootReceiver.kt          # Восстановление после перезагрузки
├── widget/
│   ├── WidgetSnapshotStore.kt   # Безопасный снимок событий для виджета
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (список событий)
└── ui/                          # Экраны Jetpack Compose и темы
```

### Лицензия
Проект передан в общественное достояние под лицензией **[The UNLICENSE](LICENSE)**.

---

<a name="english"></a>
## 🇬🇧 English

**Busya Business Calendar** is a native Android application built with **Kotlin (Jetpack Compose / Material 3)** — an autonomous business calendar featuring **Zero-Knowledge end-to-end encryption (E2EE)**, reliable exact system reminders, and a resizable home screen widget.

### Key Features
- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — all events, tasks, clients, and billing records are encrypted locally on the device. The `busya-cal-e2ee-v2` (`.bcal`) envelope format is 100% compatible with the standalone web version.
- **Hidden Vault ("plausible deniability")** — second independent password to hide/unhide secret calendars.
- **Read-Only Guest Export (`.bcal-ro`)** — share calendars read-only while automatically masking private event titles.
- **Reliable Exact Notifications (`AlarmManager`)** — `setExactAndAllowWhileIdle()`, `IMPORTANCE_HIGH` channel with sound, vibration, lockscreen visibility, **Snooze 10 min** action, `BootReceiver` restoration after reboot/time-change, and Android 13+ `POST_NOTIFICATIONS` permission flow. Hidden calendars never leak to notifications.
- **Home Screen Widget (`4×2`, resizable)** — gold-on-black widget displaying upcoming events for the next 7 days, **`+ Новое`** quick-add shortcut, **`⟳`** refresh button, and privacy controls (mask private events, exclude hidden calendars).
- **5 Calendar Views**: Month, Week, Day (with optional second timezone), Agenda, Year Heatmap + KPI strip.
- **Natural Language Quick-Add (Russian)**: parses relative dates, weekdays, `dd.MM`, times, durations, and `#tags`.
- **Recurrence (RRULE)**: daily, weekdays, custom weekly days, monthly, yearly, `COUNT`/`UNTIL`, and `exdates`.
- **Business & Productivity Suite**: To-Do tasks with one-tap scheduling, persistent work time tracker, CRM clients, billing & timesheets, **CSV (Excel)** and printable **HTML Invoice** export, **Free-Busy** slot finder, analytics donut chart, meeting room/resource conflict detection, MoM template, and Markdown checklists.
- **E2EE Cloud Sync**: **GitHub REST API** (including files > 1 MB via Git Blobs API) and **WebDAV**, connection code copy/paste, and network diagnostics.
- **Import / Export**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 Themes**: Gold (default), Dark, AMOLED, Light + 7 accent colors.

### Install APK
1. Download **`BusyaCalendar-debug.apk`** from [Releases](../../releases/latest).
2. Open the APK on Android 8.0+ (API 26+) and confirm installation.
3. Grant notification (and optionally exact alarm) permissions in **Settings → General**.
4. Long-press your home screen → **Widgets → Busya Calendar**.

### Build from Source
```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Open in Android Studio (JDK 17, Android SDK 34) and run:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

### License
Released into the public domain under **[The UNLICENSE](LICENSE)**.
