package command.zone;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExecute;
import common.CommonUtil;

public class ZoneApiSync implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();
		if (!"top".equals(session.getAttribute("sessionLevel"))) {
			request.setAttribute("t_msg", "관리자만 사용할 수 있는 기능입니다.");
			request.setAttribute("t_icon", "warning");
			request.setAttribute("t_url", "");
			return;
		}

		ZoneSaver saver = new ZoneSaver(CommonUtil.getTodayTime());

		String srcCode = request.getParameter("t_src");
		List<ApiSource> targets = new ArrayList<ApiSource>();
		if (srcCode != null && !srcCode.equals("")) {
			ApiSource one = ApiSources.find(srcCode);
			if (one != null) targets.add(one);
		} else {
			targets = ApiSources.getList();
		}

		StringBuilder msg = new StringBuilder("최신화 결과");
		int fail = 0;
		for (ApiSource src : targets) {
			if (src.url == null) continue;   // CSV 지역은 파일 올리기로만
			try {
				msg.append("<br>").append(saver.saveAll(src, ApiReader.readAll(src)));
			} catch (Exception e) {
				e.printStackTrace();
				fail++;
				msg.append("<br>").append(src.label).append(" : 실패 (").append(e.getClass().getSimpleName()).append(")");
			}
		}

		request.setAttribute("t_msg", msg.toString());
		request.setAttribute("t_icon", fail == 0 ? "success" : "warning");
		request.setAttribute("t_url", "");
	}
}