package command.report;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExecute;
import common.CommonUtil;
import dao.ReportDao;
import dao.ZoneDao;
import dto.ReportDto;
import dto.ZoneDto;

public class ReportStatus implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();
		
		// 관리자만
		if (!"top".equals(session.getAttribute("sessionLevel"))) {
			request.setAttribute("t_msg", "관리자만 처리할 수 있습니다.");
			request.setAttribute("t_icon", "warning");
			request.setAttribute("t_url", "");
			return;
		}
		
		ReportDao dao = ReportDao.getdao();
		ZoneDao zdao = ZoneDao.getDao();
		String no = request.getParameter("t_no");
		String status = request.getParameter("t_status");
		String reject = request.getParameter("t_reject");
		String from = request.getParameter("t_from");
		int result = dao.reportStatus(no, status, reject);
		
		String msg = "처리 도중 오류발생", url="", icon= "error", gubun="reportStatus";
		
		if(status.equals("ok") && result == 1) {
			msg = "승인 처리 도중 에러 발생";
			ReportDto dto = dao.getReportInfo(no);

			String zone_no = zdao.getNextNo();
			String proc_id = (String)session.getAttribute("sessionId");
			String proc_date = CommonUtil.getTodayTime();

			int a = dao.getReportApprove(no, zone_no, proc_id, proc_date);
			if(a == 1) {

				ZoneDto zdto = new ZoneDto(zone_no, dto.getZone_name(), dto.getAddress(), dto.getLatitude(), dto.getLongitude(),
						dto.getZone_type(), dto.getContent(), proc_date);

				int b = zdao.reportToZone(zdto);
				if(b == 1) {
					if ("admin".equals(from)) {
						url = "Admin";
						gubun = "main";
					} else {
						url = "Report";
						gubun = "list";
					}
					icon = "success";
					msg = "승인 처리 완료되었습니다." ;
				}
			}

		} else if(status.equals("no") && result == 1) {
			msg = "반려 처리 완료되었습니다." ;
			if ("admin".equals(from)) {
				url = "Admin";
				gubun = "main";
			} else {
				url = "Report";
				gubun = "list";
			}
			icon = "success";
		}
		
		request.setAttribute("t_msg", msg);
		request.setAttribute("t_url", url);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_gubun", gubun);
	}

}
