<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · **🇷🇺 Саха тыла** · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** — **Kotlin (Jetpack Compose / Material 3)** тылынан суруллубут нативнай Android сыһыарыы, **Zero-Knowledge тиһик шифрлааһыннаах (E2EE)**, чуолкай система биллэриилэрдээх уонна үлэ остуолун виджеттаах автономнай бизнес-календарь.

## Сүрүн кыахтара

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — бары тэрээһиннэр, соруктар, килийиэннэр уонна биллинг суруктара быһа тэрилгэ шифрланаллар. `busya-cal-e2ee-v2` (`.bcal`) контейнер формата автономнай веб-версияны кытта толору дьүөрэлэһэр.
- **Кистэлэҥ контур («иккис түгэх»)** — кистэлэҥ календарьдары кистииргэ иккис тутулуга суох пароль.
- **`.bcal-ro` ыалдьыт пакета** — тус тэрээһиннэр ааттарын бэйэтэ кистээн, календарьы «ааҕарга эрэ» диэн биэрии.
- **Эрэллээх система биллэриилэрэ (`AlarmManager`)** — `setExactAndAllowWhileIdle()` чуолкай будильниктар, `IMPORTANCE_HIGH` канаал, тыас, вибрация, **«10 мүнүүтэ хойутатыы» (Snooze)** кунуопка, тэрил хаттаан саҕаламмытын кэннэ бэйэтэ чөлүгэр түһэрии (`BootReceiver`), `POST_NOTIFICATIONS` (Android 13+) көҥүлүн ыйытыы. Кистэлэҥ календарьдар хаһан да биллэриилэргэ киирбэттэр.
- **Үлэ остуолун виджета (`4×2`, кээмэйэ уларыйар)** — кэлэр 7 күн чугаһыыр тэрээһиннэрин эрийэн көрөр испииһэктээх хара-кыһыл көмүс виджет, **`+ Новое`** (этиинэн түргэнник киллэрии) уонна **`⟳`** (саҥардыы) кунуопкалар, кистэлэҥ буолуу туруоруулара (тус тэрээһиннэри сабыы, кистэлэҥ календарьдары толору туоратыы).
- **Календарь 5 көстүүтэ**: Ый, Нэдиэлэ, Күн (иккис чаас курдааһынын өйөбүллээх), Күн бэрээдэгэ, Сыл (ноҕурууска итии каартата) + KPI-панель.
- **Нууччалыы түргэнник киллэрии**: `сегодня`, `завтра`, `послезавтра`, нэдиэлэ күннэрин (`пн..вс`), даталары (`25.12`), бириэмэни (`в 15:30`), уһунун (`на 1.5ч`, `на 45м`), `#тегтары` билэр.
- **Хатылааһыннар (RRULE)** — күн аайы, үлэ күннэригэр, нэдиэлэ күннэринэн, ый аайы, сыл аайы, `COUNT`/`UNTIL`, туспа күннэри таһаарыы (`exdates`).
- **Бизнес уонна көдьүүстээх буолуу**:
  - календарь тэрээһиннэригэр кубулутар соруктар (To-Do);
  - тыыннаах бириэмэ трекера (сыһыарыы хаттаан арылыннаҕына хараллар);
  - CRM килийиэннэрэ, биллинг, **CSV (Excel)** экспорт уонна **HTML-акт/счёт** генератора;
  - буфердаах көҥүл кэмнэри (**Free-Busy**) көрдөөһүн;
  - диаграммалаах бириэмэ уонна ноҕурууска аналитиката;
  - утарылаһыылары бэрэбиэркэлиир ресурсалар / кэпсэтэр хостор;
  - көрсүһүү боротокуола (MoM), Markdown-чек-лист уонна пууннары сорукка кубулутуу.
- **E2EE былыт синхронизацията**: **GitHub REST API** (Git Blobs API нөҥүө 1 МБ-тан улахан файллары киллэрэн туран) уонна **WebDAV** (Nextcloud, Disroot, Яндекс), холбонуу кода, ситим диагностиката.
- **Импорт уонна экспорт**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 киэргэтии тиэмэтэ**: Кыһыл көмүс (маҥнайгынан), Хараҥа, AMOLED, Сырдык + 7 акцент өҥ.

## Бэлэм APK туруоруу

1. [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest) салааттан **`BusyaCalendar-debug.apk`** файлы хачайдаан ылыҥ.
2. Файлы Android 8.0+ (API 26+) тэрилгэ арыйыҥ уонна туруорууну бигэргэтиҥ.
3. **Туруоруулар → Уопсай** салааҕа биллэриилэргэ (баҕардаххытына чуолкай будильниктарга) көҥүл биэриҥ.
4. Үлэ остуолугар **Виджеттар → Busya Calendar** талыҥ.

## Төрүт кодтан хомуйуу

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Android Studio (JDK 17, Android SDK 34) иһигэр арыйан толоруҥ:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Бырайыак тутула

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Биллэриилэр канаалларын саҕалааһын
├── MainActivity.kt              # Compose UI, көҥүллэр, SAF импорт/экспорт
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Дааннай моделлара уонна org.json сериализацията
├── data/
│   ├── VaultStore.kt            # Олохтоох сейф уонна LWW-холбооһун
│   ├── RecurrenceEngine.kt      # Хатылааһыннары тэнитии (DST-safe)
│   ├── QuickAddParser.kt        # Нуучча тыллаах түргэн киллэрии парсера
│   ├── IcsCodec.kt              # RFC 5545 (.ics) импорт/экспорт
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) уонна WebDAV
│   ├── BusinessLogic.kt         # CRM, биллинг, акталар, Free-Busy, утарылаһыылар
│   └── DateUtils.kt             # Даталары уонна чаас курдааһыннарын кытта үлэ
├── notifications/
│   ├── ReminderScheduler.kt     # AlarmManager чуолкай будильниктара
│   ├── ReminderReceiver.kt      # Биллэриилэри тиэрдии уонна 10 мүн Snooze
│   └── BootReceiver.kt          # Хаттаан саҕаланыы кэнниттэн чөлүгэр түһэрии
├── widget/
│   ├── WidgetSnapshotStore.kt   # Виджетка аналлаах куттала суох тэрээһиннэр хаартыскалара
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (тэрээһиннэр испииһэктэрэ)
└── ui/                          # Jetpack Compose экраннара уонна тиэмэлэр
```

## Лицензия

Бырайыак **[The UNLICENSE](../../LICENSE)** лицензиянан уопсай баай-дуолга бэриллибит.
