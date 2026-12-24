<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · **🇬🇧 English** · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** is a native Android application built with **Kotlin (Jetpack Compose / Material 3)** — an autonomous business calendar featuring **Zero-Knowledge end-to-end encryption (E2EE)**, reliable exact system reminders, and a resizable home screen widget.

## Key Features

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — all events, tasks, clients, and billing records are encrypted locally on the device. The `busya-cal-e2ee-v2` (`.bcal`) envelope format is 100% compatible with the standalone web version.
- **Hidden Vault ("plausible deniability")** — second independent password to hide/unhide secret calendars.
- **Read-Only Guest Export (`.bcal-ro`)** — share calendars read-only while automatically masking private event titles.
- **Reliable Exact Notifications (`AlarmManager`)** — `setExactAndAllowWhileIdle()`, `IMPORTANCE_HIGH` channel with sound, vibration, lockscreen visibility, **Snooze 10 min** action, `BootReceiver` restoration after reboot/time-change, and Android 13+ `POST_NOTIFICATIONS` permission flow. Hidden calendars never leak to notifications.
- **Home Screen Widget (`4×2`, resizable)** — gold-on-black widget displaying upcoming events for the next 7 days, **`+ Новое`** quick-add shortcut, **`⟳`** refresh button, and privacy controls (mask private events, exclude hidden calendars).
- **5 Calendar Views**: Month, Week, Day (with optional second timezone), Agenda, Year Heatmap + KPI strip.
- **Natural Language Quick-Add (Russian)**: parses relative dates, weekdays, `dd.MM`, times, durations, and `#tags`.
- **Recurrence (RRULE)**: daily, weekdays, custom weekly days, monthly, yearly, `COUNT`/`UNTIL`, and `exdates`.
- **Business & Productivity Suite**:
  - To-Do tasks with one-tap scheduling into calendar events;
  - live work time tracker (persisted across app restarts);
  - CRM clients, billing & timesheets, **CSV (Excel)** export, and printable **HTML Invoice** generator;
  - **Free-Busy** slot finder with buffers;
  - time and workload analytics with donut chart;
  - meeting rooms/resources with conflict detection;
  - meeting minutes (MoM) template, Markdown checklists, and item-to-task conversion.
- **E2EE Cloud Sync**: **GitHub REST API** (including files > 1 MB via Git Blobs API) and **WebDAV** (Nextcloud, Disroot, Yandex), connection code copy/paste, and network diagnostics.
- **Import / Export**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 Themes**: Gold (default), Dark, AMOLED, Light + 7 accent colors.

## Install APK

1. Download **`BusyaCalendar-debug.apk`** from [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest).
2. Open the APK on Android 8.0+ (API 26+) and confirm installation.
3. Grant notification (and optionally exact alarm) permissions in **Settings → General**.
4. Long-press your home screen → **Widgets → Busya Calendar**.

## Build from Source

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Open in Android Studio (JDK 17, Android SDK 34) and run:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Project Structure

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Notification channel initialization
├── MainActivity.kt              # Compose UI, permissions, SAF import/export
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Data models and org.json serialization
├── data/
│   ├── VaultStore.kt            # Local vault and LWW merge
│   ├── RecurrenceEngine.kt      # DST-safe recurrence expansion
│   ├── QuickAddParser.kt        # Russian natural language quick-add parser
│   ├── IcsCodec.kt              # RFC 5545 (.ics) import/export
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) and WebDAV
│   ├── BusinessLogic.kt         # CRM, billing, invoices, Free-Busy, conflicts
│   └── DateUtils.kt             # Date and timezone utilities
├── notifications/
│   ├── ReminderScheduler.kt     # Exact AlarmManager alarms
│   ├── ReminderReceiver.kt      # Notification delivery and Snooze 10 min
│   └── BootReceiver.kt          # Reschedule after reboot
├── widget/
│   ├── WidgetSnapshotStore.kt   # Safe event snapshot for the widget
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (event list)
└── ui/                          # Jetpack Compose screens and themes
```

## License

Released into the public domain under **[The UNLICENSE](../../LICENSE)**.
