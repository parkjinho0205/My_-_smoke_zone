package command.cmt;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import common.CommonUtil;
import dao.CmtDao;
import dto.CmtDto;

public class CmtWrite implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		CmtDao dao = CmtDao.getDao();
		
		String no = dao.getCmtNo();
		String board_no = request.getParameter("t_no");
		String member_id = CommonUtil.getSessionId(request);
		String coment = request.getParameter("t_cmt");
		
		CmtDto dto = new CmtDto(no, board_no, member_id, coment);
		
		int result = dao.cmtWrite(dto);
		
		String msg ="댓글 작성 실패하였습니다.", url ="", icon="error" ,gubun = "view";
		if(result == 1) {
			msg = "댓글 작성 완료되었습니다.";
			url = "Free";
			icon = "success";
		}
		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", url);
		request.setAttribute("t_gubun", gubun);
		request.setAttribute("t_no", board_no);
	}

}
