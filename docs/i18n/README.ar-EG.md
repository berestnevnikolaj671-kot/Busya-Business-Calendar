<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · **🇪🇬 مصري** · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

<div dir="rtl">

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** تطبيق Android أصلي مبني بـ **Kotlin (Jetpack Compose / Material 3)** — تقويم شغل مستقل فيه **تشفير طرف لطرف Zero-Knowledge (E2EE)** وإشعارات نظام مضبوطة بالثانية وويدجت للشاشة الرئيسية بيتغيّر حجمه.

## المميزات الأساسية

- **تشفير Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — كل المواعيد والمهام والعملاء والفواتير بتتشفّر على الموبايل نفسه. صيغة الملف `busya-cal-e2ee-v2` (`.bcal`) متوافقة 100% مع نسخة الويب المستقلة.
- **خزنة مخفية («قاع تاني»)** — باسورد تاني مستقل عشان تخبي التقاويم السرية.
- **باقة ضيف للقراءة بس (`.bcal-ro`)** — تشارك التقويم «للقراءة بس» ومعاها إخفاء تلقائي لعناوين المواعيد الخاصة.
- **إشعارات نظام مضمونة (`AlarmManager`)** — منبهات دقيقة `setExactAndAllowWhileIdle()`، قناة `IMPORTANCE_HIGH`، صوت واهتزاز، زرار **«أجّل 10 دقايق» (Snooze)**، رجوع أوتوماتيك بعد إعادة التشغيل (`BootReceiver`) وطلب إذن `POST_NOTIFICATIONS` (Android 13+). التقاويم المخفية عمرها ما بتظهر في الإشعارات.
- **ويدجت للشاشة الرئيسية (`4×2`، بيتغيّر حجمه)** — ويدجت أسود في دهبي فيه ليستة بتتصفّح لمواعيد الـ 7 أيام الجايين، وزرار **`+ Новое`** (إضافة سريعة بجملة) وزرار **`⟳`** (تحديث) وإعدادات خصوصية (تغطية المواعيد الخاصة واستبعاد التقاويم المخفية تماماً).
- **5 أشكال لعرض التقويم**: شهر، أسبوع، يوم (مع دعم منطقة زمنية تانية)، أجندة، سنة (خريطة حرارية) + لوحة KPI.
- **إضافة سريعة بالروسي**: بيفهم `сегодня` و`завтра` و`послезавтра` وأيام الأسبوع (`пн..вс`) والتواريخ (`25.12`) والوقت (`в 15:30`) والمدة (`на 1.5ч`، `на 45м`) والـ `#tags`.
- **التكرار (RRULE)** — يومي، أيام الشغل، أيام أسبوع معينة، شهري، سنوي، `COUNT`/`UNTIL` واستثناء أيام معينة (`exdates`).
- **الشغل والإنتاجية**:
  - مهام (To-Do) تتحول لمواعيد في التقويم بضغطة واحدة؛
  - عدّاد وقت مباشر (بيفضل محفوظ لما التطبيق يقفل ويفتح)؛
  - عملاء CRM، فواتير، تصدير **CSV (Excel)** ومولّد **فاتورة HTML**؛
  - تدوير على الأوقات الفاضية (**Free-Busy**) بفواصل أمان؛
  - تحليلات الوقت والضغط برسم بياني؛
  - موارد وقاعات اجتماعات مع كشف التعارضات؛
  - محضر اجتماع (MoM) وقائمة Markdown وتحويل البنود لمهام.
- **مزامنة سحابية E2EE**: **GitHub REST API** (بما فيها ملفات أكبر من 1 ميجا عن طريق Git Blobs API) و**WebDAV** (Nextcloud، Disroot، Yandex) مع كود توصيل وتشخيص للشبكة.
- **استيراد وتصدير**: `.ics` (RFC 5545)، `.bcal`، `.json`، `.bcal-ro`.
- **4 ثيمات**: دهبي (أساسي)، غامق، AMOLED، فاتح + 7 ألوان تمييز.

## تثبيت ملف APK

1. نزّل **`BusyaCalendar-debug.apk`** من قسم [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest).
2. افتح الملف على Android 8.0+ (API 26+) وأكّد التثبيت.
3. من **الإعدادات ← عام** اسمح بالإشعارات (وبالمنبهات الدقيقة لو حابب).
4. اضغط مطول على الشاشة الرئيسية ← **ويدجت ← Busya Calendar**.

## البناء من السورس

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# افتح المشروع في Android Studio (JDK 17 وAndroid SDK 34) وشغّل:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## هيكل المشروع

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # تهيئة قناة الإشعارات
├── MainActivity.kt              # واجهة Compose والصلاحيات واستيراد/تصدير SAF
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # موديلات البيانات وتحويل org.json
├── data/
│   ├── VaultStore.kt            # الخزنة المحلية ودمج LWW
│   ├── RecurrenceEngine.kt      # فك التكرارات (آمنة مع DST)
│   ├── QuickAddParser.kt        # محلل الإضافة السريعة بالروسي
│   ├── IcsCodec.kt              # استيراد/تصدير RFC 5545 (.ics)
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) وWebDAV
│   ├── BusinessLogic.kt         # CRM والفواتير وFree-Busy والتعارضات
│   └── DateUtils.kt             # أدوات التواريخ والمناطق الزمنية
├── notifications/
│   ├── ReminderScheduler.kt     # منبهات AlarmManager الدقيقة
│   ├── ReminderReceiver.kt      # توصيل الإشعارات والتأجيل 10 دقايق
│   └── BootReceiver.kt          # الرجوع بعد إعادة التشغيل
├── widget/
│   ├── WidgetSnapshotStore.kt   # لقطة مواعيد آمنة للويدجت
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2، + Новое، ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (ليستة المواعيد)
└── ui/                          # شاشات Jetpack Compose والثيمات
```

## الرخصة

المشروع مطروح للملكية العامة تحت **[The UNLICENSE](../../LICENSE)**.

</div>
