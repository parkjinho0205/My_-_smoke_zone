package command.member;

import java.security.NoSuchAlgorithmException;
import javax.servlet.http.HttpServletRequest;
import common.CommonExecute;
import dao.MemberDao;

public class MemberLeave implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		String id = (String) request.getSession().getAttribute("sessionId");
		String pw = request.getParameter("t_pw");

		String msg = "탈퇴 처리에 실패하였습니다.", icon = "error", url = "";

		try {
			MemberDao dao = MemberDao.getDao();
			String name = dao.memberLogin(id, dao.encryptSHA256(pw));
			if (name == null || name.equals("")) {
				msg = "비밀번호가 맞지 않습니다.";
				icon = "warning";
			} else if (dao.memberDelete(id) == 1) {
				request.getSession().invalidate();   // 로그아웃
				msg = "탈퇴가 완료되었습니다. 그동안 이용해 주셔서 감사합니다.";
				icon = "success";
				url = "Indes";
				request.setAttribute("t_gubun", "home");
			}
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		}

		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", url);
	}
}