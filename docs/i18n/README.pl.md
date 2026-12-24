<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · **🇵🇱 Polski** · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** to natywna aplikacja Android zbudowana w **Kotlinie (Jetpack Compose / Material 3)** — autonomiczny kalendarz biznesowy z **szyfrowaniem end-to-end Zero-Knowledge (E2EE)**, niezawodnymi dokładnymi powiadomieniami systemowymi i skalowalnym widżetem na ekran główny.

## Najważniejsze funkcje

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — wszystkie wydarzenia, zadania, klienci i rozliczenia są szyfrowane lokalnie na urządzeniu. Format kontenera `busya-cal-e2ee-v2` (`.bcal`) jest w 100% zgodny z samodzielną wersją webową.
- **Ukryty sejf („podwójne dno”)** — drugie niezależne hasło do ukrywania tajnych kalendarzy.
- **Pakiet gościa tylko do odczytu (`.bcal-ro`)** — udostępniaj kalendarz tylko do odczytu z automatycznym maskowaniem tytułów prywatnych wydarzeń.
- **Niezawodne dokładne powiadomienia (`AlarmManager`)** — `setExactAndAllowWhileIdle()`, kanał `IMPORTANCE_HIGH`, dźwięk, wibracja, przycisk **„Drzemka 10 min” (Snooze)**, przywracanie po restarcie (`BootReceiver`) oraz uprawnienie `POST_NOTIFICATIONS` (Android 13+). Ukryte kalendarze nigdy nie trafiają do powiadomień.
- **Widżet ekranu głównego (`4×2`, skalowalny)** — czarno-złoty widżet z przewijaną listą wydarzeń na najbliższe 7 dni, przyciskami **`+ Новое`** (szybkie dodawanie frazą) i **`⟳`** (odświeżanie) oraz opcjami prywatności (maskowanie prywatnych wydarzeń, wykluczanie ukrytych kalendarzy).
- **5 widoków kalendarza**: Miesiąc, Tydzień, Dzień (z opcjonalną drugą strefą czasową), Agenda, Mapa cieplna roku + panel KPI.
- **Szybkie wprowadzanie w języku naturalnym (rosyjskim)**: rozpoznaje daty względne, dni tygodnia, `dd.MM`, godziny, czas trwania oraz `#tagi`.
- **Powtarzalność (RRULE)**: codziennie, w dni robocze, w wybrane dni tygodnia, co miesiąc, co rok, `COUNT`/`UNTIL` oraz wyjątki (`exdates`).
- **Biznes i produktywność**:
  - zadania (To-Do) z łatwym planowaniem w kalendarzu;
  - rejestrator czasu pracy na żywo (zachowywany po restarcie aplikacji);
  - klienci CRM, rozliczenia, eksport **CSV (Excel)** oraz generator **faktur HTML** do druku;
  - wyszukiwarka wolnych terminów (**Free-Busy**) z buforami;
  - analityka czasu i obciążenia z wykresem pierścieniowym;
  - zasoby / sale konferencyjne z wykrywaniem konfliktów;
  - protokół spotkania (MoM), listy kontrolne Markdown i konwersja punktów na zadania.
- **Synchronizacja w chmurze E2EE**: **GitHub REST API** (w tym pliki > 1 MB przez Git Blobs API) oraz **WebDAV** (Nextcloud, Disroot, Yandex), kod połączenia i diagnostyka sieci.
- **Import i eksport**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 motywy**: Złoty (domyślny), Ciemny, AMOLED, Jasny + 7 kolorów akcentu.

## Instalacja APK

1. Pobierz **`BusyaCalendar-debug.apk`** z działu [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest).
2. Otwórz plik na Androidzie 8.0+ (API 26+) i potwierdź instalację.
3. W **Ustawienia → Ogólne** przyznaj uprawnienia do powiadomień (oraz opcjonalnie dokładnych alarmów).
4. Przytrzymaj ekran główny → **Widżety → Busya Calendar**.

## Budowanie ze źródeł

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Otwórz w Android Studio (JDK 17, Android SDK 34) i uruchom:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Struktura projektu

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Inicjalizacja kanału powiadomień
├── MainActivity.kt              # Compose UI, uprawnienia, SAF import/eksport
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Modele danych i serializacja org.json
├── data/
│   ├── VaultStore.kt            # Lokalny sejf i scalanie LWW
│   ├── RecurrenceEngine.kt      # Rozwijanie powtórzeń (bezpieczne dla DST)
│   ├── QuickAddParser.kt        # Rosyjski parser szybkiego dodawania
│   ├── IcsCodec.kt              # Import/eksport RFC 5545 (.ics)
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) i WebDAV
│   ├── BusinessLogic.kt         # CRM, rozliczenia, Free-Busy, konflikty
│   └── DateUtils.kt             # Narzędzia dat i stref czasowych
├── notifications/
│   ├── ReminderScheduler.kt     # Dokładne alarmy AlarmManager
│   ├── ReminderReceiver.kt      # Dostarczanie powiadomień i drzemka 10 min
│   └── BootReceiver.kt          # Przywracanie po restarcie
├── widget/
│   ├── WidgetSnapshotStore.kt   # Bezpieczny zrzut wydarzeń dla widżetu
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (lista wydarzeń)
└── ui/                          # Ekrany Jetpack Compose i motywy
```

## Licencja

Udostępniono w domenie publicznej na licencji **[The UNLICENSE](../../LICENSE)**.
