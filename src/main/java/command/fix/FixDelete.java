package command.fix;

import java.io.File;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import common.CommonExecute;
import common.CommonUtil;
import dao.FixDao;
import dto.FixDto;

public class FixDelete implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();
		String loginId = (String) session.getAttribute("sessionId");
		String level = (String) session.getAttribute("sessionLevel");

		FixDao dao = FixDao.getDao();
		String no = request.getParameter("t_no");

		String msg = "삭제에 실패했습니다.", icon = "error", url = "";

		FixDto dto = dao.getFixView(no);

		if (dto == null) {
			msg = "신고를 찾을 수 없습니다.";
		} else if (!("top".equals(level) || (loginId != null && loginId.equals(dto.getMember_id())))) {
			msg = "삭제 권한이 없습니다.";
			icon = "warning";
		} else {
			// 사진 파일 지우기
			if (dto.getPhoto() != null) {
				File file = new File(CommonUtil.getFixDir(request) + dto.getPhoto());
				if (file.exists()) file.delete();
			}
			if (dao.fixDelete(no) == 1) {
				msg = "삭제되었습니다.";
				icon = "success";
				url = "Fix";
			}
		}

		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", url);
	}
}