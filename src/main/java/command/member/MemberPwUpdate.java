package command.member;

import java.security.NoSuchAlgorithmException;
import javax.servlet.http.HttpServletRequest;
import common.CommonExecute;
import dao.MemberDao;

public class MemberPwUpdate implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		String id = (String) request.getSession().getAttribute("sessionId");
		String pwNow = request.getParameter("t_pw_now");
		String pwNew = request.getParameter("t_pw_new");

		String msg = "비밀번호 변경에 실패하였습니다.", icon = "error", url = "";

		try {
			MemberDao dao = MemberDao.getDao();
			// 현재 비밀번호 확인 (로그인 메서드 재사용)
			String name = dao.memberLogin(id, dao.encryptSHA256(pwNow));
			if (name == null || name.equals("")) {
				msg = "현재 비밀번호가 맞지 않습니다.";
				icon = "warning";
			} else if (dao.pwUpdate(id, dao.encryptSHA256(pwNew)) == 1) {
				msg = "비밀번호가 변경되었습니다.";
				icon = "success";
				url = "Member";
				request.setAttribute("t_gubun", "mypage");
			}
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		}

		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", url);
	}
}