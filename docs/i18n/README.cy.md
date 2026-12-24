<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · **🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg** · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

Mae **Busya Business Calendar** yn ap Android brodorol a adeiladwyd â **Kotlin (Jetpack Compose / Material 3)** — calendr busnes annibynnol gydag **amgryptio diwedd-i-ddiwedd Zero-Knowledge (E2EE)**, hysbysiadau system manwl gywir, a theclyn (widget) ar gyfer y sgrin gartref.

## Prif nodweddion

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — caiff pob digwyddiad, tasg, cleient a chofnod bilio ei amgryptio'n lleol ar y ddyfais. Mae fformat y cynhwysydd `busya-cal-e2ee-v2` (`.bcal`) yn gwbl gydnaws â'r fersiwn we annibynnol.
- **Claddgell gudd ("ymwadu credadwy")** — ail gyfrinair annibynnol i guddio neu ddatguddio calendrau cyfrinachol.
- **Pecyn gwadd darllen-yn-unig (`.bcal-ro`)** — rhannu calendr mewn modd darllen-yn-unig tra'n cuddio teitlau digwyddiadau preifat yn awtomatig.
- **Hysbysiadau system dibynadwy (`AlarmManager`)** — larymau union `setExactAndAllowWhileIdle()`, sianel `IMPORTANCE_HIGH`, sain, dirgryniad, gwelededd ar y sgrin glo, botwm **«Gohirio 10 mun» (Snooze)**, adferiad awtomatig ar ôl ailgychwyn (`BootReceiver`), a llif caniatâd `POST_NOTIFICATIONS` (Android 13+). Nid yw calendrau cudd byth yn ymddangos mewn hysbysiadau.
- **Teclyn sgrin gartref (`4×2`, y gellir ei ailfeintio)** — teclyn aur ar ddu gyda rhestr sgroliadwy o'r digwyddiadau nesaf am 7 diwrnod, botymau **`+ Новое`** (ychwanegu cyflym trwy ymadrodd) a **`⟳`** (adnewyddu), a gosodiadau preifatrwydd (cuddio digwyddiadau preifat, eithrio calendrau cudd yn llwyr).
- **5 golwg calendr**: Mis, Wythnos, Diwrnod (gyda chefnogaeth ar gyfer ail gylchfa amser), Agenda, Blwyddyn (map gwres llwyth gwaith) + panel KPI.
- **Ychwanegu cyflym mewn iaith naturiol (Rwsieg)**: yn adnabod dyddiadau cymharol (`сегодня`, `завтра`, `послезавтра`), dyddiau'r wythnos (`пн..вс`), dyddiadau (`25.12`), amser (`в 15:30`), hyd (`на 1.5ч`, `на 45м`), a `#tagiau`.
- **Ailadroddiadau (RRULE)** — yn ddyddiol, ar ddiwrnodau gwaith, ar ddiwrnodau penodol o'r wythnos, yn fisol, yn flynyddol, `COUNT`/`UNTIL`, ac eithrio dyddiau unigol (`exdates`).
- **Busnes a chynhyrchiant**:
  - tasgau (To-Do) gyda throsi'n ddigwyddiadau calendr mewn un tap;
  - traciwr amser byw (yn cael ei gadw ar ôl ailgychwyn yr ap);
  - cleientiaid CRM, bilio a dalennau amser, allforio **CSV (Excel)** a generadur **anfoneb/datganiad HTML** argraffadwy;
  - chwiliwr slotiau rhydd (**Free-Busy**) gyda byfferau;
  - dadansoddeg amser a llwyth gwaith gyda siart;
  - adnoddau / ystafelloedd cyfarfod gyda gwirio gwrthdaro;
  - cofnodion cyfarfod (MoM), rhestr wirio Markdown a throsi eitemau yn dasgau.
- **Cydamseru cwmwl E2EE**: **GitHub REST API** (gan gynnwys ffeiliau > 1 MB drwy Git Blobs API) a **WebDAV** (Nextcloud, Disroot, Yandex), copïo/gludo cod cysylltiad, a diagnosteg rhwydwaith.
- **Mewnforio ac allforio**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 thema**: Aur (diofyn), Tywyll, AMOLED, Golau + 7 lliw acen.

## Gosod yr APK parod

1. Lawrlwythwch **`BusyaCalendar-debug.apk`** o'r adran [Datganiadau](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest).
2. Agorwch y ffeil ar Android 8.0+ (API 26+) a chadarnhewch y gosodiad.
3. Yn **Gosodiadau → Cyffredinol**, rhowch ganiatâd ar gyfer hysbysiadau (ac, os dymunwch, larymau union).
4. Pwyswch a daliwch y sgrin gartref → **Teclynnau → Busya Calendar**.

## Adeiladu o'r ffynhonnell

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Agorwch yn Android Studio (JDK 17, Android SDK 34) a rhedwch:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Strwythur y prosiect

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Cychwyn sianel hysbysiadau
├── MainActivity.kt              # Compose UI, caniatadau, mewnforio/allforio SAF
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Modelau data a chyfresoli org.json
├── data/
│   ├── VaultStore.kt            # Claddgell leol ac uno LWW
│   ├── RecurrenceEngine.kt      # Ehangu ailadroddiadau (diogel ar gyfer DST)
│   ├── QuickAddParser.kt        # Parsydd ychwanegu cyflym Rwsieg
│   ├── IcsCodec.kt              # Mewnforio/allforio RFC 5545 (.ics)
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) a WebDAV
│   ├── BusinessLogic.kt         # CRM, bilio, anfonebau, Free-Busy, gwrthdaro
│   └── DateUtils.kt             # Gweithio gyda dyddiadau a chylchfeydd amser
├── notifications/
│   ├── ReminderScheduler.kt     # Larymau union AlarmManager
│   ├── ReminderReceiver.kt      # Cyflwyno hysbysiadau a gohirio 10 mun (Snooze)
│   └── BootReceiver.kt          # Adfer ar ôl ailgychwyn
├── widget/
│   ├── WidgetSnapshotStore.kt   # Ciplun diogel o ddigwyddiadau ar gyfer y teclyn
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (rhestr digwyddiadau)
└── ui/                          # Sgriniau Jetpack Compose a themâu
```

## Trwydded

Rhyddhawyd y prosiect i'r parth cyhoeddus o dan **[The UNLICENSE](../../LICENSE)**.
