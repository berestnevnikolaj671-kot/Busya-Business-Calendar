<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · **🇰🇷 한국어** · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar**는 **Kotlin(Jetpack Compose / Material 3)**으로 제작된 네이티브 Android 앱으로, **Zero-Knowledge 종단간 암호화(E2EE)**, 신뢰할 수 있는 정확한 시스템 알림, 크기 조절이 가능한 홈 화면 위젯을 제공하는 독립형 비즈니스 캘린더입니다.

## 주요 기능

- **Zero-Knowledge E2EE(`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — 모든 일정, 할 일, 고객, 청구 내역이 기기에서 직접 암호화됩니다. `busya-cal-e2ee-v2`(`.bcal`) 컨테이너 형식은 독립형 웹 버전과 100% 호환됩니다.
- **숨겨진 금고(“이중 바닥”)** — 비밀 캘린더를 숨기기 위한 두 번째 독립 비밀번호.
- **읽기 전용 게스트 패키지(`.bcal-ro`)** — 비공개 일정 제목을 자동으로 가리면서 캘린더를 읽기 전용으로 공유합니다.
- **신뢰할 수 있는 정확한 알림(`AlarmManager`)** — `setExactAndAllowWhileIdle()` 정확한 알람, `IMPORTANCE_HIGH` 채널, 소리·진동, **“10분 뒤 다시 알림”(Snooze)** 버튼, 재부팅 후 자동 복구(`BootReceiver`), Android 13+ `POST_NOTIFICATIONS` 권한 흐름. 숨겨진 캘린더는 알림에 절대 노출되지 않습니다.
- **홈 화면 위젯(`4×2`, 크기 조절 가능)** — 향후 7일 일정을 스크롤해 볼 수 있는 블랙 & 골드 위젯, **`+ Новое`**(문구 빠른 추가) 및 **`⟳`**(새로고침) 버튼, 개인정보 설정(비공개 일정 마스킹, 숨겨진 캘린더 완전 제외).
- **5가지 캘린더 보기**: 월, 주, 일(보조 시간대 지원), 일정 목록, 연간 히트맵 + KPI 패널.
- **러시아어 자연어 빠른 입력**: 상대 날짜, 요일(`пн..вс`), 날짜(`25.12`), 시간(`в 15:30`), 기간(`на 1.5ч`, `на 45м`), `#태그`를 인식합니다.
- **반복(RRULE)** — 매일, 평일, 지정 요일, 매월, 매년, `COUNT`/`UNTIL`, 예외 날짜(`exdates`).
- **비즈니스 및 생산성 도구**:
  - 캘린더 일정으로 바로 전환되는 할 일(To-Do);
  - 앱 재시작 시에도 유지되는 실시간 작업 시간 트래커;
  - CRM 고객 관리, 청구 및 타임시트, **CSV(Excel)** 내보내기, 인쇄 가능한 **HTML 청구서** 생성기;
  - 버퍼 시간을 포함한 빈 시간 찾기(**Free-Busy**);
  - 도넛 차트 기반 시간 및 업무량 분석;
  - 충돌 감지가 포함된 리소스 / 회의실;
  - 회의록(MoM) 템플릿, Markdown 체크리스트, 항목→작업 변환.
- **E2EE 클라우드 동기화**: **GitHub REST API**(Git Blobs API로 1 MB 초과 파일 지원) 및 **WebDAV**(Nextcloud, Disroot, Yandex), 연결 코드 복사/붙여넣기, 네트워크 진단.
- **가져오기 / 내보내기**: `.ics`(RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4가지 테마**: 골드(기본), 다크, AMOLED, 라이트 + 7가지 강조 색상.

## APK 설치

1. [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest)에서 **`BusyaCalendar-debug.apk`**를 다운로드합니다.
2. Android 8.0+(API 26+)에서 파일을 열고 설치를 확인합니다.
3. **설정 → 일반**에서 알림(및 선택적으로 정확한 알람) 권한을 허용합니다.
4. 홈 화면을 길게 누르고 **위젯 → Busya Calendar**를 추가합니다.

## 소스에서 빌드

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Android Studio (JDK 17, Android SDK 34)에서 열고 실행:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## 프로젝트 구조

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # 알림 채널 초기화
├── MainActivity.kt              # Compose UI, 권한, SAF 가져오기/내보내기
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # 데이터 모델 및 org.json 직렬화
├── data/
│   ├── VaultStore.kt            # 로컬 금고 및 LWW 병합
│   ├── RecurrenceEngine.kt      # 반복 전개 (DST 안전)
│   ├── QuickAddParser.kt        # 러시아어 자연어 빠른 입력 파서
│   ├── IcsCodec.kt              # RFC 5545 (.ics) 가져오기/내보내기
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) 및 WebDAV
│   ├── BusinessLogic.kt         # CRM, 청구, Free-Busy, 충돌 감지
│   └── DateUtils.kt             # 날짜 및 시간대 유틸리티
├── notifications/
│   ├── ReminderScheduler.kt     # 정확한 AlarmManager 알람
│   ├── ReminderReceiver.kt      # 알림 전달 및 10분 스누즈
│   └── BootReceiver.kt          # 재부팅 후 재예약
├── widget/
│   ├── WidgetSnapshotStore.kt   # 위젯용 안전한 일정 스냅샷
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (일정 목록)
└── ui/                          # Jetpack Compose 화면 및 테마
```

## 라이선스

**[The UNLICENSE](../../LICENSE)**에 따라 퍼블릭 도메인으로 공개됩니다.
