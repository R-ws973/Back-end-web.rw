# Java 기초 및 백엔드 학습 기록

Java 문법과 콘솔 프로그램을 연습한 수업 저장소입니다.
현재 파일 구조는 Java 기초 실습 중심이며, Spring Boot·MySQL·REST API 연동은 구현 완료 항목으로 표시하지 않습니다.

## 먼저 볼 코드

- [숫자 야구](Desktop/JAVA/src/main/java/week01/Baseballgame.java)
- [휴일 확인](Desktop/JAVA/src/main/java/week01/HolidayCheck.java)
- [윤년 확인](Desktop/JAVA/src/main/java/week01/LeapYearCheck01.java)
- [입력과 조건문 실습](Desktop/JAVA/src/main/java/week02/Main.java)

## 구조와 진행 상태

- [Desktop/JAVA/src/main/java](Desktop/JAVA/src/main/java/): week01~week15 패키지
- [Desktop/JAVA/lib](Desktop/JAVA/lib/): ICU4J JAR 포함
- 주차 폴더의 존재만으로 해당 주차 학습이 완료된 것은 아닙니다. 안내 문구만 출력하는 파일과 실제 로직을 구분해 확인하세요.
- 기존 경로는 수업 자료와의 연결을 위해 유지했습니다.

## 실행 예시

JDK 설치 후 저장소 루트에서 기본 예제를 컴파일합니다.

```bash
mkdir -p out
javac -encoding UTF-8 -d out Desktop/JAVA/src/main/java/week01/Main.java
java -cp out week01.Main
```

다른 예제는 클래스 이름과 필요한 라이브러리를 확인해 실행합니다.
이 문서 정리에서는 전체 Java 예제의 실행을 검증하지 않았습니다.

## 알려진 확인 항목

- week02/Main.java의 BMI 계산식에 `* 0`이 포함돼 있습니다. 계산식과 단위 변환을 검토해야 합니다.
- 외부 JAR 의존성은 향후 Maven 또는 Gradle로 관리하는 방향을 검토합니다.

## 다음 학습

- [ ] 기존 콘솔 예제의 입력값 검증과 계산 결과 확인
- [ ] 실제로 다룬 주제와 실행 결과를 주차별 기록
- [ ] HTTP와 REST API 기초 실습
- [ ] Spring Boot 및 데이터베이스 연동은 구현 후 문서에 반영

[작업 규칙](CONTRIBUTING.md)
