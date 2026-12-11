package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import command.cmt.CmtWrite;
import command.free.FreeList;
import command.free.FreeView;
import command.free.FreeWrite;
import common.CommonExecute;

/**
 * Servlet implementation class Free
 */
@WebServlet("/Free")
public class Free extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Free() {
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
		request.setAttribute("board_gubun", "Free");
		String viewPage = "";
		
		if(gubun.equals("list")) {
			CommonExecute free = new FreeList();
			free.execute(request);
			viewPage = "board/free/free_list.jsp";
		} else if (gubun.equals("writeform")) {
			viewPage = "board/free/free_write.jsp";
		} else if (gubun.equals("writeSave")) {
			CommonExecute free = new FreeWrite();
			free.execute(request);
			viewPage = "common_alert.jsp";
		} else if (gubun.equals("view")) {
			CommonExecute free = new FreeView();
			free.execute(request);
			viewPage="board/free/free_view.jsp";
		} else if(gubun.equals("cmtWrite")) {
			CommonExecute free = new CmtWrite();
			free.execute(request);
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
