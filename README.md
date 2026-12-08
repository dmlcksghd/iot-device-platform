# iot-device-platform

가상 기기로 검증하는 커넥티드 디바이스 백엔드입니다. 실제 기기 없이 가상 기기 여러 대가 MQTT로 서버에 붙어 상태를 보고하고, 서버 명령을 받고, 펌웨어를 내려받습니다. 응답 지연, 메시지 유실과 중복, 대량 재접속 같은 장애 상황을 테스트와 측정으로 보여 주는 것이 목표입니다.

## 진행 상태

0주차: 저장소와 개발 환경을 준비하고 있습니다. 주차별 계획과 진행 상황은 [마일스톤](https://github.com/dmlcksghd/iot-device-platform/milestones)에서 볼 수 있습니다.

## 만들 것

1. 기기 등록과 인증
2. 상태 보고와 기기 상태 관리
3. 명령 전달, 응답 확인, 재시도와 중복 제거
4. 펌웨어 업데이트(OTA): 다운로드, 체크섬 확인, 중단 후 이어받기
5. 앱용 REST API
6. 대시보드, 알림, 장애 대응 절차서

## 기술 스택

| 영역 | 선택 |
|---|---|
| 언어, 런타임 | Java 25, Eclipse Temurin |
| 프레임워크 | Spring Boot 4.2 |
| 빌드 | Gradle |
| 메시징 | MQTT, HiveMQ |
| CI | GitHub Actions |

버전과 선택 이유는 [결정 기록](docs/adr/)에 정리합니다.

## 빌드와 실행

JDK 25 Temurin이 필요합니다. Gradle은 Wrapper가 알아서 내려받습니다. 서버 `platform-api`와 가상 기기 `device-simulator`는 따로 실행합니다. 모듈을 나눈 이유는 [ADR-003](docs/adr/0003-modules.md)에 있습니다.

```bash
./gradlew build
./gradlew :platform-api:bootRun
./gradlew :device-simulator:run
```

## 기여 규칙

브랜치, 커밋, PR, 코드 규칙은 [CONTRIBUTING.md](CONTRIBUTING.md)에 있습니다.

## 라이선스

[MIT](LICENSE)
