<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · **🇷🇺 Башҡортса** · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** — **Kotlin (Jetpack Compose / Material 3)** телендә яҙылған натив Android ҡушымтаһы, **Zero-Knowledge осонан-осона шифрлау (E2EE)**, теүәл система белдереүҙәре һәм эш өҫтәле виджеты булған автоном бизнес-календарь.

## Төп мөмкинлектәр

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — бөтә ваҡиғалар, бурыстар, клиенттар һәм биллинг яҙмалары туранан-тура ҡоролмала шифрлана. `busya-cal-e2ee-v2` (`.bcal`) контейнер форматы автоном веб-версия менән тулыһынса ярашлы.
- **Йәшерен контур («икеле төп»)** — серле календарҙарҙы йәшереү өсөн икенсе бойондороҡһоҙ пароль.
- **`.bcal-ro` ҡунаҡ пакеты** — шәхси ваҡиға атамаларын автоматик йәшереп, календарҙы «уҡыу өсөн генә» тапшырыу.
- **Ышаныслы система белдереүҙәре (`AlarmManager`)** — `setExactAndAllowWhileIdle()` теүәл будильниктары, `IMPORTANCE_HIGH` каналы, тауыш, тибрәнеш, **«10 мин кисектереү» (Snooze)** төймәһе, ҡайтанан йөкләнгәндән һуң автоматик тергеҙеү (`BootReceiver`), `POST_NOTIFICATIONS` (Android 13+) рөхсәтен һорау. Йәшерен календарҙар бер ҡасан да белдереүҙәргә эләкмәй.
- **Эш өҫтәле виджеты (`4×2`, үҙгәртелә торған үлсәм)** — алдағы 7 көн эсендәге яҡынайып килеүсе ваҡиғаларҙың әйләндерелмәле исемлеге менән ҡара-алтын виджет, **`+ Новое`** (фраза менән тиҙ индереү) һәм **`⟳`** (яңыртыу) төймәләре, хосусыйлыҡ көйләүҙәре (шәхси ваҡиғаларҙы йәшереү, йәшерен календарҙарҙы тулыһынса төшөрөп ҡалдырыу).
- **Календарҙың 5 күренеше**: Ай, Аҙна, Көн (икенсе сәғәт бүлкәте ярҙамы менән), Көн тәртибе, Йыл (йөкләнештең йылылыҡ картаһы) + KPI-панель.
- **Урыҫ телендә тиҙ индереү**: `сегодня`, `завтра`, `послезавтра`, аҙна көндәрен (`пн..вс`), даталарҙы (`25.12`), ваҡытты (`в 15:30`), оҙайлыҡты (`на 1.5ч`, `на 45м`), `#тегтарҙы` таный.
- **Ҡабатланыуҙар (RRULE)** — көн һайын, эш көндәрендә, аҙна көндәре буйынса, ай һайын, йыл һайын, `COUNT`/`UNTIL`, айырым көндәрҙе сығарыу (`exdates`).
- **Бизнес һәм һөҙөмтәлелек**:
  - календарь ваҡиғаларына әйләндереп була торған бурыстар (To-Do);
  - тере ваҡыт трекеры (ҡушымтаны ҡайтанан эшләтеп ебәргәндә һаҡлана);
  - CRM клиенттары, биллинг, **CSV (Excel)** экспорты һәм **HTML-акт/иҫәп** генераторы;
  - буферҙар менән буш ваҡыт арауыҡтарын (**Free-Busy**) эҙләү;
  - диаграммалы ваҡыт һәм йөкләнеш аналитикаһы;
  - ҡаршылыҡтарҙы тикшереү менән ресурстар / һөйләшеү бүлмәләре;
  - осрашыу протоколы (MoM), Markdown-чек-лист һәм пункттарҙы бурыстарға әйләндереү.
- **E2EE болот синхронизацияһы**: **GitHub REST API** (Git Blobs API аша 1 МБ-тан ҙурыраҡ файлдарҙы индереп) һәм **WebDAV** (Nextcloud, Disroot, Яндекс), тоташыу коды, селтәр диагностикаһы.
- **Импорт һәм экспорт**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **Биҙәлештең 4 темаһы**: Алтын (ғәҙәттә), Ҡараңғы, AMOLED, Яҡты + 7 акцент төҫө.

## Әҙер APK ҡуйыу

1. [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest) бүлегенән **`BusyaCalendar-debug.apk`** файлын йөкләп алығыҙ.
2. Файлды Android 8.0+ (API 26+) ҡоролмаһында асығыҙ һәм ҡуйыуҙы раҫлағыҙ.
3. **Көйләүҙәр → Дөйөм** бүлегендә белдереүҙәргә (һәм теләк буйынса теүәл будильниктарға) рөхсәт бирегеҙ.
4. Эш өҫтәлендә **Виджеттар → Busya Calendar** һайлағыҙ.

## Сығанаҡтарҙан йыйыу

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Android Studio (JDK 17, Android SDK 34) эсендә асығыҙ һәм башҡарығыҙ:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Проект структураһы

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Белдереүҙәр каналын башлау
├── MainActivity.kt              # Compose UI, рөхсәттәр, SAF импорт/экспорт
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Мәғлүмәт моделдәре һәм org.json сериализацияһы
├── data/
│   ├── VaultStore.kt            # Локаль сейф һәм LWW-ҡушыу
│   ├── RecurrenceEngine.kt      # Ҡабатланыуҙарҙы йәйеү (DST-safe)
│   ├── QuickAddParser.kt        # Урыҫ телле тиҙ индереү парсеры
│   ├── IcsCodec.kt              # RFC 5545 (.ics) импорт/экспорт
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) һәм WebDAV
│   ├── BusinessLogic.kt         # CRM, биллинг, акттар, Free-Busy, ҡаршылыҡтар
│   └── DateUtils.kt             # Даталар һәм сәғәт бүлкәттәре менән эшләү
├── notifications/
│   ├── ReminderScheduler.kt     # AlarmManager теүәл будильниктары
│   ├── ReminderReceiver.kt      # Белдереүҙәр еткереү һәм 10 мин Snooze
│   └── BootReceiver.kt          # Ҡайтанан йөкләнгәндән һуң тергеҙеү
├── widget/
│   ├── WidgetSnapshotStore.kt   # Виджет өсөн ваҡиғаларҙың хәүефһеҙ күсермәһе
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (ваҡиғалар исемлеге)
└── ui/                          # Jetpack Compose экрандары һәм темалар
```

## Лицензия

Проект **[The UNLICENSE](../../LICENSE)** лицензияһы аҫтында йәмәғәт милкенә тапшырылған.
