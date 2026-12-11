# 흡연구역 MAP

**한국어** | [日本語](README.ja.md)

> 전국 흡연구역을 지도에서 찾고, 후기와 평점을 나누고, 없는 곳은 직접 제보하는 웹 서비스

JSL 인재개발원 AI 1기 개인 프로젝트 · 박진호

<!-- 메인 화면 캡처를 넣어 주세요 -->
<!-- ![메인 화면](docs/main.png) -->

<br>

## 프로젝트 소개

흡연자는 흡연구역을 찾기 어렵고, 비흡연자는 아무 데서나 피우는 담배 연기에 불편을 겪습니다.
지자체마다 흡연구역 정보를 공공데이터로 공개하고 있지만, 지역마다 형식이 다르고 한곳에 모여 있지 않아 실제로 찾아 쓰기 어렵습니다.

**흡연구역 MAP**은 여러 지자체의 공공데이터를 하나로 모아 지도에 보여 주고,
이용자의 후기·제보·신고로 정보를 계속 최신 상태로 유지하는 것을 목표로 만들었습니다.

- **개발 기간** : 2026.11 ~ 2026.12
- **개발 인원** : 1명 (기획, 화면 설계, 프론트엔드, 백엔드, DB 전부)
- **수집 데이터** : 공공 API + CSV로 전국 흡연구역 500곳 이상 (서울 여러 자치구, 세종, 수원, 인천 서구, 울산 남구, 경북 구미·성주 등)

<br>

## 사용 기술

| 구분 | 기술 |
|---|---|
| Language | Java 21, JavaScript, HTML5, CSS3 |
| Backend | JSP, Servlet, JSTL |
| Server | Apache Tomcat 9 |
| Database | Oracle |
| API | 카카오맵 JavaScript SDK (지도, 클러스터, 로드뷰), 카카오 로컬 REST API (주소 ↔ 좌표 변환), 공공데이터포털 Open API |
| Library | Gson (JSON 파싱), cos.jar (파일 업로드), SweetAlert2 (알림창) |
| Tool | Eclipse, SQL Developer, Git / GitHub |

<br>

## 주요 기능

### 홈 : 지도 + 내 주변 흡연구역
- 접속하면 **내 위치를 기준으로 가까운 흡연구역 20곳**을 거리순으로 보여 줍니다.
- 500곳이 넘는 마커는 **클러스터(숫자 묶음)** 로 묶어서 지도가 복잡해지지 않게 했습니다.
- **거리순 / 평점순** 정렬, **즐겨찾기만 보기** 필터를 지원합니다.
- 지역이나 장소 이름으로 검색하면 해당 흡연구역을 찾고, 없으면 그 장소 근처 20곳을 보여 줍니다.

### 흡연구역 상세
- 이용자가 올린 **사진**이 있으면 사진을, 없으면 **카카오 로드뷰**로 주변 거리 모습을 보여 줍니다.
  로드뷰는 흡연구역 쪽을 바라보도록 방향을 자동으로 계산합니다.
- 평균 별점, 후기 목록, 후기 작성 (한 사람당 구역마다 1개)
- 즐겨찾기 추가 / 해제 (페이지 이동 없이 비동기 처리)

### 공공데이터 자동 최신화 (관리자)
- 버튼 한 번으로 **여러 지자체 API를 한꺼번에** 불러와 DB를 최신화합니다.
  - 새로 생긴 곳은 **추가**, 기존 곳은 **갱신**, API에서 사라진 곳은 **폐쇄 처리**
- 지역마다 응답 형식과 항목 이름이 달라서, **지역 목록에 한 줄만 추가하면** 새 지역을 붙일 수 있는 구조로 설계했습니다.
- 좌표가 없는 데이터는 **카카오 로컬 API로 주소를 좌표로 변환**하고, 이름이 없는 데이터는 좌표로 건물명을 찾아 이름을 만듭니다.
- API가 없는 지역은 **CSV 파일 업로드**로 넣을 수 있습니다.

### 게시판
| 게시판 | 기능 |
|---|---|
| 제보 게시판 | 새 흡연구역 제보 (사진 최대 3장) → 관리자 **승인 시 지도에 자동 등록** |
| 수정 및 신고 | 정보가 틀리거나 없어진 흡연구역 신고 → 관리자 처리 / 반려 |
| 후기 게시판 | 흡연구역별 별점과 후기 |
| 자유 게시판 | 글, 첨부파일, 댓글 |
| Notice / News | 공지사항 |

- 처리상태(대기 / 승인 / 반려) 탭 필터, 검색, 페이징

### 회원 / 마이페이지
- 회원가입 (아이디 중복확인), 로그인, 아이디·비밀번호 찾기
- 비밀번호는 **SHA-256으로 암호화**해서 저장
- 마이페이지 : 내 정보 수정, 비밀번호 변경, 즐겨찾기, 내가 쓴 글(게시판 통합), 내가 쓴 후기, 회원 탈퇴

