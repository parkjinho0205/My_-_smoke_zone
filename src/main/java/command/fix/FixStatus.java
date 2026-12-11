package command.fix;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import common.CommonExecute;
import dao.FixDao;

public class FixStatus implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();
		String no = request.getParameter("t_no");
		String status = request.getParameter("t_status");
		String answer = request.getParameter("t_answer");

		String msg = "처리 도중 오류발생", icon = "error", url = "";

		if (!"top".equals(session.getAttribute("sessionLevel"))) {
			msg = "관리자만 처리할 수 있습니다.";
			icon = "warning";
		} else if (!"ok".equals(status) && !"no".equals(status)) {
			msg = "잘못된 요청입니다.";
		} else {
			FixDao dao = FixDao.getDao();
			int result = dao.fixStatus(no, status, answer, (String) session.getAttribute("sessionId"));
			if (result == 1) {
				msg = status.equals("ok") ? "처리 완료되었습니다." : "반려 처리되었습니다.";
				icon = "success";

				// 돌아갈 곳 : 관리자 페이지에서 왔으면 관리자 페이지, 아니면 이 신고 상세
				if ("admin".equals(request.getParameter("t_from"))) {
					url = "Admin";
					request.setAttribute("t_gubun", "main");
				} else {
					url = "Fix";
					request.setAttribute("t_gubun", "view");
					request.setAttribute("t_no", no);
				}
			}
		}

		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", url);
	}
}