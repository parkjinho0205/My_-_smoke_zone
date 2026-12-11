<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - 구역 수정</title>
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/sub_c.css" rel="stylesheet">
<script src="https://dapi.kakao.com/v2/maps/sdk.js?appkey=9b517f1cfb5f226389af659b2884ba65"></script>
<script src="js/common.js"></script>
<script>
	function goSave(){
		if(isEmpty(upd.t_name, "이름을 입력하세요."))return;
		if(!confirm("수정 내용을 저장할까요?")) return;
		upd.t_gubun.value = "update";
		upd.method = "post";
		upd.action = "Zone";
		upd.submit();
	}
	function goBack(){
		upd.t_gubun.value = "view";
		upd.method = "post";
		upd.action = "Zone";
		upd.submit();
	}
</script>
</head>
<body>

<%@ include file="../common_header.jsp" %>

<div class="wrap zoneWrap">
  <main class="content">
  <c:choose>
    <c:when test="${sessionLevel ne 'top' or empty t_dto}">
      <p class="zoneAddr">관리자만 이용할 수 있거나, 흡연구역 정보를 찾을 수 없습니다.</p>
    </c:when>
    <c:otherwise>

    <div class="head">
      <h2>흡연구역 수정</h2>
    </div>

    <form name="upd">
      <input type="hidden" name="t_gubun">
      <input type="hidden" name="t_no" value="${t_dto.no}">
      <input type="hidden" name="t_lat" value="${t_dto.latitude}">
      <input type="hidden" name="t_lng" value="${t_dto.longitude}">

      <table class="writeForm">
        <colgroup>
          <col width="15%">
          <col width="35%">
          <col width="15%">
          <col width="35%">
        </colgroup>
        <tbody>
          <tr>
            <th>이름</th>
            <td colspan="3"><input type="text" name="t_name" class="inZone" value="${fn:escapeXml(t_dto.name)}"></td>
          </tr>
          <tr>
            <th>주소</th>
            <td colspan="3"><input type="text" name="t_address" class="inZone" value="${fn:escapeXml(t_dto.address)}"></td>
          </tr>
          <tr>
            <th>구분</th>
            <td><input type="text" name="t_type" class="inZone" value="${fn:escapeXml(t_dto.zone_type)}" placeholder="예) 개방형, 부스"></td>
            <th>관리기관</th>
            <td><input type="text" name="t_manager" class="inZone" value="${fn:escapeXml(t_dto.manager)}"></td>
          </tr>
          <tr>
            <th>설명</th>
            <td colspan="3"><textarea name="t_description" class="inContent">${fn:escapeXml(t_dto.description)}</textarea></td>
          </tr>
          <tr>
            <th>위치</th>
            <td colspan="3">
              <div id="zoneMap"></div>
              <p class="mapHint">마커를 끌어서 정확한 위치로 옮기세요.</p>
            </td>
          </tr>
        </tbody>
      </table>

      <div class="writeBtns">
        <a href="javascript:goSave()" class="btnSave">저장</a>
        <a href="javascript:goBack()" class="btnCancel">취소</a>
      </div>
    </form>

    <script>
    (function(){
    	if(!(window.kakao && kakao.maps)){
    		document.getElementById("zoneMap").innerHTML = "지도를 불러오지 못했습니다";
    		return;
    	}
    	var pos = new kakao.maps.LatLng(${t_dto.latitude}, ${t_dto.longitude});
    	var map = new kakao.maps.Map(document.getElementById("zoneMap"), {center: pos, level: 3});
    	var marker = new kakao.maps.Marker({map: map, position: pos, draggable: true});

    	// 마커를 놓으면 좌표를 숨김 칸에 저장
    	kakao.maps.event.addListener(marker, "dragend", function(){
    		var p = marker.getPosition();
    		upd.t_lat.value = p.getLat().toFixed(7);
    		upd.t_lng.value = p.getLng().toFixed(7);
    	});
    })();
    </script>

    </c:otherwise>
  </c:choose>
  </main>
</div>

<footer class="foot">
  <strong>JSL 인재개발원 AI 1기 박진호</strong><br>
  TEL 010-0000-0000
</footer>

</body>
</html>