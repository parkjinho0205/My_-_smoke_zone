package command.report;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;

import com.oreilly.servlet.MultipartRequest;
import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;

import common.CommonExecute;
import common.CommonUtil;
import dao.ReportDao;
import dto.ReportDto;

public class ReportWrite implements CommonExecute {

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
		String no = dao.getReportNo();
		String member_id = CommonUtil.getSessionId(request);
		String zone_name = mpr.getParameter("t_zone_name");
		String zone_type = mpr.getParameter("t_type");
		String address = mpr.getParameter("t_addr");
		String latitude = mpr.getParameter("t_lat");
		String longitude = mpr.getParameter("t_lng");
		String content = mpr.getParameter("t_content");
		String photo1 = mpr.getFilesystemName("t_file1");
		String photo2 = mpr.getFilesystemName("t_file2");
		String photo3 = mpr.getFilesystemName("t_file3");
		
		// 고른 사진만 앞에서부터 채움
		String[] arr = { photo1, photo2, photo3 };
		String[] p = new String[3];
		int idx = 0;
		for (String f : arr) {
			if (f != null) p[idx++] = f;  
		}
		photo1 = p[0];
		photo2 = p[1];
		photo3 = p[2];
		
		ReportDto dto = new ReportDto(no, member_id, zone_name, zone_type, address, latitude, longitude, content, photo1, photo2, photo3);
		
		int result = dao.getReportSave(dto);
		
		String msg = "제보 저장에 실패하였습니다.", icon = "error", url = "", gubun="writeForm";
		
		if (result == 1) {
			msg = "제보 저장이 완료되었습니다.";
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
