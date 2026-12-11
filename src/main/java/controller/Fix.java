package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import command.fix.FixDelete;
import command.fix.FixList;
import command.fix.FixSave;
import command.fix.FixStatus;
import command.fix.FixView;
import command.fix.FixWriteForm;
import common.CommonExecute;

/**
 * Servlet implementation class Fix
 */
@WebServlet("/Fix")
public class Fix extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Fix() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		String gubun = request.getParameter("t_gubun");
		if (gubun == null || gubun.equals("")) {
			gubun = "list";
		}
		request.setAttribute("board_gubun", "Fix");
		String viewPage = "";
		
		if(gubun.equals("list")) {
			CommonExecute fix = new FixList();
			fix.execute(request);
			viewPage = "board/fix/fix_list.jsp";
		} else if (gubun.equals("writeForm")) {
			CommonExecute fix = new FixWriteForm();
			fix.execute(request);
			viewPage = "board/fix/fix_write.jsp";
		} else if (gubun.equals("writeSave")) {
			CommonExecute fix = new FixSave();
			fix.execute(request);
			viewPage = "common_alert.jsp";
		} else if (gubun.equals("view")) {
			CommonExecute fix = new FixView();
			fix.execute(request);
			viewPage = "board/fix/fix_view.jsp";

		} else if (gubun.equals("status")) {
			CommonExecute fix = new FixStatus();
			fix.execute(request);
			viewPage = "common_alert.jsp";

		} else if (gubun.equals("delete")) {
			CommonExecute fix = new FixDelete();
			fix.execute(request);
			viewPage = "common_alert.jsp";
		}
		
		RequestDispatcher rd = request.getRequestDispatcher(viewPage);
		rd.forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
