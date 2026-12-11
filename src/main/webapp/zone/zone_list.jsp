<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title>흡연구역 MAP - 전체 흡연구역</title>
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/sub_c.css" rel="stylesheet">
<script>
	function goSearch(){
		zone.r_page.value = "1";
		zone.t_gubun.value = "list";
		zone.method = "post";
		zone.action = "Zone";
		zone.submit();
	}
	function goPage(p){
		zone.r_page.value = p;
		zone.t_gubun.value = "list";
		zone.method = "post";
		zone.action = "Zone";
		zone.submit();
	}
	function goView(no){
		zl_work.t_no.value = no;
		zl_work.t_gubun.value = "view";
		zl_work.method = "post";
		zl_work.action = "Zone";
		zl_work.submit();
	}
	function goHome(){
		zl_work.t_gubun.value = "home";
		zl_work.method = "post";
		zl_work.action = "Zone";
		zl_work.submit();
	}
</script>
</head>
<body>

<form name="zl_work">
	<input type="hidden" name="t_gubun">
	<input type="hidden" name="t_no">
</form>

<%@ include file="../common_header.jsp" %>

<div class="wrap">

  <aside class="left">
    <ul class="lmenu">
      <li><a href="javascript:goHome()">지도에서 보기</a></li>
      <li><a href="javascript:goPage(1)" class="on">전체 흡연구역</a></li>
    </ul>
    <div class="adbox"><span>AD</span>광고</div>
  </aside>

  <main class="content">
    <div class="head">
      <h2>전체 흡연구역</h2>
      <form name="zone" class="search" onsubmit="goSearch(); return false;">
        <input type="hidden" name="t_gubun">
        <input type="hidden" name="r_page" value="${t_nowPage}">
        <select name="t_select" aria-label="검색 조건">
          <option value="name" <c:if test="${t_select eq 'name'}">selected</c:if>>이름</option>
          <option value="address" <c:if test="${t_select eq 'address'}">selected</c:if>>주소</option>
        </select>
        <input type="text" name="t_search" value="${t_search}" aria-label="검색어" placeholder="예) 용산구, 역">
        <button type="button" onclick="goSearch()" aria-label="검색"></button>
      </form>
    </div>

    <div class="tbl">
      <table>
        <colgroup>
          <col width="8%">
          <col width="30%">
          <col width="40%">
          <col width="10%">
          <col width="12%">
        </colgroup>
        <thead>
          <tr>
            <th>번호</th>
            <th>흡연구역 이름</th>
            <th>주소</th>
            <th>형태</th>
            <th>관리</th>
          </tr>
        </thead>
        <tbody>
          <c:choose>
            <c:when test="${empty t_dtos}">
              <tr>
                <td colspan="5">등록된 흡연구역이 없습니다.</td>
              </tr>
            </c:when>
            <c:otherwise>
              <c:forEach items="${t_dtos}" var="dto" varStatus="s">
                <tr>
                  <td>${t_order - s.index}</td>
                  <td class="t"><a href="javascript:goView('${dto.no}')">${dto.name}</a></td>
                  <td class="t">${dto.address}</td>
                  <td>${dto.zone_type}</td>
                  <td>${dto.manager}</td>
                </tr>
              </c:forEach>
            </c:otherwise>
          </c:choose>
        </tbody>
      </table>
    </div>

    <div class="pagebar">
      <span class="pb-l">전체 ${t_total}곳</span>
      <nav class="paging" aria-label="페이지">
        <c:if test="${t_startPage > 1}">
          <a href="javascript:goPage(${t_startPage - 1})">&laquo;</a>
        </c:if>
        <c:forEach begin="${t_startPage}" end="${t_endPage}" var="p">
          <c:choose>
            <c:when test="${p == t_nowPage}"><a href="javascript:goPage(${p})" class="on">${p}</a></c:when>
            <c:otherwise><a href="javascript:goPage(${p})">${p}</a></c:otherwise>
          </c:choose>
        </c:forEach>
        <c:if test="${t_endPage < t_totalPage}">
          <a href="javascript:goPage(${t_endPage + 1})">&raquo;</a>
        </c:if>
      </nav>
      <div class="pb-r"></div>
    </div>
  </main>
</div>

<footer class="foot">
	<%@ include file="../common_footer.jsp" %>
</footer>

</body>
</html>