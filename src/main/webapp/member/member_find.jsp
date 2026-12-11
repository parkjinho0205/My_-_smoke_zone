<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - 아이디 / 비밀번호 찾기</title>
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/member_c.css" rel="stylesheet">
<script src="js/common.js"></script>
<script>
	// 탭 바꾸기 : id = 아이디 찾기, pw = 비밀번호 찾기
	function showTab(t){
		document.getElementById("tabId").classList.toggle("on", t == "id");
		document.getElementById("tabPw").classList.toggle("on", t == "pw");
		document.getElementById("panelId").classList.toggle("on", t == "id");
		document.getElementById("panelPw").classList.toggle("on", t == "pw");
		document.getElementById("errId").textContent = "";
		document.getElementById("errPw").textContent = "";
	}

	// 아이디 찾기 : 이름 + 이메일
	function goFindId(){
		if(isEmpty(findId.t_name, "이름을 입력하세요")) return;
		if(isEmpty(findId.t_email, "이메일을 입력하세요")) return;
		findId.t_gubun.value = "findId";
		findId.method = "post";
		findId.action = "Member";
		findId.submit();
	}

	// 비밀번호 찾기 : 아이디 + 이름 + 이메일 → 맞으면 새 비밀번호 설정
	function goFindPw(){
		if(isEmpty(findPw.t_id, "아이디를 입력하세요")) return;
		if(isEmpty(findPw.t_name, "이름을 입력하세요")) return;
		if(isEmpty(findPw.t_email, "이메일을 입력하세요")) return;
		findPw.t_gubun.value = "findPw";
		findPw.method = "post";
		findPw.action = "Member";
		findPw.submit();
	}

	function goLogin(){
		find.t_gubun.value = "login";
		find.method = "post";
		find.action = "Member";
		find.submit();
	}
	function goJoin(){
		find.t_gubun.value = "join";
		find.method = "post";
		find.action = "Member";
		find.submit();
	}
</script>
</head>
<body>

<form name="find">
	<input type="hidden" name="t_gubun">
</form>

<%@ include file="../common_header.jsp" %>

<main class="center">
  <section class="card">
    <h2>아이디 / 비밀번호 찾기</h2>

    <div class="findTab">
      <button type="button" id="tabId" class="on" onclick="showTab('id')">아이디 찾기</button>
      <button type="button" id="tabPw" onclick="showTab('pw')">비밀번호 찾기</button>
    </div>

    <!-- 아이디 찾기 -->
    <div class="panel on" id="panelId">
      <form name="findId" onsubmit="goFindId(); return false;">
        <input type="hidden" name="t_gubun">
        <p class="findDesc">가입할 때 입력한 이름과 이메일을 입력하세요.</p>
        <div class="field">
          <label for="fi_name">이름</label>
          <input type="text" id="fi_name" name="t_name" placeholder="이름 입력">
        </div>
        <div class="field">
          <label for="fi_email">이메일</label>
          <input type="email" id="fi_email" name="t_email" placeholder="example@email.com">
        </div>
        <p class="err" id="errId" role="alert"></p>
        <button type="submit" class="btn">아이디 찾기</button>
      </form>
    </div>

    <!-- 비밀번호 찾기 -->
    <div class="panel" id="panelPw">
      <form name="findPw" onsubmit="goFindPw(); return false;">
        <input type="hidden" name="t_gubun">
        <p class="findDesc">회원 정보가 확인되면 새 비밀번호를 설정할 수 있습니다.</p>
        <div class="field">
          <label for="fp_id">아이디</label>
          <input type="text" id="fp_id" name="t_id" placeholder="아이디 입력">
        </div>
        <div class="field">
          <label for="fp_name">이름</label>
          <input type="text" id="fp_name" name="t_name" placeholder="이름 입력">
        </div>
        <div class="field">
          <label for="fp_email">이메일</label>
          <input type="email" id="fp_email" name="t_email" placeholder="example@email.com">
        </div>
        <p class="err" id="errPw" role="alert"></p>
        <button type="submit" class="btn">비밀번호 찾기</button>
      </form>
    </div>

    <div class="links">
      <a href="javascript:goLogin()">로그인</a><span>|</span><a href="javascript:goJoin()">회원가입</a>
    </div>
  </section>
</main>

<footer class="foot">
<%@ include file="../common_footer.jsp" %>
</footer>

</body>
</html>