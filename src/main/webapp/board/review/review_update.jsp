<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - 후기 수정</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/sub_c.css" rel="stylesheet">
<script src="js/common.js"></script>
<script>
	function goUpdate(){
		if(review.t_rating.value == ""){
			alert("별점을 선택하세요.");
			review.t_rating.focus();
			return;
		}
		if(isEmpty(review.t_content, "후기 내용을 입력하세요."))return;

		review.t_gubun.value="update";
		review.method = "post";
		review.action = "Review";
		review.submit();
	}
	function goView(){
		review.t_gubun.value="view";
		review.method="post";
		review.action="Review";
		review.submit();
	}
</script>
</head>
<body>

<%@include file = "../../common_header.jsp" %>

<div class="wrap">

<%@include file = "../../common_list.jsp" %>

  <!-- ===== 후기 수정 ===== -->
  <main class="content">
    <div class="head">
      <h2>후기 수정</h2>
    </div>

    <form name="review">
      <input type="hidden" name="t_no" value="${dto.no }">
	  <input type="hidden" name="t_gubun">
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
            <td colspan="3">${dto.zone_name }</td>
          </tr>
          <tr>
            <th>작성자</th>
            <td>${dto.member_name }</td>
            <th>작성일</th>
            <td>${dto.reg_date }</td>
          </tr>
          <tr>
            <th>별점</th>
            <td colspan="3">
              <select name="t_rating" class="inSelect">
                <option value="">선택</option>
                <option value="5" selected>★★★★★ (5점)</option>
                <option value="4">★★★★☆ (4점)</option>
                <option value="3">★★★☆☆ (3점)</option>
                <option value="2">★★☆☆☆ (2점)</option>
                <option value="1">★☆☆☆☆ (1점)</option>
              </select>
            </td>
          </tr>
          <tr>
            <th>후기</th>
            <td colspan="3"><textarea name="t_content" class="inReview">${dto.content }</textarea></td>
          </tr>
        </tbody>
      </table>

      <div class="writeBtns">
        <a href="javascript:goUpdate()" class="btnSave">수정</a>
        <a href="javascript:goView()" class="btnCancel">취소</a>
      </div>
    </form>
  </main>
</div>

<!-- ===== common_footer (common_footer.jsp 로 분리) ===== -->
<footer class="foot">
  <%@include file = "../../common_footer.jsp" %>
</footer>

</body>
</html>
