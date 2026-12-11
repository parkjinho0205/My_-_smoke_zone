package command.member;

import javax.servlet.http.HttpServletRequest;
import common.CommonExecute;
import dao.MemberDao;

public class MemberIdCheck implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		MemberDao dao = MemberDao.getDao();
		String id = request.getParameter("t_id");

		int count = dao.idCheck(id);   // 직접 만드실 DAO : 같은 아이디 개수
		request.setAttribute("t_result", count == 0 ? "Y" : "N");   // Y = 사용 가능
	}
}