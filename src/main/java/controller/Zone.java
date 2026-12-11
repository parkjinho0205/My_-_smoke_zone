package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.annotation.MultipartConfig;

import command.zone.ZoneApiSync;
import command.zone.ZoneCsvLoad;
import command.zone.ZoneFav;
import command.zone.ZoneHome;
import command.zone.ZoneList;
import command.zone.ZoneStatus;
import command.zone.ZoneUpdate;
import command.zone.ZoneView;
import common.CommonExecute;
/**
 * Servlet implementation class Zone
 */
@WebServlet("/Zone")
@MultipartConfig(maxFileSize = 1024 * 1024 * 20)   // 파일 최대 20MB
public class Zone extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		String gubun = request.getParameter("t_gubun");
		if (gubun == null || gubun.equals("")) {
			gubun = "list";
		}
		String viewPage = "";

		request.setAttribute("board_gubun", gubun);

		if (gubun.equals("home")) {
			CommonExecute zone = new ZoneHome();
			zone.execute(request);
			viewPage = "Index";
		} else if (gubun.equals("list")) {
			CommonExecute zone = new ZoneList();
			zone.execute(request);
			viewPage = "zone/zone_list.jsp";
		} else if (gubun.equals("apiSync")) {
			CommonExecute zone = new ZoneApiSync();
			zone.execute(request);
			viewPage = "common_alert.jsp";
		} else if (gubun.equals("csvLoad")) {
			CommonExecute zone = new ZoneCsvLoad();
			zone.execute(request);
			viewPage = "common_alert.jsp";
		} else if (gubun.equals("favToggle")) {
			CommonExecute zone = new ZoneFav();
			zone.execute(request);
			viewPage = "common_result.jsp";
		} else if (gubun.equals("view")) {
			CommonExecute zone = new ZoneView();
			zone.execute(request);
			viewPage = "zone/zone_view.jsp";
		} else if (gubun.equals("updateForm")) {
			CommonExecute zone = new ZoneView();  
			zone.execute(request);
			viewPage = "zone/zone_update.jsp";
		} else if (gubun.equals("update")) {
			CommonExecute zone = new ZoneUpdate();
			zone.execute(request);
			viewPage = "common_alert.jsp";
		} else if (gubun.equals("status")) {
			CommonExecute zone = new ZoneStatus();
			zone.execute(request);
			viewPage = "common_alert.jsp";
		}

		RequestDispatcher rd = request.getRequestDispatcher(viewPage);
		rd.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}
