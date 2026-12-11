<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - 제보 수정</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/sub_c.css" rel="stylesheet">
<script src="https://dapi.kakao.com/v2/maps/sdk.js?appkey=9b517f1cfb5f226389af659b2884ba65&libraries=services"></script>
<script src="js/common.js"></script>
<script>
	var map, marker, geocoder, places;

	window.onload = function(){
		var box = document.getElementById("pickMap");
		if(!(window.kakao && kakao.maps)){
			box.innerHTML = "<p style='padding:20px;color:#666'>지도를 불러오지 못했습니다. JavaScript 키와 등록한 도메인을 확인하세요.</p>";
			return;
		}

		// 처음에는 제보했던 위치에 지도와 마커를 표시
		var pos = new kakao.maps.LatLng(report.t_lat.value, report.t_lng.value);
		map = new kakao.maps.Map(box, {center: pos, level: 3});
		marker = new kakao.maps.Marker({map: map, position: pos, draggable: true});
		geocoder = new kakao.maps.services.Geocoder();
		places = new kakao.maps.services.Places();

		// 지도를 클릭하면 마커가 그 위치로 이동
		kakao.maps.event.addListener(map, "click", function(e){
			setPos(e.latLng, false, true);
		});
		// 마커를 끌어다 놓으면 그 위치로
		kakao.maps.event.addListener(marker, "dragend", function(){
			setPos(marker.getPosition(), false, true);
		});
	}

	// 위치 지정 : 마커 이동 + 좌표 저장 (moveMap=true면 지도도 이동, fillAddr=true면 주소 자동 입력)
	function setPos(pos, moveMap, fillAddr){
		marker.setPosition(pos);
		if(moveMap) map.setCenter(pos);

		report.t_lat.value = pos.getLat();
		report.t_lng.value = pos.getLng();

		if(fillAddr){
			geocoder.coord2Address(pos.getLng(), pos.getLat(), function(result, status){
				if(status === kakao.maps.services.Status.OK){
					var a = result[0].road_address ? result[0].road_address : result[0].address;
					report.t_addr.value = a.address_name;
				}
			});
		}
	}

	// 주소 검색 : 입력한 주소(또는 장소 이름)로 지도와 마커 이동
	function goAddr(){
		var q = report.t_addr.value.trim();
		if(q == ""){
			alert("검색할 주소를 입력하세요.");
			report.t_addr.focus();
			return;
		}
		if(!geocoder){
			alert("지도를 불러오지 못했습니다.");
			return;
		}

		geocoder.addressSearch(q, function(result, status){
			if(status === kakao.maps.services.Status.OK){
				map.setLevel(3);
				setPos(new kakao.maps.LatLng(result[0].y, result[0].x), true, false);
			}else{
				// 주소로 못 찾으면 장소 이름으로 한 번 더 검색 (예: 유성온천역)
				places.keywordSearch(q, function(r, s){
					if(s === kakao.maps.services.Status.OK){
						map.setLevel(3);
						setPos(new kakao.maps.LatLng(r[0].y, r[0].x), true, false);
					}else{
						alert("검색 결과가 없습니다. 주소를 다시 확인해 주세요.");
					}
				});
			}
		});
	}

	function goUpdate(){
		if(isEmpty(report.t_name, "구역 이름을 입력하세요."))return;
		if(report.t_type.value == ""){
			alert("구분을 선택하세요.");
			report.t_type.focus();
			return;
		}
		if(isEmpty(report.t_addr, "주소를 입력하세요."))return;
		if(isEmpty(report.t_content, "설명을 입력하세요."))return;

		report.method = "post";
		report.action = "Report?t_gubun=update";
		report.submit();
	}
</script>
</head>
<body>

  <%@include file = "../../common_header.jsp" %>

