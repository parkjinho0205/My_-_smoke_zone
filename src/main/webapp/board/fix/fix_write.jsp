<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %> 
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %> 
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - 수정 및 신고 작성</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/sub_c.css" rel="stylesheet">
<script src="https://dapi.kakao.com/v2/maps/sdk.js?appkey=9b517f1cfb5f226389af659b2884ba65"></script>
<script src="js/common.js"></script>
<script>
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

		var z = "${t_zone}";
		if(z != ""){
			pickZone(z);
		}
	
	}

	// 구역 검색 : 이름이나 주소에 검색어가 들어간 구역을 아래에 목록으로 보여 줌
	function goZoneSearch(){
		var q = fix.t_zone_q.value.trim();
		if(q == ""){
			alert("검색할 구역 이름을 입력하세요.");
			fix.t_zone_q.focus();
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
				fix.t_zone.value = id;
				fix.t_zone_q.value = zones[i].name;
				document.getElementById("zonePick").innerHTML =
					"선택한 구역 : <b>" + zones[i].name + "</b> (" + zones[i].addr + ")";
				document.getElementById("zoneResult").innerHTML = "";

				if(map){
					var pos = new kakao.maps.LatLng(zones[i].lat, zones[i].lng);
					map.relayout();          // 지도 칸 크기를 다시 계산
					map.setLevel(3);
					map.setCenter(pos);
					if(marker == null){
						// 처음 선택할 때 : 그 위치에 마커를 만든다
						marker = new kakao.maps.Marker({map: map, position: pos});
					}else{
						// 다시 선택할 때 : 마커를 새 위치로 옮긴다
						marker.setPosition(pos);
						marker.setMap(map);
					}
				}
				return;
			}
		}
	}

	function goSave(){
		if(fix.t_zone.value == ""){
			alert("대상 구역을 검색해서 선택하세요.");
			fix.t_zone_q.focus();
			return;
		}
		if(fix.t_type.value == ""){
			alert("신고 유형을 선택하세요.");
			fix.t_type.focus();
			return;
		}
		if(isEmpty(fix.t_title, "제목을 입력하세요."))return;
		if(isEmpty(fix.t_content, "내용을 입력하세요."))return;

		fix.method = "post";
		fix.action = "Fix?t_gubun=writeSave";
		fix.submit();
	}
</script>
</head>
<body>
<%@ include file="../../common_header.jsp" %>
<form name="fix_work">
	<input type="hidden" name="t_gubun">
</form>
<div class="wrap">

<%@ include file="../../common_list.jsp" %>

  <!-- ===== 수정 및 신고 작성 ===== -->
  <main class="content">
    <div class="head">
      <h2>수정 및 신고</h2>
    </div>

    <p class="guideBox">지도에 있는 흡연구역의 정보가 틀렸거나 없어졌다면 알려 주세요. 관리자가 확인한 뒤 지도에 반영됩니다.</p>

    <form name="fix" enctype="multipart/form-data">
      <table class="writeForm">
        <colgroup>
          <col width="15%">
          <col width="45%">
          <col width="15%">
          <col width="25%">
        </colgroup>
        <tbody>
          <tr>
			  <th>대상 구역</th>
			  <td colspan="3">
			    <input type="hidden" name="t_zone">
			    <div class="addrRow">
			      <input type="text" name="t_zone_q" class="inTitle" placeholder="구역 이름으로 검색하세요 (예: 유성온천역)" onkeydown="if(event.keyCode==13){goZoneSearch();return false;}">
			      <a href="javascript:goZoneSearch()" class="btnAddr">구역 검색</a>
			    </div>
			    <ul class="zoneResult" id="zoneResult"></ul>
			    <p class="zonePick" id="zonePick">선택한 구역이 없습니다.</p>
			  </td>
		  </tr>
          <tr>
            <th>현재 위치</th>
            <td colspan="3">
              <div id="zoneMap2" class="pickMap"></div>
              <p class="pickInfo">선택한 구역이 지금 지도에 등록되어 있는 위치입니다.</p>
            </td>
          </tr>
          <tr>
            <th>작성자</th>
            <td>${sessionName}</td>
            <th>신고 유형</th>
            <td>
              <select name="t_type" class="inSelect">
                <option value="">선택</option>
                <option value="정보 수정">정보 수정</option>
                <option value="위치 오류">위치 오류</option>
                <option value="폐쇄">폐쇄 (없어짐)</option>
                <option value="기타">기타</option>
              </select>
            </td>
          </tr>
          <tr>
            <th>제목</th>
            <td colspan="3"><input type="text" name="t_title" class="inTitle" maxlength="100" placeholder="예) 흡연부스가 철거됐어요"></td>
          </tr>
          <tr>
            <th>내용</th>
            <td colspan="3"><textarea name="t_content" class="inReview" placeholder="무엇이 어떻게 다른지 자세히 적어 주세요 (위치가 틀렸다면 정확한 위치 설명)"></textarea></td>
          </tr>
          <tr>
            <th>사진</th>
            <td colspan="3">
              <input type="file" name="t_file" accept="image/*">
              <span class="fileHint">현장 사진이 있으면 확인이 빨라집니다. (1장)</span>
            </td>
          </tr>
        </tbody>
      </table>

      <div class="writeBtns">
        <a href="javascript:goSave()" class="btnSave">신고하기</a>
        <a href="javascript:goList()" class="btnCancel">목록</a>
      </div>
    </form>
  </main>
</div>

<footer class="foot">
 <%@ include file="../../common_footer.jsp" %>
</footer>

</body>
</html>
