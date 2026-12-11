package command.member;

import java.security.NoSuchAlgorithmException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExecute;
import dao.MemberDao;

public class MemberLogin implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		MemberDao dao = MemberDao.getDao();
		String id = request.getParameter("t_id");
		String password = request.getParameter("t_password");
		try {
			password = dao.encryptSHA256(password);
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
			request.setAttribute("t_msg", "로그인 처리 중 오류가 발생했습니다.");
			request.setAttribute("t_icon", "error");
			request.setAttribute("t_url", "");
			return;
		}
		
		String name = dao.memberLogin(id, password);
		String manager = dao.memberManager(id);
		if(manager == null || manager.equals("")) {
			manager = "n";
		}
		
		String msg = "기다리고 있었습니다.  "+name+"님", url ="Index";
		if(name.equals("")) {
			msg = "ID 혹은 비밀번호가 정확하지 않습니다.";
			url = "Member";
		} else {
			HttpSession session = request.getSession();
			session.setAttribute("sessionId", id);
			session.setAttribute("sessionName", name);
			session.setMaxInactiveInterval(60 * 60 * 4);
			if (manager.equals("y")) {
				session.setAttribute("sessionLevel", "top");
			} else {
				session.setAttribute("sessionLevel", "common");
			}
		}
		request.setAttribute("t_msg", msg);
		request.setAttribute("t_url", url);

		
	}

}