<div class="wrap">

  <%@include file = "../../common_list.jsp" %>

  <main class="content">
    <div class="head">
      <h2>제보 수정</h2>
    </div>

    <p class="guideBox">관리자가 확인하기 전(대기 상태)에만 수정할 수 있습니다.</p>

    <form name="report" enctype="multipart/form-data">
      <input type="hidden" name="t_no" value="${dto.no }">
      <input type="hidden" name="t_lat" value="${dto.latitude }">
      <input type="hidden" name="t_lng" value="${dto.longitude }">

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
            <td colspan="3"><input type="text" name="t_name" class="inTitle" maxlength="50" value="${dto.zone_name }"></td>
          </tr>
          <tr>
            <th>작성자</th>
            <td>${dto.member_name }</td>
            <th>구분</th>
            <td>
              <select name="t_type" class="inSelect">
                <option value="실외" <c:if test="${dto.zone_type eq '실외' }">selected</c:if> >실외</option>
                <option value="실내" <c:if test="${dto.zone_type eq '실내' }">selected</c:if> >실내</option>
                <option value="부스" <c:if test="${dto.zone_type eq '부스' }">selected</c:if> >흡연부스</option>
              </select>
            </td>
          </tr>
          <tr>
            <th>주소</th>
            <td colspan="3">
              <div class="addrRow">
                <input type="text" name="t_addr" class="inTitle" value="${dto.address }" onkeydown="if(event.keyCode==13){goAddr();return false;}">
                <a href="javascript:goAddr()" class="btnAddr">주소 검색</a>
              </div>
            </td>
          </tr>
          <tr>
            <th>위치</th>
            <td colspan="3">
              <div id="pickMap" class="pickMap"></div>
              <p class="pickInfo">지도를 클릭하거나 마커를 끌어서, 주소를 검색해서 위치를 바꿀 수 있습니다.</p>
            </td>
          </tr>
          <tr>
            <th>설명</th>
            <td colspan="3"><textarea name="t_content" class="inReview">${dto.content }</textarea></td>
          </tr>
		  
          <tr>
            <th>사진</th>
            <td colspan="3">
              <div class="photoEditRow">

                <!-- 사진 1 -->
                <div class="photoEdit">
                  <c:choose>
                    <c:when test="${not empty dto.photo1}">
                      <div class="ph"><img src="attach/report/${dto.photo1}" alt="사진 1"></div>
                      <label class="fileDel"><input type="checkbox" name="t_del1" value="Y">삭제</label>
                    </c:when>
                    <c:otherwise><div class="ph">사진 1</div></c:otherwise>
                  </c:choose>
                  <input type="hidden" name="t_old1" value="${dto.photo1}">
                  <input type="file" name="t_file1" accept="image/*">
                </div>

                <!-- 사진 2 -->
                <div class="photoEdit">
                  <c:choose>
                    <c:when test="${not empty dto.photo2}">
                      <div class="ph"><img src="attach/report/${dto.photo2}" alt="사진 2"></div>
                      <label class="fileDel"><input type="checkbox" name="t_del2" value="Y">삭제</label>
                    </c:when>
                    <c:otherwise><div class="ph">사진 2</div></c:otherwise>
                  </c:choose>
                  <input type="hidden" name="t_old2" value="${dto.photo2}">
                  <input type="file" name="t_file2" accept="image/*">
                </div>

                <!-- 사진 3 -->
                <div class="photoEdit">
                  <c:choose>
                    <c:when test="${not empty dto.photo3}">
                      <div class="ph"><img src="attach/report/${dto.photo3}" alt="사진 3"></div>
                      <label class="fileDel"><input type="checkbox" name="t_del3" value="Y">삭제</label>
                    </c:when>
                    <c:otherwise><div class="ph">사진 3</div></c:otherwise>
                  </c:choose>
                  <input type="hidden" name="t_old3" value="${dto.photo3}">
                  <input type="file" name="t_file3" accept="image/*">
                </div>

              </div>
              <span class="fileHint">새 사진을 고르면 그 칸의 사진이 바뀝니다. 지울 사진은 삭제에 체크하세요. (최대 3장)</span>
            </td>
          </tr>

        </tbody>
      </table>

      <div class="writeBtns">
        <a href="javascript:goUpdate()" class="btnSave">수정</a>
        <a href="javascrpit:goView()" class="btnCancel">취소</a>
      </div>
    </form>
  </main>
</div>

<footer class="foot">
  <%@include file = "../../common_footer.jsp" %>
</footer>

</body>
</html>
