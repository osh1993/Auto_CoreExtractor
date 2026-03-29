# Auto_CoreExtractor

## What This Is

Auto_CoreExtractor는 음성 녹음부터 구조화된 회의록 작성까지의 전 과정을 자동화하는 Android 네이티브 앱입니다. (이전 명칭: Auto Minuting) 
회의 종료 후 Plaud 녹음기를 연결하면 완성된 회의록을 자동으로 받아볼 수 있는 파이프라인을 제공합니다. 

## Core Value

사용자의 수동 개입을 최소화하는 **Zero-Click 파이프라인**을 제공하는 것입니다. 

## Requirements

### Validated

(None yet — ship to validate)

### Active

- [ ] 오프라인 중심의 온디바이스 전사 (Whisper NDK) 연동 
- [ ] 클라우드 기반 전사 지원 (Gemini STT) 
- [ ] Gemini 2.5 Flash를 활용한 회의록 요약 (액션 아이템, 요약 등 구조화 생성) 
- [ ] BLE 자동 수신 (Plaud 기기 연동)
- [ ] 외부 앱 (삼성 녹음앱 공유, web.plaud.ai URL) 수신 파이프라인 빌드 
- [ ] 사용자가 커스텀하게 선택할 수 있는 템플릿/프롬프트 설정 UI 
- [ ] Material 3 기반의 Compose UI 및 대시보드 구조화 구현 

### Out of Scope

- [iOS 버전 지원] — 안드로이드 특화 시스템 레벨(BLE, 백그라운드, 인텐트)에 깊게 의존하므로 제외 
- [실시간 스트리밍 전사] — 녹음 완료 후 파일을 배치 처리하는 방식을 선호 
- [Plaud 클라우드 의존] — 프라이버시, 오프라인 지원을 위해 로컬/직접 API 호출을 고집

## Context

- Kotlin 2.3.20, Compose, Room, WorkManager 활용 
- Clean Architecture / MVVM + UDF (Unidirectional Data Flow) 아키텍처 사용 
- Plaud SDK 적용 

## Constraints

- **[플랫폼]**: Android 12 이상 (API 31+) — 최신 기능과 권한 정책(Foreground Service 등) 반영 
- **[핵심 리소스]**: Google Gemini API — 무료 티어 쿼터 관리, 백오프 로직 구현 
- **[보안 및 스토리지]**: 무거운 오디오 파일은 로컬 스토리지에, 메타데이터는 Room DB에 분리 저장 

## Key Decisions

| Decision | Rationale | Outcome |
|----------|-----------|---------|
| STT 엔진 추상화 파서 패턴 적용 | Gemini/Whisper 변환 유연성 제공 | — Pending |
| Plaud SDK 캡슐화 (Interface 스텁화) | 리버스 엔지니어링 및 버전업 리스크 최소화 | — Pending |
| Markdown 렌더링 내재화 | 무거운 외부 뷰어 제거, Compose AnnotatedString 응용 | — Pending |

## Evolution

This document evolves at phase transitions and milestone boundaries.

**After each phase transition** (via `/gsd-transition`):
1. Requirements invalidated? → Move to Out of Scope with reason
2. Requirements validated? → Move to Validated with phase reference
3. New requirements emerged? → Add to Active
4. Decisions to log? → Add to Key Decisions
5. "What This Is" still accurate? → Update if drifted

**After each milestone** (via `/gsd-complete-milestone`):
1. Full review of all sections
2. Core Value check — still the right priority?
3. Audit Out of Scope — reasons still valid?
4. Update Context with current state

---
*Last updated: 2026-03-29 after initialization*
