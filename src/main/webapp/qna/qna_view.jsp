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
<script src="../js/common.js"></script>
<script>
	// 관리자 : 답변 등록
	function goAnswer(){
		if(isEmpty(answer.t_answer, "답변 내용을 입력하세요."))return;

		// DB 연동할 때 아래 3줄 사용
		// answer.method = "post";
		// answer.action = "Qna?t_gubun=answer";
		// answer.submit();
		alert("답변 등록 (DB 연동 전 화면 확인용)");
	}

	function goUpdate(){
		location.href = "qna_update.html";
	}
	function goDelete(){
		if(confirm("정말 삭제 하시나요?")){
			// DB 연동할 때 삭제 요청 처리
			alert("삭제 (DB 연동 전 화면 확인용)");
			location.href = "qna_list.html";
		}
	}
</script>
</head>
<body>

<%@include file="../common_header.jsp" %>


<div class="wrap">

  <!-- ===== common_list 시작 ===== -->
  <aside class="left">
    <ul class="lmenu">
      <li><a href="qna_list.html" class="on">Q&amp;A</a></li>
    </ul>
    <div class="adbox"><span>AD</span>광고</div>
  </aside>
  <!-- ===== common_list 끝 ===== -->

  <!-- ===== Q&A 상세 ===== -->
  <main class="content">
    <div class="head">
      <h2>Q&amp;A</h2>
    </div>

    <!-- 질문 -->
    <table class="writeForm">
      <colgroup>
        <col width="15%">
        <col width="45%">
        <col width="15%">
        <col width="25%">
      </colgroup>
      <tbody>
        <tr>
          <th>제목</th>
          <td colspan="3">제보는 얼마나 지나야 지도에 반영되나요?</td>
        </tr>
        <tr>
          <th>작성자</th>
          <td>박진호</td>
          <th>작성일</th>
          <td>2026-11-13 14:20</td>
        </tr>
        <tr>
          <th>조회수</th>
          <td>12</td>
          <th>답변상태</th>
          <td>
            <span class="stWait">답변대기</span>
            <!-- 답변이 달리면 : <span class="stOk">답변완료</span> -->
          </td>
        </tr>
        <tr>
          <th>내용</th>
          <td colspan="3">
            <div class="viewContent short">어제 집 근처 흡연구역을 제보했는데 아직 지도에 안 보여요.
보통 며칠 정도 걸리나요?</div>
          </td>
        </tr>
      </tbody>
    </table>

    <!-- 답변 : 답변이 달린 글일 때만 이 부분을 보여 줌
    <h3 class="secTitle">답변</h3>
    <table class="writeForm">
      <colgroup>
        <col width="15%">
        <col width="45%">
        <col width="15%">
        <col width="25%">
      </colgroup>
      <tbody>
        <tr>
          <th>답변자</th>
          <td>관리자</td>
          <th>답변일</th>
          <td>2026-11-14 09:10</td>
        </tr>
        <tr>
          <th>답변</th>
          <td colspan="3">
            <div class="viewContent short">보통 1~2일 안에 확인 후 반영됩니다. 처리 결과는 제보 게시판의 처리상태에서 확인하실 수 있습니다.</div>
          </td>
        </tr>
      </tbody>
    </table>
    -->

    <!-- 관리자 답변 쓰기 (관리자에게만 보이게 할 부분) -->
    <form name="answer">
      <input type="hidden" name="t_no" value="10">
      <div class="adminBox">
        <p class="ttl">관리자 답변</p>
        <textarea name="t_answer" class="inReview" placeholder="답변 내용을 입력하세요"></textarea>
        <div class="adminBtns">
          <a href="javascript:goAnswer()" class="btnSave">답변 등록</a>
        </div>
      </div>
    </form>

    <!-- 이전글 | 수정 삭제 목록 | 다음글 (한 줄) -->
    <div class="viewBar">
      <div class="pnPrev">
        <span class="pnLabel">이전글</span><a href="qna_view.html" class="pnLink">즐겨찾기가 다른 기기에서도 보이나요?</a>
        <!-- 이전글이 없을 때: <span class="pnLabel">이전글</span><span class="pnNone">이전 글이 없습니다.</span> -->
      </div>

      <!-- 수정, 삭제는 본인 글이고 답변이 없을 때만 보이게 할 부분 -->
      <div class="writeBtns">
        <a href="javascript:goUpdate()" class="btnSave">수정</a>
        <a href="javascript:goDelete()" class="btnCancel">삭제</a>
        <a href="qna_list.html" class="btnCancel">목록</a>
      </div>

      <div class="pnNext">
        <span class="pnNone">다음 글이 없습니다.</span><span class="pnLabel">다음글</span>
        <!-- 다음글이 있을 때: <a href="qna_view.html" class="pnLink">글 제목</a><span class="pnLabel">다음글</span> -->
      </div>
    </div>
  </main>
</div>

<%@include file="../common_footer.jsp" %>
</body>
</html>
