<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - 제보 게시판</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/sub_c.css" rel="stylesheet">
</head>
<script>
	function goSearch(){
		repList.t_clickPage.value = "";
		repList.t_gubun.value = "list";
		repList.method = "post";
		repList.action = "Report";
		repList.submit();
	}
	function goStatus(st){
		repList.t_status.value = st;
		repList.t_clickPage.value = "";   
		repList.t_gubun.value = "list";
		repList.method = "post";
		repList.action = "Report";
		repList.submit();
	}
	function goPageNumber(p){
		repList.t_clickPage.value = p;
		repList.t_gubun.value = "list";
		repList.method = "post";
		repList.action = "Report";
		repList.submit();
	}
	function goView(no){
		report.t_no.value = no;
		report.t_gubun.value = "view";
		report.method = "post";
		report.action = "Report";
		report.submit();
	}
	function goWriteForm(){
		report.t_gubun.value = "writeForm";
		report.method = "post";
		report.action = "Report";
		report.submit();
	}
</script>
<body>
<form name="report">
	<input type="hidden" name="t_gubun">
	<input type="hidden" name="t_no">
</form>
<%@ include file="../../common_header.jsp" %>

<div class="wrap">

<%@ include file="../../common_list.jsp" %>

  <!-- ===== 제보 목록 ===== -->
  <main class="content">
    <div class="head">
      <h2>제보 게시판</h2>
      <form name="repList" class="search">
        <input type="hidden" name="t_gubun">
     	<input type="hidden" name="t_status" value="${status}">
        <input type="hidden" name="t_clickPage">
        <select name="t_select" aria-label="검색 조건">
          <option value="name" <c:if test="${select eq 'zone_name'}">selected</c:if>>구역 이름</option>
          <option value="content" <c:if test="${select eq 'content'}">selected</c:if>>내용</option>
        </select>
        <input type="text" name="t_search" value="${search}" aria-label="검색어" placeholder="검색어 입력">
        <button type="button" onclick="goSearch()" aria-label="검색"></button>
      </form>
    </div>

    <div class="stTabs">
      <a href="javascript:goStatus('')"     <c:if test="${empty status}">class="on"</c:if>>전체</a>
      <a href="javascript:goStatus('wait')" <c:if test="${status eq 'wait'}">class="on"</c:if>>대기</a>
      <a href="javascript:goStatus('ok')"   <c:if test="${status eq 'ok'}">class="on"</c:if>>승인</a>
      <a href="javascript:goStatus('no')"   <c:if test="${status eq 'no'}">class="on"</c:if>>반려</a>
    </div>
    <div class="tbl">
      <table>
        <colgroup>
          <col width="8%">
          <col width="34%">
          <col width="8%">
          <col width="10%">
          <col width="14%">
          <col width="14%">
          <col width="12%">
        </colgroup>
        <thead>
          <tr>
            <th>번호</th>
            <th>구역 이름</th>
            <th>사진</th>
            <th>구분</th>
            <th>작성자</th>
            <th>등록일</th>
            <th>처리상태</th>
          </tr>
        </thead>
        <tbody>
          <c:choose>
            <c:when test="${empty arr}">
              <tr>
                <td colspan="7">등록된 제보가 없습니다.</td>
              </tr>
            </c:when>
            <c:otherwise>
             <c:forEach items="${arr}" var="dto" varStatus="s">
                <tr>
                  <td>${order - s.index}</td>
                  <td class="t cut"><a href="javascript:goView('${dto.no}')">${dto.zone_name}</a></td>
                  <td><c:if test="${not empty dto.photo1}"><span class="fileIcon" title="사진"></span></c:if></td>
                  <td>${dto.zone_type}</td>
                  <td>${dto.member_name}</td>
                  <td>${dto.reg_date}</td>
                  <td>
                    <c:choose>
                      <c:when test="${dto.status eq 'ok'}"><span class="stOk">승인</span></c:when>
                      <c:when test="${dto.status eq 'no'}"><span class="stNo">반려</span></c:when>
                      <c:otherwise><span class="stWait">대기</span></c:otherwise>
                    </c:choose>
                  </td>
                </tr>
              </c:forEach>
            </c:otherwise>
          </c:choose>
        </tbody>
      </table>
    </div>

    <div class="pagebar">
      <span class="pb-l">전체 ${totalcount}건</span>
      <nav class="paging" aria-label="페이지">${pageDisplay}</nav>
      <div class="pb-r">
        <c:if test="${not empty sessionId}">
          <a href="javascript:goWriteForm()" class="btnWrite">제보하기</a>
        </c:if>
      </div>
    </div>
  </main>
</div>

<footer class="foot">
<%@ include file="../../common_footer.jsp" %>
</footer>

</body>
</html>
