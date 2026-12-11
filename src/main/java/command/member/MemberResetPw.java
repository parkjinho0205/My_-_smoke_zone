package command.member;

import java.security.NoSuchAlgorithmException;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.MemberDao;

public class MemberResetPw implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		MemberDao dao = MemberDao.getDao();
		String password = request.getParameter("t_password");
		String id = (String) request.getSession().getAttribute("resetId");
		try {
			password = dao.encryptSHA256(password);
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		}
		
		int result = dao.memberResetPw(password, id);
		
		String msg = "비밀번호 변경에 오류가 발생하였습니다. ", url="", icon="warning", gubun="";
		if(result == 1) {
			msg = "비밀번호 변경이 완료되었습니다";
			icon = "success";  
			url = "Member";
			gubun = "login";
			request.getSession().removeAttribute("resetId");   // 다 쓰면 지움
		}

		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", url);
	}

}
