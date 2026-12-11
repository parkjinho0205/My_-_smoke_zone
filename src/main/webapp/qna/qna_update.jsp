<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - Q&amp;A 질문 수정</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="../css/sub_c.css" rel="stylesheet">
<script src="../js/common.js"></script>
<script>
	function goUpdate(){
		if(isEmpty(qna.t_title, "제목을 입력하세요."))return;
		if(isEmpty(qna.t_content, "내용을 입력하세요."))return;

		// DB 연동할 때 아래 3줄 사용
		// qna.method = "post";
		// qna.action = "Qna?t_gubun=update";
		// qna.submit();
		alert("질문 수정 (DB 연동 전 화면 확인용)");
	}
</script>
</head>
<body>
<%@include file="../common_header.jsp" %>


<div class="wrap">

  <!-- ===== common_list 시작 ===== -->
  <aside class="left">
    <ul class="lmenu">
      <li><a href="qna_list.jsp" class="on">Q&amp;A</a></li>
    </ul>
    <div class="adbox"><span>AD</span>광고</div>
  </aside>
  <!-- ===== common_list 끝 ===== -->

  <!-- ===== Q&A 질문 수정 ===== -->
  <main class="content">
    <div class="head">
      <h2>Q&amp;A 질문 수정</h2>
    </div>

    <p class="guideBox">답변이 달리기 전에만 수정할 수 있습니다.</p>

    <form name="qna">
      <input type="hidden" name="t_no" value="10">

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
            <td colspan="3"><input type="text" name="t_title" class="inTitle" maxlength="100" value="제보는 얼마나 지나야 지도에 반영되나요?"></td>
          </tr>
          <tr>
            <th>작성자</th>
            <td>박진호</td>
            <th>작성일</th>
            <td>2026-11-13 14:20</td>
          </tr>
          <tr>
            <th>내용</th>
            <td colspan="3"><textarea name="t_content" class="inContent">어제 집 근처 흡연구역을 제보했는데 아직 지도에 안 보여요.
보통 며칠 정도 걸리나요?</textarea></td>
          </tr>
        </tbody>
      </table>

      <div class="writeBtns">
        <a href="javascript:goUpdate()" class="btnSave">수정</a>
        <a href="qna_view.html" class="btnCancel">취소</a>
      </div>
    </form>
  </main>
</div>

<%@include file="../common_footer.jsp" %>
</body>
</html>
