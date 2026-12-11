<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - Q&amp;A</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="../css/sub_c.css" rel="stylesheet">
</head>
<body>

<%@include file="../common_header.jsp %>

<div class="wrap">

  <!-- ===== common_list 시작 ===== -->
  <aside class="left">
    <ul class="lmenu">
      <li><a href="qna_list.jsp" class="on">Q&amp;A</a></li>
    </ul>
    <div class="adbox"><span>AD</span>광고</div>
  </aside>
  <!-- ===== common_list 끝 ===== -->

  <!-- ===== Q&A 목록 ===== -->
  <main class="content">
    <div class="head">
      <h2>Q&amp;A</h2>
      <form class="search" onsubmit="return false">
        <select aria-label="검색 조건"><option>제목</option><option>내용</option><option>작성자</option></select>
        <input type="text" aria-label="검색어" placeholder="검색어 입력">
        <button type="submit" aria-label="검색"></button>
      </form>
    </div>

    <div class="tbl">
      <table>
        <colgroup>
          <col width="8%">
          <col width="44%">
          <col width="12%">
          <col width="13%">
          <col width="13%">
          <col width="10%">
        </colgroup>
        <thead>
          <tr>
            <th>번호</th>
            <th>제목</th>
            <th>작성자</th>
            <th>등록일</th>
            <th>답변상태</th>
            <th>조회수</th>
          </tr>
        </thead>
        <tbody>
          <tr>
            <td>10</td>
            <td class="t"><a href="qna_view.jsp">제보는 얼마나 지나야 지도에 반영되나요?</a></td>
            <td>박진호</td>
            <td>2026-11-13</td>
            <td><span class="stWait">답변대기</span></td>
            <td>12</td>
          </tr>
          <tr>
            <td>9</td>
            <td class="t"><a href="qna_view.jsp">즐겨찾기가 다른 기기에서도 보이나요?</a></td>
            <td>회원2</td>
            <td>2026-11-12</td>
            <td><span class="stWait">답변대기</span></td>
            <td>8</td>
          </tr>
          <tr>
            <td>8</td>
            <td class="t"><a href="qna_view.html">후기를 수정하고 싶어요</a></td>
            <td>회원3</td>
            <td>2026-11-11</td>
            <td><span class="stOk">답변완료</span></td>
            <td>21</td>
          </tr>
          <tr>
            <td>7</td>
            <td class="t"><a href="qna_view.html">내 위치가 실제와 다르게 나와요</a></td>
            <td>회원4</td>
            <td>2026-11-10</td>
            <td><span class="stOk">답변완료</span></td>
            <td>34</td>
          </tr>
          <tr>
            <td>6</td>
            <td class="t"><a href="qna_view.html">회원 탈퇴는 어디서 하나요?</a></td>
            <td>회원5</td>
            <td>2026-11-08</td>
            <td><span class="stOk">답변완료</span></td>
            <td>19</td>
          </tr>
          <tr>
            <td>5</td>
            <td class="t"><a href="qna_view.html">흡연구역이 아닌 곳이 지도에 있어요</a></td>
            <td>회원6</td>
            <td>2026-11-07</td>
            <td><span class="stOk">답변완료</span></td>
            <td>27</td>
          </tr>
          <tr>
            <td>4</td>
            <td class="t"><a href="qna_view.html">광고 문의는 어디로 하면 되나요?</a></td>
            <td>회원7</td>
            <td>2026-11-06</td>
            <td><span class="stOk">답변완료</span></td>
            <td>15</td>
          </tr>
          <tr>
            <td>3</td>
            <td class="t"><a href="qna_view.html">비밀번호를 잊어버렸어요</a></td>
            <td>회원8</td>
            <td>2026-11-04</td>
            <td><span class="stOk">답변완료</span></td>
            <td>40</td>
          </tr>
          <tr>
            <td>2</td>
            <td class="t"><a href="qna_view.html">사진은 몇 장까지 올릴 수 있나요?</a></td>
            <td>회원9</td>
            <td>2026-11-03</td>
            <td><span class="stOk">답변완료</span></td>
            <td>22</td>
          </tr>
          <tr>
            <td>1</td>
            <td class="t"><a href="qna_view.html">모바일에서도 사용할 수 있나요?</a></td>
            <td>회원10</td>
            <td>2026-11-02</td>
            <td><span class="stOk">답변완료</span></td>
            <td>51</td>
          </tr>
          <!-- 질문이 하나도 없을 때: 6칸을 합쳐서 한 줄로
          <tr>
            <td colspan="6">등록된 질문이 없습니다.</td>
          </tr>
          -->
        </tbody>
      </table>
    </div>

    <!-- 페이징 + 질문하기 버튼 -->
    <div class="pagebar">
      <span class="pb-l"></span>
      <nav class="paging" aria-label="페이지">
        <a href="#">&laquo;</a>
        <a href="#" class="on">1</a>
        <a href="#">2</a>
        <a href="#">3</a>
        <a href="#">&raquo;</a>
      </nav>
      <div class="pb-r">
        <a href="qna_write.jsp" class="btnWrite">질문하기</a>
      </div>
    </div>
  </main>
</div>

<%@include file="../common_footer.jsp %>

</body>
</html>
