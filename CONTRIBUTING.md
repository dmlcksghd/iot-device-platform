# 기여 규칙

## 작업 흐름

GitHub Flow를 따릅니다. main에는 직접 push할 수 없고, 모든 변경은 PR로 들어갑니다.

1. 할 일을 이슈로 만들고 해당 주차 마일스톤을 지정합니다.
2. main에서 작업 브랜치를 만듭니다.
3. PR을 열고 본문에 `Closes #이슈번호`를 적습니다.
4. squash merge합니다. 머지된 브랜치는 자동으로 지워집니다.

## 브랜치 이름

`<type>/<짧은-설명>` 형식으로 씁니다. type은 아래 커밋 type과 같습니다.

```text
feat/device-registration
fix/ack-timeout
docs/adr-001
```

## 커밋 메시지

[Conventional Commits](https://www.conventionalcommits.org/ko/v1.0.0/)를 따릅니다.

```text
<type>(<scope>): <설명>

<본문: 왜 바꿨는지>
```

| type | 쓰는 때 |
|---|---|
| feat | 새 기능 |
| fix | 버그 수정 |
| refactor | 동작은 그대로 두고 구조만 바꿈 |
| perf | 성능 개선 |
| test | 테스트 추가, 수정 |
| docs | 문서 |
| build | 빌드 설정, 의존성 |
| ci | CI 설정 |
| chore | 그 밖의 잡일 |

- scope는 영어로 쓰고, 생략해도 됩니다. 예: `device`, `command`, `ota`
- 설명은 한국어로 쓰고, 기술 용어는 원래 표기대로 둡니다. "추가", "수정"처럼 끝내고 마침표는 찍지 않습니다.
- 호환이 깨지는 변경은 type 뒤에 `!`를 붙입니다. 예: `feat(api)!: 기기 조회 응답 형식 변경`

```text
feat(device): 기기 등록 API 추가
fix(command): ACK 타임아웃 뒤 재시도가 두 번 나가는 문제 수정
test(ota): Range 이어받기 통합 테스트 추가
```

## PR

- 제목은 커밋 메시지와 같은 형식으로 씁니다. squash merge라서 PR 제목이 main의 커밋 메시지가 됩니다.
- PR 하나에는 기능 하나만 담고, 변경은 400줄 안팎으로 나눕니다.
- 본문의 검증 칸에는 실제로 실행한 명령과 결과를 붙입니다.

## 코드 규칙

| 영역 | 규칙 |
|---|---|
| 포맷 | Palantir Java Format: 들여쓰기 4칸, 한 줄 120자 |
| 언어 | 코드와 식별자는 영어, 문서와 테스트 `@DisplayName`은 한국어 |
| 객체 | DTO는 record로 만듭니다. 엔티티에는 setter를 두지 않습니다. Lombok은 쓰지 않습니다 |
| 예외 | API 오류는 RFC 9457 Problem Details로 응답합니다 |
| 시간 | `Instant`와 주입받은 `Clock`을 씁니다. 테스트에서 기다릴 때는 `Thread.sleep` 대신 Awaitility를 씁니다 |
| 로그 | 토큰, 비밀번호는 남기지 않습니다. 기기 ID, 명령 ID는 로그 필드로 남깁니다 |
| 테스트 | 단위 테스트와 통합 테스트를 나눕니다. 통합 테스트는 Testcontainers로 실제 MySQL과 HiveMQ를 띄웁니다. 검증은 AssertJ로 씁니다 |
| 비밀값 | 저장소에 넣지 않습니다. 환경 변수나 GitHub Secrets를 씁니다 |
| 버전 | Docker 이미지와 라이브러리 버전을 고정합니다. `latest`는 쓰지 않습니다 |
