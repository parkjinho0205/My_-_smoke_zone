package command.free;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import common.CommonUtil;
import dao.CmtDao;
import dao.FreeDao;
import dto.CmtDto;
import dto.FreeDto;

public class FreeView implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		FreeDao dao = FreeDao.getDao();
		CmtDao c_dao = CmtDao.getDao();
		String no = request.getParameter("t_no");
		
		dao.getHitUp(no);
		FreeDto dto = dao.getFreeView(no);
		//이전글
		FreeDto p_dto = dao.freePreView(no);
		
		//다음글
		FreeDto n_dto = dao.freeNextView(no);
		
		//댓글 리스트
		List<CmtDto> arr = c_dao.cmtList(no);
		int c_count = c_dao.cmtCount(no);
		
		
		request.setAttribute("sessionId", CommonUtil.getSessionId(request));
		request.setAttribute("dto", dto);
		request.setAttribute("p_dto", p_dto);
		request.setAttribute("n_dto", n_dto);
		request.setAttribute("arr", arr);
		request.setAttribute("c_count", c_count);
		
	}

}
