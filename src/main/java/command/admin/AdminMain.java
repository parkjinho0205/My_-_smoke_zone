package command.admin;

import javax.servlet.http.HttpServletRequest;
import common.CommonExecute;
import dao.FixDao;
import dao.ReportDao;

public class AdminMain implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		request.setAttribute("t_reports", ReportDao.getdao().getWaitReportList());
		request.setAttribute("t_fixes", FixDao.getDao().getWaitFixList());
	}
}