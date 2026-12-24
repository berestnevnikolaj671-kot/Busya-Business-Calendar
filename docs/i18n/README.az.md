<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · **🇦🇿 Azərbaycanca** · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** **Kotlin (Jetpack Compose / Material 3)** ilə yaradılmış yerli Android tətbiqidir — **Zero-Knowledge ucdan-uca şifrələmə (E2EE)**, etibarlı dəqiq sistem bildirişləri və ölçüsü dəyişdirilə bilən əsas ekran vidceti olan müstəqil biznes təqvimi.

## Əsas Xüsusiyyətlər

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — bütün tədbirlər, tapşırıqlar, müştərilər və hesablaşmalar birbaşa cihazda şifrələnir. `busya-cal-e2ee-v2` (`.bcal`) konteyner formatı müstəqil veb versiya ilə 100% uyğundur.
- **Gizli kontur («ikiqat dib»)** — məxfi təqvimləri gizlətmək üçün ikinci müstəqil şifrə.
- **Yalnız oxumaq üçün qonaq paketi (`.bcal-ro`)** — şəxsi tədbir adlarını avtomatik gizlətməklə təqvimi «yalnız oxumaq üçün» paylaşmaq.
- **Etibarlı dəqiq bildirişlər (`AlarmManager`)** — `setExactAndAllowWhileIdle()` dəqiq zəngləri, `IMPORTANCE_HIGH` kanalı, səs, titrəmə, **«10 dəq təxirə sal» (Snooze)** düyməsi, yenidən başladıqdan sonra bərpa (`BootReceiver`) və Android 13+ `POST_NOTIFICATIONS` icazə axını. Gizli təqvimlər heç vaxt bildirişlərə sızmır.
- **Əsas ekran vidceti (`4×2`, ölçüsü dəyişən)** — növbəti 7 günün hadisələrini göstərən qara-qızılı vidcet, **`+ Новое`** (ifadələrlə sürətli əlavə) və **`⟳`** (yeniləmə) düymələri, məxfilik seçimləri (şəxsi hadisələri maskalama, gizli təqvimləri tam istisna etmə).
- **5 təqvim görünüşü**: Ay, Həftə, Gün (ikinci vaxt zonası dəstəyi ilə), Gündəlik, İllik istilik xəritəsi + KPI paneli.
- **Rus dilində sürətli əlavə**: nisbi tarixləri, həftə günlərini, `dd.MM`, saatları, müddətləri və `#teqləri` tanıyır.
- **Təkrarlar (RRULE)**: gündəlik, iş günləri, seçilmiş həftə günləri, aylıq, illik, `COUNT`/`UNTIL` və istisna tarixləri (`exdates`).
- **Biznes və məhsuldarlıq**:
  - təqvim hadisələrinə çevrilə bilən tapşırıqlar (To-Do);
  - canlı vaxt izləyicisi (tətbiq yenidən başladıqdan sonra qalır);
  - CRM müştəriləri, hesablaşma, **CSV (Excel)** ixracı və **HTML hesab-faktura** generatoru;
  - buferlərlə boş vaxt pəncərəsi (**Free-Busy**) axtarışı;
  - diaqramlı vaxt və yüklənmə analitikası;
  - münaqişə yoxlanışı olan resurslar / iclas otaqları;
  - görüş protokolu (MoM), Markdown yoxlama siyahısı və bəndlərin tapşırığa çevrilməsi.
- **E2EE bulud sinxronizasiyası**: **GitHub REST API** (Git Blobs API ilə > 1 MB fayllar daxil) və **WebDAV** (Nextcloud, Disroot, Yandex), qoşulma kodu və şəbəkə diaqnostikası.
- **İdxal və ixrac**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 mövzu**: Qızılı (susmaya görə), Tünd, AMOLED, Açıq + 7 vurğu rəngi.

## APK Quraşdırılması

1. [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest) bölməsindən **`BusyaCalendar-debug.apk`** yükləyin.
2. Faylı Android 8.0+ (API 26+) cihazında açıb quraşdırmanı təsdiqləyin.
3. **Parametrlər → Ümumi** bölməsində bildirişlərə (və istəyə görə dəqiq zənglərə) icazə verin.
4. Əsas ekrana uzun toxunun → **Vidcetlər → Busya Calendar**.

## Mənbədən Yığma

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Android Studio (JDK 17, Android SDK 34) ilə açıb icra edin:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Layihənin Strukturu

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Bildiriş kanalının işə salınması
├── MainActivity.kt              # Compose UI, icazələr, SAF idxal/ixrac
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Məlumat modelləri və org.json serializasiyası
├── data/
│   ├── VaultStore.kt            # Yerli seyf və LWW birləşdirməsi
│   ├── RecurrenceEngine.kt      # Təkrarların açılması (DST-safe)
│   ├── QuickAddParser.kt        # Rus dilində sürətli əlavə analizatoru
│   ├── IcsCodec.kt              # RFC 5545 (.ics) idxal/ixrac
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) və WebDAV
│   ├── BusinessLogic.kt         # CRM, hesablaşma, Free-Busy, münaqişələr
│   └── DateUtils.kt             # Tarix və vaxt zonası alətləri
├── notifications/
│   ├── ReminderScheduler.kt     # Dəqiq AlarmManager zəngləri
│   ├── ReminderReceiver.kt      # Bildiriş çatdırılması və Snooze 10 dəq
│   └── BootReceiver.kt          # Yenidən başladıqdan sonra bərpa
├── widget/
│   ├── WidgetSnapshotStore.kt   # Vidcet üçün təhlükəsiz tədbir şəkli
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (tədbirlər siyahısı)
└── ui/                          # Jetpack Compose ekranları və mövzular
```

## Lisenziya

**[The UNLICENSE](../../LICENSE)** altında ictimai mülkiyyətə buraxılıb.
