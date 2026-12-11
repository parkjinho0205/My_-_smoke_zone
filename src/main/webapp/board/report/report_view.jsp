<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - 제보 확인</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/sub_c.css" rel="stylesheet">
<script src="https://dapi.kakao.com/v2/maps/sdk.js?appkey=9b517f1cfb5f226389af659b2884ba65"></script>
<script src="js/common.js"></script>
<script>
	var lat = ${dto.latitude};
	var lon = ${dto.longitude};

	// 지도: 제보된 위치에 마커 하나 표시 (보기만 가능)
	window.onload = function(){
		var box = document.getElementById("viewMap");
		if(window.kakao && kakao.maps){
			var pos = new kakao.maps.LatLng(lat, lon);
			var map = new kakao.maps.Map(box, {center: pos, level: 3});
			new kakao.maps.Marker({map: map, position: pos});
		}else{
			box.innerHTML = "<p style='padding:20px;color:#666'>지도를 불러오지 못했습니다</p>";
		}
	}

	// 관리자 처리: 승인
	function goApprove(){
		if(confirm("이 제보를 승인하시겠습니까?\n승인하면 지도에 반영됩니다.")){
			proc.t_status.value="ok";
			proc.method="post";
			proc.action="Report";
			proc.submit();
		}
	}

	// 관리자 처리: 반려 (사유 필수)
	function goReject(){
		if(isEmpty(proc.t_reject, "반려 사유를 입력하세요."))return;
		if(confirm("이 제보를 반려하시겠습니까?")){
			proc.t_status.value="no";
			proc.method="post";
			proc.action="Report";
			proc.submit();
		}
	}

	function goUpdate(){
		proc.t_gubun.value="updateForm";
		proc.method="post";
		proc.action="Report";
		proc.submit();
	}
	function goDelete(){
		if(!confirm("이 제보를 삭제하시겠습니까?\n사진도 함께 삭제됩니다.")) return;
		rep_work.t_no.value = "${dto.no}";
		rep_work.t_gubun.value = "delete";
		rep_work.method = "post";
		rep_work.action = "Report";
		rep_work.submit();
	}
</script>
</head>
<body>
<form name="rep_work">
	<input type="hidden" name="t_gubun">
	<input type="hidden" name="t_no">
	<input type="hidden" name="t_from" value="${param.t_from}">
</form>
<%@ include file = "../../common_header.jsp" %>

<div class="wrap">

<%@ include file = "../../common_list.jsp" %>

  <main class="content">
    <div class="head">
      <h2>제보 게시판</h2>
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
          <td colspan="3">${dto.zone_name }</td>
        </tr>
        <tr>
          <th>작성자</th>
          <td>${dto.member_name }</td>
          <th>작성일</th>
          <td>${dto.reg_date }</td>
        </tr>
        <tr>
          <th>구분</th>
          <td>${dto.zone_type }</td>
          <th>처리상태</th>
          <td>
          <c:choose>
			<c:when test="${dto.status eq 'wait' }">
	            <span class="stWait">대기</span>
			</c:when>          
			<c:when test="${dto.status eq 'ok' }">
	            <span class="stOk">승인</span>
			</c:when>
			<c:when test="${dto.status eq 'no' }">
	            <span class="stNo">반려</span>
			</c:when>
          </c:choose>
          </td>
        </tr>
		<c:if test="${dto.status eq 'no' }">
	        <tr>
	          <th>반려 사유</th>
	          <td colspan="3">${dto.reject_reason}</td>
	        </tr>
		</c:if>
        <tr>
          <th>주소</th>
          <td colspan="3">${dto.address }</td>
        </tr>
        <tr>
          <th>위치</th>
          <td colspan="3">
            <div id="viewMap" class="pickMap"></div>
          </td>
        </tr>
        <tr>
          <th>설명</th>
          <td colspan="3">
            <div class="viewContent short">${dto.content }</div>
          </td>
        </tr>
        <c:choose>
          <c:when test="${not empty dto.photo1}">
            <tr>
              <th>사진</th>
              <td colspan="3">
                <div class="photoRow">
                  <a href="attach/report/${dto.photo1}" target="_blank"><img src="attach/report/${dto.photo1}" alt="사진 1"></a>
                  <c:if test="${not empty dto.photo2}">
                    <a href="attach/report/${dto.photo2}" target="_blank"><img src="attach/report/${dto.photo2}" alt="사진 2"></a>
                  </c:if>
                  <c:if test="${not empty dto.photo3}">
                    <a href="attach/report/${dto.photo3}" target="_blank"><img src="attach/report/${dto.photo3}" alt="사진 3"></a>
                  </c:if>
                </div>
              </td>
            </tr>
          </c:when>
          <c:otherwise>
            <tr>
              <th>사진</th>
              <td colspan="3">첨부된 사진이 없습니다.</td>
            </tr>
          </c:otherwise>
        </c:choose>
      </tbody>
    </table>

    <c:if test="${sessionLevel eq 'top' }">
    <form name="proc">
    	<input type="hidden" name="t_gubun" value="reportStatus">
    	<input type="hidden" name="t_status">
    	<input type="hidden" name="t_no" value="${dto.no }">
      <div class="adminBox">
        <p class="ttl">관리자 처리</p>
        <div class="adminRow">
          <input type="text" name="t_reject" class="inTitle" maxlength="100" placeholder="반려 사유 (반려할 때만 입력)">
          <a href="javascript:goReject()" class="btnCancel">반려</a>
          <a href="javascript:goApprove()" class="btnSave">승인</a>
        </div>
      </div>
    </form>
	</c:if>
	
    <div class="viewBar">
      <div class="pnPrev">
      	<c:choose>
      	<c:when test="${not empty p_dto.no }">
        <span class="pnLabel">이전글</span><a href="javascrpit:goPreNext('${p_dto.no }')" class="pnLink">${p_dto.zone_name }</a>
        </c:when>
        <c:otherwise>
        <span class="pnLabel">이전글</span><span class="pnNone">이전 글이 없습니다.</span>
        </c:otherwise>
   		</c:choose>
      </div>

      <div class="writeBtns">
      	<c:if test="${sessionId eq dto.member_id || sessionLevel eq 'top' }">
      		<c:if test="${dto.status eq 'wait' }">
		        <a href="javascript:goUpdate()" class="btnSave">수정</a>
		        <a href="javascript:goDelete()" class="btnCancel">삭제</a>
	        </c:if>
        </c:if>
        	<a href="Report" class="btnCancel">목록</a>
      </div>

	  <div class="pnNext">
	  	<c:choose>
      	<c:when test="${not empty n_dto.no }">
		    <a href="javascrpit:goPreNext('${n_dto.no }')" class="pnLink">${n_dto.zone_name }</a><span class="pnLabel">다음글</span>
        </c:when>
        <c:otherwise>
	    	<span class="pnNone">다음 글이 없습니다.</span><span class="pnLabel">다음글</span>
        </c:otherwise>
   		</c:choose>
	  </div>
    </div>
  </main>
</div>

<footer class="foot">
  <%@ include file = "../../common_footer.jsp" %>
</footer>

</body>
</html>
