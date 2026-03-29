# Roadmap: Auto_CoreExtractor

## Overview

Auto_CoreExtractor V1 앱은 기초 프로젝트 세팅부터 시작하여 오디오 인입, 전사 파이프라인, AI 요약 생성 파이프라인, 그리고 최종 UI 화면 통합까지 점진적으로 구축합니다.

## Phases

- [ ] **Phase 1: Project Setup & Core Storage** - 앱 기초 아키텍처 구성 및 Room/DataStore 세팅
- [ ] **Phase 2: Audio Ingestion Pipeline** - BLE 수신, 공유 인텐트, URL 다운로드 구현
- [ ] **Phase 3: Transcription Engine (STT)** - Whisper NDK 및 Gemini 클라우드 모듈 연동
- [ ] **Phase 4: Minutes Generation & AI Integration** - Gemini 2.5 Flash 기반 요약 추출 및 쿼터 관리
- [ ] **Phase 5: UI & Dashboard Integration** - Compose 기반 대시보드, Markdown 뷰어 완성

## Phase Details

### Phase 1: Project Setup & Core Storage
**Goal**: 컴포즈 UI 기반 뼈대, Clean Architecture 및 Hilt DI, 로컬 데이터베이스 구성.
**Depends on**: Nothing
**Requirements**: [INGST-04]
**Success Criteria**:
  1. 의존성 역전 및 Hilt 바인딩이 정상 작동한다.
  2. Room DB 엔티티가 설계대로 동작하고 로컬 파일 시스템 경로가 생성된다.
**Plans**: TBD

### Phase 2: Audio Ingestion Pipeline
**Goal**: 오디오 파일(Plaud, Share Intent, Web URL 등)을 로컬로 수신하는 파이프라인 확보.
**Depends on**: Phase 1
**Requirements**: [INGST-01, INGST-02, INGST-03]
**Success Criteria**:
  1. 백그라운드 서비스에서 BLE 이벤트를 감지할 수 있다.
  2. 외부 공유/URL을 통해 음원 파일이 앱 내부 캐시 폴더에 떨어지고 DB가 생성된다.
**Plans**: TBD

### Phase 3: Transcription Engine (STT)
**Goal**: 오디오 파일에서 한국어 텍스트를 추출하는 오프라인/온라인 엔진 구현.
**Depends on**: Phase 2
**Requirements**: [STT-01, STT-02, STT-03]
**Success Criteria**:
  1. WorkManager를 통해 백그라운드에서 오디오가 텍스트 변환된다.
  2. 에러 발생 시 처리 및 백오프 로직이 작동한다.
**Plans**: TBD

### Phase 4: Minutes Generation & AI Integration
**Goal**: Gemini API를 호출하여 구조화된 회의록 요약과 프롬프트 처리를 수행한다.
**Depends on**: Phase 3
**Requirements**: [MIN-01, MIN-02, MIN-03]
**Success Criteria**:
  1. STT 결과를 바탕으로 Markdown 형태의 회의록이 정상 응답된다.
  2. 쿼터가 기록되고 한계에 다다르면 알림이나 방어 로직이 수행된다.
**Plans**: TBD

### Phase 5: UI & Dashboard Integration
**Goal**: 모든 파이프라인을 엮어 사용자 화면(대시보드)에 제공.
**Depends on**: Phase 4
**Requirements**: [UI-01, UI-02, UI-03, UI-04]
**Success Criteria**:
  1. 사용자가 변환 진행 상태(배지)와 회의록 목록을 명확히 볼 수 있다.
  2. 하이브리드 모드 선택 동작과 결과물 공유 기능이 문제없이 구동된다.
**Plans**: TBD

## Progress

**Execution Order:**
Phases execute in numeric order: 1 → 2 → 3 → 4 → 5

| Phase | Plans Complete | Status | Completed |
|-------|----------------|--------|-----------|
| 1. Project Setup | 1/1 | Complete | 2026-03-29 |
| 2. Audio Ingestion | 1/1 | Complete | 2026-03-29 |
| 3. Transcription Engine | 1/1 | Complete | 2026-03-29 |
| 4. Minutes Generation | 1/1 | Complete | 2026-03-29 |
| 5. UI Integration | 1/1 | Complete | 2026-03-29 |
