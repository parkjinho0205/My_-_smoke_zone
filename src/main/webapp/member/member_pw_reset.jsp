<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - 새 비밀번호 설정</title>
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/member_c.css" rel="stylesheet">
<script src="js/common.js"></script>
<script>
	function goReset(){
		if(isEmpty(reset.t_password, "새 비밀번호를 입력하세요")) return;
		if(isEmpty(reset.t_pw2, "새 비밀번호를 한 번 더 입력하세요")) return;
		if(reset.t_password.value != reset.t_pw2.value){
			alert("비밀번호가 서로 다릅니다.");
			reset.t_pw2.value = "";
			reset.t_pw2.focus();
			return;
		}
		reset.t_gubun.value = "pwReset";
		reset.method = "post";
		reset.action = "Member";
		reset.submit();
	}
	function goLogin(){
		work.t_gubun.value = "login";
		work.method = "post";
		work.action = "Member";
		work.submit();
	}
</script>
</head>
<body>

<form name="work">
	<input type="hidden" name="t_gubun">
</form>

<%@ include file="../common_header.jsp" %>

<main class="center">
  <section class="card">
    <h2>새 비밀번호 설정</h2>

    <c:choose>
      <c:when test="${empty sessionScope.resetId}">
        <p class="findDesc">본인 확인 정보가 없습니다. 비밀번호 찾기를 다시 진행해 주세요.</p>
        <a href="javascript:goLogin()" class="btn">로그인 화면으로</a>
      </c:when>
      <c:otherwise>
        <p class="findDesc"><b>${sessionScope.resetId}</b> 회원님, 새로 사용할 비밀번호를 입력하세요.</p>

        <form name="reset" onsubmit="goReset(); return false;">
          <input type="hidden" name="t_gubun">
          <div class="field">
            <label for="rs_pw">새 비밀번호</label>
            <input type="password" id="rs_pw" name="t_password" autocomplete="new-password" placeholder="새 비밀번호 입력">
          </div>
          <div class="field">
            <label for="rs_pw2">새 비밀번호 확인</label>
            <input type="password" id="rs_pw2" name="t_pw2" autocomplete="new-password" placeholder="한 번 더 입력">
          </div>
          <button type="submit" class="btn">비밀번호 변경</button>
        </form>
      </c:otherwise>
    </c:choose>

    <div class="links">
      <a href="javascript:goLogin()">로그인</a>
    </div>
  </section>
</main>

<footer class="foot">
<%@ include file="../common_footer.jsp" %>
</footer>

</body>
</html>