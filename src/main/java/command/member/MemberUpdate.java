package command.member;

import javax.servlet.http.HttpServletRequest;
import common.CommonExecute;
import dao.MemberDao;

public class MemberUpdate implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		String id = (String) request.getSession().getAttribute("sessionId");
		String name = request.getParameter("t_name");
		String email = request.getParameter("t_email");
		String mobile = request.getParameter("t_mobile");

		String msg = "정보 수정에 실패하였습니다.", icon = "error", url = "";

		if (id != null) {
			MemberDao dao = MemberDao.getDao();
			if (dao.memberUpdate(id, name, email, mobile) == 1) {
				request.getSession().setAttribute("sessionName", name);   // 헤더 이름도 바로 바뀌게
				msg = "정보가 수정되었습니다.";
				icon = "success";
				url = "Member";
				request.setAttribute("t_gubun", "mypage");
			}
		}
		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", url);
	}
}