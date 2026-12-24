<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · **🇸🇰 Slovenčina** · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** je natívna Android aplikácia postavená na **Kotline (Jetpack Compose / Material 3)** — autonómny firemný kalendár s **Zero-Knowledge koncovým šifrovaním (E2EE)**, spoľahlivými presnými systémovými upozorneniami a prispôsobiteľným widgetom na domovskú obrazovku.

## Kľúčové funkcie

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — všetky udalosti, úlohy, klienti a fakturácia sa šifrujú priamo v zariadení. Formát kontajnera `busya-cal-e2ee-v2` (`.bcal`) je 100 % kompatibilný so samostatnou webovou verziou.
- **Skrytý trezor („dvojité dno“)** — druhé nezávislé heslo na skrytie tajných kalendárov.
- **Hosťovský balík len na čítanie (`.bcal-ro`)** — zdieľanie kalendára len na čítanie s automatickým maskovaním názvov súkromných udalostí.
- **Spoľahlivé presné upozornenia (`AlarmManager`)** — `setExactAndAllowWhileIdle()`, kanál `IMPORTANCE_HIGH`, zvuk, vibrácie, tlačidlo **„Odložiť o 10 min“ (Snooze)**, obnova po reštarte (`BootReceiver`) a povolenie `POST_NOTIFICATIONS` (Android 13+). Skryté kalendáre sa nikdy nedostanú do upozornení.
- **Widget na domovskú obrazovku (`4×2`, prispôsobiteľná veľkosť)** — čierno-zlatý widget s posúvateľným zoznamom udalostí na najbližších 7 dní, tlačidlami **`+ Новое`** (rýchle zadanie frázou) a **`⟳`** (obnoviť) a nastaveniami súkromia (maskovanie súkromných udalostí, vylúčenie skrytých kalendárov).
- **5 zobrazení kalendára**: Mesiac, Týždeň, Deň (s voliteľným druhým časovým pásmom), Agenda, Ročná tepelná mapa + KPI panel.
- **Rýchle zadávanie v ruštine**: rozpoznáva relatívne dátumy, dni v týždni, `dd.MM`, čas, trvanie a `#značky`.
- **Opakovanie (RRULE)**: denne, pracovné dni, vybrané dni v týždni, mesačne, ročne, `COUNT`/`UNTIL` a výnimky (`exdates`).
- **Podnikanie a produktivita**:
  - úlohy (To-Do) s prevodom na udalosti v kalendári;
  - živý sledovač času (zachováva sa po reštarte aplikácie);
  - CRM klienti, fakturácia, export **CSV (Excel)** a generátor **HTML faktúr** pre tlač;
  - hľadanie voľných okien (**Free-Busy**) s rezervami;
  - analytika času a vyťaženia s grafom;
  - zdroje / zasadacie miestnosti s kontrolou konfliktov;
  - zápisnica zo stretnutia (MoM), Markdown kontrolný zoznam a prevod na úlohy.
- **E2EE cloudová synchronizácia**: **GitHub REST API** (vrátane súborov > 1 MB cez Git Blobs API) a **WebDAV** (Nextcloud, Disroot, Yandex), kód pripojenia a diagnostika siete.
- **Import a export**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 motívy**: Zlatý (predvolený), Tmavý, AMOLED, Svetlý + 7 akcentových farieb.

## Inštalácia APK

1. Stiahnite **`BusyaCalendar-debug.apk`** z časti [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest).
2. Otvorte súbor v systéme Android 8.0+ (API 26+) a potvrďte inštaláciu.
3. V časti **Nastavenia → Všeobecné** povoľte upozornenia (a voliteľne presné budíky).
4. Podržte domovskú obrazovku → **Widgety → Busya Calendar**.

## Zostavenie zo zdrojového kódu

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Otvorte v Android Studio (JDK 17, Android SDK 34) a spustite:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Štruktúra projektu

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Inicializácia kanála upozornení
├── MainActivity.kt              # Compose UI, povolenia, SAF import/export
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Dátové modely a serializácia org.json
├── data/
│   ├── VaultStore.kt            # Lokálny trezor a zlučovanie LWW
│   ├── RecurrenceEngine.kt      # Rozvinutie opakovaní (bezpečné pre DST)
│   ├── QuickAddParser.kt        # Ruský analyzátor rýchleho zadania
│   ├── IcsCodec.kt              # Import/export RFC 5545 (.ics)
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) a WebDAV
│   ├── BusinessLogic.kt         # CRM, fakturácia, Free-Busy, konflikty
│   └── DateUtils.kt             # Nástroje dátumov a časových pásiem
├── notifications/
│   ├── ReminderScheduler.kt     # Presné budíky AlarmManager
│   ├── ReminderReceiver.kt      # Doručovanie upozornení a odloženie 10 min
│   └── BootReceiver.kt          # Obnova po reštarte
├── widget/
│   ├── WidgetSnapshotStore.kt   # Bezpečná snímka udalostí pre widget
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (zoznam udalostí)
└── ui/                          # Obrazovky Jetpack Compose a motívy
```

## Licencia

Zverejnené vo verejnej doméne pod **[The UNLICENSE](../../LICENSE)**.