### 관리자 페이지
- 대기 중인 제보와 신고를 한 화면에 모아 보고 바로 승인 / 반려
- 흡연구역 직접 수정(마커를 끌어 위치 수정), 폐쇄 / 다시 열기

<br>

## 구조

MVC 패턴을 직접 구성했습니다.

```
src/main/java
├── controller   # 메뉴별 서블릿 (Member, Zone, Review, Report, Fix, Free, Admin ...)
│                #   t_gubun 값으로 요청을 나눠 command 실행 후 JSP로 forward
├── command      # 실제 처리 로직 (CommonExecute 인터페이스 구현)
│   ├── member / zone / review / report / fix / free / admin
├── dao          # DB 접근 (싱글톤)
├── dto          # 데이터 전달 객체
└── common       # 공통 유틸 (페이징, 날짜, 파일 경로 등)

src/main/webapp
├── index.jsp    # 홈 (지도)
├── member / zone / board / admin   # 화면
├── css / js / img
└── common_header.jsp, common_footer.jsp, common_alert.jsp
```

- 모든 화면 이동은 **POST** 방식으로 통일 (숨김 폼 + JS 함수)
- 처리 결과는 `common_alert.jsp` 하나로 모아 SweetAlert2로 보여 줌

<br>

## DB 테이블

| 테이블 | 설명 |
|---|---|
| member | 회원 |
| zone | 흡연구역 (공공데이터 `public` / 제보 승인 `user` 구분) |
| fav | 즐겨찾기 (회원 + 구역 복합 기본키) |
| review | 후기 (회원 + 구역 unique → 한 사람당 1개) |
| report | 제보 (사진 3장, 처리상태, 승인 시 생성된 구역 번호) |
| fix | 수정 및 신고 |
| free / fcmt | 자유 게시판 / 댓글 |

<!-- ERD 이미지가 있으면 넣어 주세요 -->
<!-- ![ERD](docs/erd.png) -->

<br>

## 고민했던 부분

**1. 지역마다 다른 공공데이터 형식**
지자체마다 JSON / XML, 항목 이름(`위도`, `la`, `latitude` …), 페이지 변수가 전부 달랐습니다.
지역별 설정(`ApiSource`)에 항목 이름만 적으면 공통 코드가 알아서 읽도록 만들어,
새 지역은 코드 수정 없이 **설정 한 줄**로 추가할 수 있게 했습니다.

**2. 최신화할 때 데이터가 망가지지 않게**
- 한 지역 API가 실패하거나 0건이면 그 지역은 폐쇄 처리를 하지 않도록 막았습니다.
- 관리자가 직접 고친 구역, 이용자 제보로 생긴 구역은 최신화가 덮어쓰지 않습니다.
- 공공 API가 일시적으로 504 등을 돌려주면 자동으로 재시도합니다.

**3. 제보 승인 → 지도 반영**
제보를 승인하면 흡연구역 테이블에 새 구역이 생기고, 제보에 그 구역 번호를 기록합니다.
흡연구역 상세는 이 번호로 제보 사진을 찾아 대표 사진으로 보여 줍니다.

**4. 권한 확인은 서버에서**
수정·삭제·관리자 기능은 버튼을 숨기는 것뿐 아니라 서블릿/command에서 세션을 다시 확인해, 요청을 직접 보내도 처리되지 않게 했습니다.

<br>

## 화면

<!-- 캡처를 docs 폴더에 넣고 경로를 맞춰 주세요 -->

| 홈 (지도) | 흡연구역 상세 |
|<img width="1920" height="953" alt="index" src="https://github.com/user-attachments/assets/09b771f1-deb9-453d-8ce7-c48c661b0e2f" />
|<img width="486" height="720" alt="zone_view" src="https://github.com/user-attachments/assets/c8459de4-af74-49d6-9efe-d1977ca59444" />
|
| ![홈](docs/home.png) | ![상세](docs/zone_view.png) |

| 제보 게시판 | 관리자 페이지 |
|<img width="874" height="939" alt="report_write" src="https://github.com/user-attachments/assets/b71a4f1f-4bcf-4fb0-a1f2-3b595f87e6ff" />
|<img width="1070" height="812" alt="admin" src="https://github.com/user-attachments/assets/9ea4a29d-e73e-4d3b-9f63-12d79fc0873d" />
|
| ![제보](docs/report.png) | ![관리자](docs/admin.png) |

<br>

## 실행 방법

1. Oracle에 테이블을 만듭니다.
2. `src/main/java/config.example.properties`를 복사해 `config.properties`를 만들고 키를 채웁니다.
   ```properties
   data.go.key=공공데이터포털_인증키
   kakao.rest.key=카카오_REST_API_키
   db.url=jdbc:oracle:thin:@localhost:1521:xe
   db.user=DB_아이디
   db.password=DB_비밀번호
   ```
3. 카카오 개발자 사이트에서 JavaScript 키의 플랫폼 도메인에 `http://localhost:8090`을 등록합니다.
4. Eclipse에서 Tomcat 9로 실행합니다.
