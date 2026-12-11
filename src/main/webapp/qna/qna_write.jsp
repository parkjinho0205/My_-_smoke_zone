<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - Q&amp;A 질문하기</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="../css/sub_c.css" rel="stylesheet">
<script src="../js/common.js"></script>
<script>
	function goSave(){
		if(isEmpty(qna.t_title, "제목을 입력하세요."))return;
		if(isEmpty(qna.t_content, "내용을 입력하세요."))return;

		// DB 연동할 때 아래 3줄 사용
		// qna.method = "post";
		// qna.action = "Qna?t_gubun=save";
		// qna.submit();
		alert("질문 등록 (DB 연동 전 화면 확인용)");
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

  <!-- ===== Q&A 질문하기 ===== -->
  <main class="content">
    <div class="head">
      <h2>Q&amp;A 질문하기</h2>
    </div>

    <p class="guideBox">궁금한 점을 남겨 주시면 관리자가 답변해 드립니다. 답변이 달린 뒤에는 질문을 수정하거나 삭제할 수 없습니다.</p>

    <form name="qna">
      <table class="writeForm">
        <colgroup>
          <col width="15%">
          <col width="85%">
        </colgroup>
        <tbody>
          <tr>
            <th>제목</th>
            <td><input type="text" name="t_title" class="inTitle" maxlength="100" placeholder="제목을 입력하세요"></td>
          </tr>
          <tr>
            <th>작성자</th>
            <td>박진호</td>
          </tr>
          <tr>
            <th>내용</th>
            <td><textarea name="t_content" class="inContent" placeholder="궁금한 내용을 자세히 적어 주세요"></textarea></td>
          </tr>
        </tbody>
      </table>

      <div class="writeBtns">
        <a href="javascript:goSave()" class="btnSave">등록</a>
        <a href="qna_list.html" class="btnCancel">목록</a>
      </div>
    </form>
  </main>
</div>

<%@include file="../common_footer.jsp" %>

</body>
</html>
