package command.fix;

import javax.servlet.http.HttpServletRequest;
import common.CommonExecute;
import dao.FixDao;
import dto.FixDto;

public class FixView implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		FixDao dao = FixDao.getDao();
		String no = request.getParameter("t_no");

		FixDto dto = dao.getFixView(no);
		request.setAttribute("dto", dto);
		request.setAttribute("p_dto", dao.getFixPrev(no));
		request.setAttribute("n_dto", dao.getFixNext(no));
	}
}