package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import command.report.ReportDelete;
import command.report.ReportList;
import command.report.ReportStatus;
import command.report.ReportUpdate;
import command.report.ReportView;
import command.report.ReportWrite;
import common.CommonExecute;

/**
 * Servlet implementation class Report
 */
@WebServlet("/Report")
public class Report extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Report() {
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
		
		request.setAttribute("board_gubun", "Report");
		String viewPage = "";
		
		if(gubun.equals("list")) {
			CommonExecute rep = new ReportList();
			rep.execute(request);
			viewPage = "board/report/report_list.jsp";
		} else if (gubun.equals("writeForm")) {
			viewPage = "board/report/report_write.jsp";
		} else if (gubun.equals("writeSave")) {
			CommonExecute rep = new ReportWrite();
			rep.execute(request);
			viewPage = "common_alert.jsp";
		} else if (gubun.equals("view")) {
			CommonExecute rep = new ReportView();
			rep.execute(request);
			viewPage = "board/report/report_view.jsp";
		} else if (gubun.equals("reportStatus")) {
			CommonExecute rep = new ReportStatus();
			rep.execute(request);
			viewPage = "common_alert.jsp";
		} else if (gubun.equals("updateForm")) {
			CommonExecute rep = new ReportView();
			rep.execute(request);
			viewPage = "board/report/report_update.jsp";
		} else if(gubun.equals("update")) {
			CommonExecute rep = new ReportUpdate();
			rep.execute(request);
			viewPage = "common_alert.jsp";
		} else if (gubun.equals("delete")) {
			CommonExecute rep = new ReportDelete();
			rep.execute(request);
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
