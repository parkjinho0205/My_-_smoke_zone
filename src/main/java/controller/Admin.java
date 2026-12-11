package controller;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import command.admin.AdminMain;
import common.CommonExecute;

@WebServlet("/Admin")
public class Admin extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		String gubun = request.getParameter("t_gubun");
		if (gubun == null || gubun.equals("")) gubun = "main";
		request.setAttribute("board_gubun", gubun);

		String viewPage = "";

		if (!"top".equals(request.getSession().getAttribute("sessionLevel"))) {
			request.setAttribute("t_msg", "관리자만 이용할 수 있습니다.");
			request.setAttribute("t_icon", "warning");
			request.setAttribute("t_url", "");
			viewPage = "common_alert.jsp";

		} else if (gubun.equals("main")) {
			CommonExecute admin = new AdminMain();
			admin.execute(request);
			viewPage = "admin/admin_main.jsp";
		}

		RequestDispatcher rd = request.getRequestDispatcher(viewPage);
		rd.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}