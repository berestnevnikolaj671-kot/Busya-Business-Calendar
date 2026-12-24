<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · **🇰🇵 조선말** · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya Business Calendar

[![License: Unlicense](https://img.shields.io/badge/license-Unlicense-d4af37.svg)](../../LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%208.0%2B-2ecc71.svg)]()
[![Language](https://img.shields.io/badge/language-Kotlin%20%2B%20Compose-7f52ff.svg)]()
[![Encryption](https://img.shields.io/badge/E2EE-AES--256--GCM-d4af37.svg)]()
[![Release](https://img.shields.io/badge/release-v2.0.0-4f7cff.svg)](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/tag/v2.0.0)

**Busya Business Calendar**는 **Kotlin(Jetpack Compose / Material 3)**으로 구축된 본래의 Android 응용프로그람으로서 **Zero-Knowledge 끝대끝 암호화(E2EE)**, 신뢰할 수 있는 정확한 체계 알림 및 크기 조절 가능한 첫 화면 위제트를 갖춘 자율적인 사업용 달력입니다.

## 주요 기능

- **Zero-Knowledge E2EE(`AES-256-GCM` + `PBKDF2-HMAC-SHA256`)** — 모든 사건, 과업, 고객 및 청구조서가 장치 본기에서 직접 암호화됩니다. `busya-cal-e2ee-v2`(`.bcal`) 보관형식은 자율 웹 판본과 100% 호환됩니다.
- **숨김 금고(«이중 바닥»)** — 비밀 달력을 감추기 위한 둘째 독립 암호.
- **읽기전용 손님 꾸러미(`.bcal-ro`)** — 개인 사건 제목을 자동으로 가리면서 «읽기전용»으로 달력을 전달합니다.
- **신뢰할 수 있는 정확한 알림(`AlarmManager`)** — `setExactAndAllowWhileIdle()` 정밀 자명종, `IMPORTANCE_HIGH` 통로, 소리 및 진동, **«10분 미루기»(Snooze)** 단추, 재기동 후 자동 복구(`BootReceiver`), Android 13+ `POST_NOTIFICATIONS` 권한 요청. 숨김 달력은 결코 알림에 나타나지 않습니다.
- **첫 화면 위제트(`4×2`, 크기 조절 가능)** — 다음 7일간 다가오는 사건 목록을 굴려보는 검은색·금색 위제트, **`+ Новое`**(문구 빠른 추가) 및 **`⟳`**(새로고침) 단추, 사생활 설정(개인 사건 가리기, 숨김 달력 완전 제외).
- **5가지 달력 보기**: 월, 주, 일(둘째 시간대 지원), 일정목록, 년간 열지도 + KPI 판.
- **로씨야어 빠른 입력**: 상대 날짜, 요일(`пн..вс`), 날짜(`25.12`), 시각(`в 15:30`), 기간(`на 1.5ч`, `на 45м`), `#표식`을 인식합니다.
- **반복(RRULE)** — 매일, 평일, 지정 요일, 매월, 매년, `COUNT`/`UNTIL`, 특정 날짜 제외(`exdates`).
- **사업 및 생산성**:
  - 달력 사건으로 전환 가능한 할일(To-Do);
  - 실시간 작업시간 추적기(응용프로그람 재기동 후에도 유지);
  - CRM 고객, 청구서, **CSV(Excel)** 내보내기 및 인쇄 가능한 **HTML 청구서** 생성기;
  - 완충 시간을 포함한 빈 시간 찾기(**Free-Busy**);
  - 도표를 갖춘 시간 및 부담 분석;
  - 충돌검사가 있는 자원 / 회의실;
  - 회의록(MoM), Markdown 확인목록 및 항목의 과업 전환.
- **E2EE 구름 동기화**: **GitHub REST API**(Git Blobs API로 1 MB 초과 화일 포함) 및 **WebDAV**(Nextcloud, Disroot, Yandex), 접속 부호 및 망 진단.
- **가져오기 및 내보내기**: `.ics`(RFC 5545), `.bcal`, `.json`, `.bcal-ro`.
- **4가지 주제**: 금색(기본), 어두움, AMOLED, 밝음 + 7가지 강조색.

## APK 설치

1. [Releases](https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar/releases/latest)에서 **`BusyaCalendar-debug.apk`**를 내려받으십시오.
2. Android 8.0+(API 26+)에서 화일을 열고 설치를 확인하십시오.
3. **설정 → 일반**에서 알림 권한(및 선택적으로 정밀 자명종 권한)을 허용하십시오.
4. 첫 화면을 길게 눌러 **위제트 → Busya Calendar**를 선택하십시오.

## 원시코드에서 구축하기

```bash
git clone https://github.com/berestnevnikolaj671-kot/Busya-Business-Calendar.git
cd Busya-Business-Calendar
# Android Studio (JDK 17, Android SDK 34)에서 열고 실행:
# Build -> Build Bundle(s) / APK(s) -> Build APK(s)
```

## 과제 구조

```text
app/src/main/java/org/busya/calendar/
├── BusyaApp.kt                  # 알림 통로 초기화
├── MainActivity.kt              # Compose UI, 권한, SAF 가져오기/내보내기
├── crypto/CryptoEngine.kt       # AES-256-GCM + PBKDF2-HMAC-SHA256
├── model/Models.kt              # 자료 모형 및 org.json 직렬화
├── data/
│   ├── VaultStore.kt            # 본기 금고 및 LWW 병합
│   ├── RecurrenceEngine.kt      # 반복 전개 (DST 안전)
│   ├── QuickAddParser.kt        # 로씨야어 빠른 입력 해석기
│   ├── IcsCodec.kt              # RFC 5545 (.ics) 가져오기/내보내기
│   ├── CloudSyncManager.kt      # GitHub REST API (+Blobs >1MB) 및 WebDAV
│   ├── BusinessLogic.kt         # CRM, 청구, Free-Busy, 충돌 검사
│   └── DateUtils.kt             # 날짜 및 시간대 도구
├── notifications/
│   ├── ReminderScheduler.kt     # 정밀 AlarmManager 자명종
│   ├── ReminderReceiver.kt      # 알림 전달 및 10분 미루기
│   └── BootReceiver.kt          # 재기동 후 복구
├── widget/
│   ├── WidgetSnapshotStore.kt   # 위제트용 안전 사건 찍음
│   ├── BusyaWidgetProvider.kt   # AppWidgetProvider (4x2, + Новое, ⟳)
│   └── BusyaWidgetService.kt    # RemoteViewsService (사건 목록)
└── ui/                          # Jetpack Compose 화면 및 주제
```

## 사용허가

**[The UNLICENSE](../../LICENSE)**에 따라 공공령역으로 공개되였습니다.
