<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · **🇷🇸 Српски** · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** је изворна Android апликација написана у **Kotlin (Jetpack Compose / Material 3)** — аутономни пословни календар са **Zero-Knowledge шифровањем с краја на крај (E2EE)**, поузданим прецизним системским обавештењима и виџетом за почетни екран.

## Кључне могућности

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — сви догађаји, задаци, клијенти и записи обрачуна шифрују се директно на уређају. Формат контејнера `busya-cal-e2ee-v2` (`.bcal`) потпуно је компатибилан са самосталном веб верзијом.
- **Скривени трезор („двоструко дно“)** — друга независна лозинка за скривање тајних календара.
- **Пакет за госте `.bcal-ro`** — дељење календара само за читање уз аутоматско прикривање назива приватних догађаја.
- **Поуздана системска обавештења (`AlarmManager`)** — прецизни аларми `setExactAndAllowWhileIdle()`, канал `IMPORTANCE_HIGH`, звук, вибрација, дугме **„Одложи 10 мин“ (Snooze)**, аутоматско враћање након поновног покретања (`BootReceiver`), захтев за дозволу `POST_NOTIFICATIONS` (Android 13+). Скривени календари никада не доспевају у обавештења.
- **Виџет за почетни екран (`4×2`, променљива величина)** — тамно-златни виџет са листом предстојећих догађаја за наредних 7 дана, дугмадима **`+ Новое`** (брзи унос фразом) и **`⟳`** (освежавање), и подешавањима приватности (маскирање приватних догађаја, потпуно изузимање скривених календара).
- **5 приказа календара**: Месец, Недеља, Дан (са подршком за другу временску зону), Дневни ред, Година (топлотна мапа оптерећења) + KPI-панел.
- **Брзи унос на руском језику**: препознаје `сегодня`, `завтра`, `послезавтра`, дане у недељи (`пн..вс`), датуме (`25.12`), време (`в 15:30`), трајање (`на 1.5ч`, `на 45м`), `#ознаке`.
- **Понављања (RRULE)** — дневно, радним данима, по данима у недељи, месечно, годишње, `COUNT`/`UNTIL`, изузимање појединачних дана (`exdates`).
- **Пословање и продуктивност**:
  - задаци (To-Do) са претварањем у догађаје календара;
  - пратилац времена уживо (чува се при поновном покретању апликације);
  - клијенти CRM, наплата, извоз **CSV (Excel)** и генератор **HTML-обрачуна/фактура**;
  - претрага слободних термина (**Free-Busy**) са заштитним паузама;
  - аналитика времена и оптерећења са дијаграмом;
  - ресурси / сале за састанке са провером сукоба;
  - записник са састанка (MoM), Markdown контролна листа и претварање ставки у задатке.
- **Облачна синхронизација E2EE**: **GitHub REST API** (укључујући датотеке > 1 MB преко Git Blobs API) и **WebDAV** (Nextcloud, Disroot, Yandex), код за повезивање и дијагностика мреже.
- **Увоз и извоз**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 теме изгледа**: Златна (подразумевано), Тамна, AMOLED, Светла + 7 акцентних боја.

## Инсталација готовог APK-а

1. Преузмите **`BusyaCalendar-debug.apk`** из одељка [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest).
2. Отворите датотеку на систему Android 8.0+ (API 26+) и потврдите инсталацију.
3. У **Подешавања → Опште** дајте дозволу за обавештења (и по жељи за прецизне аларме).
4. На почетном екрану изаберите **Виџети → Busya Calendar**.

## Изградња из изворног кода

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Отворите у Android Studio (JDK 17, Android SDK 34) и покрените:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Структура пројекта

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Иницијализација канала обавештења
├── MainActivity.kt              # Compose UI, дозволе, SAF увоз/извоз
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Модели података и org.json серијализација
├── data/
│   ├── VaultStore.kt            # Локални трезор и LWW спајање
│   ├── RecurrenceEngine.kt      # Развијање понављања (DST-safe)
│   ├── QuickAddParser.kt        # Руски парсер брзог уноса
│   ├── IcsCodec.kt              # Увоз/извоз RFC 5545 (.ics)
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) и WebDAV
│   ├── BusinessLogic.kt         # CRM, обрачун, фактуре, Free-Busy, сукоби
│   └── DateUtils.kt             # Рад са датумима и временским зонама
├── notifications/
│   ├── ReminderScheduler.kt     # Прецизни аларми AlarmManager
│   ├── ReminderReceiver.kt      # Испорука обавештења и Snooze 10 мин
│   └── BootReceiver.kt          # Враћање након поновног покретања
├── widget/
│   ├── WidgetSnapshotStore.kt   # Безбедан снимак догађаја за виџет
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (листа догађаја)
└── ui/                          # Екрани Jetpack Compose и теме
```

## Лиценца

Пројекат је предат у јавно власништво под лиценцом **[The UNLICENSE](../../LICENSE)**.
