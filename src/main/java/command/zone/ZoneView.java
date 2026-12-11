package command.zone;

import javax.servlet.http.HttpServletRequest;
import common.CommonExecute;
import common.CommonUtil;
import dao.ReviewDao;
import dao.ZoneDao;
import dto.ZoneDto;

public class ZoneView implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		ZoneDao dao = ZoneDao.getDao();
		String no = request.getParameter("t_no");

		ZoneDto dto = dao.getZoneView(no);
		dto.setName(CommonUtil.getDoubleQuot(dto.getName()));
		request.setAttribute("t_dto", dto);

		// 로그인했으면 즐겨찾기 여부
		String id = (String) request.getSession().getAttribute("sessionId");
		if (id != null && !id.equals("") && dto != null) {
			request.setAttribute("t_fav", dao.favExists(id, no) ? "Y" : "N");
		}
		
		if (dto != null) {
			ReviewDao rdao = ReviewDao.getdao();
			request.setAttribute("t_reviews", rdao.getZoneReviewList(no));

			String[] score = rdao.getZoneScore(no);
			request.setAttribute("t_avg", score[0]);   // "4.3" 또는 ""
			request.setAttribute("t_cnt", score[1]);   // "12"

			// 로그인했으면 이 구역에 후기를 이미 썼는지
			if (id != null && !id.equals("")) {
				request.setAttribute("t_myReview", rdao.reviewExists(no, id) ? "Y" : "N");
			}
		}
	}
}