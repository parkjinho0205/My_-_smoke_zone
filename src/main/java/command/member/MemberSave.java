package command.member;

import java.security.NoSuchAlgorithmException;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import common.CommonUtil;
import dao.MemberDao;
import dto.MemberDto;

public class MemberSave implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		MemberDao dao = MemberDao.getDao();
		String id = request.getParameter("t_id");
		String name = request.getParameter("t_name");

		String password = request.getParameter("t_password");
		try {
			password = dao.encryptSHA256(password);
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
			request.setAttribute("t_msg", "회원가입 처리 중 오류가 발생했습니다.");
			request.setAttribute("t_icon", "error");
			request.setAttribute("t_url", "");
			return;
		}
		
		String email = request.getParameter("t_email");
		String mobile = request.getParameter("t_mobile");
		
		String reg_date = CommonUtil.getTodayTime();
		
		MemberDto dto = new MemberDto(id, name, password, email, mobile, reg_date);
		
		int result = dao.memberSave(dto);
		
		String msg = "회원가입에 실패하였습니다.", icon = "error", url = "", gubun="join";
		
		if (result == 1) {
			msg = "회원가입이 완료되었습니다.";
			icon = "success";
			url = "Member";
			gubun = "login";
		}
		
		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", url);
		request.setAttribute("t_gubun", gubun);
	}

}
