<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · **🇸🇪 Svenska** · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** är en nativ Android-app byggd i **Kotlin (Jetpack Compose / Material 3)** — en fristående företagskalender med **Zero-Knowledge totalsträckskryptering (E2EE)**, pålitliga exakta systemaviseringar och en skalbar hemskärmswidget.

## Huvudfunktioner

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — alla händelser, uppgifter, kunder och fakturor krypteras lokalt på enheten. Behållarformatet `busya-cal-e2ee-v2` (`.bcal`) är 100 % kompatibelt med den fristående webbversionen.
- **Dolt valv (”dubbelbotten”)** — ett andra oberoende lösenord för att dölja hemliga kalendrar.
- **Skrivskyddat gästpaket (`.bcal-ro`)** — dela kalendrar skrivskyddat medan titlar på privata händelser döljs automatiskt.
- **Pålitliga exakta aviseringar (`AlarmManager`)** — `setExactAndAllowWhileIdle()`, kanalen `IMPORTANCE_HIGH`, ljud, vibration, knappen **”Snooze 10 min”**, återställning efter omstart (`BootReceiver`) och behörighetsflöde för `POST_NOTIFICATIONS` (Android 13+). Dolda kalendrar läcker aldrig till aviseringar.
- **Hemskärmswidget (`4×2`, skalbar)** — svart-guldfärgad widget med rullbar lista över de kommande 7 dagarna, knapparna **`+ Новое`** (snabbinmatning) och **`⟳`** (uppdatera) samt integritetskontroller (maskera privata händelser, exkludera dolda kalendrar).
- **5 kalendervyer**: Månad, Vecka, Dag (med valfri andra tidszon), Agenda, Årsvärmekarta + KPI-panel.
- **Snabbinmatning på naturligt språk (ryska)**: känner igen relativa datum, veckodagar, `dd.MM`, tider, varaktigheter och `#taggar`.
- **Upprepningar (RRULE)**: dagligen, vardagar, valda veckodagar, månadsvis, årligen, `COUNT`/`UNTIL` och undantagsdatum (`exdates`).
- **Affärer och produktivitet**:
  - To-Do-uppgifter som enkelt schemaläggs som kalenderhändelser;
  - realtidsspårare för arbetstid (bevaras vid omstart av appen);
  - CRM-kunder, fakturering, **CSV (Excel)**-export och utskrivbar **HTML-fakturagenerator**;
  - **Free-Busy**-sökning efter lediga luckor med buffertar;
  - tids- och belastningsanalys med ringdiagram;
  - resurser / mötesrum med konfliktkontroll;
  - mötesprotokoll (MoM), Markdown-checklistor och konvertering till uppgifter.
- **E2EE-molnsynkronisering**: **GitHub REST API** (inklusive filer > 1 MB via Git Blobs API) och **WebDAV** (Nextcloud, Disroot, Yandex), anslutningskod och nätverksdiagnostik.
- **Import och export**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 teman**: Guld (standard), Mörkt, AMOLED, Ljust + 7 accentfärger.

## Installera APK

1. Ladda ner **`BusyaCalendar-debug.apk`** från [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest).
2. Öppna filen på Android 8.0+ (API 26+) och bekräfta installationen.
3. Ge behörighet för aviseringar (och valfritt exakta alarm) i **Inställningar → Allmänt**.
4. Håll ned på hemskärmen → **Widgetar → Busya Calendar**.

## Bygg från källkod

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Öppna i Android Studio (JDK 17, Android SDK 34) och kör:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Projektstruktur

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Initiering av aviseringskanal
├── MainActivity.kt              # Compose UI, behörigheter, SAF import/export
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Datamodeller och org.json-serialisering
├── data/
│   ├── VaultStore.kt            # Lokalt valv och LWW-sammanslagning
│   ├── RecurrenceEngine.kt      # DST-säker upprepningsberäkning
│   ├── QuickAddParser.kt        # Rysk snabbinmatningsparser
│   ├── IcsCodec.kt              # RFC 5545 (.ics) import/export
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) och WebDAV
│   ├── BusinessLogic.kt         # CRM, fakturering, Free-Busy, konflikter
│   └── DateUtils.kt             # Datum- och tidszonsverktyg
├── notifications/
│   ├── ReminderScheduler.kt     # Exakta AlarmManager-alarm
│   ├── ReminderReceiver.kt      # Aviseringsleverans och Snooze 10 min
│   └── BootReceiver.kt          # Återställning efter omstart
├── widget/
│   ├── WidgetSnapshotStore.kt   # Säker händelseögonblicksbild för widgeten
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (händelselista)
└── ui/                          # Jetpack Compose-skärmar och teman
```

## Licens

Släppt i public domain under **[The UNLICENSE](../../LICENSE)**.
