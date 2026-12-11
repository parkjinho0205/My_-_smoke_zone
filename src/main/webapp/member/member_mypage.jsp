<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>흡연구역 MAP - 마이페이지</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Nanum+Myeongjo:wght@400;700;800&family=Noto+Sans+KR:wght@400;500;700&display=swap">
<link rel="stylesheet" href="css/member_c.css">
<script src="js/common.js"></script>
</head>
<body>
<script type="text/javascript">
	//흡연구역 상세로
	function goZone(no){
		my_work.t_no.value = no;
		my_work.t_gubun.value = "view";
		my_work.method = "post";
		my_work.action = "Zone";
		my_work.submit();
	}
	
	// 게시판 글 상세로 (ctrl = Report / Fix / Free / Qna)
	function goPost(ctrl, no){
		my_work.t_no.value = no;
		my_work.t_gubun.value = "view";
		my_work.method = "post";
		my_work.action = ctrl;
		my_work.submit();
	}
	
	// 즐겨찾기 해제 : 홈에서 쓰던 favToggle 그대로 (페이지 이동 없음)
	function goFavDel(no, btn){
		if(!confirm("즐겨찾기를 해제하시겠습니까?")) return;
		var body = new URLSearchParams();
		body.append("t_gubun", "favToggle");
		body.append("t_no", no);
		fetch("Zone", { method: "POST", body: body })
			.then(function(r){ return r.text(); })
			.then(function(t){
				if(t.trim() == "del") btn.closest("li").remove();
				else alert("해제에 실패했습니다.");
			});
	}
	
	// 후기 삭제 : 후기 게시판 삭제 기능으로
	function goReviewDel(no){
		if(!confirm("이 후기를 삭제하시겠습니까?")) return;
		my_work.t_no.value = no;
		my_work.t_gubun.value = "delete";
		my_work.method = "post";
		my_work.action = "Review";
		my_work.submit();
	}
	function goInfo(){
		if(isEmpty(info.t_name, "이름을 입력하세요.")) return;
		if(isEmpty(info.t_email, "이메일을 입력하세요.")) return;
		if(isEmpty(info.t_mobile, "휴대폰 번호를 입력하세요.")) return;
		info.t_gubun.value = "infoUpdate";
		info.method = "post";
		info.action = "Member";
		info.submit();
	}
	
	function goPw(){
		if(isEmpty(pw.t_pw_now, "현재 비밀번호를 입력하세요.")) return;
		if(!/^(?=.*[A-Za-z])(?=.*\d).{8,20}$/.test(pw.t_pw_new.value)){
			alert("새 비밀번호는 영문과 숫자를 포함해 8~20자로 입력하세요.");
			pw.t_pw_new.focus();
			return;
		}
		if(pw.t_pw_new.value != pw.t_pw_new2.value){
			alert("새 비밀번호가 일치하지 않습니다.");
			pw.t_pw_new2.focus();
			return;
		}
		pw.t_gubun.value = "pwUpdate";
		pw.method = "post";
		pw.action = "Member";
		pw.submit();
	}
	
	function goLeave(){
		if(isEmpty(leave.t_pw, "비밀번호를 입력하세요.")) return;
		if(!leave.t_agree.checked){
			alert("탈퇴 동의에 체크해 주세요.");
			return;
		}
		if(!confirm("정말 탈퇴하시겠습니까?")) return;
		leave.t_gubun.value = "leave";
		leave.method = "post";
		leave.action = "Member";
		leave.submit();
	}
</script>
<%@include file="../common_header.jsp" %>
<form name="my_work">
	<input type="hidden" name="t_gubun">
	<input type="hidden" name="t_no">
