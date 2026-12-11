package command.member;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.MemberDao;

public class MemberID implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		MemberDao dao = MemberDao.getDao();
		String name = request.getParameter("t_name");
		String email = request.getParameter("t_email");
		
		String result = dao.memberFindId(name, email);
		String msg = "회원정보가 일치하지 않습니다.", url="", icon="warning";
		if(result != null && !result.equals("")) {
			int show = Math.min(4, result.length() / 2 + 1);
			String masked = result.substring(0, show) + "*".repeat(result.length() - show);
			msg = name+"님의 아이디는 "+masked+"입니다.";
			icon = "success";
			url = "Member";   // 확인 누르면 로그인 화면
		}

		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", url);
	}

}
