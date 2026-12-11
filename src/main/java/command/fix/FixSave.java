package command.fix;

import javax.servlet.http.HttpServletRequest;
import com.oreilly.servlet.MultipartRequest;
import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;
import common.CommonExecute;
import common.CommonUtil;
import dao.FixDao;
import dto.FixDto;

public class FixSave implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		String msg = "신고 등록에 실패하였습니다.", icon = "error", url = "";

		String member_id = (String) request.getSession().getAttribute("sessionId");
		if (member_id == null || member_id.equals("")) {
			request.setAttribute("t_msg", "로그인 후 이용할 수 있습니다.");
			request.setAttribute("t_icon", "warning");
			request.setAttribute("t_url", "Member");
			return;
		}

		try {
			String dir = CommonUtil.getFixDir(request);
			MultipartRequest mpr = new MultipartRequest(request, dir, 1024 * 1024 * 10, "utf-8", new DefaultFileRenamePolicy());

			FixDao dao = FixDao.getDao();
			String no       = dao.getFixNo();
			String zone_no  = mpr.getParameter("t_zone");
			String fix_type = mpr.getParameter("t_type");
			String title    = mpr.getParameter("t_title");
			String content  = mpr.getParameter("t_content");
			String photo    = mpr.getFilesystemName("t_file");

			FixDto dto = new FixDto(no, zone_no, member_id, fix_type, title, content, photo, "");
			int result = dao.fixSave(dto);

			if (result == 1) {
				msg = "신고가 등록되었습니다.";
				icon = "success";
				url = "Fix";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", url);
	}
}