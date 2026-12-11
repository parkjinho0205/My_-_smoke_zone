<%@ page pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
  <aside class="left">
    <ul class="lmenu">
      <li><a href="Report" <c:if test="${board_gubun eq 'Report'}">class="on"</c:if>>제보 게시판</a></li>
      <li><a href="Fix" <c:if test="${board_gubun eq 'Fix'}">class="on"</c:if>>수정 및 신고 게시판</a></li>
      <li><a href="Review" <c:if test="${board_gubun eq 'Review'}">class="on"</c:if>>후기 게시판</a></li>
      <li><a href="Free" <c:if test="${board_gubun eq 'Free'}">class="on"</c:if>>자유 게시판</a></li>
    </ul>
    <div class="adbox"><span>AD</span>광고</div>
  </aside>
  