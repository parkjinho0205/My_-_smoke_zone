<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - 자유 게시판 수정</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link href="css/sub_c.css" rel="stylesheet">
<script src="js/common.js"></script>
<script>
	function goUpdate(){
		if(isEmpty(free.t_title, "제목을 입력하세요."))return;
		if(isEmpty(free.t_content, "내용을 입력하세요."))return;

		// DB 연동할 때 아래 3줄 사용
		// free.method = "post";
		// free.action = "Free?t_gubun=update";
		// free.submit();
		alert("수정 (DB 연동 전 화면 확인용)");
	}

	// 기존 첨부파일 삭제에 체크하면 새 파일 선택을 막고, 체크를 풀면 다시 선택 가능
	function fileDelCheck(){
		if(free.t_file_del.checked){
			free.t_file.value = "";
			free.t_file.disabled = true;
		}else{
			free.t_file.disabled = false;
		}
	}
</script>
</head>
<body>


<!-- ===== common_header (common_header.jsp 로 분리) ===== -->
<script src="../../js/include.js"></script>
	<div data-include="../../common_header.html"></div>
<!-- 여기까지 header -->

<div class="wrap">

  <!-- ===== common_list 시작 ===== -->
  <aside class="left">
    <ul class="lmenu">
      <li><a href="../report/report_list.html">제보 게시판</a></li>
      <li><a href="../fix/fix_list.html">수정 및 신고 게시판</a></li>
      <li><a href="../review/review_list.html">후기 게시판</a></li>
      <li><a href="free_list.html" class="on">자유 게시판</a></li>
    </ul>
    <div class="adbox"><span>AD</span>광고</div>
  </aside>
  <!-- ===== common_list 끝 ===== -->

  <!-- ===== 자유 게시판 수정 ===== -->
  <main class="content">
    <div class="head">
      <h2>자유 게시판 수정</h2>
    </div>

    <form name="free" enctype="multipart/form-data">
      <input type="hidden" name="t_no" value="10">
      <input type="hidden" name="t_file_old" value="free_sample.jpg">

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
            <td colspan="3"><input type="text" name="t_title" class="inTitle" maxlength="100" value="요즘 날씨에 야외 구역 어떠세요?"></td>
          </tr>
          <tr>
            <th>작성자</th>
            <td>박진호</td>
            <th>작성일</th>
            <td>2026-11-16 19:05</td>
          </tr>
          <tr>
            <th>내용</th>
            <td colspan="3">
              <textarea name="t_content" class="inContent">날이 추워지니까 야외 흡연구역은 이용하기가 좀 힘드네요.
바람 막아 주는 부스형 구역 아시는 분 추천 부탁드립니다.

저는 유성온천역 앞 부스를 자주 가는데 괜찮더라고요.</textarea>
            </td>
          </tr>

          <!-- 첨부파일이 있는 글: 기존 파일 삭제 또는 새 파일로 변경 -->
          <tr>
            <th rowspan="2">첨부파일</th>
            <td colspan="3">
              <span class="fileNow"><span class="fileIcon"></span>free_sample.jpg</span>
              <label class="fileDel"><input type="checkbox" name="t_file_del" value="Y" onclick="fileDelCheck()">삭제</label>
            </td>
          </tr>
          <tr>
            <td colspan="3">
              <input type="file" name="t_file">
              <span class="fileHint">새 파일을 선택하면 기존 파일이 교체됩니다.</span>
            </td>
          </tr>

          <!-- 첨부파일이 없는 글은 위 tr 2개 대신 아래 tr 사용
          <tr>
            <th>첨부파일</th>
            <td colspan="3">
              <input type="file" name="t_file">
              <span class="fileHint">첨부된 파일이 없습니다. 파일을 선택하면 추가됩니다.</span>
            </td>
          </tr>
          -->
        </tbody>
      </table>

      <div class="writeBtns">
        <a href="javascript:goUpdate()" class="btnSave">수정</a>
        <a href="free_view.html" class="btnCancel">취소</a>
      </div>
    </form>
  </main>
</div>

<!-- ===== common_footer (common_footer.jsp 로 분리) ===== -->
<footer class="foot">
  <div data-include="../../common_footer.html"></div>
</footer>

</body>
</html>
