<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %> 
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %> 
<c:if test="${empty t_zoneLoaded}">
	<jsp:forward page="Zone">
		<jsp:param name="t_gubun" value="home"/>
	</jsp:forward>
</c:if>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP</title>
<link rel="icon" href="img/favicon.ico">
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/main_c.css" rel="stylesheet">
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
	function goZoneList(){
		work.t_gubun.value = "list";
		work.method = "post";
		work.action = "Zone";
		work.submit();
	}
	function goAdmin(){
		work.t_gubun.value = "main";
		work.method = "post";
		work.action = "Admin";
		work.submit();
	}
</script>
</head>
<body>
<form name="work">
	<input type="hidden" name="t_gubun">
	<input type="hidden" name="t_id" value="${sessionId }">
	<input type="hidden" name="t_no">
</form>

<header>
  <div class="top">
    <a href="Index" class="logo">흡연구역 MAP</a>
    <div class="user">
      <!-- 로그인 전 -->
      <c:if test="${empty sessionId}">
	      <a href="javascript:goLogin()">Login</a>
   		  <a href="javascript:goJoin()">회원가입</a>
      </c:if>
      <c:if test="${not empty sessionId }">
	      <span class="hello">${sessionName}님</span>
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
      <li><a href="Notice">Notice / News</a></li>
      <li><a href="Report">게시판</a>
        <ul class="sub">
          <li><a href="Report">제보 게시판</a></li>
          <li><a href="Fix">수정 및 신고 게시판</a></li>
          <li><a href="Review">후기 게시판</a></li>
          <li><a href="Free">자유 게시판</a></li>
        </ul>
      </li>
      <li><a href="#">이벤트</a>
        <ul class="sub">
          <li><a href="#">진행 중</a></li>
          <li><a href="#">종료</a></li>
        </ul>
      </li>
      <li><a href="Qna">Q&amp;A</a></li>
      <li><a href="#">AD</a></li>
    </ul>
  </nav>
</header>

