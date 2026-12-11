<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %> 
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - 후기 작성</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/sub_c.css" rel="stylesheet">
<script src="https://dapi.kakao.com/v2/maps/sdk.js?appkey=9b517f1cfb5f226389af659b2884ba65"></script>
<script src="js/common.js"></script>
<script>
	// 임시 데이터 : 등록된 흡연구역 (나중에 DB 검색 결과로 교체)
	var zones = [
		<c:forEach items="${t_zones}" var="z">
		{ id: "${z.no}", name: "${fn:escapeXml(z.name)}", addr: "${fn:escapeXml(z.address)}", lat: ${z.latitude}, lng: ${z.longitude} },
		</c:forEach>
	];
	var map = null, marker = null;

	window.onload = function(){
		var box = document.getElementById("zoneMap2");
		if(window.kakao && kakao.maps){
			map = new kakao.maps.Map(box, {center: new kakao.maps.LatLng(36.5, 127.3), level: 12});
		}else{
			box.innerHTML = "<p style='padding:20px;color:#666'>지도를 불러오지 못했습니다. JavaScript 키와 등록한 도메인을 확인하세요.</p>";
		}

		// 구역 상세에서 넘어온 경우(review_write.html?zone=Z001) 그 구역을 미리 선택
		var z = "${t_zone}";
		if(z != ""){
			pickZone(z);
		}
	}

	// 구역 검색 : 이름이나 주소에 검색어가 들어간 구역을 아래에 목록으로 보여 줌
	function goZoneSearch(){
		var q = review.t_zone_q.value.trim();
		if(q == ""){
			alert("검색할 구역 이름을 입력하세요.");
			review.t_zone_q.focus();
			return;
		}

		var html = "";
		for(var i = 0; i < zones.length; i++){
			if(zones[i].name.indexOf(q) > -1 || zones[i].addr.indexOf(q) > -1){
				html += "<li><a href=\"javascript:pickZone('" + zones[i].id + "')\">"
					+ zones[i].name + "<span>" + zones[i].addr + "</span></a></li>";
			}
		}
		if(html == ""){
			html = "<li class='none'>검색 결과가 없습니다. 다른 이름으로 검색해 보세요.</li>";
		}
		document.getElementById("zoneResult").innerHTML = html;
	}

	// 검색 결과에서 구역을 고르면 : 선택 표시 + 지도에 그 위치 표시
	function pickZone(id){
		for(var i = 0; i < zones.length; i++){
			if(zones[i].id == id){
				review.t_zone.value = id;
				review.t_zone_q.value = zones[i].name;
				document.getElementById("zonePick").innerHTML =
					"선택한 구역 : <b>" + zones[i].name + "</b> (" + zones[i].addr + ")";
				document.getElementById("zoneResult").innerHTML = "";

				if(map){
					var pos = new kakao.maps.LatLng(zones[i].lat, zones[i].lng);
					map.relayout();
					map.setLevel(3);
					map.setCenter(pos);
					if(marker == null){
						marker = new kakao.maps.Marker({map: map, position: pos});
					}else{
						marker.setPosition(pos);
						marker.setMap(map);
					}
				}
				return;
			}
		}
	}

	function goSave(){
		if(review.t_zone.value == ""){
			alert("후기를 쓸 구역을 검색해서 선택하세요.");
			review.t_zone_q.focus();
			return;
		}
		if(review.t_rating.value == ""){
			alert("별점을 선택하세요.");
			review.t_rating.focus();
			return;
		}
		if(isEmpty(review.t_content, "후기 내용을 입력하세요."))return;

		review.t_gubun.value="writeSave";
		review.method = "post";
		review.action = "Review";
		review.submit();
	}
</script>
</head>
<body>

<%@include file = "../../common_header.jsp" %>

<div class="wrap">

  <!-- ===== common_list 시작 ===== -->
<%@include file = "../../common_list.jsp" %>
  <!-- ===== common_list 끝 ===== -->

  <!-- ===== 후기 작성 ===== -->
  <main class="content">
    <div class="head">
      <h2>후기 작성</h2>
    </div>

    <p class="guideBox">이용해 본 흡연구역의 후기를 남겨 주세요. 한 구역에는 후기를 하나만 쓸 수 있습니다.</p>

    <form name="review">
    	<input type="hidden" name="t_gubun">
        <input type="hidden" name="t_zone">
      <table class="writeForm">
        <colgroup>
          <col width="15%">
          <col width="45%">
          <col width="15%">
          <col width="25%">
        </colgroup>
        <tbody>
          <tr>
            <th>구역</th>
            <td colspan="3">
              <div class="addrRow">
                <input type="text" name="t_zone_q" class="inTitle" placeholder="구역 이름으로 검색하세요 (예: 유성온천역)" onkeydown="if(event.keyCode==13){goZoneSearch();return false;}">
                <a href="javascript:goZoneSearch()" class="btnAddr">구역 검색</a>
              </div>
              <ul class="zoneResult" id="zoneResult"></ul>
              <p class="zonePick" id="zonePick">선택한 구역이 없습니다.</p>
            </td>
          </tr>
          <tr>
            <th>위치</th>
            <td colspan="3">
              <div id="zoneMap2" class="pickMap"></div>
            </td>
          </tr>
          <tr>
            <th>작성자</th>
            <td>${sessionName }</td>
            <th>별점</th>
            <td>
              <select name="t_rating" class="inSelect">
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
            <td colspan="3"><textarea name="t_content" class="inReview" placeholder="이 흡연구역은 어땠나요? (청결, 의자, 실내 혹은 실외 등)"></textarea></td>
          </tr>
        </tbody>
      </table>

      <div class="writeBtns">
        <a href="javascript:goSave()" class="btnSave">등록</a>
        <a href="Review" class="btnCancel">목록</a>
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
