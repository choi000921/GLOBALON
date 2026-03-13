# GlobalOn

이 프로젝트는 제가 **개발을 배우면서 이클립스(Eclipse)로 처음 만들어 본 JSP/Servlet 기반 웹 애플리케이션**입니다.  
여행 상품(패키지/여행지) 조회, 검색, 예약, 회원(로그인/회원가입/마이페이지) 그리고 관리자 기능을 포함하는 형태로 구성했습니다.

> 현재 프로젝트는 Maven/Gradle이 아닌 **Eclipse Dynamic Web Project 스타일**(Tomcat 런타임 + `web.xml`/어노테이션 기반 서블릿)로 되어 있습니다.

---

## 0) 시장성과 현실성(기획 의도)

코로나19 팬데믹 이후 온라인을 통한 비대면 예약 문화가 더욱 가속화되었으며, 여행 산업은 언제나 높은 잠재 수요를 가진 시장입니다.  
특히 '노랑풍선'과 같은 기존 **온라인 여행사(OTA)**를 벤치마킹함으로써, 막연한 아이디어가 아닌 실제 상용 서비스의 핵심 기능을 분석하고 구현하는 현실적인 개발 경험을 쌓는 것을 목표로 했습니다.  
이는 단순한 학습을 넘어, 실제 시장에서 사용되는 기술과 비즈니스 로직을 이해하는 데 큰 도움이 되었습니다.

---

## 1) 주요 기능

- **메인 페이지**
  - `/main.do`로 진입 (welcome 페이지)
  - 국가/도시 목록을 불러와서 상세검색 UI에 노출
- **검색**
  - 키워드 검색: `/searchKeyword.do`
  - 도시 기반 검색: `/citySearch.do?city=...`
  - (화면에 달력/날짜 검색 UI가 포함되어 있으며, 구현은 프로젝트 코드에 포함되어 있습니다.)
- **회원**
  - 로그인/로그아웃
  - 회원가입
  - 마이페이지
- **관리자**
  - 사용자/여행/패키지/예약 조회 및 관리 기능(서블릿/DAO 구성)
  - 관리자 전용 접근 제어 필터 사용

---

## 2) 기술 스택 / 실행 환경

- **Java**: 11 (`.classpath` 기준)
- **Server**: Apache Tomcat 10.1 (`.classpath` 기준)
- **Servlet/JSP**: Jakarta Servlet (Tomcat 10.1 → `jakarta.servlet.*`)
- **DB**: Oracle (JDBC)
- **View**: JSP, JSTL (예: `jakarta.tags.core`)

---

## 3) 프로젝트 구조(핵심)

- `src/main/java`
  - `com.globalon...`, `com.saeyan...` 패키지에 서블릿/DAO/DTO가 구성되어 있습니다.
  - DB 연결 유틸: `com.example.util.DBManager`
- `src/main/webapp`
  - `index.jsp` 및 각종 화면 JSP
  - `WEB-INF/web.xml`

---

## 부록) 설계/정리 자료

### ERD

![ERD](docs/images/erd.png)

### 개발 환경(도구)

![개발 환경](docs/images/dev-environment.png)

### 전체 페이지 흐름도

![전체 페이지 흐름도](docs/images/page-flow.png)

---

## 4) 실행 방법 (Eclipse + Tomcat)

### 4-1. 프로젝트 import

1. Eclipse 실행
2. `File` → `Import...` → `Existing Projects into Workspace`
3. 현재 폴더(`GlobalOn`) 선택 후 import

### 4-2. Tomcat 런타임 설정

1. `Servers` 뷰에서 Tomcat(10.1) 런타임이 없으면 추가
2. 프로젝트를 Tomcat에 Add 해서 실행

### 4-3. Oracle JDBC 드라이버 추가

이 프로젝트는 Oracle JDBC를 사용합니다.

- `ojdbc8.jar`(또는 사용 중인 Oracle 버전에 맞는 JDBC jar)를 준비한 뒤
- Eclipse에서 프로젝트 `Build Path`에 추가해 주세요.

### 4-4. DB 접속 정보 설정 (필수)

`src/main/java/com/example/util/DBManager.java`는 **DB 접속 정보를 코드에 하드코딩하지 않고**, 아래 환경변수(또는 JVM 시스템 프로퍼티)로 받도록 되어 있습니다.

필수 설정 값:

- `GLOBALON_DB_URL`
  - 예: `jdbc:oracle:thin:@//localhost:1521/XE`
- `GLOBALON_DB_USER`
  - 예: `scott`
- `GLOBALON_DB_PASS`
  - 예: `tiger`

선택(미설정 시 기본값 사용):

- `GLOBALON_DB_DRIVER`
  - 기본값: `oracle.jdbc.OracleDriver`

#### (Windows) Eclipse에서 환경변수 넣는 방법(추천)

- `Servers` 탭에서 Tomcat 더블클릭
  - `Open launch configuration`
  - `Environment` 탭에서 위 변수들을 추가

또는, JVM 옵션으로도 설정 가능합니다:

- Tomcat 런치 설정의 `Arguments` → `VM arguments`에 아래 형태로 추가
  - `-DGLOBALON_DB_URL=...`
  - `-DGLOBALON_DB_USER=...`
  - `-DGLOBALON_DB_PASS=...`

---

## 5) 접속 경로

- 기본 진입: `/main.do`
  - `WEB-INF/web.xml`의 welcome-file로 설정되어 있습니다.

---

## 5-1) 배포(교실/사내망) 경험

강의실 내부망에서 **같은 네트워크에 있는 사람들도 접속해서 사용할 수 있도록** Tomcat으로 배포해본 경험이 있습니다.

- 예: `ping 172.16.17.204` (내부망에서 서버 PC가 살아있는지 확인)
- 접속: `http://172.16.17.204:<PORT>/<CONTEXT_PATH>/main.do`
  - `<PORT>`: Tomcat 포트(기본 8080 등)
  - `<CONTEXT_PATH>`: 서버에 배포된 컨텍스트 경로(프로젝트명 등)

---

## 6) GitHub에 올리는 방법(로컬 → 원격)

이 저장소는 **빌드 산출물(`build/`)을 git에서 제외**하도록 `.gitignore`를 추가해두었습니다.

### 6-1. 로컬에서 초기 커밋 만들기

프로젝트 루트(`GlobalOn`)에서:

```bash
git init
git add .
git commit -m "Initial commit"
```

### 6-2. GitHub에 새 저장소 만든 뒤 push

1. GitHub에서 새 Repository 생성
2. 안내되는 원격 주소를 연결해서 push

```bash
git remote add origin <YOUR_REPO_URL>
git branch -M main
git push -u origin main
```

---

## 7) 주의 사항 (중요)

- **DB 비밀번호/접속 정보는 절대 git에 올리지 않도록** `DBManager`를 환경변수 기반으로 구성했습니다.
- 발표 자료(PPT)는 나중에 추가하신다고 해서, 현재 프로젝트에는 포함하지 않았습니다.

