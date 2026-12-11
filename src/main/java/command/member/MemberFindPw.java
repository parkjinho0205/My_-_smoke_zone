package command.member;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.MemberDao;

public class MemberFindPw implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		MemberDao dao = MemberDao.getDao();
		String id = request.getParameter("t_id");
		String name = request.getParameter("t_name");
		String email = request.getParameter("t_email");
		
		int result = dao.memberFindPw(id, name, email);
		String msg = "회원정보가 일치하지 않습니다.", url="", icon="warning", found="";
		if(result == 1) {
			msg = "";
			found = "Y";
			icon = "success";  
			request.getSession().setAttribute("resetId", id);
		}

		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", url);
		request.setAttribute("t_found", found);
		
	}

}
