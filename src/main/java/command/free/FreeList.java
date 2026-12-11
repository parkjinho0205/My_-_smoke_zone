package command.free;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import common.CommonUtil;
import dao.CmtDao;
import dao.FreeDao;
import dto.FreeDto;

public class FreeList implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		FreeDao dao = FreeDao.getDao();

		String select = request.getParameter("t_select");
		String search = request.getParameter("t_search");
		if(select == null ||!select.equals("content")) select = "title";
		if (search == null) search = "";  
		/* paging 설정 start*/
		int totalCount = dao.getFreeCount(select, search);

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

		List<FreeDto> arr = dao.getFreeList(select, search, start, end);
		String pageDisplay = CommonUtil.getPageSetting(current_page, total_page, pageNumber_count);
		request.setAttribute("arr", arr);
		request.setAttribute("totalcount", totalCount);
		request.setAttribute("order", order);
		request.setAttribute("pageDisplay", pageDisplay);
		request.setAttribute("select", select);
		request.setAttribute("search", search);
		
		
	}

}
