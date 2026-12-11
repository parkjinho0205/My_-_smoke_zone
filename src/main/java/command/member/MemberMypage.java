package command.member;

import javax.servlet.http.HttpServletRequest;
import common.CommonExecute;
import dao.MemberDao;
import dao.ReviewDao;
import dao.ZoneDao;

public class MemberMypage implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		String id = (String) request.getSession().getAttribute("sessionId");
		if (id == null) return;   // 로그인 안 함 → JSP 에서 안내

		MemberDao dao = MemberDao.getDao();
		request.setAttribute("t_dto", dao.getMemberInfo(id));
		// 2~4단계에서 즐겨찾기, 후기, 내 글 목록을 여기에 추가
		request.setAttribute("t_favs", ZoneDao.getDao().getFavZoneList(id));
		request.setAttribute("t_reviews", ReviewDao.getdao().getMyReviewList(id));
		request.setAttribute("t_posts", dao.getMyPostList(id));
	}
}