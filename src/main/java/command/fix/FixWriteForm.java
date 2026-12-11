package command.fix;

import javax.servlet.http.HttpServletRequest;
import common.CommonExecute;
import dao.ZoneDao;

public class FixWriteForm implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		ZoneDao dao = ZoneDao.getDao();
		request.setAttribute("t_zones", dao.getMapList());   // 운영 중인 흡연구역 전부

		// 흡연구역 상세에서 넘어온 경우 그 구역 번호
		String zone = request.getParameter("t_zone");
		if (zone == null || zone.equals("")) zone = request.getParameter("t_no");
		request.setAttribute("t_zone", zone);
	}
}
