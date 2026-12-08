# ADR-002 Spring Boot 버전 선택

- 상태: 확정
- 날짜: 2026-12-08

## 상황
Gradle 뼈대를 만들기 전에 Spring Boot 버전을 정해야 한다. Spring Boot 버전 하나가 BOM을 통해 Spring Framework, Tomcat, Jackson, JUnit 같은 라이브러리 버전까지 함께 정한다. 4.2.0의 BOM에는 항목이 600개가 넘는다. Spring Boot에는 LTS가 없고, 버전마다 무료 패치를 약 13개월만 받는다.

## 선택지
| 선택지 | 장점 | 단점 |
|---|---|---|
| 3.5 | 3.x라 인터넷 자료와 쓰는 곳이 가장 많다 | 무료 패치가 2026-06-30에 끝났다. 유료 계약 없이는 보안 패치를 받을 수 없다 |
| 4.0 | 2025-11에 나와 4.0.10까지 패치를 받았다 | 무료 패치가 2026-12-31에 끝난다. 프로젝트 도중에 올려야 한다 |
| 4.1 | 4.1.3까지 패치를 세 번 받아 4.2.0보다 안정적이다 | 무료 패치가 2027-07-31에 끝난다. 4.2보다 5개월 짧다 |
| 4.2 | 무료 패치를 가장 오래 받는다. 2027-12-31까지 | 2026-11-19에 나와서 아직 패치가 없다 |

## 결정
- Spring Boot 4.2.0으로 시작한다.
- 4.2.x 패치가 나오면 바로 PR로 올리고, 테스트가 통과하면 머지한다.
- 라이브러리 버전은 BOM을 따른다. 급한 보안 수정이 Spring Boot 패치보다 먼저 필요할 때만 그 라이브러리 버전을 임시로 올린다. 이유를 적어 두고, Spring Boot 패치가 나오면 지운다.

## 이유
- 지금 고를 수 있는 버전 중 무료 패치를 가장 오래 받는다. 이 저장소는 프로젝트가 끝나는 2027-01 뒤에도 계속 보여 줄 것이라 기간을 우선한다.
- 3.5는 무료 패치가 이미 끝났고, 4.0은 2026-12-31에 끝난다.
- Java 25를 지원한다. start.spring.io에서 4.2.0과 함께 고를 수 있는 Java 버전은 17, 21, 25, 27이다.
- "아직 패치가 없다"는 약점은 패치를 바로 따라가서 줄인다. 최근 Spring Boot 패치는 2026-10-22와 2026-11-19에 나와 한 달 간격이었다. 패치를 올릴 때는 플러그인 버전 숫자 하나만 바꾸면 되고, 그 안에 라이브러리 패치도 같이 들어온다.

## 감수하는 것
- 4.2.0은 4.1.3보다 덜 검증됐다. 아직 발견되지 않은 버그가 있을 수 있다.
- 인터넷 자료는 3.x 기준이 많다. Spring Boot 4부터 Jackson 3을 쓰는데, 라이브러리 이름이 `com.fasterxml.jackson`에서 `tools.jackson`으로 바뀌었다. 예제 코드를 그대로 쓰면 맞지 않을 수 있다.
- BOM에 없는 라이브러리는 4.2와 맞는지 직접 확인해야 한다. MQTT 클라이언트가 그렇다.
- 4.2의 새 기능 때문에 고른 것이 아니다. 이 프로젝트에 꼭 필요한 4.2 기능은 아직 없다.
- 다시 볼 조건: 4.3이 나오면 올릴 계획을 세운다. 늦어도 4.2의 무료 패치가 끝나는 2027-12-31 전에 올린다. Java를 29로 올릴 때도 Spring Boot가 지원하는지 같이 본다.

## 근거
모두 2026-12-08에 확인했다.
- Spring Boot 버전별 지원 기간: https://api.spring.io/projects/spring-boot/generations
- Spring Boot 버전별 출시일: https://repo1.maven.org/maven2/org/springframework/boot/spring-boot/
- Spring Boot 4.2.0 BOM: https://repo1.maven.org/maven2/org/springframework/boot/spring-boot-dependencies/4.2.0/spring-boot-dependencies-4.2.0.pom
- Spring Boot 4.2.0에서 고를 수 있는 Java 버전: https://start.spring.io
- BOM 버전을 바꾸는 방법: https://docs.spring.io/spring-boot/gradle-plugin/managing-dependencies.html
