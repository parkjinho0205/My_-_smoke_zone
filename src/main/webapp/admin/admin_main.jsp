<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title>흡연구역 MAP - 관리자</title>
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/sub_c.css" rel="stylesheet">
<link href="css/member_c.css" rel="stylesheet">

<script>
	// 제보 상세로 (승인 / 반려는 상세의 관리자 칸에서)
	function goReport(no){
		ad_work.t_no.value = no;
		ad_work.t_gubun.value = "view";
		ad_work.method = "post";
		ad_work.action = "Report";
		ad_work.submit();
	}
	// 신고 상세로 (처리 완료 / 반려는 상세의 관리자 칸에서)
	function goFix(no){
		ad_work.t_no.value = no;
		ad_work.t_gubun.value = "view";
		ad_work.method = "post";
		ad_work.action = "Fix";
		ad_work.submit();
	}
	function goSync(){
		if(!confirm("공공데이터로 흡연구역을 최신화하시겠습니까?")) return;
		sync.method = "post";
		sync.action = "Zone";
		sync.submit();
	}
	function goCsv(){
		var f = document.forms["csv"];
		if(!f){ alert("관리자로 로그인해야 사용할 수 있습니다."); return; }
		if(f.t_src.value == ""){ alert("지역을 선택하세요."); return; }
		if(f.t_csv.value == ""){ alert("CSV 파일을 선택하세요."); return; }
		f.method = "post";
		f.action = "Zone";
		f.submit();
	}
</script>
</head>
<body>
	<form name="sync">
		<input type="hidden" name="t_gubun" value="apiSync">
	</form>
<form name="ad_work">
	<input type="hidden" name="t_gubun">
	<input type="hidden" name="t_no">
	<input type="hidden" name="t_from" value="admin">
</form>

<%@ include file="../common_header.jsp" %>

<div class="wrap">
  <main class="content">
    <div class="head">
      <h2>관리자</h2>
    </div>

    <p class="guideBox">대기 중인 제보와 신고입니다. 제목을 누르면 상세 화면에서 승인·반려할 수 있습니다.</p>

    <!-- 대기 중인 제보 -->
    <h3 class="secTitle">대기 중인 제보 <span class="cmtCnt">${fn:length(t_reports)}건</span></h3>
    <div class="tbl">
      <table>
        <colgroup>
          <col width="12%">
          <col width="40%">
          <col width="10%">
          <col width="10%">
          <col width="14%">
          <col width="14%">
        </colgroup>
        <thead>
          <tr><th>번호</th><th>구역 이름</th><th>사진</th><th>구분</th><th>작성자</th><th>등록일</th></tr>
        </thead>
        <tbody>
          <c:choose>
            <c:when test="${empty t_reports}">
              <tr><td colspan="6">대기 중인 제보가 없습니다.</td></tr>
            </c:when>
            <c:otherwise>
              <c:forEach items="${t_reports}" var="dto">
                <tr>
                  <td>${dto.no}</td>
                  <td class="t cut"><a href="javascript:goReport('${dto.no}')">${dto.zone_name}</a></td>
                  <td><c:if test="${not empty dto.photo1}"><span class="fileIcon" title="사진"></span></c:if></td>
                  <td>${dto.zone_type}</td>
                  <td>${dto.member_name}</td>
                  <td>${dto.reg_date}</td>
                </tr>
              </c:forEach>
            </c:otherwise>
          </c:choose>
        </tbody>
      </table>
    </div>

    <!-- 대기 중인 신고 -->
    <h3 class="secTitle">대기 중인 신고 <span class="cmtCnt">${fn:length(t_fixes)}건</span></h3>
    <div class="tbl">
      <table>
        <colgroup>
          <col width="12%">
          <col width="12%">
          <col width="30%">
          <col width="18%">
          <col width="14%">
          <col width="14%">
        </colgroup>
        <thead>
          <tr><th>번호</th><th>유형</th><th>제목</th><th>대상 구역</th><th>작성자</th><th>등록일</th></tr>
        </thead>
        <tbody>
          <c:choose>
            <c:when test="${empty t_fixes}">
              <tr><td colspan="6">대기 중인 신고가 없습니다.</td></tr>
            </c:when>
            <c:otherwise>
              <c:forEach items="${t_fixes}" var="dto">
                <tr>
                  <td>${dto.no}</td>
                  <td>${dto.fix_type}</td>
                  <td class="t cut"><a href="javascript:goFix('${dto.no}')">${dto.title}</a></td>
                  <td class="cut">${dto.zone_name}</td>
                  <td>${dto.member_name}</td>
                  <td>${dto.reg_date}</td>
                </tr>
              </c:forEach>
            </c:otherwise>
          </c:choose>
        </tbody>

      </table>
    <c:if test="${sessionLevel eq 'top'}">
		<section class="adminSync">
			<h3>흡연구역 최신화</h3>
			<p>공공데이터포털의 최신 흡연구역 정보로 지도를 갱신합니다.</p>
			<a href="javascript:goSync()" class="btnSync">흡연구역 최신화</a>
		</section>
	</c:if>
	

	<c:if test="${sessionLevel eq 'top'}">
		<section class="adminSync">
			<h3>CSV로 흡연구역 넣기</h3>
			<p>API가 없는 지역은 공공데이터포털에서 CSV를 받아 올려 주세요.</p>
			<form name="csv" enctype="multipart/form-data">
				<input type="hidden" name="t_gubun" value="csvLoad">
				<select name="t_src" class="inSelect">
					<option value="">지역 선택</option>
					<option value="SEOUL">서울</option>
					<option value="BUSAN">부산</option>
				</select>
				<input type="file" name="t_csv" accept=".csv">
				<a href="javascript:goCsv()" class="btnSync">올리기</a>
			</form>
		</section>
	</c:if>
    </div>
  </main>
</div>

<footer class="foot">
	<%@ include file="../common_footer.jsp" %>
</footer>

</body>
</html>