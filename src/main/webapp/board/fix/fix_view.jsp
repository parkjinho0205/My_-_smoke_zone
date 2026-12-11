<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - 수정 및 신고 확인</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/sub_c.css" rel="stylesheet">
<script src="https://dapi.kakao.com/v2/maps/sdk.js?appkey=9b517f1cfb5f226389af659b2884ba65"></script>
<script src="js/common.js"></script>
<script>
// 지도 : 대상 구역의 현재 위치
	window.onload = function(){
		var box = document.getElementById("viewMap");
		if(!box) return;
		if(window.kakao && kakao.maps){
			var pos = new kakao.maps.LatLng(${empty dto.zone_lat ? 36.5 : dto.zone_lat}, ${empty dto.zone_lng ? 127.3 : dto.zone_lng});
			var map = new kakao.maps.Map(box, {center: pos, level: 3});
			new kakao.maps.Marker({map: map, position: pos});
		}else{
			box.innerHTML = "<p style='padding:20px;color:#666'>지도를 불러오지 못했습니다</p>";
		}
	}
	
	// 이동
	function goList(){
		fix_work.t_gubun.value = "list";
		fix_work.method = "post";
		fix_work.action = "Fix";
		fix_work.submit();
	}
	function goView(no){
		fix_work.t_no.value = no;
		fix_work.t_gubun.value = "view";
		fix_work.method = "post";
		fix_work.action = "Fix";
		fix_work.submit();
	}
	// 대상 흡연구역 상세로
	function goZone(no){
		fix_work.t_no.value = no;
		fix_work.t_gubun.value = "view";
		fix_work.method = "post";
		fix_work.action = "Zone";
		fix_work.submit();
	}
	
	// 관리자 처리: 처리 완료 (처리 내용 필수)
	function goDone(){
		if(isEmpty(proc.t_answer, "처리 내용을 입력하세요."))return;
		if(confirm("처리 완료로 바꾸시겠습니까?")){
			proc.t_status.value = "ok";
			proc.t_gubun.value = "status";
			proc.method = "post";
			proc.action = "Fix";
			proc.submit();
		}
	}
	
	// 관리자 처리: 반려 (사유 필수)
	function goReject(){
		if(isEmpty(proc.t_answer, "반려 사유를 입력하세요."))return;
		if(confirm("이 신고를 반려하시겠습니까?")){
			proc.t_status.value = "no";
			proc.t_gubun.value = "status";
			proc.method = "post";
			proc.action = "Fix";
			proc.submit();
		}
	}
	
	function goDelete(){
		if(confirm("정말 삭제 하시나요?")){
			fix_work.t_no.value = "${dto.no}";
			fix_work.t_gubun.value = "delete";
			fix_work.method = "post";
			fix_work.action = "Fix";
			fix_work.submit();
		}
	}
</script>
</head>
<body>
<form name="fix_work">
	<input type="hidden" name="t_gubun">
	<input type="hidden" name="t_no">
	<input type="hidden" name="t_from" value="${param.t_from}">
</form>
<%@ include file="../../common_header.jsp" %>

<div class="wrap">