<div class="main">
  <aside class="side">
    <form class="search" onsubmit="return false">
      <label for="area">지역</label>
      <input id="area" type="text" placeholder="시·군·구 또는 장소 검색">
      <button type="submit" aria-label="검색"></button>
    </form>
    <div class="tools">
      <div class="seg" role="group" aria-label="정렬">
        <button type="button" data-sort="dist" aria-pressed="true">거리순</button>
        <button type="button" data-sort="rate" aria-pressed="false">평점순</button>
      </div>
      <button type="button" class="favBtn" id="favFilter" aria-pressed="false">&#9733; 즐겨찾기</button>
    </div>

	<ul class="list" id="list">
	  <li class="noItem" id="noItem">조건에 맞는 구역이 없습니다.</li>
	</ul>
	
	<div class="allZone">
	  <button type="button" onclick="goZoneList()">전체 흡연구역 목록 &rsaquo;</button>
	</div>
    <!-- 광고칸: 이미지가 넘어가면서 계속 돌아가는 형태 -->
	<div class="ad" aria-label="광고">
	  <span class="tag">AD</span>
	  <a href="ad_view.html" class="slide on"><img src="img/ad1.jpg" alt="신상 담배 광고"></a>
	  <a href="ad_view.html" class="slide"><img src="img/ad2.jpg" alt="신상 전자담배 광고"></a>
	  <a href="ad_view.html" class="slide"><img src="img/ad3.jpg" alt="신상 전자담배 광고"></a>
	  <a href="ad_view.html" class="slide"><img src="img/ad4.jpg" alt="광고 문의"></a>
	</div>        
	</aside>      

  <!-- ===== 지도 ===== -->
  <section class="mapWrap" aria-label="흡연구역 지도">
 	<div id="map">
 		<script src="https://dapi.kakao.com/v2/maps/sdk.js?appkey=9b517f1cfb5f226389af659b2884ba65&libraries=services,clusterer"></script>
		<script>
			// 상세 화면 이동 (말풍선 안 링크에서도 부르기 때문에 밖에 둠)
			function goView(no){
				work.t_no.value = no;
				work.t_gubun.value = "view";
				work.method = "post";
				work.action = "Zone";
				work.submit();
			}
			
			(function(){
				var list = document.getElementById('list');
				var noItem = document.getElementById('noItem');
				var sortBtns = document.querySelectorAll('[data-sort]');
				var favBtn = document.getElementById('favFilter');
				var areaInput = document.getElementById('area');
				var keyword = '';          // 지역 검색어
				var LIST_MAX = 20;         // 리스트에 보여 줄 개수
				var myLat = null, myLng = null;   // 내 위치 (못 가져오면 null)
			
				// ===== DB 데이터 =====
				var zones = [
					<c:forEach items="${t_zones}" var="z">
					{ id: "${z.no}", name: "${fn:escapeXml(z.name)}", addr: "${fn:escapeXml(z.address)}", type: "${z.zone_type}", lat: ${z.latitude}, lng: ${z.longitude}, rate: "${z.avg_rating}", cnt: ${z.review_cnt} },
					</c:forEach>
				];
				// 로그인한 회원의 즐겨찾기 번호 → { Z0001: true, ... }
				var favSet = {};
				[<c:forEach items="${t_favs}" var="f">"${f}",</c:forEach>].forEach(function(no){ favSet[no] = true; });
				
				// ===== 지도 =====
				var box = document.getElementById('map');
				var map = null, geocoder = null, places = null, clusterer = null;
				var markers = {}, infos = {}, openInfo = null;
			
				if(window.kakao && kakao.maps){
					map = new kakao.maps.Map(box, {center: new kakao.maps.LatLng(36.5, 127.3), level: 12});
					geocoder = new kakao.maps.services.Geocoder();
					places = new kakao.maps.services.Places();
			
					// 숫자 묶음 모양 (size : 원 크기)
					function clusterStyle(size){
						return {
							width: size + 'px',
							height: size + 'px',
							lineHeight: (size - 6) + 'px',   // 테두리 3px × 2 빼서 숫자 가운데
							background: 'rgba(10,10,10,.92)',
							border: '3px solid #c8742c',
							borderRadius: '50%',
							color: '#fff',
							fontSize: (size >= 60 ? 18 : size >= 50 ? 16 : 14) + 'px',
							fontWeight: '800',
							textAlign: 'center',
							textShadow: '0 1px 2px #000',
							boxShadow: '0 0 0 5px rgba(200,116,44,.3), 0 4px 14px rgba(0,0,0,.7)'
						};
					}

					// 마커가 많으니 묶어서 표시 (레벨 6 이상으로 축소하면 숫자 묶음)
					clusterer = new kakao.maps.MarkerClusterer({
						map: map,
						averageCenter: true,
						minLevel: 6,
						calculator: [10, 50],   // 10개 미만 / 10~49개 / 50개 이상
						styles: [clusterStyle(42), clusterStyle(52), clusterStyle(64)]
					});
			
					var arr = [];
					zones.forEach(function(z){
						var pos = new kakao.maps.LatLng(z.lat, z.lng);
						var marker = new kakao.maps.Marker({position: pos, title: z.name});
						var info = new kakao.maps.InfoWindow({
							content: '<div style="padding:8px 12px;font-size:13px;line-height:1.6;white-space:nowrap">'
								+ (z.addr ? '<span style="color:#777">' + z.addr + '</span><br>' : '')
								+ '<span style="color:#c8742c">★ ' + (z.rate || '-') + '</span> <span style="color:#777">후기 ' + z.cnt + '</span><br>'
								+ '<a href="javascript:goView(\'' + z.id + '\')">상세보기</a></div>',
							removable: true
						});
						markers[z.id] = marker;
						infos[z.id] = info;
						kakao.maps.event.addListener(marker, 'click', function(){
							showZone(z.id, false);
						});
						arr.push(marker);
					});
					clusterer.addMarkers(arr);
				}else{
					box.innerHTML = '<p style="padding:20px;color:#666">지도를 불러오지 못했습니다. JavaScript 키와 등록한 도메인을 확인하세요.</p>';
				}
			
				// 내 위치에 빨간 점 표시
				var myDot = null;
				function showMyDot(lat, lng){
					if(!map) return;
					var pos = new kakao.maps.LatLng(lat, lng);
					if(!myDot){
						myDot = new kakao.maps.CustomOverlay({
							position: pos,
							content: '<div class="myDot"></div>',
							xAnchor: 0.5,
							yAnchor: 0.5,
							zIndex: 5
						});
						myDot.setMap(map);
					}else{
						myDot.setPosition(pos);
					}
				}
			
				// 구역 표시 : 말풍선 열기 + 리스트 카드 선택 (moveMap 이 true면 지도도 이동)
				function showZone(id, moveMap){
					if(!map || !markers[id]) return;
					if(moveMap){
						map.setLevel(4);
						map.panTo(markers[id].getPosition());
					}
					if(openInfo) openInfo.close();
					infos[id].open(map, markers[id]);
					openInfo = infos[id];
			
					var on = list.querySelector('.item.sel');
					if(on) on.classList.remove('sel');
					var li = list.querySelector('.item[data-id="' + id + '"]');
					if(li){
						li.classList.add('sel');
						if(!moveMap) li.scrollIntoView({block: 'nearest', behavior: 'smooth'});
					}
				}
			
				// ===== 거리 계산 (km) =====
				function calcDist(lat1, lng1, lat2, lng2){
					var R = 6371, rad = Math.PI / 180;
					var dLat = (lat2 - lat1) * rad, dLng = (lng2 - lng1) * rad;
					var a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
						+ Math.cos(lat1 * rad) * Math.cos(lat2 * rad) * Math.sin(dLng / 2) * Math.sin(dLng / 2);
					return R * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
				}
			
				// 기준점(lat, lng)에서 가까운 순으로 count 개
				function nearest(src, lat, lng, count){
					return src.map(function(z){
						return { z: z, d: calcDist(lat, lng, z.lat, z.lng) };
					}).sort(function(a, b){ return a.d - b.d; }).slice(0, count);
				}
			
				// ===== 리스트 그리기 =====
				function buildList(rows){
					list.querySelectorAll('.item').forEach(function(li){ li.remove(); });
					var html = '';
					rows.forEach(function(r){
						var z = r.z;
						// 거리 표시는 내 위치 기준 (내 위치를 모르면 기준점 거리)
						var d = (myLat !== null) ? calcDist(myLat, myLng, z.lat, z.lng) : r.d;
						html += '<li class="item" data-id="' + z.id + '" data-dist="' + d.toFixed(1) + '" data-rate="' + (z.rate || 0) + '">'
							+ '<button class="star" aria-pressed="' + (favSet[z.id] ? 'true' : 'false') + '" aria-label="즐겨찾기">&#9733;</button>'
							+ '<div>'
							+ '<h3><a href="javascript:goView(\'' + z.id + '\')">' + z.name + '</a></h3>'
							+ '<p class="addr">' + (z.addr || '') + '</p>'
							+ '<p class="meta"><span class="dist">' + d.toFixed(1) + 'km</span><span>평점 <b>' + (z.rate || '-') + '</b></span><span>후기 ' + z.cnt + '</span></p>'
							+ '</div>'
							+ '</li>';
					});
					noItem.insertAdjacentHTML('beforebegin', html);

					render();
				}
			
				// 기준점 근처 20곳으로 리스트 채우기
				function listNear(lat, lng){
					buildList(nearest(zones, lat, lng, LIST_MAX));
				}
			
				// ===== 정렬 / 즐겨찾기 / 검색어 필터 =====
				function render(){
					var key = document.querySelector('[data-sort][aria-pressed="true"]').dataset.sort;
					var onlyFav = favBtn.getAttribute('aria-pressed') === 'true';
					var items = [].slice.call(list.querySelectorAll('.item'));
					items.sort(function(a, b){
						return key === 'dist' ? a.dataset.dist - b.dataset.dist : b.dataset.rate - a.dataset.rate;
					});
			
					var shown = 0;
					items.forEach(function(li){
						var fav = li.querySelector('.star').getAttribute('aria-pressed') === 'true';
						var match = keyword === '' || li.textContent.indexOf(keyword) > -1;
						var show = (!onlyFav || fav) && match;
						li.style.display = show ? '' : 'none';
						if(show) shown++;
						list.appendChild(li);
					});
			
					noItem.style.display = shown === 0 ? 'block' : 'none';
					list.appendChild(noItem);
				}
			
				sortBtns.forEach(function(b){
					b.addEventListener('click', function(){
						sortBtns.forEach(function(x){ x.setAttribute('aria-pressed', x === b); });
						render();
					});
				});
				favBtn.addEventListener('click', function(){
					var on = favBtn.getAttribute('aria-pressed') !== 'true';
					favBtn.setAttribute('aria-pressed', on);
					var bLat = (myLat !== null) ? myLat : 36.5;
					var bLng = (myLng !== null) ? myLng : 127.3;
					if(on){
						var favZones = zones.filter(function(z){ return favSet[z.id]; });
						buildList(nearest(favZones, bLat, bLng, favZones.length));
					}else{
						listNear(bLat, bLng);
					}
				});
			
				// 카드 : 별 = 즐겨찾기, 제목/사진 = 상세, 나머지 = 지도 이동
				list.addEventListener('click', function(e){
					var s = e.target.closest('.star');
					if(s){
						var id = s.closest('.item').dataset.id;
						var body = new URLSearchParams();
						body.append('t_gubun', 'favToggle');
						body.append('t_no', id);

						fetch('Zone', { method: 'POST', body: body })
							.then(function(r){ return r.text(); })
							.then(function(t){
								t = t.trim();
								if(t === 'login'){
									if(confirm('로그인 후 이용할 수 있습니다.\n로그인 하시겠습니까?')) goLogin();
									return;
								}
								if(t === 'add'){ favSet[id] = true;  s.setAttribute('aria-pressed', 'true'); }
								else if(t === 'del'){ delete favSet[id]; s.setAttribute('aria-pressed', 'false'); }
								else { alert('즐겨찾기 처리에 실패했습니다.'); return; }
								render();
							});
						return;
					}
					if(e.target.closest('a')) return;
					var li = e.target.closest('.item');
					if(li) showZone(li.dataset.id, true);
				});
			
				// ===== 지역 검색 =====
				// 1) 이름/주소에 검색어가 있는 구역 → 그 구역들로 리스트
				// 2) 없으면 지도에서 장소 검색 → 그 근처 20곳으로 리스트
				function moveBySearch(q){
					geocoder.addressSearch(q, function(r, s){
						if(s === kakao.maps.services.Status.OK){
							map.setLevel(6);
							map.panTo(new kakao.maps.LatLng(r[0].y, r[0].x));
							listNear(Number(r[0].y), Number(r[0].x));
						}else{
							places.keywordSearch(q, function(r2, s2){
								if(s2 === kakao.maps.services.Status.OK){
									map.setLevel(5);
									map.panTo(new kakao.maps.LatLng(r2[0].y, r2[0].x));
									listNear(Number(r2[0].y), Number(r2[0].x));
								}else{
									alert('검색 결과가 없습니다.');
								}
							});
						}
					});
				}
			
				areaInput.form.addEventListener('submit', function(e){
					e.preventDefault();
					var q = areaInput.value.trim();
					keyword = '';
			
					if(q === ''){   // 검색어를 지우면 다시 내 주변
						if(myLat !== null) listNear(myLat, myLng);
						else render();
						return;
					}
			
					var found = zones.filter(function(z){
						return z.name.indexOf(q) > -1 || (z.addr && z.addr.indexOf(q) > -1);
					});
			
					if(found.length > 0){
						var bLat = (myLat !== null) ? myLat : found[0].lat;
						var bLng = (myLng !== null) ? myLng : found[0].lng;
						buildList(nearest(found, bLat, bLng, 50));
						var first = list.querySelector('.item');
						if(first) showZone(first.dataset.id, true);
					}else if(map){
						moveBySearch(q);
					}
				});
			
				// ===== 확대 / 축소 / 내 위치 버튼 =====
				function getMyPos(after){
					if(!navigator.geolocation) return;
					navigator.geolocation.getCurrentPosition(function(p){
						myLat = p.coords.latitude;
						myLng = p.coords.longitude;
						after(myLat, myLng);
					}, function(){
						// 위치를 못 가져오면 아무것도 하지 않음
					}, {
						enableHighAccuracy: true,
						timeout: 10000,
						maximumAge: 0
					});
				}
			
				document.addEventListener('click', function(e){
					var b = e.target.closest('button[aria-label]');
					if(!b || !map) return;
					var t = b.getAttribute('aria-label');
					if(t === '확대') map.setLevel(map.getLevel() - 1);
					else if(t === '축소') map.setLevel(map.getLevel() + 1);
					else if(t === '내 위치'){
						getMyPos(function(lat, lng){
							map.setLevel(4);
							map.setCenter(new kakao.maps.LatLng(lat, lng));
							showMyDot(lat, lng);
							areaInput.value = '';
							listNear(lat, lng);
						});
					}
				});
			
				// ===== 처음 열 때 =====
				listNear(36.5, 127.3);   // 위치를 받기 전 임시 (지도 가운데 기준)
				getMyPos(function(lat, lng){
					listNear(lat, lng);
					if(map){
						map.setCenter(new kakao.maps.LatLng(lat, lng));
						map.setLevel(5);
						showMyDot(lat, lng);
					}
				});
			
				// ===== 광고칸 : 이미지가 자동으로 넘어감 =====
				var slides = document.querySelectorAll('.slide'), n = 0;
				setInterval(function(){
					slides[n].classList.remove('on');
					n = (n + 1) % slides.length;
					slides[n].classList.add('on');
				}, 3500);
			})();
			</script>
 	</div>
    <div class="ctrl">
      <button type="button" aria-label="내 위치">&#9678;</button>
      <div class="zoom">
        <button type="button" aria-label="확대">+</button>
        <button type="button" aria-label="축소">&minus;</button>
      </div>
    </div>
  </section>
</div>

<!-- ===== common_footer (common_footer.jsp 로 분리) ===== -->
<footer class="foot">
  <strong>JSL 인재개발원 AI 1기 박진호</strong><br>
  TEL 010-0000-0000
</footer>

</body>
</html>
