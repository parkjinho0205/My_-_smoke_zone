<%@ page pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %> 
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %> 
<script>
	function goJoin(){
		work.t_gubun.value="join";
		work.method="post";
		work.action="Member";
		work.submit();
	}
	function goLogin(){
		work.t_gubun.value="login";
		work.method="post";
		work.action="Member";
		work.submit();
	}
	function goLogout(){
		work.t_gubun.value="logout";
		work.method="post";
		work.action="Member";
		work.submit();
	}
	function goMypage(){
		work.t_gubun.value="mypage";
		work.method="post";
		work.action="Member";
		work.submit();
	}
	function goAdmin(){
		work.t_gubun.value = "main";
		work.method = "post";
		work.action = "Admin";
		work.submit();
	}
</script>
<script>
	// 파비콘 : 모든 페이지 <head>에 자동으로 넣기
	(function(){
		var link = document.createElement("link");
		link.rel = "icon";
		link.href = "${pageContext.request.contextPath}/img/favicon.ico";
		document.head.appendChild(link);
	})();
</script>
<header>
<form name="work">
	<input type="hidden" name="t_gubun">
</form>
  <div class="top">
    <a href="Index" class="logo">흡연구역 MAP</a>
    <div class="user">	
    	<c:if test="${empty sessionId}">
	      <a href="javascript:goLogin()">Login</a>
   		  <a href="javascript:goJoin()">회원가입</a>
      </c:if>
      <c:if test="${not empty sessionId }">
	      <span class="hello">${sessionName }님</span>
	      <a href="javascript:goLogout()">Logout</a>
	      	<c:if test="${sessionLevel eq 'top'}">
			  <a href="javascript:goAdmin()">관리자</a>
			</c:if>
	      <a href="javascript:goMypage()">마이페이지</a>
      </c:if>
    </div>
  </div>
  <nav class="gnb" aria-label="주 메뉴">
    <ul>
      <li data-g="nn"><a href="/My_박진호_smoke_zone/notice/notice_list.html">Notice / News</a></li>
      <li data-g="bd"><a href="Report">게시판</a>
        <ul class="sub">
          <li><a href="Report">제보 게시판</a></li>
          <li><a href="Fix">수정 및 신고 게시판</a></li>
          <li><a href="Review">후기 게시판</a></li>
          <li><a href="Free">자유 게시판</a></li>
        </ul>
      </li>
      <li data-g="ev"><a href="">이벤트</a>
        <ul class="sub">
          <li><a href="">진행 중</a></li>
          <li><a href="">종료</a></li>
        </ul>
      </li>
      <li data-g="qa"><a href="/My_박진호_smoke_zone/qna/qna_list.html">Q&amp;A</a></li>
      <li data-g="ad"><a href="">AD</a></li>
    </ul>
  </nav>
</header>
