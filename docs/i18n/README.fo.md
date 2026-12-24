<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · **🇫🇴 Føroyskt** · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** er ein upprunalig Android-app, bygd við **Kotlin (Jetpack Compose / Material 3)** — ein sjálvstøðugur vinnukalendari við **Zero-Knowledge enda-til-enda brongling (E2EE)**, álítandi neyvum kervisfráboðanum og einum smáforriti (widget) til heimaskíggjan.

## Høvuðseginleikar

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — øll tiltøk, uppgávur, viðskiftafólk og rokningardáta verða bronglað beinleiðis á tólinum. Boksformat `busya-cal-e2ee-v2` (`.bcal`) er fult samrømiligt við sjálvstøðugu vevútgávuna.
- **Fjald goymsla ("trúverdug avsannan")** — annað óheft loyniorð til at fjala ella vísa loyniligar kalendarar.
- **Gestapakki bert til lesnaðar (`.bcal-ro`)** — deil kalendara bert til lesnaðar, meðan yvirskriftir á privatum tiltøkum sjálvvirkandi verða fjaldar.
- **Álítandi kervisfráboðanir (`AlarmManager`)** — neyv vekjaraúr `setExactAndAllowWhileIdle()`, rás `IMPORTANCE_HIGH`, ljóð, risting, sjónleiki á læsiskíggja, knøttur **«Útset 10 min» (Snooze)**, sjálvvirkandi endurreising eftir endurbyrjan (`BootReceiver`), og `POST_NOTIFICATIONS`-loyvisgongd (Android 13+). Fjaldir kalendarar koma ongantíð fram í fráboðanum.
- **Heimaskíggja-widget (`4×2`, støddin kann broytast)** — gull á svørtum widget við rullulista yvir komandi tiltøk næstu 7 dagarnar, knøttunum **`+ Новое`** (skjót innseting við setningi) og **`⟳`** (dagføring), og privatlívssetingum (dylja privat tiltøk, fullkomiliga útiloka fjaldar kalendarar).
- **5 kalendaravísingar**: Mánaður, Vika, Dagur (við stuðli til aðra tíðarøki), Dagskrá, Ár (hitakort yvir arbeiðsbyrðu) + KPI-yvirlit.
- **Skjót innseting á nátúrligum máli (russiskt)**: kennir aftur lutfalsligar dagfestingar (`сегодня`, `завтра`, `послезавтра`), vikudagar (`пн..вс`), dagfestingar (`25.12`), klokkutíð (`в 15:30`), longd (`на 1.5ч`, `на 45м`), og `#merki`.
- **Endurtøkur (RRULE)** — dagliga, gerandisdagar, ávísar vikudagar, mánaðarliga, árliga, `COUNT`/`UNTIL`, og undantøk fyri einstakar dagar (`exdates`).
- **Vinna og produktivitetur**:
  - uppgávur (To-Do) við umgering til kalendaratiltøk við einum trýsti;
  - livandi tíðarsporari (verður varðveittur, tá appin verður endurbyrjað);
  - CRM-viðskiftafólk, rokningar og tíðarskráir, útflutningur til **CSV (Excel)** og **HTML-rokning/yvirlit**, ið kann prentast;
  - leiting eftir tøkum tíðum (**Free-Busy**) við trygdarmargum;
  - tíðar- og arbeiðsbyrðugreining við mynd;
  - tilfeingi / fundarhøli við ósemjukannning;
  - fundarfrásøgn (MoM), Markdown-kekklisti og umgering av punktum til uppgávur.
- **E2EE-skýsamstilling**: **GitHub REST API** (íroknað fílur > 1 MB gjøgnum Git Blobs API) og **WebDAV** (Nextcloud, Disroot, Yandex), sambandslykil til avriting/innseting og netgreining.
- **Innflutningur og útflutningur**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 tema**: Gull (sjálvsett), Myrkt, AMOLED, Ljóst + 7 serlitir.

## Legg inn lidnu APK-fíluna

1. Tak niður **`BusyaCalendar-debug.apk`** úr [Útgávum](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest).
2. Lat fíluna upp á Android 8.0+ (API 26+) og vátta innleggingina.
3. Í **Stillingar → Alment**, gev loyvi til fráboðanir (og um ynskiligt til neyv vekjaraúr).
4. Trýst og halt á heimaskíggjanum → **Widgets → Busya Calendar**.

## Bygg frá keldukodu

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Lat upp í Android Studio (JDK 17, Android SDK 34) og koyr:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Verkætlanarbygnaður

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Byrjan av fráboðanarrás
├── MainActivity.kt              # Compose UI, loyvi, SAF-innflutningur/útflutningur
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Dátumodell og org.json-serialisering
├── data/
│   ├── VaultStore.kt            # Staðbundin goymsla og LWW-samanlegging
│   ├── RecurrenceEngine.kt      # Útvíðkan av endurtøkum (DST-trygt)
│   ├── QuickAddParser.kt        # Russiskur skjótt-innsetingartulkari
│   ├── IcsCodec.kt              # RFC 5545 (.ics) innflutningur/útflutningur
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) og WebDAV
│   ├── BusinessLogic.kt         # CRM, rokningar, akt, Free-Busy, ósemjur
│   └── DateUtils.kt             # Arbeiði við dagfestingum og tíðarøkjum
├── notifications/
│   ├── ReminderScheduler.kt     # Neyv vekjaraúr við AlarmManager
│   ├── ReminderReceiver.kt      # Útbering av fráboðanum og útsetan 10 min (Snooze)
│   └── BootReceiver.kt          # Endurreising eftir endurbyrjan
├── widget/
│   ├── WidgetSnapshotStore.kt   # Trygdaravrit av tiltøkum til widget
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (listi yvir tiltøk)
└── ui/                          # Jetpack Compose-skíggjar og tema
```

## Loyvi

Verkætlanin er givin til almenna ogn undir **[The UNLICENSE](../../LICENSE)**.
