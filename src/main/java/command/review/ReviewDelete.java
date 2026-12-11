package command.review;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.ReviewDao;

public class ReviewDelete implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		ReviewDao dao = ReviewDao.getdao();
		String no = request.getParameter("t_no");
		
		int result = dao.reviewDelete(no);
		
		String msg = "후기 삭제에 실패하였습니다.", icon = "error", url = "", gubun="view";
		
		if (result == 1) {
			msg = "후기 삭제가 완료되었습니다.";
			icon = "success";
			gubun = "list";
			url = "Review";
		}
		
		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", url);
		request.setAttribute("t_gubun", gubun);
		
	}

}
