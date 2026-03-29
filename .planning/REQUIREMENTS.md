# Requirements: Auto_CoreExtractor

**Defined:** 2026-03-29
**Core Value:** 사용자의 수동 개입을 최소화하는 Zero-Click 파이프라인.

## v1 Requirements

### Audio Ingestion
- [ ] **INGST-01**: Foreground Service를 통한 Plaud 기기(BLE) 자동 수신 파이프라인
- [ ] **INGST-02**: 안드로이드 공유 인텐트(Share Intent) 수신 지원
- [ ] **INGST-03**: 클립보드의 web.plaud.ai URL 감지 및 음원 다운로드
- [ ] **INGST-04**: 오디오 파일을 로컬 스토리지에 저장하고 Room DB에 메타데이터 기록 (PENDING_STT 상태)

### Transcription (STT)
- [ ] **STT-01**: whisper.cpp NDK 기반 오프라인 온디바이스 전사 지원
- [ ] **STT-02**: Gemini STT를 이용한 클라우드 기반 전사 지원 (오류 복원/백오프 로직 포함)
- [ ] **STT-03**: WorkManager를 통한 백그라운드 STT 배치 작업 처리

### Minutes Generation
- [ ] **MIN-01**: Gemini 2.5 Flash API 활용하여 전사된 텍스트 요약 (REST API 활용)
- [ ] **MIN-02**: 사용자 기본 설정 템플릿(일반, 액션 아이템 등)에 맞춘 프롬프트 동적 생성
- [ ] **MIN-03**: 쿼터 관리 기능: API 무료 티어 사용량 추적 및 90% 도달 알림

### User Interface
- [ ] **UI-01**: 대시보드 화면(Compose Material 3): 파일 파이프라인 진행 상태(STT, 요약 중 배지) 표시
- [ ] **UI-02**: 하이브리드 모드 제어: 전사 완료 후 사용자가 검토하여 요약 생성을 트리거하는 설정
- [ ] **UI-03**: Markdown 렌더링 뷰어 (텍스트 선택, 서식 자체 파싱 지원)
- [ ] **UI-04**: 결과물 공유: 작성된 회의록을 이메일/다른 앱으로 공유 가능

## Out of Scope

| Feature | Reason |
|---------|--------|
| iOS 앱 지원 | Android 특화 시스템 레벨(BLE, 백그라운드, 인텐트) 구조 의존 |
| 실시간 스트리밍 전사 | 녹음 완료 후 파일을 배치 처리하는 방식 선호 |
| Plaud 클라우드 의존 | 프라이버시, 원활한 오프라인 환경 지원을 위해 로컬 파이프라인 유지 |

## Traceability

| Requirement | Phase | Status |
|-------------|-------|--------|
| INGST-04 | Phase 1 | Complete |
| INGST-01 | Phase 2 | Complete |
| INGST-02 | Phase 2 | Complete |
| INGST-03 | Phase 2 | Complete |
| STT-01 | Phase 3 | Complete |
| STT-02 | Phase 3 | Complete |
| STT-03 | Phase 3 | Complete |
| MIN-01 | Phase 4 | Complete |
| MIN-02 | Phase 4 | Complete |
| MIN-03 | Phase 4 | Complete |
| UI-01 | Phase 5 | Complete |
| UI-02 | Phase 5 | Complete |
| UI-03 | Phase 5 | Complete |
| UI-04 | Phase 5 | Complete |

**Coverage:**
- v1 requirements: 14 total
- Mapped to phases: 14
- Unmapped: 0 ✓

---
*Requirements defined: 2026-03-29*
*Last updated: 2026-03-29 after initial definition*
