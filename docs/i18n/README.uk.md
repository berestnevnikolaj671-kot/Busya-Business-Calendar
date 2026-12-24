<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · **🇺🇦 Українська** · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** — нативний Android-застосунок на **Kotlin (Jetpack Compose / Material 3)**, автономний бізнес-календар із **Zero-Knowledge наскрізним шифруванням (E2EE)**, точними системними сповіщеннями та віджетом на робочий стіл.

## Ключові можливості

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — усі події, завдання, клієнти та білінг шифруються безпосередньо на пристрої. Формат контейнера `busya-cal-e2ee-v2` (`.bcal`) повністю сумісний з автономною вебверсією.
- **Прихований контур («подвійне дно»)** — другий незалежний пароль для приховування секретних календарів.
- **Гостьовий пакет `.bcal-ro`** — передача календаря «лише для читання» з автоматичним приховуванням назв особистих подій.
- **Надійні системні сповіщення (`AlarmManager`)** — точні будильники `setExactAndAllowWhileIdle()`, канал `IMPORTANCE_HIGH`, звук, вібрація, кнопка **«Відкласти 10 хв» (Snooze)**, автоматичне відновлення після перезавантаження (`BootReceiver`), запит `POST_NOTIFICATIONS` (Android 13+). Приховані календарі ніколи не потрапляють у сповіщення.
- **Віджет на робочий стіл (`4×2`, масштабований)** — темно-золотий віджет зі списком найближчих подій на 7 днів, кнопками **`+ Новое`** (швидке введення фразою) та **`⟳`** (оновлення), налаштуванням приватності (маскування особистих подій, повне виключення прихованих календарів).
- **5 подань календаря**: Місяць, Тиждень, День (із підтримкою другого часового поясу), Порядок денний, Рік (теплова карта завантаження) + KPI-панель.
- **Швидке введення російською мовою**: розпізнає `сегодня`, `завтра`, `послезавтра`, дні тижня (`пн..вс`), дати (`25.12`), час (`в 15:30`), тривалість (`на 1.5ч`, `на 45м`), `#теги`.
- **Повторення (RRULE)** — щодня, у будні, по днях тижня, щомісяця, щороку, `COUNT`/`UNTIL`, виключення окремих днів (`exdates`).
- **Бізнес і продуктивність**:
  - завдання (To-Do) із переведенням у події календаря;
  - живий трекер часу (зберігається при перезапуску застосунку);
  - клієнти CRM, білінг, експорт **CSV (Excel)** та генератор **HTML-акта/рахунку**;
  - пошук вільних вікон (**Free-Busy**) із буферами;
  - аналітика часу й завантаження з діаграмою;
  - ресурси / переговорні з перевіркою конфліктів;
  - протокол зустрічі (MoM), Markdown-чек-лист і конвертація пунктів у завдання.
- **Хмарна синхронізація E2EE**: **GitHub REST API** (включно з файлами > 1 МБ через Git Blobs API) і **WebDAV** (Nextcloud, Disroot, Яндекс), код підключення, діагностика мережі.
- **Імпорт та експорт**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 теми оформлення**: Золото (типово), Темна, AMOLED, Світла + 7 акцентних кольорів.

## Встановлення готового APK

1. Завантажте **`BusyaCalendar-debug.apk`** із розділу [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest).
2. Відкрийте файл на Android 8.0+ (API 26+) і підтвердьте встановлення.
3. У **Налаштуваннях → Загальні** надайте дозвіл на сповіщення (і за бажанням на точні будильники).
4. На робочому столі виберіть **Віджети → Busya Calendar**.

## Збірка з вихідного коду

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Відкрийте в Android Studio (JDK 17, Android SDK 34) та виконайте:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Структура проєкту

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Ініціалізація каналу сповіщень
├── MainActivity.kt              # Compose UI, права доступу, SAF імпорт/експорт
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Моделі даних і серіалізація org.json
├── data/
│   ├── VaultStore.kt            # Локальний сейф і LWW-злиття
│   ├── RecurrenceEngine.kt      # Розгортання повторів (DST-safe)
│   ├── QuickAddParser.kt        # Російськомовний парсер швидкого введення
│   ├── IcsCodec.kt              # Імпорт/експорт RFC 5545 (.ics)
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) і WebDAV
│   ├── BusinessLogic.kt         # CRM, білінг, акти, Free-Busy, конфлікти
│   └── DateUtils.kt             # Робота з датами та часовими поясами
├── notifications/
│   ├── ReminderScheduler.kt     # Точні будильники AlarmManager
│   ├── ReminderReceiver.kt      # Доставка сповіщень і Snooze 10 хв
│   └── BootReceiver.kt          # Відновлення після перезавантаження
├── widget/
│   ├── WidgetSnapshotStore.kt   # Безпечний знімок подій для віджета
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (список подій)
└── ui/                          # Екрани Jetpack Compose та теми
```

## Ліцензія

Проєкт передано в суспільне надбання під ліцензією **[The UNLICENSE](../../LICENSE)**.
