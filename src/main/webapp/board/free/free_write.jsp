<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - 자유 게시판 글쓰기</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/sub_c.css" rel="stylesheet">
<script src="js/common.js"></script>
<script>
	function goSave(){
		if(isEmpty(free.t_title, "제목을 입력하세요."))return;
		if(isEmpty(free.t_content, "내용을 입력하세요."))return;

		free.method = "post";
		free.action = "Free?t_gubun=writeSave";
		free.submit();
	}
</script>
</head>
<body>


<%@ include file="../../common_header.jsp" %>

<div class="wrap">

<%@ include file="../../common_list.jsp" %>

  <!-- ===== 자유 게시판 글쓰기 ===== -->
  <main class="content">
    <div class="head">
      <h2>자유 게시판 글쓰기</h2>
    </div>

    <form name="free" enctype="multipart/form-data">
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
            <td>${sessionName }</td>
          </tr>
          <tr>
            <th>내용</th>
            <td><textarea name="t_content" class="inContent" placeholder="내용을 입력하세요"></textarea></td>
          </tr>
          <tr>
            <th>첨부파일</th>
            <td><input type="file" name="t_file"></td>
          </tr>
        </tbody>
      </table>

      <div class="writeBtns">
        <a href="javascript:goSave()" class="btnSave">저장</a>
        <a href="Free" class="btnCancel">목록</a>
      </div>
    </form>
  </main>
</div>

<footer class="foot">
  <%@ include file="../../common_footer.jsp" %>
</footer>

</body>
</html>
