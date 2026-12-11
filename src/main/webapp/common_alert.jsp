<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500&display=swap">
<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11/dist/sweetalert2.all.min.js"></script>
<link rel="stylesheet" href="css/member_c.css">
</head>
<body class="alertPage">
<form name="alertGo" method="post" action="${t_url}">
	<input type="hidden" name="t_gubun" value="${t_gubun}">
	<input type="hidden" name="t_no" value="${t_no}">
</form>
<script>
	Swal.fire({
		icon: "${empty t_icon ? 'info' : t_icon}",
		title: '<span class="noirTag">SMOKE ZONE</span>${t_msg}',
		confirmButtonText: "확인",
		buttonsStyling: false,          // SweetAlert 기본 버튼 모양 끄기
		iconColor: "#c8742c",           // 담뱃불 색
		background: "#ffffff",
		allowOutsideClick: false,
		customClass: {
			container: "noirBack",
			popup: "noirPop",
			title: "noirTitle",
			confirmButton: "noirBtn"
		},
		showClass: { popup: "noirIn" },
		hideClass: { popup: "noirOut" }
	}).then(function(){
		<c:choose>
			<c:when test="${empty t_url}">history.back();</c:when>
			<c:when test="${not empty t_gubun}">document.alertGo.submit();</c:when>
			<c:otherwise>location.href = "${t_url}";</c:otherwise>
		</c:choose>
	});
</script>
</body>
</html>