<%@ include file="../../common_list.jsp" %>


  <main class="content">
    <div class="head">
      <h2>수정 및 신고 게시판</h2>
    </div>

  <c:choose>
    <c:when test="${empty dto}">
      <p class="guideBox">신고 글을 찾을 수 없습니다.</p>
      <div class="writeBtns"><a href="javascript:goList()" class="btnSave">목록</a></div>
    </c:when>
    <c:otherwise>

    <table class="writeForm">
      <colgroup>
        <col width="15%">
        <col width="45%">
        <col width="15%">
        <col width="25%">
      </colgroup>
      <tbody>
        <tr>
          <th>제목</th>
          <td colspan="3">${dto.title}</td>
        </tr>
        <tr>
          <th>작성자</th>
          <td>${dto.member_name}</td>
          <th>작성일</th>
          <td>${dto.reg_date}</td>
        </tr>
        <tr>
          <th>신고 유형</th>
          <td>${dto.fix_type}</td>
          <th>처리상태</th>
          <td>
            <c:choose>
              <c:when test="${dto.status eq 'ok'}"><span class="stOk">완료</span></c:when>
              <c:when test="${dto.status eq 'no'}"><span class="stNo">반려</span></c:when>
              <c:otherwise><span class="stWait">대기</span></c:otherwise>
            </c:choose>
          </td>
        </tr>
        <tr>
          <th>대상 구역</th>
          <td colspan="3">
            <a href="javascript:goZone('${dto.zone_no}')" class="zoneLink">${dto.zone_name}<c:if test="${not empty dto.zone_addr}"> (${dto.zone_addr})</c:if></a>
            <c:if test="${dto.zone_status eq 'closed'}"><span class="stNo">폐쇄됨</span></c:if>
          </td>
        </tr>
        <tr>
          <th>현재 위치</th>
          <td colspan="3">
            <div id="viewMap" class="pickMap"></div>
          </td>
        </tr>
        <tr>
          <th>내용</th>
          <td colspan="3">
            <div class="viewContent short">${dto.content}</div>
          </td>
        </tr>
        <tr>
          <th>사진</th>
          <td colspan="3">
            <c:choose>
              <c:when test="${not empty dto.photo}">
                <div class="photoRow">
                  <a href="attach/fix/${dto.photo}" target="_blank"><img src="attach/fix/${dto.photo}" alt="신고 사진"></a>
                </div>
              </c:when>
              <c:otherwise>첨부된 사진이 없습니다.</c:otherwise>
            </c:choose>
          </td>
        </tr>

        <%-- 처리가 끝난 글(완료/반려)일 때만 --%>
        <c:if test="${dto.status ne 'wait'}">
          <tr>
            <th>${dto.status eq 'no' ? '반려 사유' : '처리 내용'}</th>
            <td colspan="3">${dto.answer}</td>
          </tr>
        </c:if>
      </tbody>
    </table>

    <%-- 관리자 처리 : 관리자이고 아직 대기 중일 때만 --%>
    <c:if test="${sessionLevel eq 'top' and dto.status eq 'wait'}">
      <form name="proc">
        <input type="hidden" name="t_gubun">
        <input type="hidden" name="t_status">
        <input type="hidden" name="t_no" value="${dto.no}">
        <div class="adminBox">
          <p class="ttl">관리자 처리</p>
          <p class="pickInfo">대상 구역 이름을 눌러 흡연구역 상세에서 수정이나 폐쇄를 한 뒤, 여기서 처리 완료를 누르세요.</p>
          <div class="adminRow">
            <input type="text" name="t_answer" class="inTitle" maxlength="200" placeholder="처리 내용 또는 반려 사유">
            <a href="javascript:goReject()" class="btnCancel">반려</a>
            <a href="javascript:goDone()" class="btnSave">처리 완료</a>
          </div>
        </div>
      </form>
    </c:if>

    <!-- 이전글 | 삭제 목록 | 다음글 -->
    <div class="viewBar">
      <div class="pnPrev">
        <span class="pnLabel">이전글</span>
        <c:choose>
          <c:when test="${not empty p_dto}"><a href="javascript:goView('${p_dto.no}')" class="pnLink">${p_dto.title}</a></c:when>
          <c:otherwise><span class="pnNone">이전 글이 없습니다.</span></c:otherwise>
        </c:choose>
      </div>

      <div class="writeBtns">
        <c:if test="${sessionLevel eq 'top' or sessionId eq dto.member_id}">
          <a href="javascript:goDelete()" class="btnCancel">삭제</a>
        </c:if>
        <a href="javascript:goList()" class="btnSave">목록</a>
      </div>

      <div class="pnNext">
        <c:choose>
          <c:when test="${not empty n_dto}"><a href="javascript:goView('${n_dto.no}')" class="pnLink">${n_dto.title}</a></c:when>
          <c:otherwise><span class="pnNone">다음 글이 없습니다.</span></c:otherwise>
        </c:choose>
        <span class="pnLabel">다음글</span>
      </div>
    </div>

    </c:otherwise>
  </c:choose>
  </main>
</div>

<footer class="foot">
 <%@ include file="../../common_footer.jsp" %>
</footer>


</body>
</html>
