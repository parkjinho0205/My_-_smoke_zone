<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - 자유 게시판</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/sub_c.css" rel="stylesheet">
</head>
<body>
<script type="text/javascript">
	function goWriteForm(){
		free.t_gubun.value="writeform";
		free.method="post";
		free.action="Free";
		free.submit();
	}
	function goView(no){
		free.t_no.value=no;
		free.t_gubun.value="view";
		free.method="post";
		free.action="Free";
		free.submit();
	}
</script>

<%@ include file="../../common_header.jsp" %>

<div class="wrap">

<%@ include file="../../common_list.jsp" %>
  <!-- ===== 자유 게시판 목록 ===== -->
  <main class="content">
    <div class="head">
      <h2>자유 게시판</h2>
      <form name="free" class="search">
        <input type="hidden" name="t_gubun">
        <input type="hidden" name="t_no">
        <input type="hidden" name="t_clickPage">
        <select name="t_select" aria-label="검색 조건">
          <option value="title" <c:if test="${select eq 'title'}">selected</c:if>>제목</option>
          <option value="content" <c:if test="${select eq 'content'}">selected</c:if>>내용</option>
        </select>
        <input type="text" name="t_search" value="${search}" aria-label="검색어" placeholder="검색어 입력">
        <button type="button" onclick="goSearch()" aria-label="검색"></button>
      </form>
    </div>

    <div class="tbl">
      <table>
        <colgroup>
          <col width="8%">
          <col width="46%">
          <col width="10%">
          <col width="12%">
          <col width="14%">
          <col width="10%">
        </colgroup>
        <thead>
          <tr>
            <th>번호</th>
            <th>제목</th>
            <th>첨부파일</th>
            <th>작성자</th>
            <th>등록일</th>
            <th>조회수</th>
          </tr>
        </thead>
        <tbody>
        <c:choose>
            <c:when test="${empty arr}">
              <tr>
                <td colspan="6">등록된 제보가 없습니다.</td>
              </tr>
            </c:when>
       <c:otherwise>
        <c:forEach items="${arr }" var="dto" varStatus="s">
          <tr>
            <td>${order - s.index }</td>
            <td class="t"><a href="javascript:goView('${dto.no }')">${dto.title }</a>
            	<c:if test="${dto.cmt_cnt ne 0}">
            		<span class="cmtCnt">[${dto.cmt_cnt}]</span>
            	</c:if>
            </td>
            <td>
            <c:if test="${not empty dto.attach }">
            	<span class="fileIcon" title="첨부파일"></span>
            </c:if>
            </td>
            <td>${dto.member_name }</td>
            <td>${dto.reg_date }</td>
            <td>${dto.hit }</td>
          </tr>
        </c:forEach>
       </c:otherwise>
   		</c:choose>
        </tbody>
      </table>
    </div>

    <!-- 페이징 + 글쓰기 버튼 -->
    <div class="pagebar">
      <span class="pb-l">전체 ${totalcount}건</span>
      <nav class="paging" aria-label="페이지">${pageDisplay}</nav>
      <c:if test="${not empty sessionId }">
      <div class="pb-r">
        <a href="javascript:goWriteForm()" class="btnWrite">글쓰기</a>
      </div>
      </c:if>
    </div>
  </main>
</div>

<footer class="foot">
<%@ include file="../../common_footer.jsp" %>
</footer>


</body>
</html>
