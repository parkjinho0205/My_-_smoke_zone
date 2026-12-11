package command.report;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.ReportDao;
import dto.ReportDto;

public class ReportView implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		ReportDao dao = ReportDao.getdao();
		String no = request.getParameter("t_no");
		ReportDto dto = dao.reportView(no);
		
		//이전글
		ReportDto p_dto = dao.reportPreView(no);
		
		//다음글
		ReportDto n_dto = dao.reportNextView(no);

		request.setAttribute("dto", dto);
		request.setAttribute("p_dto", p_dto);
		request.setAttribute("n_dto", n_dto);
		
	}

}
