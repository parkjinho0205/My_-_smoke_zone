package command.zone;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import common.CommonExecute;
import dao.ZoneDao;

public class ZoneStatus implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();
		String no = request.getParameter("t_no");
		String status = request.getParameter("t_status");
		String msg = "처리에 실패했습니다.", icon = "error", url = "Zone";

		if (!"top".equals(session.getAttribute("sessionLevel"))) {
			msg = "관리자만 처리할 수 있습니다.";
		} else if (!"open".equals(status) && !"closed".equals(status)) {
			msg = "잘못된 요청입니다.";
		} else {
			ZoneDao dao = ZoneDao.getDao();
			int result = dao.zoneStatus(no, status, (String) session.getAttribute("sessionId"));
			if (result == 1) {
				msg = status.equals("closed") ? "폐쇄되었습니다. 지도에서 내려갑니다." : "다시 열었습니다. 지도에 표시됩니다.";
				icon = "success";
			}
		}
		request.setAttribute("t_gubun", "view");
		request.setAttribute("t_no", no);
		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", url);
	}
}