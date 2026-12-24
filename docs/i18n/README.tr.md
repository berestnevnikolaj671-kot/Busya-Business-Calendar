<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · **🇹🇷 Türkçe**
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar**, **Kotlin (Jetpack Compose / Material 3)** ile geliştirilmiş yerel bir Android uygulamasıdır — **Zero-Knowledge uçtan uca şifreleme (E2EE)**, güvenilir kesin sistem bildirimleri ve boyutu değiştirilebilir ana ekran widget'ına sahip bağımsız bir iş takvimidir.

## Temel Özellikler

- **Zero-Knowledge E2EE (`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — tüm etkinlikler, görevler, müşteriler ve faturalandırma kayıtları doğrudan cihazda şifrelenir. `busya-cal-e2ee-v2` (`.bcal`) kapsayıcı biçimi bağımsız web sürümüyle %100 uyumludur.
- **Gizli kasa (“çift taban”)** — gizli takvimleri saklamak için ikinci bağımsız parola.
- **Salt okunur misafir paketi (`.bcal-ro`)** — özel etkinlik başlıklarını otomatik olarak gizleyerek takvimi salt okunur paylaşma.
- **Güvenilir kesin bildirimler (`AlarmManager`)** — `setExactAndAllowWhileIdle()`, `IMPORTANCE_HIGH` kanalı, ses, titreşim, **“10 dk ertele” (Snooze)** düğmesi, yeniden başlatma sonrası kurtarma (`BootReceiver`) ve Android 13+ `POST_NOTIFICATIONS` izin akışı. Gizli takvimler asla bildirimlere sızmaz.
- **Ana ekran widget'ı (`4×2`, yeniden boyutlandırılabilir)** — önümüzdeki 7 günün kaydırılabilir etkinlik listesini gösteren siyah-altın widget, **`+ Новое`** (hızlı ifade ekleme) ve **`⟳`** (yenile) düğmeleri ve gizlilik kontrolleri (özel etkinlikleri maskeleme, gizli takvimleri tamamen hariç tutma).
- **5 takvim görünümü**: Ay, Hafta, Gün (isteğe bağlı ikinci saat dilimiyle), Ajanda, Yıllık ısı haritası + KPI paneli.
- **Doğal dilde hızlı ekleme (Rusça)**: göreli tarihleri, haftanın günlerini, `dd.MM`, saatleri, süreleri ve `#etiketleri` algılar.
- **Tekrarlama (RRULE)**: günlük, hafta içi, özel haftalık günler, aylık, yıllık, `COUNT`/`UNTIL` ve istisna tarihleri (`exdates`).
- **İş ve Verimlilik Araçları**:
  - tek dokunuşla takvime aktarılabilen yapılacaklar (To-Do);
  - uygulama yeniden başlatıldığında korunan canlı çalışma süresi takipçisi;
  - CRM müşterileri, faturalandırma, **CSV (Excel)** dışa aktarma ve yazdırılabilir **HTML fatura** oluşturucu;
  - tamponlu boş zaman aralığı (**Free-Busy**) bulucu;
  - halka grafikli zaman ve iş yükü analizi;
  - çakışma algılamalı kaynaklar / toplantı odaları;
  - toplantı tutanağı (MoM), Markdown kontrol listeleri ve maddeleri göreve dönüştürme.
- **E2EE bulut eşitleme**: **GitHub REST API** (Git Blobs API üzerinden > 1 MB dosyalar dahil) ve **WebDAV** (Nextcloud, Disroot, Yandex), bağlantı kodu ve ağ tanılaması.
- **İçe ve Dışa Aktarma**: `.ics` (RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4 tema**: Altın (varsayılan), Koyu, AMOLED, Açık + 7 vurgu rengi.

## APK Kurulumu

1. [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest) sayfasından **`BusyaCalendar-debug.apk`** dosyasını indirin.
2. Dosyayı Android 8.0+ (API 26+) üzerinde açıp kurulumu onaylayın.
3. **Ayarlar → Genel** bölümünden bildirim (ve isteğe bağlı kesin alarm) iznini verin.
4. Ana ekrana uzun basın → **Widget'lar → Busya Calendar**.

## Kaynaktan Derleme

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Android Studio (JDK 17, Android SDK 34) içinde açıp çalıştırın:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## Proje Yapısı

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # Bildirim kanalını başlatma
├── MainActivity.kt              # Compose UI, izinler, SAF içe/dışa aktarma
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # Veri modelleri ve org.json serileştirme
├── data/
│   ├── VaultStore.kt            # Yerel kasa ve LWW birleştirme
│   ├── RecurrenceEngine.kt      # DST güvenli tekrarlama açılımı
│   ├── QuickAddParser.kt        # Rusça hızlı ekleme ayrıştırıcısı
│   ├── IcsCodec.kt              # RFC 5545 (.ics) içe/dışa aktarma
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) ve WebDAV
│   ├── BusinessLogic.kt         # CRM, faturalandırma, Free-Busy, çakışmalar
│   └── DateUtils.kt             # Tarih ve saat dilimi araçları
├── notifications/
│   ├── ReminderScheduler.kt     # Kesin AlarmManager alarmları
│   ├── ReminderReceiver.kt      # Bildirim iletimi ve 10 dk erteleme
│   └── BootReceiver.kt          # Yeniden başlatma sonrası kurtarma
├── widget/
│   ├── WidgetSnapshotStore.kt   # Widget için güvenli etkinlik anlık görüntüsü
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (etkinlik listesi)
└── ui/                          # Jetpack Compose ekranları ve temalar
```

## Lisans

**[The UNLICENSE](../../LICENSE)** kapsamında kamu malı olarak yayınlanmıştır.
