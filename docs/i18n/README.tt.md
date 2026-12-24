<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · **🇷🇺 Татарча** · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** — **Kotlin (Jetpack Compose / Material 3)** телендә язылган натив Android кушымтасы, **Zero-Knowledge очтан-очка шифрлау (E2EE)**, төгәл система белдерүләре һәм эш өстәле виджеты булган автоном бизнес-календарь.

## Төп мөмкинлекләр

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — барлык вакыйгалар, биремнәр, клиентлар һәм биллинг язмалары турыдан-туры җайланмада шифрлана. `busya-cal-e2ee-v2` (`.bcal`) контейнер форматы автоном веб-версия белән тулысынча ярашлы.
- **Яшерен контур («икеле төп»)** — серле календарьларны яшерү өчен икенче бәйсез серсүз.
- **`.bcal-ro` кунак пакеты** — шәхси вакыйга исемнәрен автоматик яшереп, календарьны «уку өчен генә» тапшыру.
- **Ышанычлы система белдерүләре (`AlarmManager`)** — `setExactAndAllowWhileIdle()` төгәл будильниклары, `IMPORTANCE_HIGH` каналы, тавыш, тибрәнеш, **«10 мин кичектерү» (Snooze)** төймәсе, яңадан йөкләнгәннән соң автоматик торгызу (`BootReceiver`), `POST_NOTIFICATIONS` (Android 13+) рөхсәтен сорау. Яшерен календарьлар беркайчан да белдерүләргә эләкми.
- **Эш өстәле виджеты (`4×2`, үзгәртелә торган үлчәм)** — алдагы 7 көннең якынлашып килүче вакыйгаларының әйләндерелмәле исемлеге булган кара-алтын виджет, **`+ Новое`** (фраза белән тиз кертү) һәм **`⟳`** (яңарту) төймәләре, хосусыйлык көйләүләре (шәхси вакыйгаларны яшерү, яшерен календарьларны тулысынча төшереп калдыру).
- **Календарьның 5 күренеше**: Ай, Атна, Көн (икенче сәгать поясы ярдәме белән), Көн тәртибе, Ел (йөкләнешнең җылылык картасы) + KPI-панель.
- **Рус телендә тиз кертү**: `сегодня`, `завтра`, `послезавтра`, атна көннәрен (`пн..вс`), даталарны (`25.12`), вакытны (`в 15:30`), озынлыкны (`на 1.5ч`, `на 45м`), `#тегларны` таный.
- **Кабатлаулар (RRULE)** — көн саен, эш көннәрендә, атна көннәре буенча, ай саен, ел саен, `COUNT`/`UNTIL`, аерым көннәрне чыгару (`exdates`).
- **Бизнес һәм нәтиҗәлелек**:
  - календарь вакыйгаларына әйләндереп була торган биремнәр (To-Do);
  - тере вакыт трекеры (кушымтаны яңадан җибәргәндә саклана);
  - CRM клиентлары, биллинг, **CSV (Excel)** экспорты һәм **HTML-акт/счёт** генераторы;
  - буферлар белән буш вакыт араларын (**Free-Busy**) эзләү;
  - диаграммалы вакыт һәм йөкләнеш аналитикасы;
  - каршылыкларны тикшерү белән ресурслар / сөйләшү бүлмәләре;
  - очрашу беркетмәсе (MoM), Markdown-чек-лист һәм пунктларны биремнәргә әйләндерү.
- **E2EE болыт синхронизациясе**: **GitHub REST API** (Git Blobs API аша 1 МБ-тан зуррак файлларны кертеп) һәм **WebDAV** (Nextcloud, Disroot, Яндекс), тоташу коды, челтәр диагностикасы.
- **Импорт һәм экспорт**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **Бизәлешнең 4 темасы**: Алтын (гадәттә), Караңгы, AMOLED, Якты + 7 акцент төсе.

## Әзер APK урнаштыру

1. [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest) бүлегеннән **`BusyaCalendar-debug.apk`** файлын йөкләп алыгыз.
2. Файлны Android 8.0+ (API 26+) җайланмасында ачып, урнаштыруны раслагыз.
3. **Көйләүләр → Гомуми** бүлегендә белдерүләргә (һәм теләк буенча төгәл будильникларга) рөхсәт бирегез.
4. Эш өстәлендә **Виджетлар → Busya Calendar** сайлагыз.

## Чыганаклардан җыю

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Android Studio (JDK 17, Android SDK 34) эчендә ачып башкарыгыз:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Проект структурасы

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Белдерүләр каналын башлау
├── MainActivity.kt              # Compose UI, рөхсәтләр, SAF импорт/экспорт
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Мәгълүмат модельләре һәм org.json сериализациясе
├── data/
│   ├── VaultStore.kt            # Локаль сейф һәм LWW-кушу
│   ├── RecurrenceEngine.kt      # Кабатлауларны җәю (DST-safe)
│   ├── QuickAddParser.kt        # Рус телле тиз кертү парсеры
│   ├── IcsCodec.kt              # RFC 5545 (.ics) импорт/экспорт
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) һәм WebDAV
│   ├── BusinessLogic.kt         # CRM, биллинг, актлар, Free-Busy, каршылыклар
│   └── DateUtils.kt             # Даталар һәм сәгать пояслары белән эшләү
├── notifications/
│   ├── ReminderScheduler.kt     # AlarmManager төгәл будильниклары
│   ├── ReminderReceiver.kt      # Белдерүләр җибәрү һәм 10 мин Snooze
│   └── BootReceiver.kt          # Яңадан йөкләнгәннән соң торгызу
├── widget/
│   ├── WidgetSnapshotStore.kt   # Виджет өчен вакыйгаларның куркынычсыз күчермәсе
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (вакыйгалар исемлеге)
└── ui/                          # Jetpack Compose экраннары һәм темалар
```

## Лицензия

Проект **[The UNLICENSE](../../LICENSE)** лицензиясе астында иҗтимагый милеккә тапшырылган.
