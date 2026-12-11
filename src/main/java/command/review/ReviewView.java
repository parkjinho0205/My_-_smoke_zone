package command.review;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import common.CommonUtil;
import dao.ReviewDao;
import dto.ReviewDto;

public class ReviewView implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		ReviewDao dao = ReviewDao.getdao();
		String no = request.getParameter("t_no");
		ReviewDto dto = dao.reviewView(no);
		
		dto.setZone_name(CommonUtil.getDoubleQuot(dto.getZone_name()));
		request.setAttribute("dto", dto);
	}

}
