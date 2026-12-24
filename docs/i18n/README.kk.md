<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · **🇰🇿 Қазақша** · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** — **Kotlin (Jetpack Compose / Material 3)** тілінде жасалған нативті Android қолданбасы, **Zero-Knowledge өтпелі шифрлауы (E2EE)**, дәл жүйелік хабарламалары және басты экранға арналған виджеті бар автономды бизнес-күнтізбе.

## Негізгі мүмкіндіктер

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — барлық оқиғалар, тапсырмалар, клиенттер және биллинг тікелей құрылғыда шифрланады. `busya-cal-e2ee-v2` (`.bcal`) контейнер пішімі автономды веб-нұсқамен толық үйлесімді.
- **Жасырын контур («қос түп»)** — құпия күнтізбелерді жасыруға арналған екінші тәуелсіз құпиясөз.
- **`.bcal-ro` қонақ пакеті** — жеке оқиғалардың атауларын автоматты түрде жасыра отырып, күнтізбені «тек оқу үшін» беру.
- **Сенімді жүйелік хабарламалар (`AlarmManager`)** — `setExactAndAllowWhileIdle()` дәл дабылдары, `IMPORTANCE_HIGH` арнасы, дыбыс, діріл, **«10 мин кейінге қалдыру» (Snooze)** батырмасы, қайта жүктегеннен кейін автоматты қалпына келтіру (`BootReceiver`), `POST_NOTIFICATIONS` (Android 13+) сұрауы. Жасырын күнтізбелер ешқашан хабарламаларға түспейді.
- **Басты экран виджеті (`4×2`, өлшемі өзгертілетін)** — алдағы 7 күннің оқиғалар тізімі бар қара-алтын виджет, **`+ Новое`** (фразамен жылдам енгізу) және **`⟳`** (жаңарту) батырмалары, құпиялылық баптаулары (жеке оқиғаларды бүркемелеу, жасырын күнтізбелерді толық алып тастау).
- **Күнтізбенің 5 көрінісі**: Ай, Апта, Күн (екінші уақыт белдеуі қолдауымен), Күн тәртібі, Жыл (жүктеме жылу картасы) + KPI-панель.
- **Орыс тілінде жылдам енгізу**: `сегодня`, `завтра`, `послезавтра`, апта күндерін (`пн..вс`), күндерді (`25.12`), уақытты (`в 15:30`), ұзақтықты (`на 1.5ч`, `на 45м`), `#тегтерді` таниды.
- **Қайталаулар (RRULE)** — күн сайын, жұмыс күндері, апта күндері бойынша, ай сайын, жыл сайын, `COUNT`/`UNTIL`, жеке күндерді алып тастау (`exdates`).
- **Бизнес және өнімділік**:
  - күнтізбе оқиғаларына айналдырылатын тапсырмалар (To-Do);
  - тірі уақыт трекері (қолданба қайта іске қосылғанда сақталады);
  - CRM клиенттері, биллинг, **CSV (Excel)** экспорты және **HTML-акт/шот** генераторы;
  - буферлері бар бос уақыт терезелерін (**Free-Busy**) іздеу;
  - диаграммалы уақыт және жүктеме аналитикасы;
  - қақтығыстарды тексеруі бар ресурстар / келіссөз бөлмелері;
  - кездесу хаттамасы (MoM), Markdown-чек-лист және тармақтарды тапсырмаларға айналдыру.
- **E2EE бұлтты синхрондау**: **GitHub REST API** (Git Blobs API арқылы > 1 МБ файлдарды қоса) және **WebDAV** (Nextcloud, Disroot, Яндекс), қосылу коды, желі диагностикасы.
- **Импорт және экспорт**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 безендіру тақырыбы**: Алтын (әдепкі), Қараңғы, AMOLED, Ашық + 7 екпін түсі.

## Дайын APK орнату

1. [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest) бөлімінен **`BusyaCalendar-debug.apk`** жүктеп алыңыз.
2. Файлды Android 8.0+ (API 26+) құрылғысында ашып, орнатуды растаңыз.
3. **Баптаулар → Жалпы** бөлімінде хабарламаларға (және қаласаңыз дәл дабылдарға) рұқсат беріңіз.
4. Басты экранда **Виджеттер → Busya Calendar** таңдаңыз.

## Бастапқы кодтан жинау

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Android Studio (JDK 17, Android SDK 34) бағдарламасында ашып орындаңыз:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Жоба құрылымы

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Хабарлама арнасын инициализациялау
├── MainActivity.kt              # Compose UI, рұқсаттар, SAF импорт/экспорт
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Деректер үлгілері және org.json сериализациясы
├── data/
│   ├── VaultStore.kt            # Локальды сейф және LWW-біріктіру
│   ├── RecurrenceEngine.kt      # Қайталауларды өрістету (DST-safe)
│   ├── QuickAddParser.kt        # Орысша жылдам енгізу талдаушысы
│   ├── IcsCodec.kt              # RFC 5545 (.ics) импорт/экспорт
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) және WebDAV
│   ├── BusinessLogic.kt         # CRM, биллинг, шоттар, Free-Busy, қақтығыстар
│   └── DateUtils.kt             # Күндер мен уақыт белдеулері
├── notifications/
│   ├── ReminderScheduler.kt     # AlarmManager дәл дабылдары
│   ├── ReminderReceiver.kt      # Хабарлама жеткізу және Snooze 10 мин
│   └── BootReceiver.kt          # Қайта жүктеуден кейін қалпына келтіру
├── widget/
│   ├── WidgetSnapshotStore.kt   # Виджетке арналған қауіпсіз оқиға суреті
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (оқиғалар тізімі)
└── ui/                          # Jetpack Compose экрандары мен тақырыптары
```

## Лицензия

Жоба **[The UNLICENSE](../../LICENSE)** лицензиясы бойынша қоғамдық игілікке тапсырылған.
