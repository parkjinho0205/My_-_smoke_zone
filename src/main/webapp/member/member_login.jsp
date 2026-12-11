<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - 로그인</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link rel="stylesheet" href="css/member_c.css">
</head>
<body>

<%@include file="../common_header.jsp" %>
<script>
	function goJoin(){
		login.t_gubun.value="join";
		login.method="post";
		login.action="Member";
		login.submit();
	}
	function goFind(){
		login.t_gubun.value="find";
		login.method="post";
		login.action="Member";
		login.submit();
	}
</script>
<main class="center">
  <section class="card">
    <h2>로그인</h2>
    <form name="login" onsubmit="return goLogin()">
    	<input type="hidden" name="t_gubun" value="memberLogin">
      <div class="field">
        <label for="t_id">아이디</label>
        <input type="text" id="t_id" name="t_id" autocomplete="username" placeholder="아이디 입력">
      </div>
      <div class="field">
        <label for="t_pw">비밀번호</label>
        <input type="password" id="t_password" name="t_password" autocomplete="current-password" placeholder="비밀번호 입력">
      </div>
      <label class="keep"><input type="checkbox" name="t_save"> 아이디 저장</label>
      <p class="err" id="err" role="alert"></p>
      <button type="submit" class="btn">로그인</button>
    </form>
    <div class="links">
      <a href="javascript:goJoin()">회원가입</a><span>|</span><a href="javascript:goFind()">아이디 / 비밀번호 찾기</a>
    </div>
  </section>
</main>

<footer class="foot">
	<%@include file="../common_footer.jsp" %>
</footer>

<script>
function goLogin(){
  var f=document.login, err=document.getElementById('err');
  if(!f.t_id.value.trim()){ err.textContent='아이디를 입력하세요.'; f.t_id.focus(); return false; }
  if(!f.t_password.value){ err.textContent='비밀번호를 입력하세요.'; f.t_password.focus(); return false; }
  err.textContent='';
  // 화면 구현 단계: 실제 연동 시 아래 3줄 사용

  f.method="post";
  f.action="Member";
  f.submit();
}
</script>
</body>
</html>
