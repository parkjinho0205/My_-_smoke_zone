package command.zone;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExecute;
import dao.ZoneDao;

public class ZoneFav implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();
		String id = (String) session.getAttribute("sessionId");
		String zoneNo = request.getParameter("t_no");

		String result = "fail";
		if (id == null || id.equals("")) {
			result = "login";
		} else if (zoneNo != null && !zoneNo.equals("")) {
			ZoneDao dao = ZoneDao.getDao();
			if (dao.favExists(id, zoneNo)) {
				if (dao.favDel(id, zoneNo) == 1) result = "del";
			} else {
				if (dao.favAdd(id, zoneNo) == 1) result = "add";
			}
		}
		request.setAttribute("t_result", result);
	}
}
