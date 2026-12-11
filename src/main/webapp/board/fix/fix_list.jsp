<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - 수정 및 신고 게시판</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/sub_c.css" rel="stylesheet">
</head>
<script type="text/javascript">
	function goSearch(){
		fixList.t_clickPage.value = "";
		fixList.t_gubun.value = "list";
		fixList.method = "post";
		fixList.action = "Fix";
		fixList.submit();
	}
	function goPageNumber(p){
		fixList.t_clickPage.value = p;
		fixList.t_gubun.value = "list";
		fixList.method = "post";
		fixList.action = "Fix";
		fixList.submit();
	}
	function goStatus(st){
		fixList.t_status.value = st;
		fixList.t_clickPage.value = "";
		fixList.t_gubun.value = "list";
		fixList.method = "post";
		fixList.action = "Fix";
		fixList.submit();
	}
	function goView(no){
		fix_work.t_no.value = no;
		fix_work.t_gubun.value = "view";
		fix_work.method = "post";
		fix_work.action = "Fix";
		fix_work.submit();
	}
	function goWriteForm(){
		fix_work.t_gubun.value = "writeForm";
		fix_work.method = "post";
		fix_work.action = "Fix";
		fix_work.submit();
	}
</script>
<body>
<%@ include file="../../common_header.jsp" %>
<form name="fix_work">
	<input type="hidden" name="t_gubun">
	<input type="hidden" name="t_no">
</form>
<div class="wrap">

<%@ include file="../../common_list.jsp" %>

  <!-- ===== 수정 및 신고 목록 ===== -->
  <main class="content">
    <div class="head">
      <h2>수정 및 신고 게시판</h2>
      <form name="fixList" class="search" onsubmit="goSearch(); return false;">
        <input type="hidden" name="t_gubun">
        <input type="hidden" name="t_clickPage">
        <input type="hidden" name="t_status" value="${status}">
        <select name="t_select" aria-label="검색 조건">
          <option value="title" <c:if test="${select eq 'title'}">selected</c:if>>제목</option>
          <option value="zone" <c:if test="${select eq 'zone'}">selected</c:if>>대상 구역</option>
          <option value="content" <c:if test="${select eq 'content'}">selected</c:if>>내용</option>
        </select>
        <input type="text" name="t_search" value="${search}" aria-label="검색어" placeholder="검색어 입력">
        <button type="button" onclick="goSearch()" aria-label="검색"></button>
      </form>
    </div>

    <div class="stTabs">
      <a href="javascript:goStatus('')"     <c:if test="${empty status}">class="on"</c:if>>전체</a>
      <a href="javascript:goStatus('wait')" <c:if test="${status eq 'wait'}">class="on"</c:if>>대기</a>
      <a href="javascript:goStatus('ok')"   <c:if test="${status eq 'ok'}">class="on"</c:if>>완료</a>
      <a href="javascript:goStatus('no')"   <c:if test="${status eq 'no'}">class="on"</c:if>>반려</a>
    </div>

    <div class="tbl">
      <table>
        <colgroup>
          <col width="8%">
          <col width="12%">
          <col width="30%">
          <col width="18%">
          <col width="10%">
          <col width="12%">
          <col width="10%">
        </colgroup>
        <thead>
          <tr>
            <th>번호</th>
            <th>유형</th>
            <th>제목</th>
            <th>대상 구역</th>
            <th>작성자</th>
            <th>등록일</th>
            <th>처리상태</th>
          </tr>
        </thead>
        <tbody>
          <c:choose>
            <c:when test="${empty arr}">
              <tr>
                <td colspan="7">등록된 신고가 없습니다.</td>
              </tr>
            </c:when>
            <c:otherwise>
              <c:forEach items="${arr}" var="dto" varStatus="s">
                <tr>
                  <td>${order - s.index}</td>
                  <td>${dto.fix_type}</td>
                  <td class="t cut"><a href="javascript:goView('${dto.no}')">${dto.title}</a></td>
                  <td class="cut">${dto.zone_name}</td>
                  <td>${dto.member_name}</td>
                  <td>${dto.reg_date}</td>
                  <td>
                    <c:choose>
                      <c:when test="${dto.status eq 'ok'}"><span class="stOk">완료</span></c:when>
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
          <a href="javascript:goWriteForm()" class="btnWrite">신고하기</a>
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
