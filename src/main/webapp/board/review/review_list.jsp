<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - 후기 게시판</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/sub_c.css" rel="stylesheet">
</head>
<script>
	function goSearch(){
		revList.r_page.value = "1";
		revList.t_gubun.value = "list";
		revList.method = "post";
		revList.action = "Review";
		revList.submit();
	}
	function goPage(p){
		revList.r_page.value = p;
		revList.t_gubun.value = "list";
		revList.method = "post";
		revList.action = "Review";
		revList.submit();
	}
	// 구역 이름 → 흡연구역 상세
	function goZone(no){
		rev.t_no.value = no;
		rev.t_gubun.value = "view";
		rev.method = "post";
		rev.action = "Zone";
		rev.submit();
	}
	// 후기 내용 → 후기 상세
	function goView(no){
		rev.t_no.value = no;
		rev.t_gubun.value = "view";
		rev.method = "post";
		rev.action = "Review";
		rev.submit();
	}
	function goWriteForm(){
		rev.t_gubun.value = "writeForm";
		rev.method = "post";
		rev.action = "Review";
		rev.submit();
	}
</script>
<body>

<%@include file = "../../common_header.jsp" %>
<form name="rev">
	<input type="hidden" name="t_gubun">
	<input type="hidden" name="t_no">
</form>
<div class="wrap">

  <!-- ===== common_list 시작 ===== -->
<%@include file = "../../common_list.jsp" %>
  <!-- ===== common_list 끝 ===== -->

  <!-- ===== 후기 목록 ===== -->
  <main class="content">
    <div class="head">
      <h2>후기 게시판</h2>
      <form name="revList" class="search" onsubmit="goSearch(); return false;">
        <input type="hidden" name="t_gubun">
        <input type="hidden" name="r_page" value="${t_nowPage}">
        <select name="t_select" aria-label="검색 조건">
          <option value="zone" <c:if test="${t_select eq 'zone'}">selected</c:if>>구역 이름</option>
          <option value="content" <c:if test="${t_select eq 'content'}">selected</c:if>>내용</option>
        </select>
        <input type="text" name="t_search" value="${t_search}" aria-label="검색어" placeholder="검색어 입력">
        <button type="button" onclick="goSearch()" aria-label="검색"></button>
      </form>
    </div>

    <div class="tbl">
      <table>
        <colgroup>
          <col width="8%">
          <col width="22%">
          <col width="12%">
          <col width="34%">
          <col width="12%">
          <col width="12%">
        </colgroup>
        <thead>
          <tr>
            <th>번호</th>
            <th>구역 이름</th>
            <th>별점</th>
            <th>후기</th>
            <th>작성자</th>
            <th>등록일</th>
          </tr>
        </thead>
        <tbody>
          <c:choose>
            <c:when test="${empty t_dtos}">
              <tr>
                <td colspan="6">등록된 후기가 없습니다.</td>
              </tr>
            </c:when>
            <c:otherwise>
              <c:forEach items="${t_dtos}" var="dto" varStatus="s">
                <tr>
                  <td>${t_order - s.index}</td>
                  <td class="cut"><a href="javascript:goZone('${dto.zone_no}')">${dto.zone_name}</a></td>
                  <td><span class="rateStar"><c:forEach begin="1" end="5" var="i">${i <= dto.rating ? '★' : '☆'}</c:forEach></span></td>
                  <td class="t cut"><a href="javascript:goView('${dto.no}')">${dto.content}</a></td>
                  <td>${dto.member_name}</td>
                  <td>${dto.reg_date}</td>
                </tr>
              </c:forEach>
            </c:otherwise>
          </c:choose>
        </tbody>
      </table>
    </div>

    <div class="pagebar">
      <span class="pb-l">전체 ${t_total}개</span>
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
      <div class="pb-r">
        <c:if test="${not empty sessionId}">
          <a href="javascript:goWriteForm()" class="btnWrite">후기 쓰기</a>
        </c:if>
      </div>
    </div>
  </main>
</div>
<footer class="foot">
	<%@include file = "../../common_footer.jsp" %>
</footer>
</body>
</html>
