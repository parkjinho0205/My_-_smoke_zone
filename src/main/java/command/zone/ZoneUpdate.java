package command.zone;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import common.CommonExecute;
import dao.ZoneDao;
import dto.ZoneDto;

public class ZoneUpdate implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();
		String no = request.getParameter("t_no");
		String msg = "수정에 실패했습니다.", icon = "error", url = "Zone";

		if (!"top".equals(session.getAttribute("sessionLevel"))) {
			msg = "관리자만 수정할 수 있습니다.";
		} else {
			String name = request.getParameter("t_name");
			if (name == null || name.trim().equals("")) {
				msg = "이름을 입력하세요.";
				url = "";
			} else {
				ZoneDto dto = new ZoneDto(no, name.trim(),
						request.getParameter("t_address"),
						request.getParameter("t_lat"), request.getParameter("t_lng"),
						request.getParameter("t_type"), request.getParameter("t_manager"),
						null, null, null);
				dto.setDescription(request.getParameter("t_description"));

				ZoneDao dao = ZoneDao.getDao();
				int result = dao.zoneUpdate(dto, (String) session.getAttribute("sessionId"));
				if (result == 1) {
					msg = "수정되었습니다.";
					icon = "success";
				}
			}
		}
		request.setAttribute("t_gubun", "view");
		request.setAttribute("t_no", no);
		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", url);
	}
}