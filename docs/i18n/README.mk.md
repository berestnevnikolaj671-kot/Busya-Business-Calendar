<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · **🇲🇰 Македонски** · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** е изворна Android-апликација изградена со **Kotlin (Jetpack Compose / Material 3)** — автономeн деловен календар со **Zero-Knowledge енкрипција од крај до крај (E2EE)**, прецизни системски известувања и виџет за почетниот екран.

## Клучни можности

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — сите настани, задачи, клиенти и записи за наплата се енкриптираат директно на уредот. Форматот на контејнерот `busya-cal-e2ee-v2` (`.bcal`) е целосно компатибилен со автономната веб-верзија.
- **Скриен трезор („двојно дно“)** — втора независна лозинка за сокривање или прикажување тајни календари.
- **Пакет за гости само за читање (`.bcal-ro`)** — споделување календар само за читање со автоматско сокривање на насловите на приватните настани.
- **Сигурни системски известувања (`AlarmManager`)** — прецизни аларми `setExactAndAllowWhileIdle()`, канал `IMPORTANCE_HIGH`, звук, вибрација, видливост на заклучен екран, копче **«Одложи 10 мин» (Snooze)**, автоматско обновување по рестартирање (`BootReceiver`) и барање дозвола `POST_NOTIFICATIONS` (Android 13+). Скриените календари никогаш не се појавуваат во известувања.
- **Виџет за почетниот екран (`4×2`, со променлива големина)** — златен виџет на црна основа со листа за лизгање на претстојните настани за 7 дена, копчиња **`+ Новое`** (брзо додавање со фраза) и **`⟳`** (освежување), и поставки за приватност (маскирање на приватни настани, целосно исклучување на скриени календари).
- **5 прикази на календарот**: Месец, Недела, Ден (со поддршка за втора временска зона), Агенда, Година (топлотна мапа на оптовареност) + KPI-панел.
- **Брзо додавање на природен јазик (руски)**: препознава релативни датуми (`сегодня`, `завтра`, `послезавтра`), денови во неделата (`пн..вс`), датуми (`25.12`), време (`в 15:30`), времетраење (`на 1.5ч`, `на 45м`) и `#ознаки`.
- **Повторувања (RRULE)** — дневно, во работни денови, во избрани денови од неделата, месечно, годишно, `COUNT`/`UNTIL` и исклучување поединечни денови (`exdates`).
- **Бизнис и продуктивност**:
  - задачи (To-Do) со претворање во настани во календарот;
  - следач на време во живо (се зачувува при рестартирање на апликацијата);
  - клиенти CRM, наплата и временски листови, извоз во **CSV (Excel)** и генератор на **HTML-фактура/извештај** за печатење;
  - пребарување слободни термини (**Free-Busy**) со бафери;
  - аналитика на времето и оптовареноста со дијаграм;
  - ресурси / сали за состаноци со проверка на конфликти;
  - записник од состанок (MoM), Markdown-листа за проверка и претворање ставки во задачи.
- **Облачна синхронизација E2EE**: **GitHub REST API** (вклучувајќи датотеки > 1 MB преку Git Blobs API) и **WebDAV** (Nextcloud, Disroot, Yandex), код за поврзување и мрежна дијагностика.
- **Увоз и извоз**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 теми**: Златна (стандардна), Темна, AMOLED, Светла + 7 бои за акцент.

## Инсталација на готовиот APK

1. Преземете **`BusyaCalendar-debug.apk`** од делот [Изданија](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest).
2. Отворете ја датотеката на Android 8.0+ (API 26+) и потврдете ја инсталацијата.
3. Во **Поставки → Општи**, дајте дозвола за известувања (и по желба за прецизни аларми).
4. Притиснете и задржете на почетниот екран → **Виџети → Busya Calendar**.

## Градење од изворен код

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Отворете во Android Studio (JDK 17, Android SDK 34) и извршете:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Структура на проектот

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Иницијализација на каналот за известувања
├── MainActivity.kt              # Compose UI, дозволи, SAF увоз/извоз
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Модели на податоци и серијализација org.json
├── data/
│   ├── VaultStore.kt            # Локален трезор и LWW-спојување
│   ├── RecurrenceEngine.kt      # Развој на повторувања (DST-безбедно)
│   ├── QuickAddParser.kt        # Руски парсер за брзо додавање
│   ├── IcsCodec.kt              # Увоз/извоз RFC 5545 (.ics)
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) и WebDAV
│   ├── BusinessLogic.kt         # CRM, наплата, фактури, Free-Busy, конфликти
│   └── DateUtils.kt             # Работа со датуми и временски зони
├── notifications/
│   ├── ReminderScheduler.kt     # Прецизни аларми со AlarmManager
│   ├── ReminderReceiver.kt      # Достава на известувања и одложување 10 мин (Snooze)
│   └── BootReceiver.kt          # Обновување по рестартирање
├── widget/
│   ├── WidgetSnapshotStore.kt   # Безбедна снимка на настани за виџетот
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (листа на настани)
└── ui/                          # Екрани Jetpack Compose и теми
```

## Лиценца

Проектот е ставен во јавна сопственост под лиценцата **[The UNLICENSE](../../LICENSE)**.
