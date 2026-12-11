<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - Notice 글쓰기</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/sub_c.css" rel="stylesheet">
<script src="js/common.js"></script>
<script>
	function goSave(){
		if(isEmpty(notice.t_title, "제목을 입력하세요."))return;
		if(isEmpty(notice.t_content, "내용을 입력하세요."))return;
		
		// DB 연동할 때 아래 3줄 사용
		// notice.method = "post";
		// notice.action = "Notice?t_gubun=save";
		// notice.submit();
		alert("저장 (DB 연동 전 화면 확인용)");
	}
</script>
</head>
<body>

<%@include file="../common_header.jsp" %>

<div class="wrap">

  <!-- ===== common_list 시작 ===== -->
  <aside class="left">
    <ul class="lmenu">
      <li><a href="Notice" class="on">Notice</a></li>
      <li><a href="/My_박진호_smoke_zone/news/news_list.html">News</a></li>
    </ul>
    <div class="adbox"><span>AD</span>광고</div>
  </aside>
  <!-- ===== common_list 끝 ===== -->

  <!-- ===== 글쓰기 ===== -->
  <main class="content">
    <div class="head">
      <h2>Notice 글쓰기</h2>
    </div>

    <form name="notice" enctype="multipart/form-data">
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
            <th>내용</th>
            <td><textarea name="t_content" class="inContent" placeholder="내용을 입력하세요"></textarea></td>
          </tr>
          <tr>
            <th>작성자</th>
            <td>관리자</td>
          </tr>
          <tr>
            <th>첨부파일</th>
            <td><input type="file" name="t_file"></td>
          </tr>
        </tbody>
      </table>

      <div class="writeBtns">
        <a href="javascript:goSave()" class="btnSave">저장</a>
        <a href="notice_list.jsp" class="btnCancel">목록</a>
      </div>
    </form>
  </main>
</div>

<%@include file="../common_footer.jsp" %>

</body>
</html>
