package command.review;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.ZoneDao;

public class ReviewWriteForm implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		ZoneDao dao = ZoneDao.getDao();
		request.setAttribute("t_zones", dao.getMapList());
		
		request.setAttribute("t_zone", request.getAttribute("t_zone"));
	}

}
