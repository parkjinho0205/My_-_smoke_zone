package command.report;

import java.io.File;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExecute;
import common.CommonUtil;
import dao.ReportDao;
import dto.ReportDto;

public class ReportDelete implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {

		HttpSession session = request.getSession();
		String loginId = (String) session.getAttribute("sessionId");
		String level = (String) session.getAttribute("sessionLevel");

		ReportDao dao = ReportDao.getdao();
		String no = request.getParameter("t_no");

		String msg = "삭제에 실패했습니다.", icon = "error", url = "";

		ReportDto dto = dao.reportView(no);

		if (dto == null) {
			msg = "제보를 찾을 수 없습니다.";
		} else if (!("top".equals(level) || (loginId != null && loginId.equals(dto.getMember_id())))) {
			msg = "삭제 권한이 없습니다.";
			icon = "warning";
		} else if ("ok".equals(dto.getStatus())) {
			msg = "승인된 제보는 삭제할 수 없습니다.";
			icon = "warning";
		} else {
			String dir = CommonUtil.getReportDir(request);
			String[] photos = { dto.getPhoto1(), dto.getPhoto2(), dto.getPhoto3() };
			for (String f : photos) {
				if (f != null && !f.equals("")) {
					File file = new File(dir + f);
					if (file.exists()) file.delete();
				}
			}

			int result = dao.reportDelete(no);
			if (result == 1) {
				msg = "삭제되었습니다.";
				icon = "success";
				url = "Report";
			}
		}

		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", url);

	}

}
