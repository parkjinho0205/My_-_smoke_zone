<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - ${empty t_dto ? '구역 상세' : t_dto.name}</title>
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/sub_c.css" rel="stylesheet">
<script src="https://dapi.kakao.com/v2/maps/sdk.js?appkey=9b517f1cfb5f226389af659b2884ba65"></script>
<script src="js/common.js"></script>
<script>
	function goFix(){
		zone.t_gubun.value = "writeForm";
		zone.method = "post";
		zone.action = "Fix";
		zone.submit();
	}
	function goHome(){
		zone.t_gubun.value = "home";
		zone.method = "post";
		zone.action = "Zone";
		zone.submit();
	}
	function goZoneList(){
		zone.t_gubun.value = "list";
		zone.method = "post";
		zone.action = "Zone";
		zone.submit();
	}
	function goLoginPage(){
		zone.t_gubun.value = "login";
		zone.method = "post";
		zone.action = "Member";
		zone.submit();
	}
	// 썸네일 누르면 큰 사진 바꾸기
	function showPhoto(file){
		document.getElementById("mainPhoto").src = "attach/report/" + file;
	}
	
	// 즐겨찾기 : 페이지 이동 없이 저장 / 해제
	function goFav(){
		var body = new URLSearchParams();
		body.append("t_gubun", "favToggle");
		body.append("t_no", zone.t_no.value);

		fetch("Zone", { method: "POST", body: body })
			.then(function(r){ return r.text(); })
			.then(function(t){
				t = t.trim();
				var b = document.getElementById("favBtn");
				if(t === "login"){
					if(confirm("로그인 후 이용할 수 있습니다.\n로그인 하시겠습니까?")) goLoginPage();
					return;
				}
				if(t === "add"){ b.classList.add("on");    b.innerHTML = "★ 즐겨찾기 해제"; }
				else if(t === "del"){ b.classList.remove("on"); b.innerHTML = "★ 즐겨찾기"; }
				else alert("즐겨찾기 처리에 실패했습니다.");
			});
	}

	// 후기 등록 (후기 게시판 연동 전)
	function goReview(){
		if(rev.t_rating.value == ""){
			alert("별점을 선택하세요.");
			rev.t_rating.focus();
			return;
		}
		if(isEmpty(rev.t_content, "후기 내용을 입력하세요."))return;
		rev.t_gubun.value="writeSave";
		rev.method="post";
		rev.action="Review";
		rev.submit();
	}

	// 관리자 : 수정 화면
	function goUpdateForm(){
		zone.t_gubun.value = "updateForm";
		zone.method = "post";
		zone.action = "Zone";
		zone.submit();
	}
	// 관리자 : 폐쇄 / 다시 열기
	function goStatus(st){
		var q = (st == "closed") ? "이 흡연구역을 폐쇄할까요?\n지도와 목록에서 내려갑니다." : "이 흡연구역을 다시 열까요?";
		if(!confirm(q)) return;
		zone.t_status.value = st;
		zone.t_gubun.value = "status";
		zone.method = "post";
		zone.action = "Zone";
		zone.submit();
	}
</script>
</head>
<body>

<form name="zone">
	<input type="hidden" name="t_gubun">
	<input type="hidden" name="t_no" value="${t_dto.no}">
	<input type="hidden" name="t_status">
</form>

<%@ include file="../common_header.jsp" %>

