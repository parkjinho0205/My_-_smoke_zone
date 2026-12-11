package command.fix;

import java.util.List;
import javax.servlet.http.HttpServletRequest;
import common.CommonExecute;
import common.CommonUtil;
import dao.FixDao;
import dto.FixDto;

public class FixList implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		FixDao dao = FixDao.getDao();

		// 검색 조건 : title 제목 / zone 대상 구역 / content 내용
		String select = request.getParameter("t_select");
		String search = request.getParameter("t_search");
		if (!"zone".equals(select) && !"content".equals(select)) select = "title";
		if (search == null) search = "";
		search = search.trim();

		String col = "p.title";
		if (select.equals("zone")) col = "z.name";
		else if (select.equals("content")) col = "p.content";

		// 처리상태 : "" = 전체, wait / ok / no
		String status = request.getParameter("t_status");
		if (!"wait".equals(status) && !"ok".equals(status) && !"no".equals(status)) status = "";

		/* paging 설정 start*/
		int totalCount = dao.getFixCount(col, search, status);

		int list_setup_count = 10;  //한페이지당 출력 행수
		int pageNumber_count = 5;   //한페이지당 출력 페이지 갯수
		String nowPage = request.getParameter("t_clickPage");

		int current_page = 0;
		int total_page = 0;

		if (nowPage == null || nowPage.equals("")) {
			current_page = 1;
		} else {
			current_page = Integer.parseInt(nowPage);
		}

		total_page = totalCount / list_setup_count;
		int rest = totalCount % list_setup_count;
		if (rest != 0) {
			total_page = total_page + 1;
		}

		int start = (current_page - 1) * list_setup_count + 1;
		int end   = current_page * list_setup_count;
		/* paging 설정 end*/
		int order = totalCount - (start - 1);

		List<FixDto> arr = dao.getFixList(col, search, status, start, end);
		String pageDisplay = CommonUtil.getPageSetting(current_page, total_page, pageNumber_count);

		request.setAttribute("arr", arr);
		request.setAttribute("totalcount", totalCount);
		request.setAttribute("order", order);
		request.setAttribute("pageDisplay", pageDisplay);
		request.setAttribute("select", select);
		request.setAttribute("search", search);
		request.setAttribute("status", status);
	}
}