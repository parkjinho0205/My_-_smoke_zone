package command.zone;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

import common.CommonExecute;
import common.CommonUtil;

public class ZoneCsvLoad implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		String msg = "CSV 저장에 실패했습니다.", icon = "error";

		HttpSession session = request.getSession();
		if (!"top".equals(session.getAttribute("sessionLevel"))) {
			request.setAttribute("t_msg", "관리자만 사용할 수 있는 기능입니다.");
			request.setAttribute("t_icon", "warning");
			request.setAttribute("t_url", "");
			return;
		}

		try {
			ApiSource src = ApiSources.find(request.getParameter("t_src"));
			Part file = request.getPart("t_csv");

			if (src == null) {
				msg = "지역을 선택하세요.";
				icon = "warning";
			} else if (file == null || file.getSize() == 0) {
				msg = "CSV 파일을 선택하세요.";
				icon = "warning";
			} else {
				InputStream in = file.getInputStream();
				List<Map<String, String>> rows = CsvReader.read(in);
				in.close();

				msg = "CSV 저장 결과<br>" + new ZoneSaver(CommonUtil.getTodayTime()).saveAll(src, rows);
				icon = "success";
			}
		} catch (Exception e) {
			e.printStackTrace();
			msg = "CSV 저장에 실패했습니다. (" + e.getClass().getSimpleName() + ")";
		}
		request.setAttribute("t_msg", msg);
		request.setAttribute("t_icon", icon);
		request.setAttribute("t_url", "");
	}
}