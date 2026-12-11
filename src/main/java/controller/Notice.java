package controller;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Notice")
public class Notice extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		String gubun = request.getParameter("t_gubun");
		if (gubun == null || gubun.equals("")) gubun = "list";
		request.setAttribute("board_gubun", gubun);

		String viewPage = "";

		// ===== Notice =====
		if (gubun.equals("list")) {
			viewPage = "notice/notice_list.jsp";
		} else if (gubun.equals("view")) {
			viewPage = "notice/notice_view.jsp";
		} else if (gubun.equals("writeForm")) {
			viewPage = "notice/notice_write.jsp";
		} else if (gubun.equals("updateForm")) {
			viewPage = "notice/notice_update.jsp";


		} else {
			viewPage = "notice/notice_list.jsp";
		}

		RequestDispatcher rd = request.getRequestDispatcher(viewPage);
		rd.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}