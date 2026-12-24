<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · **🇲🇳 Монгол** · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** нь **Kotlin (Jetpack Compose / Material 3)** дээр бичигдсэн уугуул Android аппликейшн бөгөөд **Zero-Knowledge төгсгөлөөс төгсгөл рүүх шифрлэлт (E2EE)**, найдвартай нарийн системийн мэдэгдэл болон хэмжээгээ өөрчилдөг үндсэн дэлгэцийн виджеттэй бие даасан бизнесийн хуанли юм.

## Гол боломжууд

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — бүх үйл явдал, даалгавар, харилцагч болон тооцооны бичлэгүүд төхөөрөмж дээр шууд шифрлэгдэнэ. `busya-cal-e2ee-v2` (`.bcal`) савны формат бие даасан вэб хувилбартай бүрэн нийцнэ.
- **Нууц контур («давхар ёроол»)** — нууц хуанлинуудыг далдлах хоёр дахь бие даасан нууц үг.
- **Зөвхөн унших зочны багц (`.bcal-ro`)** — хувийн үйл явдлын гарчгийг автоматаар нуун хуанлиг зөвхөн унших хэлбэрээр хуваалцана.
- **Найдвартай системийн мэдэгдэл (`AlarmManager`)** — `setExactAndAllowWhileIdle()` нарийн сэрүүлэг, `IMPORTANCE_HIGH` суваг, дуу, чичиргээ, **«10 мин хойшлуулах» (Snooze)** товч, дахин ассаны дараа сэргээх (`BootReceiver`), Android 13+ `POST_NOTIFICATIONS` зөвшөөрөл. Нууц хуанли хэзээ ч мэдэгдэлд гарахгүй.
- **Үндсэн дэлгэцийн виджет (`4×2`, хэмжээ өөрчилдөг)** — ирэх 7 хоногийн үйл явдлуудын жагсаалттай хар-алтлаг виджет, **`+ Новое`** (өгүүлбэрээр хурдан нэмэх) болон **`⟳`** (шинэчлэх) товч, нууцлалын тохиргоо (хувийн үйл явдлыг нуух, далд хуанлиг хасах).
- **Хуанлийн 5 харагдац**: Сар, Долоо хоног, Өдөр (хоёр дахь цагийн бүстэй), Хөтөлбөр, Жилийн дулааны зураг + KPI самбар.
- **Орос хэлээр хурдан оруулах**: харьцангуй огноо, гарагийн нэрс, `dd.MM`, цаг, үргэлжлэх хугацаа болон `#шошго` танина.
- **Давталт (RRULE)**: өдөр бүр, ажлын өдрүүдэд, сонгосон гарагуудад, сар бүр, жил бүр, `COUNT`/`UNTIL`, хасагдсан өдрүүд (`exdates`).
- **Бизнес ба бүтээмж**:
  - хуанлийн үйл явдал болгон хувиргах боломжтой даалгаврууд (To-Do);
  - амьд цаг хэмжигч (апп дахин асахад хадгалагдана);
  - CRM харилцагчид, төлбөр тооцоо, **CSV (Excel)** экспорт ба **HTML нэхэмжлэх** үүсгэгч;
  - буфертэй сул цаг хайгч (**Free-Busy**);
  - диаграммтай цаг ба ачааллын шинжилгээ;
  - зөрчил шалгах нөөц / уулзалтын өрөөнүүд;
  - уулзалтын тэмдэглэл (MoM), Markdown шалгах жагсаалт, даалгавар руу хөрвүүлэх.
- **E2EE үүлэн синк**: **GitHub REST API** (Git Blobs API ашиглан > 1 МБ файлууд орно) болон **WebDAV** (Nextcloud, Disroot, Яндекс), холболтын код, сүлжээний оношилгоо.
- **Импорт / Экспорт**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 загвар**: Алтлаг (анхдагч), Бараан, AMOLED, Цайвар + 7 онцлох өнгө.

## APK суулгах

1. [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest) хэсгээс **`BusyaCalendar-debug.apk`** татаж авна уу.
2. Android 8.0+ (API 26+) дээр файлыг нээж суулгалтыг баталгаажуулна уу.
3. **Тохиргоо → Ерөнхий** хэсгээс мэдэгдэл (хүсвэл нарийн сэрүүлэг)-ийн зөвшөөрөл өгнө үү.
4. Үндсэн дэлгэц дээр удаан дарж → **Виджетүүд → Busya Calendar** сонгоно уу.

## Эх кодоос угсрах

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Android Studio (JDK 17, Android SDK 34) дээр нээгээд ажиллуулна уу:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Төслийн бүтэц

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Мэдэгдлийн сувгийн эхлүүлэлт
├── MainActivity.kt              # Compose UI, зөвшөөрөл, SAF импорт/экспорт
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Өгөгдлийн загвар ба org.json сериалчлал
├── data/
│   ├── VaultStore.kt            # Орон нутгийн сейф ба LWW нэгтгэл
│   ├── RecurrenceEngine.kt      # Давталт задалгаа (DST-safe)
│   ├── QuickAddParser.kt        # Орос хэлний хурдан нэмэх задлагч
│   ├── IcsCodec.kt              # RFC 5545 (.ics) импорт/экспорт
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) ба WebDAV
│   ├── BusinessLogic.kt         # CRM, төлбөр тооцоо, Free-Busy, зөрчил
│   └── DateUtils.kt             # Огноо ба цагийн бүсийн хэрэгсэл
├── notifications/
│   ├── ReminderScheduler.kt     # AlarmManager нарийн сэрүүлгүүд
│   ├── ReminderReceiver.kt      # Мэдэгдэл хүргэлт ба Snooze 10 мин
│   └── BootReceiver.kt          # Дахин ассаны дараа сэргээх
├── widget/
│   ├── WidgetSnapshotStore.kt   # Виджетийн аюулгүй үйл явдлын зураг
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (үйл явдлын жагсаалт)
└── ui/                          # Jetpack Compose дэлгэц ба загварууд
```

## Лиценз

**[The UNLICENSE](../../LICENSE)** лицензээр нийтийн өмчид шилжүүлсэн.
