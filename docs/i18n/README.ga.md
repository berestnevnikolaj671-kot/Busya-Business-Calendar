<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · **🇮🇪 Gaeilge** · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

Is aip dhúchasach Android í **Busya Business Calendar**, atá tógtha le **Kotlin (Jetpack Compose / Material 3)** — féilire gnó neamhspleách le **criptiú ó cheann go ceann Zero-Knowledge (E2EE)**, meabhrúcháin chórais chruinne, agus giuirléid don scáileán baile.

## Príomhghnéithe

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — criptítear gach imeacht, tasc, cliant agus taifead billeála go háitiúil ar an ngléas. Tá formáid an choimeádáin `busya-cal-e2ee-v2` (`.bcal`) comhoiriúnach go hiomlán leis an leagan gréasáin neamhspleách.
- **Cruinneachán ceilte ("séanadh inchreidte")** — an dara pasfhocal neamhspleách chun féilirí rúnda a cheilt nó a nochtadh.
- **Pacáiste aoi inléite amháin (`.bcal-ro`)** — roinn féilire inléite amháin agus teidil imeachtaí príobháideacha á gceilt go huathoibríoch.
- **Fógraí córais iontaofa (`AlarmManager`)** — aláraim chruinne `setExactAndAllowWhileIdle()`, cainéal `IMPORTANCE_HIGH`, fuaim, creathadh, infheictheacht ar an scáileán glasála, cnaipe **«Cuir ar athló 10 nóim» (Snooze)**, athbhunú uathoibríoch tar éis atosú (`BootReceiver`), agus sreabhadh ceada `POST_NOTIFICATIONS` (Android 13+). Ní fheictear féilirí ceilte in fhógraí riamh.
- **Giuirléid don scáileán baile (`4×2`, inathraithe méide)** — giuirléid óir ar dhubh le liosta scrollála d'imeachtaí atá le teacht sna 7 lá atá romhainn, cnaipí **`+ Новое`** (cuir leis go tapa le frása) agus **`⟳`** (athnuachan), agus socruithe príobháideachais (imeachtaí príobháideacha a cheilt, féilirí ceilte a fhágáil amach go hiomlán).
- **5 amharc féilire**: Mí, Seachtain, Lá (le tacaíocht don dara crios ama), Clár oibre, Bliain (léarscáil teasa ualaigh oibre) + painéal KPI.
- **Cuir leis go tapa i dteanga nádúrtha (Rúisis)**: aithníonn dátaí coibhneasta (`сегодня`, `завтра`, `послезавтра`), laethanta na seachtaine (`пн..вс`), dátaí (`25.12`), am (`в 15:30`), fad (`на 1.5ч`, `на 45м`), agus `#clibeanna`.
- **Athfhillteachas (RRULE)** — go laethúil, laethanta oibre, laethanta sonracha den tseachtain, go míosúil, go bliantúil, `COUNT`/`UNTIL`, agus laethanta aonair a eisiamh (`exdates`).
- **Gnó agus táirgiúlacht**:
  - tascanna (To-Do) ar féidir a thiontú ina n-imeachtaí féilire le sconna amháin;
  - lorgaire ama beo (sábháiltear é nuair a atosaítear an aip);
  - cliaint CRM, billeáil agus bileoga ama, easpórtáil **CSV (Excel)** agus gineadóir **sonraisc/ráitis HTML** inphriontáilte;
  - cuardach sliotán saor (**Free-Busy**) le maoláin;
  - anailísíocht ama agus ualaigh oibre le cairt;
  - acmhainní / seomraí cruinnithe le seiceáil coinbhleachtaí;
  - miontuairiscí cruinnithe (MoM), seicliosta Markdown agus míreanna a thiontú ina dtascanna.
- **Sioncronú néil E2EE**: **GitHub REST API** (lena n-áirítear comhaid > 1 MB trí Git Blobs API) agus **WebDAV** (Nextcloud, Disroot, Yandex), cód ceangail cóipeáil/greamaigh, agus diagnóisic líonra.
- **Iompórtáil agus easpórtáil**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 théama**: Ór (réamhshocrú), Dorcha, AMOLED, Geal + 7 ndath aicinn.

## Suiteáil an APK réidh

1. Íoslódáil **`BusyaCalendar-debug.apk`** ón rannán [Eisiúintí](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest).
2. Oscail an comhad ar Android 8.0+ (API 26+) agus deimhnigh an tsuiteáil.
3. I **Socruithe → Ginearálta**, tabhair cead d'fhógraí (agus d'aláraim chruinne más mian leat).
4. Brúigh go fada ar an scáileán baile → **Giuirléidí → Busya Calendar**.

## Tógáil ón gcód foinseach

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Oscail in Android Studio (JDK 17, Android SDK 34) agus rith:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Struchtúr an tionscadail

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Túsú an chainéil fógraí
├── MainActivity.kt              # Compose UI, ceadanna, iompórtáil/easpórtáil SAF
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Samhlacha sonraí agus srathú org.json
├── data/
│   ├── VaultStore.kt            # Cruinneachán áitiúil agus cumasc LWW
│   ├── RecurrenceEngine.kt      # Leathnú athfhillteachais (sábháilte do DST)
│   ├── QuickAddParser.kt        # Parsálaí cuir leis go tapa Rúisise
│   ├── IcsCodec.kt              # Iompórtáil/easpórtáil RFC 5545 (.ics)
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) agus WebDAV
│   ├── BusinessLogic.kt         # CRM, billeáil, sonraisc, Free-Busy, coinbhleachtaí
│   └── DateUtils.kt             # Oibriú le dátaí agus criosanna ama
├── notifications/
│   ├── ReminderScheduler.kt     # Aláraim chruinne AlarmManager
│   ├── ReminderReceiver.kt      # Seachadadh fógraí agus cur ar athló 10 nóim (Snooze)
│   └── BootReceiver.kt          # Athbhunú tar éis atosú
├── widget/
│   ├── WidgetSnapshotStore.kt   # Meandarchóip shábháilte imeachtaí don ghiuirléid
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (liosta imeachtaí)
└── ui/                          # Scáileáin Jetpack Compose agus téamaí
```

## Ceadúnas

Eisíodh an tionscadal isteach san fhearann poiblí faoi **[The UNLICENSE](../../LICENSE)**.
