<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · **🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig** · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

'S e aplacaid Android tùsail a th' ann am **Busya Business Calendar**, air a togail le **Kotlin (Jetpack Compose / Material 3)** — mìosachan gnìomhachais neo-eisimeileach le **crioptachadh deireadh-gu-deireadh Zero-Knowledge (E2EE)**, fiosan siostam mionaideach, agus widget airson na sgrìn dachaigh.

## Prìomh fheartan

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — tha gach tachartas, gnìomh, neach-dèiligidh agus clàr bileachaidh air a chrioptachadh gu h-ionadail air an inneal. Tha cruth a' shoithich `busya-cal-e2ee-v2` (`.bcal`) gu tur co-chòrdail ris an dreach lìn neo-eisimeileach.
- **Rùm-tèarmainn falaichte ("àicheadh creidsinneach")** — dàrna facal-faire neo-eisimeileach airson mìosachain dhìomhair fhalach no a shealltainn.
- **Pasgan aoigh leughadh-a-mhàin (`.bcal-ro`)** — roinn mìosachan ann am modh leughadh-a-mhàin fhad 's a tha tiotalan thachartasan prìobhaideach gan falach gu fèin-ghluasadach.
- **Fiosan siostam earbsach (`AlarmManager`)** — innealan-rabhaidh mionaideach `setExactAndAllowWhileIdle()`, seanal `IMPORTANCE_HIGH`, fuaim, crith, faicsinneachd air sgrìn glasaidh, putan **«Cuir dàil 10 mion» (Snooze)**, ath-bheothachadh fèin-ghluasadach às dèidh ath-thòiseachadh (`BootReceiver`), agus iarrtas cead `POST_NOTIFICATIONS` (Android 13+). Cha nochd mìosachain fhalaichte ann am fiosan gu bràth.
- **Widget na sgrìn dachaigh (`4×2`, ath-mheudachail)** — widget òr air dubh le liosta sgrolaidh de na tachartasan a tha romhainn airson 7 latha, putanan **`+ Новое`** (cur-ris luath le abairt) agus **`⟳`** (ùrachadh), agus roghainnean prìobhaideachd (falach thachartasan prìobhaideach, a' fàgail a-mach mìosachain fhalaichte gu tur).
- **5 seallaidhean mìosachain**: Mìos, Seachdain, Latha (le taic do dhàrna roinn-ama), Clàr-gnothaich, Bliadhna (mapa-teas eallach obrach) + pannal KPI.
- **Cur-ris luath ann an cànan nàdarra (Ruisis)**: ag aithneachadh cinn-latha coimeasach (`сегодня`, `завтра`, `послезавтра`), làithean na seachdain (`пн..вс`), cinn-latha (`25.12`), àm (`в 15:30`), fad (`на 1.5ч`, `на 45м`), agus `#tagaichean`.
- **Ath-aithris (RRULE)** — gach latha, làithean-obrach, làithean sònraichte den t-seachdain, gach mìos, gach bliadhna, `COUNT`/`UNTIL`, agus a' fàgail a-mach làithean fa leth (`exdates`).
- **Gnìomhachas agus torachas**:
  - gnìomhan (To-Do) leis an tionndadh gu tachartasan mìosachain ann an aon suathadh;
  - tracaire ùine beò (air a shàbhaladh nuair a thèid an aplacaid ath-thòiseachadh);
  - luchd-dèiligidh CRM, bileachadh is duilleagan-ùine, às-phortadh **CSV (Excel)** agus gineadair **fàirdeal/aithris HTML** a ghabhas clò-bhualadh;
  - lorgaire ùine shaor (**Free-Busy**) le buifearan;
  - anailiseachd ùine is eallach obrach le cairt;
  - goireasan / seòmraichean coinneimh le sgrùdadh còmhstri;
  - geàrr-chunntas coinneimh (MoM), liosta-sgrùdaidh Markdown agus tionndadh nithean gu gnìomhan.
- **Sioncronachadh sgòth E2EE**: **GitHub REST API** (a' gabhail a-steach faidhlichean > 1 MB tro Git Blobs API) agus **WebDAV** (Nextcloud, Disroot, Yandex), còd ceangail, agus breithneachadh lìonra.
- **Ion-phortadh is às-phortadh**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 cuspairean**: Òr (roghainn bhunaiteach), Dorcha, AMOLED, Soilleir + 7 dathan stràc.

## Stàlaich an APK deiseil

1. Luchdaich a-nuas **`BusyaCalendar-debug.apk`** bhon earrann [Sgaoilidhean](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest).
2. Fosgail am faidhle air Android 8.0+ (API 26+) agus dearbhaich an stàladh.
3. Ann an **Roghainnean → Coitcheann**, thoir cead airson fiosan (agus airson innealan-rabhaidh mionaideach ma thogras tu).
4. Brùth is cum an sgrìn dachaigh → **Widgets → Busya Calendar**.

## Togail bhon chòd stòir

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Fosgail ann an Android Studio (JDK 17, Android SDK 34) agus ruith:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Structar a' phròiseict

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Tòiseachadh seanal nam fiosan
├── MainActivity.kt              # Compose UI, ceadan, ion-phortadh/às-phortadh SAF
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Modalan dàta agus sreathachadh org.json
├── data/
│   ├── VaultStore.kt            # Rùm-tèarmainn ionadail agus aonadh LWW
│   ├── RecurrenceEngine.kt      # Leudachadh ath-aithrisean (sàbhailte do DST)
│   ├── QuickAddParser.kt        # Pàrsair cur-ris luath Ruisis
│   ├── IcsCodec.kt              # Ion-phortadh/às-phortadh RFC 5545 (.ics)
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) agus WebDAV
│   ├── BusinessLogic.kt         # CRM, bileachadh, fàirdealan, Free-Busy, còmhstri
│   └── DateUtils.kt             # Obrachadh le cinn-latha agus roinnean-ama
├── notifications/
│   ├── ReminderScheduler.kt     # Innealan-rabhaidh mionaideach AlarmManager
│   ├── ReminderReceiver.kt      # Lìbhrigeadh fiosan agus dàil 10 mion (Snooze)
│   └── BootReceiver.kt          # Ath-bheothachadh às dèidh ath-thòiseachadh
├── widget/
│   ├── WidgetSnapshotStore.kt   # Dealbh sàbhailte de thachartasan airson a' widget
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (liosta thachartasan)
└── ui/                          # Sgrìnean Jetpack Compose agus cuspairean
```

## Ceadachas

Chaidh am pròiseact a leigeil ma sgaoil dhan raon phoblach fo **[The UNLICENSE](../../LICENSE)**.