</form>
<div class="wrap">

  <!-- 마이페이지 왼쪽 메뉴 -->
  <aside class="left">
    <ul class="lmenu">
      <li><a href="#info">내 정보</a></li>
      <li><a href="#pw">비밀번호 변경</a></li>
      <li><a href="#fav">즐겨찾기</a></li>
      <li><a href="#post">내가 쓴 글</a></li>
      <li><a href="#review">내가 쓴 후기</a></li>
      <li><a href="#leave">회원 탈퇴</a></li>
    </ul>
  </aside>

  <main class="mp">

    <!-- 내 정보 -->
    <section class="panel" id="p-info">
      <h2>내 정보</h2>
      <p class="desc">아이디와 가입일은 변경할 수 없습니다.</p>
      <form name="info" onsubmit="goInfo(); return false;">
        <input type="hidden" name="t_gubun">
        <div class="field"><label for="i_id">아이디</label><input type="text" id="i_id" value="${t_dto.id}" readonly></div>
        <div class="field"><label for="i_name">이름</label><input type="text" id="i_name" name="t_name" value="${t_dto.name}" maxlength="20"></div>
        <div class="field"><label for="i_email">이메일</label><input type="email" id="i_email" name="t_email" value="${t_dto.email}"></div>
        <div class="field"><label for="i_tel">휴대폰 번호</label><input type="tel" id="i_tel" name="t_mobile" value="${t_dto.mobile}" maxlength="13"></div>
        <div class="field"><label for="i_date">가입일</label><input type="text" id="i_date" value="${t_dto.reg_date}" readonly></div>
        <button type="submit" class="btn sm">저장</button>
      </form>
    </section>

    <!-- 비밀번호 변경 -->
    <section class="panel" id="p-pw">
      <h2>비밀번호 변경</h2>
      <p class="desc">현재 비밀번호를 확인한 뒤 새 비밀번호로 바꿉니다.</p>
      <form name="pw" onsubmit="goPw(); return false;">
        <input type="hidden" name="t_gubun">
        <div class="field"><label for="p_now">현재 비밀번호</label><input type="password" id="p_now" name="t_pw_now" autocomplete="current-password"></div>
        <div class="field"><label for="p_new">새 비밀번호</label><input type="password" id="p_new" name="t_pw_new" maxlength="20" autocomplete="new-password" placeholder="영문+숫자 포함 8~20자"></div>
        <div class="field"><label for="p_new2">새 비밀번호 확인</label><input type="password" id="p_new2" name="t_pw_new2" maxlength="20" autocomplete="new-password"></div>
        <button type="submit" class="btn sm">변경하기</button>
      </form>
    </section>

    <section class="panel" id="p-fav">
      <h2>즐겨찾기</h2>
      <p class="desc">별표(★)로 저장해 둔 흡연구역입니다.</p>
      <ul class="mlist">
        <c:choose>
          <c:when test="${empty t_favs}">
            <li>즐겨찾기한 흡연구역이 없습니다.</li>
          </c:when>
          <c:otherwise>
            <c:forEach items="${t_favs}" var="z">
              <li>
                <span class="star">&#9733;</span>
                <div class="info">
                  <b><a href="javascript:goZone('${z.no}')">${z.name}</a><c:if test="${z.status eq 'closed'}"> (폐쇄됨)</c:if></b>
                  <span>${z.address}</span>
                </div>
                <span class="rate">${empty z.avg_rating ? '-' : z.avg_rating}</span>
                <button type="button" class="mini" onclick="goFavDel('${z.no}', this)">해제</button>
              </li>
            </c:forEach>
          </c:otherwise>
        </c:choose>
      </ul>
    </section>

    <section class="panel" id="p-post">
      <h2>내가 쓴 글</h2>
      <p class="desc">제보, 신고, 자유게시판, Q&amp;A에 작성한 글입니다.</p>
      <div class="tbl">
        <table>
          <colgroup>
            <col width="10%">
            <col width="18%">
            <col width="44%">
            <col width="16%">
            <col width="12%">
          </colgroup>
          <thead>
            <tr><th>번호</th><th>게시판</th><th>제목</th><th>등록일</th><th>조회수</th></tr>
          </thead>
          <tbody>
            <c:choose>
              <c:when test="${empty t_posts}">
                <tr><td colspan="5">작성한 글이 없습니다.</td></tr>
              </c:when>
              <c:otherwise>
                <c:forEach items="${t_posts}" var="p" varStatus="s">
                  <tr>
                    <td>${fn:length(t_posts) - s.index}</td>
                    <td>${p.board}</td>
                    <td class="t"><a href="javascript:goPost('${p.ctrl}', '${p.no}')">${p.title}</a></td>
                    <td>${p.reg_date}</td>
                    <td>${p.hit}</td>
                  </tr>
                </c:forEach>
              </c:otherwise>
            </c:choose>
          </tbody>
        </table>
      </div>
    </section>

    <section class="panel" id="p-review">
      <h2>내가 쓴 후기</h2>
      <p class="desc">흡연구역에 남긴 평점과 후기입니다.</p>
      <ul class="mlist">
        <c:choose>
          <c:when test="${empty t_reviews}">
            <li>작성한 후기가 없습니다.</li>
          </c:when>
          <c:otherwise>
            <c:forEach items="${t_reviews}" var="r">
              <li>
                <div class="info">
                  <b><a href="javascript:goZone('${r.zone_no}')">${r.zone_name}</a></b>
                  <span>${r.content} · ${r.reg_date}</span>
                </div>
                <span class="rate">&#9733; ${r.rating}</span>
                <button type="button" class="mini" onclick="goReviewDel('${r.no}')">삭제</button>
              </li>
            </c:forEach>
          </c:otherwise>
        </c:choose>
      </ul>
    </section>

    <!-- 회원 탈퇴 -->
    <section class="panel" id="p-leave">
      <h2>회원 탈퇴</h2>
      <p class="desc">탈퇴하면 계정 정보와 즐겨찾기가 삭제되며 되돌릴 수 없습니다.</p>
      <div class="warn">작성한 글과 후기는 자동으로 삭제되지 않습니다. 필요하면 탈퇴 전에 직접 삭제해 주세요.</div>
      <form name="leave" onsubmit="goLeave(); return false;">
        <input type="hidden" name="t_gubun">
        <div class="field"><label for="l_pw">비밀번호 확인</label><input type="password" id="l_pw" name="t_pw" autocomplete="current-password"></div>
        <label class="agree"><input type="checkbox" name="t_agree"> 위 내용을 확인했으며 탈퇴에 동의합니다.</label>
        <button type="submit" class="btn sm">회원 탈퇴</button>
      </form>
    </section>
	

  </main>
</div>

<footer class="foot">
	<%@include file="../common_footer.jsp" %>
</footer>

<script>
(function(){
  var ids=['info','pw','fav','post','review','leave'];

  // 왼쪽 메뉴 → 해당 패널만 표시 (주소의 #info, #pw ... 로 구분)
  function show(){
    var h=(location.hash||'#info').slice(1);
    if(ids.indexOf(h)<0) h='info';
    ids.forEach(function(k){
      document.getElementById('p-'+k).classList.toggle('on',k===h);
      document.querySelector('.lmenu a[href="#'+k+'"]').classList.toggle('on',k===h);
    });
  }
  window.addEventListener('hashchange',show);
  show();

  // 휴대폰 번호 자동 하이픈
  var tel=document.getElementById('i_tel');
  tel.addEventListener('input',function(){
    var d=this.value.replace(/\D/g,'').slice(0,11);
    this.value=d.length<8?d.replace(/(\d{3})(\d+)/,'$1-$2'):d.replace(/(\d{3})(\d{3,4})(\d+)/,'$1-$2-$3');
  });

})();
</script>
</body>
</html>
