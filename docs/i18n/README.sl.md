<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · **🇸🇮 Slovenščina** · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** je domorodna aplikacija za Android, izdelana v **Kotlinu (Jetpack Compose / Material 3)** — samostojni poslovni koledar s **šifriranjem od konca do konca brez znanja (Zero-Knowledge E2EE)**, zanesljivimi natančnimi sistemskimi obvestili in prilagodljivim gradnikom za začetni zaslon.

## Ključne funkcije

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — vsi dogodki, opravila, stranke in zapisi obračunov so šifrirani neposredno v napravi. Format vsebnika `busya-cal-e2ee-v2` (`.bcal`) je popolnoma združljiv s samostojno spletno različico.
- **Skriti trezor (»dvojno dno«)** — drugo neodvisno geslo za skrivanje tajnih koledarjev.
- **Paket za goste `.bcal-ro`** — skupna raba koledarja samo za branje s samodejnim prikrivanjem naslovov zasebnih dogodkov.
- **Zanesljiva sistemska obvestila (`AlarmManager`)** — natančne budilke `setExactAndAllowWhileIdle()`, kanal `IMPORTANCE_HIGH`, zvok, vibriranje, gumb **»Odloži za 10 min« (Snooze)**, samodejna obnovitev po ponovnem zagonu (`BootReceiver`), zahteva za dovoljenje `POST_NOTIFICATIONS` (Android 13+). Skriti koledarji se nikoli ne prikažejo v obvestilih.
- **Gradnik za začetni zaslon (`4×2`, nastavljiva velikost)** — temno-zlati gradnik z drsnim seznamom prihajajočih dogodkov za naslednjih 7 dni, gumboma **`+ Новое`** (hitri vnos s frazo) in **`⟳`** (osveži) ter nastavitvami zasebnosti (prikrivanje zasebnih dogodkov, popolna izključitev skritih koledarjev).
- **5 pogledov koledarja**: Mesec, Teden, Dan (s podporo za drugi časovni pas), Dnevni red, Leto (toplotni zemljevid obremenitve) + plošča KPI.
- **Hitri vnos v ruščini**: prepozna `сегодня`, `завтра`, `послезавтра`, dneve v tednu (`пн..вс`), datume (`25.12`), čas (`в 15:30`), trajanje (`на 1.5ч`, `на 45м`) in `#oznake`.
- **Ponovitve (RRULE)** — dnevno, ob delavnikih, ob izbranih dnevih v tednu, mesečno, letno, `COUNT`/`UNTIL`, izključevanje posameznih dni (`exdates`).
- **Poslovanje in produktivnost**:
  - opravila (To-Do) s pretvorbo v dogodke v koledarju;
  - merilnik delovnega časa v živo (ohrani se ob ponovnem zagonu aplikacije);
  - stranke CRM, obračunavanje, izvoz **CSV (Excel)** in generator **HTML-računov/obračunov**;
  - iskalnik prostih terminov (**Free-Busy**) z varnostnimi premori;
  - analitika časa in obremenitve s tortnim grafikonom;
  - viri / sejne sobe s preverjanjem sporov;
  - zapisnik sestanka (MoM), kontrolni seznam Markdown in pretvarjanje točk v opravila.
- **Oblačna sinhronizacija E2EE**: **GitHub REST API** (vključno z datotekami > 1 MB prek Git Blobs API) in **WebDAV** (Nextcloud, Disroot, Yandex), koda povezave in diagnostika omrežja.
- **Uvoz in izvoz**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 teme videza**: Zlata (privzeto), Temna, AMOLED, Svetla + 7 poudarjenih barv.

## Namestitev APK

1. Prenesite **`BusyaCalendar-debug.apk`** iz razdelka [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest).
2. Odprite datoteko v sistemu Android 8.0+ (API 26+) in potrdite namestitev.
3. V razdelku **Nastavitve → Splošno** podelite dovoljenje za obvestila (in po želji za natančne alarme).
4. Na začetnem zaslonu izberite **Gradniki → Busya Calendar**.

## Gradnja iz izvorne kode

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Odprite v Android Studio (JDK 17, Android SDK 34) in zaženite:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Struktura projekta

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Inicializacija kanala za obvestila
├── MainActivity.kt              # Compose UI, dovoljenja, uvoz/izvoz SAF
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Podatkovni modeli in serializacija org.json
├── data/
│   ├── VaultStore.kt            # Lokalni trezor in združevanje LWW
│   ├── RecurrenceEngine.kt      # Razvijanje ponovitev (DST-safe)
│   ├── QuickAddParser.kt        # Ruski razčlenjevalnik hitrega vnosa
│   ├── IcsCodec.kt              # Uvoz/izvoz RFC 5545 (.ics)
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) in WebDAV
│   ├── BusinessLogic.kt         # CRM, obračun, računi, Free-Busy, spori
│   └── DateUtils.kt             # Delo z datumi in časovnimi pasovi
├── notifications/
│   ├── ReminderScheduler.kt     # Natančne budilke AlarmManager
│   ├── ReminderReceiver.kt      # Dostava obvestil in dremež 10 min (Snooze)
│   └── BootReceiver.kt          # Obnovitev po ponovnem zagonu
├── widget/
│   ├── WidgetSnapshotStore.kt   # Varen posnetek dogodkov za gradnik
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (seznam dogodkov)
└── ui/                          # Zasloni Jetpack Compose in teme
```

## Licenca

Projekt je predan v javno last pod licenco **[The UNLICENSE](../../LICENSE)**.
