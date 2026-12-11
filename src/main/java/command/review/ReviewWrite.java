package command.review;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.ReviewDao;
import dto.ReviewDto;

public class ReviewWrite implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		ReviewDao dao = ReviewDao.getdao();
		String no = dao.getReviewNo();
		String zone_no = request.getParameter("t_zone");
		String member_id = (String)request.getSession().getAttribute("sessionId");
		String rating = request.getParameter("t_rating");
		String content = request.getParameter("t_content");
		String from = request.getParameter("t_from");
		ReviewDto dto = new ReviewDto(no, zone_no, member_id, rating, content);
		int result = dao.reviewSave(dto);
		String msg = "후기 저장에 실패하였습니다.", icon = "error", url = "", gubun="writeForm";
		
		if (result == 1) {
			msg = "후기 저장이 완료되었습니다.";
			icon = "success";
			if ("zone".equals(from)) {
				url = "Zone";
				gubun = "view";
				request.setAttribute("t_no", zone_no);
			} else {
				url = "Review";
				gubun = "list";
			}
		}
		
		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", url);
		request.setAttribute("t_gubun", gubun);
	}

}
