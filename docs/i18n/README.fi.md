<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · **🇫🇮 Suomi** · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** on **Kotlinilla (Jetpack Compose / Material 3)** rakennettu natiivi Android-sovellus — itsenäinen yrityskalenteri, jossa on **Zero-Knowledge-päästä-päähän-salaus (E2EE)**, luotettavat tarkat järjestelmäilmoitukset ja skaalattava aloitusnäytön widget.

## Tärkeimmät ominaisuudet

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — kaikki tapahtumat, tehtävät, asiakkaat ja laskutus salataan suoraan laitteella. Säilömuoto `busya-cal-e2ee-v2` (`.bcal`) on täysin yhteensopiva itsenäisen verkkoversion kanssa.
- **Piilotettu holvi (”kaksoispohja”)** — toinen erillinen salasana salaisten kalenterien piilottamiseen.
- **Vain luku -vieraspaketti (`.bcal-ro`)** — jaa kalenteri vain luku -muodossa peittäen yksityisten tapahtumien otsikot automaattisesti.
- **Luotettavat tarkat ilmoitukset (`AlarmManager`)** — `setExactAndAllowWhileIdle()`, `IMPORTANCE_HIGH`-kanava äänellä ja värinällä, **”Torkuta 10 min” (Snooze)** -painike, palautus uudelleenkäynnistyksen jälkeen (`BootReceiver`) sekä Android 13+ `POST_NOTIFICATIONS` -lupaprosessi. Piilotetut kalenterit eivät koskaan vuoda ilmoituksiin.
- **Aloitusnäytön widget (`4×2`, skaalattava)** — mustakultainen widget, jossa on vieritettävä lista seuraavan 7 päivän tapahtumista, **`+ Новое`** (pikasyöttö) ja **`⟳`** (päivitys) -painikkeet sekä tietosuoja-asetukset (yksityisten tapahtumien peittäminen, piilotettujen kalenterien täysi poissulkeminen).
- **5 kalenterinäkymää**: Kuukausi, Viikko, Päivä (valinnaisella toisella aikavyöhykkeellä), Esityslista, Vuoden lämpökartta + KPI-paneeli.
- **Luonnollisen kielen pikasyöttö (venäjä)**: tunnistaa suhteelliset päivät, viikonpäivät, päivämäärät (`dd.MM`), ajat, kestot ja `#tunnisteet`.
- **Toistot (RRULE)**: päivittäin, arkipäivinä, valittuina viikonpäivinä, kuukausittain, vuosittain, `COUNT`/`UNTIL` sekä poikkeuspäivät (`exdates`).
- **Liiketoiminta ja tuottavuus**:
  - To-Do-tehtävät yhden napautuksen kalenteriajoituksella;
  - pysyvä reaaliaikainen ajanseuranta;
  - CRM-asiakkaat, laskutus, **CSV (Excel)** -vienti ja tulostettava **HTML-laskugeneraattori**;
  - **Free-Busy**-vapaiden aikojen haku puskureilla;
  - ajan- ja kuormitusanalyysi donitsikaaviolla;
  - resurssit / neuvotteluhuoneet ristiriitatarkistuksella;
  - kokousmuistio (MoM), Markdown-tarkistuslistat ja kohtien muunnos tehtäviksi.
- **E2EE-pilvisynkronointi**: **GitHub REST API** (myös > 1 Mt tiedostot Git Blobs API:n kautta) ja **WebDAV** (Nextcloud, Disroot, Yandex), yhteyskoodi ja verkkodiagnostiikka.
- **Tuonti ja vienti**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 teemaa**: Kulta (oletus), Tumma, AMOLED, Vaalea + 7 korostusväriä.

## Asenna APK

1. Lataa **`BusyaCalendar-debug.apk`** osoitteesta [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest).
2. Avaa tiedosto Android 8.0+ (API 26+) -laitteella ja vahvista asennus.
3. Myönnä ilmoituslupa (ja halutessasi tarkkojen hälytysten lupa) kohdasta **Asetukset → Yleiset**.
4. Paina aloitusnäyttöä pitkään → **Widgetit → Busya Calendar**.

## Kääntäminen lähdekoodista

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Avaa Android Studiossa (JDK 17, Android SDK 34) ja suorita:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Projektin rakenne

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Ilmoituskanavan alustus
├── MainActivity.kt              # Compose UI, luvat, SAF tuonti/vienti
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Tietomallit ja org.json-serialisointi
├── data/
│   ├── VaultStore.kt            # Paikallinen holvi ja LWW-yhdistäminen
│   ├── RecurrenceEngine.kt      # DST-turvallinen toistojen laajennus
│   ├── QuickAddParser.kt        # Venäjänkielinen pikasyöttöjäsennin
│   ├── IcsCodec.kt              # RFC 5545 (.ics) tuonti/vienti
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) ja WebDAV
│   ├── BusinessLogic.kt         # CRM, laskutus, Free-Busy, ristiriidat
│   └── DateUtils.kt             # Päivämäärä- ja aikavyöhykeapuvälineet
├── notifications/
│   ├── ReminderScheduler.kt     # Tarkat AlarmManager-hälytykset
│   ├── ReminderReceiver.kt      # Ilmoitusten toimitus ja Snooze 10 min
│   └── BootReceiver.kt          # Palautus uudelleenkäynnistyksen jälkeen
├── widget/
│   ├── WidgetSnapshotStore.kt   # Turvallinen tapahtumatilannekuva widgetille
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (tapahtumalista)
└── ui/                          # Jetpack Compose -näytöt ja teemat
```

## Lisenssi

Julkaistu julkiseen käyttöön lisenssillä **[The UNLICENSE](../../LICENSE)**.
