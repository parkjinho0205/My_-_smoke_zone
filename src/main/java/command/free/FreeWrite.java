package command.free;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;

import com.oreilly.servlet.MultipartRequest;
import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;

import common.CommonExecute;
import common.CommonUtil;
import dao.FreeDao;
import dto.FreeDto;

public class FreeWrite implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		FreeDao dao = FreeDao.getDao();
		String attach_dir = CommonUtil.getFreeDir(request);
		int maxSize = 1024 * 1024 * 10;
		MultipartRequest mpr = null;
		try {
			mpr = new MultipartRequest(request, attach_dir, maxSize, "utf-8", new DefaultFileRenamePolicy());
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		String no = dao.getFreeNo();
		String member_id = CommonUtil.getSessionId(request);
		String title = mpr.getParameter("t_title");
		String content = mpr.getParameter("t_content");
		String attach = mpr.getFilesystemName("t_file");
		
		FreeDto dto = new FreeDto(no, member_id, title, content, attach);
		
		int result = dao.getFreeWrite(dto);
		String msg = "글 작성에 실패하였습니다.", icon = "error", url = "", gubun="writeForm";
		
		if (result == 1) {
			msg = "글 작성이 완료되었습니다.";
			icon = "success";
			url = "Free";
			gubun = "list";
		}
		
		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", url);
		request.setAttribute("t_gubun", gubun);
	}

}
