package command.review;

import java.util.ArrayList;
import javax.servlet.http.HttpServletRequest;
import common.CommonExecute;
import dao.ReviewDao;
import dto.ReviewDto;

public class ReviewList implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		ReviewDao dao = ReviewDao.getdao();

		// 검색 조건 : zone = 구역 이름, content = 후기 내용
		String select = request.getParameter("t_select");
		if (!"content".equals(select)) select = "zone";
		String col = select.equals("content") ? "r.content" : "z.name";

		String search = request.getParameter("t_search");
		if (search == null) search = "";
		search = search.trim();

		// 현재 페이지
		int nowPage = 1;
		String r_page = request.getParameter("r_page");
		if (r_page != null && !r_page.equals("")) nowPage = Integer.parseInt(r_page);

		int listCount = 10;   // 한 페이지 줄 수
		int pageCount = 5;    // 페이지 번호 개수

		int total = dao.getReviewCount(col, search);
		int totalPage = (total + listCount - 1) / listCount;
		if (totalPage == 0) totalPage = 1;
		if (nowPage > totalPage) nowPage = totalPage;
		if (nowPage < 1) nowPage = 1;

		int start = (nowPage - 1) * listCount + 1;
		int end = nowPage * listCount;

		int startPage = ((nowPage - 1) / pageCount) * pageCount + 1;
		int endPage = startPage + pageCount - 1;
		if (endPage > totalPage) endPage = totalPage;

		ArrayList<ReviewDto> dtos = dao.getReviewList(col, search, start, end);

		request.setAttribute("t_dtos", dtos);
		request.setAttribute("t_select", select);
		request.setAttribute("t_search", search);
		request.setAttribute("t_total", total);
		request.setAttribute("t_order", total - start + 1);   // 줄 번호 시작값
		request.setAttribute("t_nowPage", nowPage);
		request.setAttribute("t_totalPage", totalPage);
		request.setAttribute("t_startPage", startPage);
		request.setAttribute("t_endPage", endPage);
	}
}