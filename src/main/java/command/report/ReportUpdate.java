package command.report;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;

import com.oreilly.servlet.MultipartRequest;
import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;

import common.CommonExecute;
import common.CommonUtil;
import dao.ReportDao;
import dto.ReportDto;

public class ReportUpdate implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		ReportDao dao = ReportDao.getdao();
		String attach_dir = CommonUtil.getReportDir(request);
		int maxSize = 1024 * 1024 * 10;
		MultipartRequest mpr = null;
		try {
			mpr = new MultipartRequest(request, attach_dir, maxSize, "utf-8", new DefaultFileRenamePolicy());
		} catch (IOException e) {
			e.printStackTrace();
		}
		String[] photo = new String[3];

		for (int i = 1; i <= 3; i++) {
			String newFile = mpr.getFilesystemName("t_file" + i);
			String oldFile = mpr.getParameter("t_old" + i);
			String del     = mpr.getParameter("t_del" + i);
			if (oldFile != null && oldFile.equals("")) oldFile = null;

			if (newFile != null) {                       // 새 사진으로 교체
				if (oldFile != null) new java.io.File(attach_dir + oldFile).delete();
				photo[i - 1] = newFile;
			} else if ("Y".equals(del)) {                // 삭제
				if (oldFile != null) new java.io.File(attach_dir + oldFile).delete();
				photo[i - 1] = null;
			} else {                                     // 그대로
				photo[i - 1] = oldFile;
			}
		}

		String[] p = new String[3];
		int idx = 0;
		for (String f : photo) {
			if (f != null) p[idx++] = f;
		}
		String photo1 = p[0], photo2 = p[1], photo3 = p[2];
		
		String no = mpr.getParameter("t_no");
		String zone_name = mpr.getParameter("t_name");
		String zone_type = mpr.getParameter("t_type");
		String address = mpr.getParameter("t_addr");
		String lat = mpr.getParameter("t_lat");
		String lng = mpr.getParameter("t_lng");
		String content = mpr.getParameter("t_content");
		String update_date = CommonUtil.getTodayTime();
		
		ReportDto dto = new ReportDto(zone_name, zone_type, address, lat, lng, content, photo1, photo2, photo3, update_date);
		
		int result = dao.getUpdate(no, dto);
		
		String msg = "제보 수정에 실패하였습니다.", icon = "error", url = "", gubun="updateForm";
		
		if (result == 1) {
			msg = "제보 수정이 완료되었습니다.";
			icon = "success";
			url = "Report";
			gubun = "list";
		}
		
		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", url);
		request.setAttribute("t_gubun", gubun);
	}

}
