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
<script src="js/common.js"></script>
<script>
	// 댓글 등록
	function goCmt(){
		if(isEmpty(cmt.t_cmt, "댓글 내용을 입력하세요."))return;

		cmt.method = "post";
		cmt.action = "Free";
		cmt.submit();
	}

	// 댓글 삭제 (no : 댓글 번호)
	function goCmtDelete(no){
		if(confirm("댓글을 삭제 하시나요?")){
			// DB 연동할 때 댓글 삭제 요청 처리
			alert("댓글 삭제 (DB 연동 전 화면 확인용)");
		}
	}
	function goView(no){
		free.t_no.value=no;
		free.t_gubun.value="view";
		free.method="post";
		free.action="Free";
		free.submit();
	}
	
	function goUpdate(){
		free.t_gubun.value="updateForm";
		free.method="post";
		free.action="Free";
		free.submit();
	}
	function goDelete(){
		if(confirm("정말 삭제 하시나요?")){
			free.t_gubun.value="delete";
			free.method="post";
			free.action="Free";
			free.submit();
		}
	}
</script>
</head>
<body>
<form name="free">
	<input type = "hidden" name="t_gubun">
	<input type = "hidden" name="t_no">
</form>

  <%@include file ="../../common_header.jsp" %>

<div class="wrap">

  <%@include file ="../../common_list.jsp" %>

  <!-- ===== 자유 게시판 상세 ===== -->
  <main class="content">
    <div class="head">
      <h2>자유 게시판</h2>
    </div>

    <table class="writeForm">
      <colgroup>
        <col width="15%">
        <col width="45%">
        <col width="15%">
        <col width="25%">
      </colgroup>
      <tbody>
        <tr>
          <th>제목</th>
          <td colspan="3">${dto.title }</td>
        </tr>
        <tr>
          <th>작성자</th>
          <td>${dto.member_name }</td>
          <th>작성일</th>
          <td>${dto.reg_date }</td>
        </tr>
        <tr>
          <th>조회수</th>
          <td colspan="3">${dto.hit }</td>
        </tr>

        <tr>
          <th>내용</th>
          <td colspan="3">
            <div class="viewContent">${dto.content }</div>
          </td>
        </tr>
        
        <c:set var="ext" value="${fn:toLowerCase(dto.attach)}" />
        <c:choose>
          <%-- 첨부 없음 --%>
          <c:when test="${empty dto.attach}">
            <tr>
              <th>첨부파일</th>
              <td colspan="3">첨부된 파일이 없습니다.</td>
            </tr>
          </c:when>

          <%-- 사진 : 바로 보여 줌 --%>
          <c:when test="${fn:endsWith(ext, '.jpg') or fn:endsWith(ext, '.jpeg') or fn:endsWith(ext, '.png') or fn:endsWith(ext, '.gif') or fn:endsWith(ext, '.webp')}">
            <tr>
              <th>사진</th>
              <td colspan="3">
                <a href="attach/free/${dto.attach}" target="_blank" class="viewPhoto"><img src="attach/free/${dto.attach}" alt="첨부 사진"></a>
              </td>
            </tr>
          </c:when>

          <%-- 그 외 (pdf, hwp 등) : 다운로드 링크 --%>
          <c:otherwise>
            <tr>
              <th>첨부파일</th>
              <td colspan="3">
                <a href="attach/free/${dto.attach}" download class="fileLink"><span class="fileIcon"></span>${dto.attach}</a>
              </td>
            </tr>
          </c:otherwise>
        </c:choose>
			
      </tbody>
    </table>

    <!-- ===== 댓글 ===== -->
    <h3 class="secTitle">댓글 ${c_count }개</h3>
    <ul class="cmtList">
	    <c:forEach items="${arr }" var="dto">
	      <li>
	        <div class="cmtHead">
	          <b>${dto.member_name }</b><span>${dto.reg_date }</span>
	          <c:if test="${dto.member_id eq sessionId }">
	          	<a href="javascript:goCmtDelete(${dto.no })">삭제</a>
	          </c:if>
	        </div>
	        <p>${dto.coment }</p>
	      </li>
	    </c:forEach>

      <c:if test="${empty c_count}">
	      <li class="none">첫 댓글을 남겨 보세요.</li>
      </c:if>
    </ul>

    <!-- 댓글 쓰기 -->
    <c:if test="${not empty sessionId }">
	    <form name="cmt">
	      <input type="hidden" name="t_no" value="${dto.no }">
	      <input type="hidden" name="t_gubun" value="cmtWrite">
	      <div class="cmtForm">
	        <textarea name="t_cmt" maxlength="600" placeholder="댓글을 입력하세요"></textarea>
	        <a href="javascript:goCmt()">등록</a>
	      </div>
	    </form>
    </c:if>

    <!-- 이전글 | 수정 삭제 목록 | 다음글 (한 줄) -->
    <div class="viewBar">
      <div class="pnPrev">
      <c:choose>
        <c:when test="${not empty p_dto.no }">
	        <span class="pnLabel">이전글</span><a href="javascript:goView('${p_dto.no }')" class="pnLink">${p_dto.title }</a>
        </c:when>
        <c:otherwise>
	        <span class="pnLabel">이전글</span><span class="pnNone">이전 글이 없습니다.</span>
        </c:otherwise>
      </c:choose>
      </div>

      <!-- 수정, 삭제는 본인 글에만 보이게 할 부분 -->
      <div class="writeBtns">
        <a href="javascript:goUpdate()" class="btnSave">수정</a>
        <a href="javascript:goDelete()" class="btnCancel">삭제</a>
        <a href="Free" class="btnCancel">목록</a>
      </div>

      <div class="pnNext">
      <c:choose>
 		<c:when test="${not empty n_dto.no }">
	        <a href="javascript:goView('${n_dto.no }')" class="pnLink">${n_dto.title }</a><span class="pnLabel">다음글</span>
        </c:when>
        <c:otherwise>
       		<span class="pnNone">다음 글이 없습니다.</span><span class="pnLabel">다음글</span>
        </c:otherwise>
       </c:choose>
      </div>
    </div>
  </main>
</div>

<footer class="foot">
  <%@include file ="../../common_footer.jsp" %>
</footer>

</body>
</html>
