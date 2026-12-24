<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · **🇹🇼 繁體中文** · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** 是一款使用 **Kotlin（Jetpack Compose / Material 3）** 打造的原生 Android 應用程式 — 獨立運作的商務行事曆，具備 **Zero-Knowledge 端對端加密（E2EE）**、精準系統通知與可調整大小的主畫面小工具。

## 核心功能

- **Zero-Knowledge E2EE（`AES-256-GCM` + `PBKDF2-HMAC-SHA256`）** — 所有行程、待辦事項、客戶與帳務資料都在裝置本機直接加密。`busya-cal-e2ee-v2`（`.bcal`）容器格式與獨立網頁版完全相容。
- **隱藏保險庫（「雙重空間」）** — 可使用第二組獨立密碼隱藏機密行事曆。
- **唯讀訪客匯出（`.bcal-ro`）** — 以「僅供檢視」方式分享行事曆，並自動隱藏私人行程標題。
- **可靠的精準系統通知（`AlarmManager`）** — 使用 `setExactAndAllowWhileIdle()`、`IMPORTANCE_HIGH` 通知頻道、音效與震動、**「延後 10 分鐘」（Snooze）**按鈕、重新開機後自動恢復（`BootReceiver`）以及 Android 13+ `POST_NOTIFICATIONS` 權限申請。隱藏行事曆絕不會出現在通知中。
- **主畫面小工具（`4×2`，可調整大小）** — 黑金配色小工具，顯示未來 7 天即將到來的可捲動行程清單，附有 **`+ Новое`**（快速語句新增）與 **`⟳`**（重新整理）按鈕及隱私設定（遮罩私人行程、完全排除隱藏行事曆）。
- **5 種行事曆檢視模式**：月、週、日（支援第二時區）、議程、年度熱力圖 + KPI 儀表板。
- **俄文自然語言快速新增**：可辨識 `сегодня`、`завтра`、`послезавтра`、星期（`пн..вс`）、日期（`25.12`）、時間（`в 15:30`）、時長（`на 1.5ч`、`на 45м`）與 `#標籤`。
- **重複行程（RRULE）** — 每日、工作日、指定星期、每月、每年、`COUNT`/`UNTIL` 與排除特定日期（`exdates`）。
- **商務與生產力工具**：
  - 可一鍵排入行事曆的待辦任務（To-Do）；
  - 即時工時追蹤器（重啟應用程式後保留狀態）；
  - CRM 客戶管理、計費與帳務、**CSV（Excel）**匯出及 **HTML 報價單／發票**產生器；
  - 含緩衝時間的空檔搜尋（**Free-Busy**）；
  - 附圓餅圖的時間與工作負載分析；
  - 資源／會議室衝突偵測；
  - 會議紀錄範本（MoM）、Markdown 檢查清單與項目轉任務功能。
- **E2EE 雲端同步**：**GitHub REST API**（透過 Git Blobs API 支援 > 1 MB 檔案）與 **WebDAV**（Nextcloud、Disroot、Yandex），支援連線代碼複製貼上與網路診斷。
- **匯入與匯出**：`.ics`（RFC 5545）、`.bcal`、`.json`、`.bcal-ro`。
- **4 種外觀主題**：金色（預設）、深色、AMOLED、淺色 + 7 種強調色。

## 安裝 APK

1. 從 [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest) 下載 **`BusyaCalendar-debug.apk`**。
2. 在 Android 8.0+（API 26+）裝置上開啟檔案並確認安裝。
3. 前往 **設定 → 一般** 授予通知權限（以及可選的精準鬧鐘權限）。
4. 長按主畫面 → **小工具 → Busya Calendar**。

## 從原始碼建置

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# 使用 Android Studio（JDK 17、Android SDK 34）開啟並執行：
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## 專案結構

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # 初始化通知頻道
├── MainActivity.kt              # Compose UI、權限、SAF 匯入／匯出
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # 資料模型與 org.json 序列化
├── data/
│   ├── VaultStore.kt            # 本機保險庫與 LWW 合併
│   ├── RecurrenceEngine.kt      # 重複行程展開（DST 安全）
│   ├── QuickAddParser.kt        # 俄文自然語言快速新增剖析器
│   ├── IcsCodec.kt              # RFC 5545（.ics）匯入／匯出
│   ├── CloudSyncManager.kt      # GitHub REST API（+Blobs >1MB）與 WebDAV
│   ├── BusinessLogic.kt         # CRM、計費、發票、Free-Busy、衝突偵測
│   └── DateUtils.kt             # 日期與時區工具
├── notifications/
│   ├── ReminderScheduler.kt     # 精準 AlarmManager 鬧鐘
│   ├── ReminderReceiver.kt      # 通知傳遞與延後 10 分鐘
│   └── BootReceiver.kt          # 重新開機後恢復排程
├── widget/
│   ├── WidgetSnapshotStore.kt   # 小工具專用安全行程快照
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider（4x2、+ Новое、⟳）
│   └── BusyaWidgetService.kt    # RemoteViewsService（行程清單）
└── ui/                          # Jetpack Compose 畫面與主題
```

## 授權條款

依 **[The UNLICENSE](../../LICENSE)** 釋出至公有領域。