<div class="wrap zoneWrap">
  <main class="content">

  <c:choose>
    <c:when test="${empty t_dto}">
      <p class="zoneAddr">흡연구역 정보를 찾을 수 없습니다.</p>
      <div class="writeBtns">
        <a href="javascript:goHome()" class="btnSave">지도로 돌아가기</a>
      </div>
    </c:when>
    <c:otherwise>

    <!-- 구역 이름 / 주소 / 즐겨찾기 -->
    <div class="zoneHead">
      <div>
        <h2>${t_dto.name}<c:if test="${not empty t_dto.zone_type}"><span class="zoneTag">${t_dto.zone_type}</span></c:if></h2>
        <p class="zoneAddr">${empty t_dto.address ? '주소 정보 없음' : t_dto.address}</p>
      </div>
      <c:choose>
        <c:when test="${t_fav eq 'Y'}"><a href="javascript:goFav()" class="favBtn on" id="favBtn">★ 즐겨찾기 해제</a></c:when>
        <c:otherwise><a href="javascript:goFav()" class="favBtn" id="favBtn">★ 즐겨찾기</a></c:otherwise>
      </c:choose>
    </div>

    <!-- 로드뷰 + 평점 요약 -->
    <div class="zoneTop">
      <div class="zonePhoto">
        <c:choose>
          <c:when test="${not empty t_dto.photo1}">
            <!-- 제보 사진 -->
            <div class="main photoMain"><img id="mainPhoto" src="attach/report/${t_dto.photo1}" alt="흡연구역 사진"></div>
            <div class="thumbs photoThumbs">
              <a href="javascript:showPhoto('${t_dto.photo1}')"><img src="attach/report/${t_dto.photo1}" alt="사진 1"></a>
              <c:if test="${not empty t_dto.photo2}">
                <a href="javascript:showPhoto('${t_dto.photo2}')"><img src="attach/report/${t_dto.photo2}" alt="사진 2"></a>
              </c:if>
              <c:if test="${not empty t_dto.photo3}">
                <a href="javascript:showPhoto('${t_dto.photo3}')"><img src="attach/report/${t_dto.photo3}" alt="사진 3"></a>
              </c:if>
              <a href="javascript:toggleRoadview()" class="rvBtn">주변 거리 사진 보기</a>
            </div>
            <div class="main" id="roadview" data-auto="N" style="display:none"></div>
            <p class="rvNote" id="rvNote" style="display:none">주변 거리 사진 (카카오 로드뷰) · 드래그해서 둘러보기</p>
          </c:when>
          <c:otherwise>
            <!-- 사진 없음 : 처음부터 로드뷰 -->
            <div class="main" id="roadview" data-auto="Y"></div>
            <p class="rvNote" id="rvNote">주변 거리 사진 (카카오 로드뷰) · 드래그해서 둘러보기</p>
          </c:otherwise>
        </c:choose>
      </div>
    </div>

    <!-- 구역 정보 -->
    <h3 class="secTitle">구역 정보</h3>
    <table class="writeForm">
      <colgroup>
        <col width="15%">
        <col width="45%">
        <col width="15%">
        <col width="25%">
      </colgroup>
      <tbody>
        <tr>
          <th>구분</th>
          <td>${empty t_dto.zone_type ? '-' : t_dto.zone_type}</td>
          <th>상태</th>
          <td>${t_dto.status eq 'open' ? '운영 중' : '폐쇄'}</td>
        </tr>
        <tr>
          <th>관리기관</th>
          <td>${empty t_dto.manager ? '-' : t_dto.manager}</td>
          <th>정보 수정일</th>
          <td>${t_dto.edit_date}</td>
        </tr>
        <tr>
          <th>설명</th>
          <td colspan="3">${empty t_dto.description ? '등록된 설명이 없습니다.' : t_dto.description}</td>
        </tr>
      </tbody>
    </table>

    <!-- 위치 -->
    <h3 class="secTitle">위치</h3>
    <div id="zoneMap"></div>

    <!-- 후기 작성 -->
    <h3 class="secTitle">후기 작성</h3>
    <c:choose>
      <c:when test="${empty sessionId}">
        <p class="guideBox">로그인한 회원만 후기를 남길 수 있습니다.</p>
      </c:when>
      <c:when test="${t_myReview eq 'Y'}">
        <p class="guideBox">이 구역에는 이미 후기를 남기셨습니다. 한 구역에는 후기를 하나만 쓸 수 있습니다.</p>
      </c:when>
      <c:otherwise>
        <form name="rev">
          <input type="hidden" name="t_gubun">
          <input type="hidden" name="t_zone" value="${t_dto.no}">
          <input type="hidden" name="t_from" value="zone">
          <table class="writeForm">
            <colgroup>
              <col width="15%">
              <col width="85%">
            </colgroup>
            <tbody>
              <tr>
                <th>별점</th>
                <td>
                  <select name="t_rating" class="rateSel">
                    <option value="">선택</option>
                    <option value="5">★★★★★ (5점)</option>
                    <option value="4">★★★★☆ (4점)</option>
                    <option value="3">★★★☆☆ (3점)</option>
                    <option value="2">★★☆☆☆ (2점)</option>
                    <option value="1">★☆☆☆☆ (1점)</option>
                  </select>
                </td>
              </tr>
              <tr>
                <th>후기</th>
                <td><textarea name="t_content" class="inReview" placeholder="이 흡연구역은 어땠나요? (청결, 의자, 안전 등)"></textarea></td>
              </tr>
            </tbody>
          </table>
          <div class="writeBtns">
            <a href="javascript:goReview()" class="btnSave">후기 등록</a>
          </div>
        </form>
      </c:otherwise>
    </c:choose>
	
    <!-- 후기 목록 (후기 게시판 연동 전) -->
    <h3 class="secTitle">후기 0개</h3>
    <div class="tbl">
      <table>
        <colgroup>
          <col width="14%">
          <col width="14%">
          <col width="54%">
          <col width="18%">
        </colgroup>
        <thead>
          <tr>
            <th>작성자</th>
            <th>별점</th>
            <th>후기</th>
            <th>작성일</th>
          </tr>
        </thead>
                <tbody>
          <c:choose>
            <c:when test="${empty t_reviews}">
              <tr>
                <td colspan="4">등록된 후기가 없습니다.</td>
              </tr>
            </c:when>
            <c:otherwise>
              <c:forEach items="${t_reviews}" var="r">
                <tr>
                  <td>${r.member_name}</td>
                  <td><c:forEach begin="1" end="5" var="i">${i <= r.rating ? '★' : '☆'}</c:forEach></td>
                  <td class="t">${r.content}</td>
                  <td>${r.reg_date}</td>
                </tr>
              </c:forEach>
            </c:otherwise>
          </c:choose>
        </tbody>
      </table>
    </div>

    <div class="writeBtns">
      <c:if test="${sessionLevel eq 'top'}">
        <a href="javascript:goUpdateForm()" class="btnCancel">구역 수정</a>
        <c:choose>
          <c:when test="${t_dto.status eq 'open'}"><a href="javascript:goStatus('closed')" class="btnCancel">폐쇄</a></c:when>
          <c:otherwise><a href="javascript:goStatus('open')" class="btnCancel">다시 열기</a></c:otherwise>
        </c:choose>
      </c:if>
      <a href="javascript:goFix()" class="btnCancel">정보 수정 · 신고</a>
      <a href="javascript:goZoneList()" class="btnCancel">전체 목록</a>
      <a href="javascript:goHome()" class="btnSave">지도로 돌아가기</a>
    </div>

    <script>
    (function(){
    	if(!(window.kakao && kakao.maps)){
    		document.getElementById("zoneMap").innerHTML = "지도를 불러오지 못했습니다";
    		return;
    	}
    	var pos = new kakao.maps.LatLng(${t_dto.latitude}, ${t_dto.longitude});

    	// ===== 위치 지도 =====
    	var map = new kakao.maps.Map(document.getElementById("zoneMap"), {center: pos, level: 3});
    	new kakao.maps.Marker({map: map, position: pos});

    	// ===== 로드뷰 =====
    	var rvBox = document.getElementById("roadview");
    	var rvMade = false;

    	function initRoadview(){
    		rvMade = true;
    		var rv = new kakao.maps.Roadview(rvBox);
    		var rvClient = new kakao.maps.RoadviewClient();

    		rvClient.getNearestPanoId(pos, 80, function(panoId){
    			if(panoId === null){
    				rvBox.innerHTML = '<span class="rvNone">주변 거리 사진이 없습니다</span>';
    				document.getElementById("rvNote").style.display = "none";
    				return;
    			}
    			rv.setPanoId(panoId, pos);
    		});

    		kakao.maps.event.addListener(rv, "init", function(){
    			var from = rv.getPosition();
    			var dy = pos.getLat() - from.getLat();
    			var dx = (pos.getLng() - from.getLng()) * Math.cos(from.getLat() * Math.PI / 180);
    			var pan = (Math.atan2(dx, dy) * 180 / Math.PI + 360) % 360;
    			rv.setViewpoint({ pan: pan, tilt: 0, zoom: 0 });
    			new kakao.maps.Marker({ position: pos, map: rv });
    		});
    	}

    	// 사진이 없는 구역 : 바로 로드뷰
    	if(rvBox.dataset.auto == "Y") initRoadview();

    	// 사진이 있는 구역 : 버튼으로 열고 닫기
    	window.toggleRoadview = function(){
    		var open = rvBox.style.display == "none";
    		rvBox.style.display = open ? "block" : "none";
    		document.getElementById("rvNote").style.display = open ? "block" : "none";
    		if(open && !rvMade) initRoadview();   // 처음 열 때 한 번만 만들기
    	};

    	// 로드뷰가 뜨면 흡연구역 쪽을 바라보게 + 마커
    	kakao.maps.event.addListener(rv, "init", function(){
    		var from = rv.getPosition();
    		var dy = pos.getLat() - from.getLat();
    		var dx = (pos.getLng() - from.getLng()) * Math.cos(from.getLat() * Math.PI / 180);
    		var pan = (Math.atan2(dx, dy) * 180 / Math.PI + 360) % 360;
    		rv.setViewpoint({ pan: pan, tilt: 0, zoom: 0 });
    		new kakao.maps.Marker({ position: pos, map: rv });
    	});
    })();
    </script>

    </c:otherwise>
  </c:choose>

  </main>
</div>

<footer class="foot">
  <%@include file="../common_footer.jsp" %>
</footer>

</body>
</html>