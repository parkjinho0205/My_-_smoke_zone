<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - Notice</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/sub_c.css" rel="stylesheet">
</head>
<script type="text/javascript">
	function goView(){
		
	}
</script>
<body>
<%@include file="../common_header.jsp" %>
<div class="wrap">

  <!-- ===== common_list (common_list.jsp 로 분리, t_gubun 값으로 메뉴 구분) ===== -->
	<aside class="left">
	  <ul class="lmenu">
	    <li><a href="Notice" class="on">Notice</a></li>
	    <li><a href="/My_박진호_smoke_zone/news/news_list.html">News</a></li>
	  </ul>
	  <div class="adbox"><span>AD</span>광고</div>
	</aside>

  <!-- ===== 게시판 목록 ===== -->
    <main class="content">
	    <div class="head">
	      <h2 id="title">Notice</h2>
	      <form class="search" onsubmit="return false">
	        <select aria-label="검색 조건"><option>글 제목</option><option>내용</option></select>
	        <input type="text" aria-label="검색어" placeholder="검색어 입력">
	        <button type="submit" aria-label="검색"></button>
	      </form>
	    </div>
	    <div class="tbl">
	      <table>
	        <colgroup>
		      <col width="8%">
		      <col width="50%">
		      <col width="10%">
		      <col width="10%">
		      <col width="12%">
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
			    <tr>
			    	<td>10</td>
			  		<td class="t">
			  			<a href="javascript:goView()">Notice 샘플 글 제목 10</a>
			    	</td>
			    	<td>
			    		<span class="fileIcon" title="첨부파일"></span>
			    	</td>
			    	<td>관리자</td>
			    	<td>2026-11-11</td>
			    	<td>170</td>
			    </tr>
			    <tr>
			    	<td>9</td>
			    	<td class="t" colspan="2">
			    		<a href="javascript:goView()">Notice 샘플 글 제목 9</a></td>
			    	<td>관리자</td>
			    	<td>2026-11-10</td>
			    	<td>153</td>
			    </tr>
			    <tr>
			    	<td>8</td>
			    	<td class="t" colspan="2">
			    		<a href="javascript:goView()">Notice 샘플 글 제목 8</a>
			    	</td>
			    	<td>관리자</td>
			    	<td>2026-11-09</td>
			    	<td>136</td>
			    </tr>
			    <tr>
			    	<td>7</td>
			    	<td class="t">
			    		<a href="javascript:goView()">Notice 샘플 글 제목 7</a>
			    	</td>
			    	<td>
			    		<span class="fileIcon" title="첨부파일"></span>
			    	</td>
			    	<td>관리자</td>
			    	<td>2026-11-08</td>
			    	<td>119</td>
			    </tr>
			    <tr>
			    	<td>6</td>
			    	<td class="t">
			    		<a href="javascript:goView()">Notice 샘플 글 제목 6</a>
			    	</td>
			    	<td>
			    		<span class="fileIcon" title="첨부파일"></span>
			    	</td>
			    	<td>관리자</td>
			    	<td>2026-11-07</td>
			    	<td>102</td>
			    </tr>
			    <tr>
			    	<td>5</td>
			    	<td class="t" colspan="2">
			    		<a href="javascript:goView()">Notice 샘플 글 제목 5</a>
			    	</td>
			    	<td>관리자</td>
			    	<td>2026-11-06</td>
			    	<td>85</td>
			    </tr>
			    <tr>
			    	<td>4</td>
			    	<td class="t" colspan="2">
			    		<a href="javascript:goView()">Notice 샘플 글 제목 4</a>
			    	</td>
			    	<td>관리자</td>
			    	<td>2026-11-05</td>
			    	<td>68</td>
			    </tr>
			    <tr>
			    	<td>3</td>
			    	<td class="t">
			    		<a href="javascript:goView()">Notice 샘플 글 제목 3</a>
			    	</td>
			    	<td>
			    		<span class="fileIcon" title="첨부파일"></span>
			    	</td>
			    	<td>관리자</td>
			    	<td>2026-11-04</td>
			    	<td>51</td>
			    	</tr>
			    <tr>
			   	 	<td>2</td>
			   	 	<td class="t">
			   	 		<a href="javascript:goView()">Notice 샘플 글 제목 2</a>
			   	 	</td>
			   	 	<td>
			    		<span class="fileIcon" title="첨부파일"></span>
			    	</td>
			   	 	<td>관리자</td>
			   	 	<td>2026-11-03</td>
			   	 	<td>34</td>
			   	 </tr>
			    <tr>
			    	<td>1</td>
			    	<td class="t">
			    		<a href="javascript:goView()">Notice 샘플 글 제목 1</a>
			    	</td>
			    	<td>
			    		<span class="fileIcon" title="첨부파일"></span>
			    	</td>
			    	<td>관리자</td>
			    	<td>2026-11-02</td>
			    	<td>17</td>
			    </tr>
		  </tbody>
	      </table>
	    </div>
		<div class="pagebar">
		  <span class="pb-l"></span>
		  <nav class="paging" aria-label="페이지">
		    <a href="#">&laquo;</a>
		    <a href="#" class="on">1</a>
		    <a href="#">2</a>
		    <a href="#">3</a>
		    <a href="#">4</a>
		    <a href="#">5</a>
		    <a href="#">&raquo;</a>
		  </nav>
		  <div class="pb-r">
		    <a href="javascript:goWrite()" class="btnWrite" id="btnWrite">글쓰기</a>
		  </div>
		</div>
	</main>
</div>
<%@include file="../common_footer.jsp" %>
</body>
</html>
