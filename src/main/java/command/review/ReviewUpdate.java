package command.review;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExecute;
import common.CommonUtil;
import dao.ReviewDao;
import dto.ReviewDto;

public class ReviewUpdate implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		ReviewDao dao = ReviewDao.getdao();
		String no = request.getParameter("t_no");
		String rating = request.getParameter("t_rating");
		String content = request.getParameter("t_content");
		String update_date = CommonUtil.getTodayTime();
		
		ReviewDto dto = new ReviewDto(no, rating, content, update_date);
		
		int result = dao.reviewUpdate(dto);
		
		String msg = "후기 수정에 실패하였습니다.", icon = "error", url = "", gubun="updateForm";
		
		if (result == 1) {
			msg = "후기 수정이 완료되었습니다.";
			icon = "success";
			gubun = "view";
			request.setAttribute("t_no", no);
			url = "Review";
		}
		
		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", url);
		request.setAttribute("t_gubun", gubun);
	}

}
