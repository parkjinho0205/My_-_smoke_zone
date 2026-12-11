package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import command.review.ReviewDelete;
import command.review.ReviewList;
import command.review.ReviewUpdate;
import command.review.ReviewView;
import command.review.ReviewWrite;
import command.review.ReviewWriteForm;
import common.CommonExecute;

/**
 * Servlet implementation class Review
 */
@WebServlet("/Review")
public class Review extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Review() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		String gubun = request.getParameter("t_gubun");
		String viewPage = "";
		request.setAttribute("board_gubun", "Review");
		if(gubun == null || gubun.equals("")) {
			gubun = "list";
		}
		
		if(gubun.equals("list")) {
			CommonExecute review = new ReviewList();
			review.execute(request);
			viewPage = "board/review/review_list.jsp";
		} else if(gubun.equals("writeForm")) {
			CommonExecute review = new ReviewWriteForm();
			review.execute(request);
			viewPage = "board/review/review_write.jsp";
		} else if(gubun.equals("writeSave")) {
			CommonExecute review = new ReviewWrite();
			review.execute(request);
			viewPage = "common_alert.jsp";
		} else if (gubun.equals("view")) {
			CommonExecute review = new ReviewView();
			review.execute(request);
			viewPage = "board/review/review_view.jsp";
		} else if (gubun.equals("updateForm")) {
			CommonExecute review = new ReviewView();
			review.execute(request);
			viewPage = "board/review/review_update.jsp";
		} else if(gubun.equals("update")) {
			CommonExecute review = new ReviewUpdate();
			review.execute(request);
			viewPage = "common_alert.jsp";
		} else if(gubun.equals("delete")) {
			CommonExecute review = new ReviewDelete();
			review.execute(request);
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
