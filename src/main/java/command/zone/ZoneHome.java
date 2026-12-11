package command.zone;

import java.util.ArrayList;
import javax.servlet.http.HttpServletRequest;
import common.CommonExecute;
import dao.ZoneDao;
import dto.ZoneDto;

public class ZoneHome implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		ZoneDao dao = ZoneDao.getDao();
		ArrayList<ZoneDto> zones = dao.getMapList();

		request.setAttribute("t_zones", zones);
		request.setAttribute("t_zoneLoaded", "Y");   // index.jsp 가 다시 forward 하지 않게
		String id = (String) request.getSession().getAttribute("sessionId");
		if (id != null && !id.equals("")) {
			request.setAttribute("t_favs", dao.getFavList(id));
		}
	}
}