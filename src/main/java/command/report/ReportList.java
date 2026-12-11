package command.report;

import java.util.List;
import javax.servlet.http.HttpServletRequest;
import common.CommonExecute;
import common.CommonUtil;
import dao.ReportDao;
import dto.ReportDto;

public class ReportList implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		ReportDao dao = ReportDao.getdao();

		// 검색 조건 : name = 구역 이름, content = 내용
		String select = request.getParameter("t_select");
		String search = request.getParameter("t_search");
		if (!"content".equals(select)) select = "zone_name";
		if (search == null) search = "";
		// 처리상태 : "" = 전체, wait / ok / no
		String status = request.getParameter("t_status");
		if (!"wait".equals(status) && !"ok".equals(status) && !"no".equals(status)) status = "";
		search = search.trim();

		/* paging 설정 start*/
		int totalCount = dao.getReportCount(select, search, status);

		int list_setup_count = 10;  //한페이지당 출력 행수
		int pageNumber_count = 5;   //한페이지당 출력 페이지 갯수
		String nowPage = request.getParameter("t_clickPage");

		int current_page = 0; // 현재페이지 번호
		int total_page = 0;   // 전체 페이지 수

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

		List<ReportDto> arr = dao.getReportList(select, search, status, start, end);
		String pageDisplay = CommonUtil.getPageSetting(current_page, total_page, pageNumber_count);

		request.setAttribute("arr", arr);
		request.setAttribute("totalcount", totalCount);
		request.setAttribute("order", order);
		request.setAttribute("pageDisplay", pageDisplay);
		request.setAttribute("status", status);
		request.setAttribute("select", select);
		request.setAttribute("search", search);
	}
}