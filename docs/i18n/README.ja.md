<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · **🇯🇵 日本語** · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** は、**Kotlin（Jetpack Compose / Material 3）** で構築されたネイティブ Android アプリです。**ゼロ知識エンドツーエンド暗号化（E2EE）**、正確なシステム通知、サイズ変更可能なホーム画面ウィジェットを備えた自立型ビジネスカレンダーです。

## 主な機能

- **ゼロ知識 E2EE（`AES-256-GCM` + `PBKDF2-HMAC-SHA256`）** — すべての予定・タスク・顧客・請求データを端末内で直接暗号化。`busya-cal-e2ee-v2`（`.bcal`）コンテナ形式はスタンドアロン Web 版と 100% 互換。
- **隠し保管庫（「二重底」）** — 秘密のカレンダーを隠すための第 2 の独立パスワード。
- **読み取り専用ゲストパッケージ（`.bcal-ro`）** — プライベート予定のタイトルを自動で伏せつつ、読み取り専用でカレンダーを共有。
- **確実なシステム通知（`AlarmManager`）** — `setExactAndAllowWhileIdle()` による正確なアラーム、`IMPORTANCE_HIGH` チャンネル、音・バイブ、**「10 分スヌーズ」（Snooze）** ボタン、再起動後の自動復旧（`BootReceiver`）、Android 13+ の `POST_NOTIFICATIONS` 権限対応。隠しカレンダーは通知に一切漏れません。
- **ホーム画面ウィジェット（`4×2`、サイズ変更可）** — 今後 7 日間の予定をスクロール表示する黒×金ウィジェット。**`+ Новое`**（クイック追加）・**`⟳`**（更新）ボタン、プライバシー設定（プライベート予定のマスク、隠しカレンダーの除外）を搭載。
- **5 種類のカレンダービュー**：月・週・日（第 2 タイムゾーン対応）・予定一覧・年間ヒートマップ + KPI パネル。
- **ロシア語の自然言語クイック入力**：相対日付・曜日（`пн..вс`）・日付（`25.12`）・時刻（`в 15:30`）・所要時間（`на 1.5ч`、`на 45м`）・`#タグ` を解析。
- **繰り返し（RRULE）** — 毎日・平日・指定曜日・毎月・毎年・`COUNT`/`UNTIL`・除外日（`exdates`）。
- **ビジネス＆生産性機能**：
  - ワンタップで予定に変換できる To-Do タスク；
  - アプリ再起動後も維持されるリアルタイム作業時間トラッカー；
  - CRM 顧客管理・請求・**CSV（Excel）**出力・印刷用 **HTML 請求書**生成；
  - バッファ付き空き時間検索（**Free-Busy**）；
  - ドーナツグラフ付きの時間・負荷分析；
  - 競合検出付きのリソース／会議室管理；
  - 議事録テンプレート（MoM）・Markdown チェックリスト・タスク変換。
- **E2EE クラウド同期**：**GitHub REST API**（Git Blobs API 経由で 1 MB 超ファイルにも対応）と **WebDAV**（Nextcloud・Disroot・Yandex）、接続コード、ネットワーク診断。
- **インポート／エクスポート**：`.ics`（RFC 5545）、`.bcal`、`.json`、`.bcal-ro`。
- **4 種類のテーマ**：ゴールド（既定）、ダーク、AMOLED、ライト + 7 色のアクセントカラー。

## APK のインストール

1. [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest) から **`BusyaCalendar-debug.apk`** をダウンロードします。
2. Android 8.0+（API 26+）でファイルを開き、インストールを承認します。
3. **設定 → 一般** から通知権限（必要に応じて正確なアラーム権限）を許可します。
4. ホーム画面を長押し → **ウィジェット → Busya Calendar** を選択します。

## ソースからビルド

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Android Studio（JDK 17、Android SDK 34）で開いて実行：
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## プロジェクト構成

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # 通知チャンネルの初期化
├── MainActivity.kt              # Compose UI・権限・SAF インポート／エクスポート
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # データモデルと org.json シリアライズ
├── data/
│   ├── VaultStore.kt            # ローカル保管庫と LWW マージ
│   ├── RecurrenceEngine.kt      # 繰り返し展開（DST 対応）
│   ├── QuickAddParser.kt        # ロシア語自然言語クイック入力パーサー
│   ├── IcsCodec.kt              # RFC 5545（.ics）入出力
│   ├── CloudSyncManager.kt      # GitHub REST API（+Blobs >1MB）と WebDAV
│   ├── BusinessLogic.kt         # CRM・請求・Free-Busy・競合検出
│   └── DateUtils.kt             # 日付とタイムゾーン処理
├── notifications/
│   ├── ReminderScheduler.kt     # 正確な AlarmManager アラーム
│   ├── ReminderReceiver.kt      # 通知配信と 10 分スヌーズ
│   └── BootReceiver.kt          # 再起動後の再スケジュール
├── widget/
│   ├── WidgetSnapshotStore.kt   # ウィジェット用の安全な予定スナップショット
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider（4x2、+ Новое、⟳）
│   └── BusyaWidgetService.kt    # RemoteViewsService（予定一覧）
└── ui/                          # Jetpack Compose 画面とテーマ
```

## ライセンス

**[The UNLICENSE](../../LICENSE)** の下でパブリックドメインとして公開されています。
