<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · **🇮🇷 فارسی** · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

<div dir="rtl">

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** یک اپلیکیشن بومی Android ساخته‌شده با **Kotlin (Jetpack Compose / Material 3)** است — یک تقویم کاری مستقل با **رمزنگاری سرتاسری دانایی صفر (Zero-Knowledge E2EE)**، اعلان‌های دقیق سیستمی و ویجت قابل تغییر اندازه برای صفحه اصلی.

## ویژگی‌های کلیدی

- **رمزنگاری Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — تمام رویدادها، کارها، مشتریان و صورت‌حساب‌ها مستقیماً روی دستگاه رمزنگاری می‌شوند. قالب `busya-cal-e2ee-v2` (`.bcal`) کاملاً با نسخه وب مستقل سازگار است.
- **گاوصندوق مخفی («کف دوتایی»)** — گذرواژه مستقل دوم برای پنهان کردن تقویم‌های محرمانه.
- **بسته مهمان فقط‌خواندنی (`.bcal-ro`)** — اشتراک‌گذاری تقویم به‌صورت فقط‌خواندنی با پنهان‌سازی خودکار عنوان رویدادهای خصوصی.
- **اعلان‌های دقیق و مطمئن (`AlarmManager`)** — زنگ‌های دقیق `setExactAndAllowWhileIdle()`، کانال `IMPORTANCE_HIGH`، صدا، لرزش، دکمه **«تعویق ۱۰ دقیقه» (Snooze)**، بازیابی خودکار پس از راه‌اندازی مجدد (`BootReceiver`) و درخواست مجوز `POST_NOTIFICATIONS` (Android 13+). تقویم‌های مخفی هرگز در اعلان‌ها ظاهر نمی‌شوند.
- **ویجت صفحه اصلی (`4×2`، قابل تغییر اندازه)** — ویجت مشکی و طلایی با فهرست قابل اسکرول رویدادهای ۷ روز آینده، دکمه‌های **`+ Новое`** (افزودن سریع با عبارت) و **`⟳`** (تازه‌سازی) و کنترل‌های حریم خصوصی (پوشاندن رویدادهای خصوصی و حذف کامل تقویم‌های مخفی).
- **۵ نمای تقویم**: ماه، هفته، روز (با پشتیبانی از منطقه زمانی دوم)، برنامه روزانه، نقشه حرارتی سالانه + پنل KPI.
- **افزودن سریع به زبان روسی**: تاریخ‌های نسبی، روزهای هفته، `dd.MM`، ساعت، مدت‌زمان و `#برچسب‌ها` را تشخیص می‌دهد.
- **تکرار (RRULE)** — روزانه، روزهای کاری، روزهای انتخابی هفته، ماهانه، سالانه، `COUNT`/`UNTIL` و استثنای روزها (`exdates`).
- **کسب‌وکار و بهره‌وری**:
  - کارهای (To-Do) قابل تبدیل به رویداد تقویم؛
  - زمان‌سنج زنده کار (پس از راه‌اندازی مجدد برنامه حفظ می‌شود)؛
  - مشتریان CRM، صورت‌حساب، خروجی **CSV (Excel)** و سازنده **فاکتور HTML**؛
  - جستجوی زمان‌های خالی (**Free-Busy**) با حاشیه امن؛
  - تحلیل زمان و بار کاری با نمودار؛
  - منابع و اتاق‌های جلسه با بررسی تداخل؛
  - صورت‌جلسه (MoM)، چک‌لیست Markdown و تبدیل بندها به کار.
- **همگام‌سازی ابری E2EE**: **GitHub REST API** (شامل فایل‌های > ۱ مگابایت از طریق Git Blobs API) و **WebDAV** (Nextcloud، Disroot، Yandex)، کد اتصال و عیب‌یابی شبکه.
- **ورود و خروج**: `.ics` (RFC 5545)، `.bcal`، `.json`، `.bcal-ro`.
- **۴ پوسته**: طلایی (پیش‌فرض)، تاریک، AMOLED، روشن + ۷ رنگ تاکیدی.

## نصب APK

1. فایل **`BusyaCalendar-debug.apk`** را از بخش [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest) دانلود کنید.
2. فایل را روی Android 8.0+ (API 26+) باز کرده و نصب را تایید کنید.
3. در **تنظیمات ← عمومی** مجوز اعلان‌ها (و در صورت تمایل زنگ‌های دقیق) را بدهید.
4. صفحه اصلی را نگه دارید ← **ویجت‌ها ← Busya Calendar**.

## ساخت از کد منبع

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# پروژه را در Android Studio (JDK 17 و Android SDK 34) باز کنید و اجرا نمایید:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## ساختار پروژه

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # راه‌اندازی کانال اعلان‌ها
├── MainActivity.kt              # Compose UI، مجوزها، ورود/خروج SAF
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # مدل‌های داده و سریال‌سازی org.json
├── data/
│   ├── VaultStore.kt            # گاوصندوق محلی و ادغام LWW
│   ├── RecurrenceEngine.kt      # بسط تکرارها (ایمن برای DST)
│   ├── QuickAddParser.kt        # تجزیه‌گر افزودن سریع به روسی
│   ├── IcsCodec.kt              # ورود/خروج RFC 5545 (.ics)
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) و WebDAV
│   ├── BusinessLogic.kt         # CRM، صورت‌حساب، Free-Busy، تداخل‌ها
│   └── DateUtils.kt             # ابزارهای تاریخ و منطقه زمانی
├── notifications/
│   ├── ReminderScheduler.kt     # زنگ‌های دقیق AlarmManager
│   ├── ReminderReceiver.kt      # ارسال اعلان و تعویق ۱۰ دقیقه
│   └── BootReceiver.kt          # بازیابی پس از راه‌اندازی مجدد
├── widget/
│   ├── WidgetSnapshotStore.kt   # تصویر امن رویدادها برای ویجت
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2، + Новое، ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (فهرست رویدادها)
└── ui/                          # صفحه‌های Jetpack Compose و پوسته‌ها
```

## مجوز

تحت مجوز **[The UNLICENSE](../../LICENSE)** در مالکیت عمومی منتشر شده است.

</div>
