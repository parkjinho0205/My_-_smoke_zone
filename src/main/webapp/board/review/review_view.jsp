<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - 후기</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/sub_c.css" rel="stylesheet">
<script>
	function goUpdate(){
		rev.t_gubun.value="updateForm"
		rev.method="post";
		rev.action="Review";
		rev.submit();
	}
	function goDelete(){
		if(confirm("정말 삭제 하시나요?")){
				rev.t_gubun.value="delete"
				rev.method="post";
				rev.action="Review";
				rev.submit();
		}
	}
	function goZone(no){
		rev.t_gubun.value="view";
		rev.t_no.value=no;
		rev.method="post";
		rev.action="Zone";
		rev.submit();
	}
</script>
</head>
<body>
<form name = "rev">
	<input type="hidden" name="t_gubun">
	<input type="hidden" name="t_no" value="${dto.no}">
	
</form>
<%@include file = "../../common_header.jsp" %>

<div class="wrap">

  <!-- ===== common_list 시작 ===== -->
<%@include file = "../../common_list.jsp" %>
  <!-- ===== common_list 끝 ===== -->

  <!-- ===== 후기 상세 ===== -->
  <main class="content">
    <div class="head">
      <h2>후기 게시판</h2>
    </div>

    <table class="writeForm">
      <colgroup>
        <col width="15%">
        <col width="45%">
        <col width="15%">
        <col width="25%">
      </colgroup>
      <tbody>
        <tr>
          <th>구역 이름</th>
          <td colspan="3"><a href="javascript:goZone('${dto.zone_no }')" class="zoneLink">${dto.zone_name }</a></td>
        </tr>
        <tr>
          <th>작성자</th>
          <td>${dto.member_name }</td>
          <th>작성일</th>
          <td>${dto.reg_date }</td>
        </tr>
        <tr>
          <th>별점</th>
          <td colspan="3"><span class="rateStar"><c:forEach begin="1" end="5" var="i">${i <= dto.rating ? '★' : '☆'}</c:forEach></span> (${dto.rating}점)</td>
        </tr>
        <tr>
          <th>후기</th>
          <td colspan="3">
            <div class="viewContent short">${dto.content }</div>
          </td>
        </tr>
      </tbody>
    </table>

    <!-- 이전글 | 수정 삭제 목록 | 다음글 (한 줄) -->
    <div class="viewBar">
      <div class="pnPrev">
        <span class="pnLabel"></span>
        <!-- 이전글이 없을 때: <span class="pnLabel">이전글</span><span class="pnNone">이전 글이 없습니다.</span> -->
      </div>

      <div class="writeBtns">
      <c:if test="${sessionLevel eq 'top' or sessionId eq dto.member_id }">
        <a href="javascript:goUpdate()" class="btnCancel">수정</a>
        <a href="javascript:goDelete()" class="btnCancel">삭제</a>
      </c:if>
        <a href="Review" class="btnSave">목록</a>
      </div>

      <div class="pnNext">
        <span class="pnNone">
        <!-- 다음글이 있을 때: <a href="review_view.html" class="pnLink">글 제목</a><span class="pnLabel">다음글</span> -->
      </div>
    </div>
  </main>
</div>

<!-- ===== common_footer (common_footer.jsp 로 분리) ===== -->
<footer class="foot">
  <%@include file = "../../common_footer.jsp" %>
</footer>

</body>
</html>
