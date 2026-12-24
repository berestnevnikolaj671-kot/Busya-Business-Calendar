<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · **🇸🇦 العربية** · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

<div dir="rtl">

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** تطبيق Android أصلي مبني بـ **Kotlin (Jetpack Compose / Material 3)** — تقويم أعمال مستقل مزوّد بـ **تشفير طرفي صفري المعرفة (Zero-Knowledge E2EE)** وتنبيهات نظام دقيقة وأداة شاشة رئيسية قابلة لتغيير الحجم.

## الميزات الرئيسية

- **تشفير Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — تُشفّر جميع الأحداث والمهام والعملاء والفواتير مباشرة على الجهاز. تنسيق الحاوية `busya-cal-e2ee-v2` (`.bcal`) متوافق تماماً مع نسخة الويب المستقلة.
- **خزنة مخفية («قاع مزدوج»)** — كلمة مرور ثانية مستقلة لإخفاء التقاويم السرية.
- **حزمة ضيف للقراءة فقط (`.bcal-ro`)** — مشاركة التقويم «للقراءة فقط» مع إخفاء تلقائي لعناوين الأحداث الخاصة.
- **إشعارات نظام موثوقة (`AlarmManager`)** — منبهات دقيقة `setExactAndAllowWhileIdle()`، قناة `IMPORTANCE_HIGH`، صوت واهتزاز، زر **«تأجيل 10 دقائق» (Snooze)**، استعادة تلقائية بعد إعادة التشغيل (`BootReceiver`) وطلب إذن `POST_NOTIFICATIONS` (Android 13+). لا تتسرب التقاويم المخفية أبداً إلى الإشعارات.
- **أداة الشاشة الرئيسية (`4×2`، قابلة لتغيير الحجم)** — أداة سوداء وذهبية بقائمة قابلة للتمرير لأحداث الأيام السبعة القادمة، وزر **`+ Новое`** (إضافة سريعة بعبارة) وزر **`⟳`** (تحديث) وضوابط خصوصية (إخفاء الأحداث الخاصة واستبعاد التقاويم المخفية كلياً).
- **5 طرق عرض للتقويم**: شهر، أسبوع، يوم (مع دعم منطقة زمنية ثانية)، جدول أعمال، سنة (خريطة حرارية) + لوحة مؤشرات KPI.
- **إضافة سريعة باللغة الروسية**: تتعرف على `сегодня` و`завтра` و`послезавтра` وأيام الأسبوع (`пн..вс`) والتواريخ (`25.12`) والوقت (`в 15:30`) والمدة (`на 1.5ч`، `на 45м`) والوسوم `#tags`.
- **التكرار (RRULE)** — يومياً، أيام العمل، أيام أسبوع محددة، شهرياً، سنوياً، `COUNT`/`UNTIL` واستثناء أيام معينة (`exdates`).
- **الأعمال والإنتاجية**:
  - مهام (To-Do) قابلة للتحويل إلى أحداث في التقويم؛
  - متعقب وقت مباشر (يُحفظ عند إعادة تشغيل التطبيق)؛
  - عملاء CRM، فواتير، تصدير **CSV (Excel)** ومولّد **فاتورة/كشف HTML**؛
  - البحث عن الأوقات المتاحة (**Free-Busy**) مع فواصل أمان؛
  - تحليلات الوقت والعبء مع مخطط بياني؛
  - موارد وقاعات اجتماعات مع كشف التعارضات؛
  - محضر اجتماع (MoM) وقائمة تحقق Markdown وتحويل البنود إلى مهام.
- **مزامنة سحابية E2EE**: **GitHub REST API** (بما يشمل ملفات أكبر من 1 ميجابايت عبر Git Blobs API) و**WebDAV** (Nextcloud، Disroot، Yandex) مع رمز اتصال وتشخيص للشبكة.
- **استيراد وتصدير**: `.ics` (RFC 5545)، `.bcal`، `.json`، `.bcal-ro`.
- **4 سمات**: ذهبية (افتراضية)، داكنة، AMOLED، فاتحة + 7 ألوان تمييز.

## تثبيت ملف APK

1. نزّل **`BusyaCalendar-debug.apk`** من قسم [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest).
2. افتح الملف على Android 8.0+ (API 26+) وأكّد التثبيت.
3. من **الإعدادات ← عام** امنح إذن الإشعارات (وإذن المنبهات الدقيقة اختيارياً).
4. اضغط مطولاً على الشاشة الرئيسية ← **الأدوات ← Busya Calendar**.

## البناء من المصدر

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# افتح المشروع في Android Studio (JDK 17 وAndroid SDK 34) ونفّذ:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## بنية المشروع

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # تهيئة قناة الإشعارات
├── MainActivity.kt              # واجهة Compose والأذونات واستيراد/تصدير SAF
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # نماذج البيانات وتسلسل org.json
├── data/
│   ├── VaultStore.kt            # الخزنة المحلية ودمج LWW
│   ├── RecurrenceEngine.kt      # توسعة التكرارات (آمنة مع DST)
│   ├── QuickAddParser.kt        # محلل الإضافة السريعة بالروسية
│   ├── IcsCodec.kt              # استيراد/تصدير RFC 5545 (.ics)
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) وWebDAV
│   ├── BusinessLogic.kt         # CRM والفوترة والكشوف وFree-Busy والتعارضات
│   └── DateUtils.kt             # أدوات التواريخ والمناطق الزمنية
├── notifications/
│   ├── ReminderScheduler.kt     # منبهات AlarmManager الدقيقة
│   ├── ReminderReceiver.kt      # تسليم الإشعارات والتأجيل 10 دقائق
│   └── BootReceiver.kt          # الاستعادة بعد إعادة التشغيل
├── widget/
│   ├── WidgetSnapshotStore.kt   # لقطة أحداث آمنة للأداة
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2، + Новое، ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (قائمة الأحداث)
└── ui/                          # شاشات Jetpack Compose والسمات
```

## الرخصة

المشروع مطروح في الملكية العامة بموجب **[The UNLICENSE](../../LICENSE)**.

</div>
