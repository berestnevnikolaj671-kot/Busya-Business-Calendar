<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · **🇨🇳 简体中文** · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar** 是一款基于 **Kotlin（Jetpack Compose / Material 3）** 构建的原生 Android 应用 — 独立运行的商务日历，具备 **Zero-Knowledge 端到端加密（E2EE）**、精准系统通知以及可调整大小的桌面小组件。

## 核心功能

- **Zero-Knowledge E2EE（`AES-256-GCM` + `PBKDF2-HMAC-SHA256`）** — 所有日程、任务、客户和账单记录均直接在设备本地加密。`busya-cal-e2ee-v2`（`.bcal`）容器格式与独立网页版完全兼容。
- **隐藏保险库（“双层空间”）** — 通过第二组独立密码隐藏机密日历。
- **只读访客导出（`.bcal-ro`）** — 以只读方式分享日历，并自动隐藏私人日程标题。
- **可靠的精准系统通知（`AlarmManager`）** — 使用 `setExactAndAllowWhileIdle()`、`IMPORTANCE_HIGH` 通知渠道、声音与振动、**“推迟 10 分钟”（Snooze）**按钮、重启后自动恢复（`BootReceiver`）以及 Android 13+ `POST_NOTIFICATIONS` 权限流程。隐藏日历绝不会出现在通知中。
- **桌面小组件（`4×2`，可调整大小）** — 黑金配色小组件，可滚动展示未来 7 天的日程，配备 **`+ Новое`**（短语快速添加）与 **`⟳`**（刷新）按钮及隐私选项（遮罩私人日程、完全排除隐藏日历）。
- **5 种日历视图**：月、周、日（支持第二时区）、日程列表、年度热力图 + KPI 面板。
- **俄语自然语言快速添加**：可识别 `сегодня`、`завтра`、`послезавтра`、星期（`пн..вс`）、日期（`25.12`）、时间（`в 15:30`）、时长（`на 1.5ч`、`на 45м`）及 `#标签`。
- **重复规则（RRULE）** — 每日、工作日、指定星期、每月、每年、`COUNT`/`UNTIL` 及排除特定日期（`exdates`）。
- **商务与效率套件**：
  - 可一键转为日历日程的待办任务（To-Do）；
  - 实时工时追踪器（重启应用后仍会保留）；
  - CRM 客户、计费与账单、**CSV（Excel）**导出以及 **HTML 账单/发票**生成器；
  - 带缓冲时间的空闲时段查找（**Free-Busy**）；
  - 带图表的时间与负载分析；
  - 资源/会议室冲突检测；
  - 会议纪要（MoM）、Markdown 检查清单以及条目转任务功能。
- **E2EE 云端同步**：**GitHub REST API**（通过 Git Blobs API 支持 > 1 MB 文件）与 **WebDAV**（Nextcloud、Disroot、Yandex），支持连接码与网络诊断。
- **导入与导出**：`.ics`（RFC 5545）、`.bcal`、`.json`、`.bcal-ro`。
- **4 套主题**：金色（默认）、深色、AMOLED、浅色 + 7 种强调色。

## 安装 APK

1. 从 [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest) 下载 **`BusyaCalendar-debug.apk`**。
2. 在 Android 8.0+（API 26+）设备上打开文件并确认安装。
3. 在 **设置 → 常规** 中授予通知权限（以及可选的精准闹钟权限）。
4. 长按桌面 → **小组件 → Busya Calendar**。

## 从源码构建

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# 在 Android Studio（JDK 17、Android SDK 34）中打开并运行：
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## 项目结构

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # 初始化通知渠道
├── MainActivity.kt              # Compose UI、权限、SAF 导入/导出
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # 数据模型与 org.json 序列化
├── data/
│   ├── VaultStore.kt            # 本地保险库与 LWW 合并
│   ├── RecurrenceEngine.kt      # 重复规则展开（DST 安全）
│   ├── QuickAddParser.kt        # 俄语自然语言快速添加解析器
│   ├── IcsCodec.kt              # RFC 5545（.ics）导入/导出
│   ├── CloudSyncManager.kt      # GitHub REST API（+Blobs >1MB）与 WebDAV
│   ├── BusinessLogic.kt         # CRM、计费、发票、Free-Busy、冲突检测
│   └── DateUtils.kt             # 日期与时区工具
├── notifications/
│   ├── ReminderScheduler.kt     # 精准 AlarmManager 闹钟
│   ├── ReminderReceiver.kt      # 通知发送与推迟 10 分钟
│   └── BootReceiver.kt          # 重启后恢复调度
├── widget/
│   ├── WidgetSnapshotStore.kt   # 小组件安全日程快照
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider（4x2、+ Новое、⟳）
│   └── BusyaWidgetService.kt    # RemoteViewsService（日程列表）
└── ui/                          # Jetpack Compose 界面与主题
```

## 许可证

依据 **[The UNLICENSE](../../LICENSE)** 释放至公有领域。
