package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import command.member.MemberFindPw;
import command.member.MemberID;
import command.member.MemberIdCheck;
import command.member.MemberLeave;
import command.member.MemberLogin;
import command.member.MemberLogout;
import command.member.MemberMypage;
import command.member.MemberPwUpdate;
import command.member.MemberResetPw;
import command.member.MemberSave;
import command.member.MemberUpdate;
import common.CommonExecute;

/**
 * Servlet implementation class Member
 */
@WebServlet("/Member")
public class Member extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Member() {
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
			gubun = "login";
		}
		String viewPage = "";

		request.setAttribute("board_gubun", gubun);

		if (gubun.equals("login")) {
			viewPage = "member/member_login.jsp";
		} else if (gubun.equals("join")) {
			viewPage = "member/member_join.jsp";
		} else if (gubun.equals("memberSave")) {
			CommonExecute mem = new MemberSave();
			mem.execute(request);
			viewPage = "common_alert.jsp";
		} else if (gubun.equals("memberLogin")) {
			CommonExecute mem = new MemberLogin();
			mem.execute(request);
			viewPage = "common_alert.jsp";
		} else if (gubun.equals("mypage")) {
			CommonExecute mem = new MemberMypage();
			mem.execute(request);
			viewPage = "member/member_mypage.jsp";
		} else if(gubun.equals("logout")) {
			CommonExecute mem = new MemberLogout();
			mem.execute(request);
			viewPage = "common_alert.jsp";
		} else if(gubun.equals("find")) {
			viewPage = "member/member_find.jsp";
		} else if(gubun.equals("findId")) {
			CommonExecute mem = new MemberID();
			mem.execute(request);
			viewPage = "common_alert.jsp";
		} else if (gubun.equals("findPw")) {
			CommonExecute mem = new MemberFindPw();
			mem.execute(request);
			if ("Y".equals(request.getAttribute("t_found"))) viewPage = "member/member_pw_reset.jsp";
			else viewPage = "common_alert.jsp";
		} else if(gubun.equals("pwReset")) {
			CommonExecute mem = new MemberResetPw();
			mem.execute(request);
			viewPage = "common_alert.jsp";
		} else if (gubun.equals("idCheck")) {
			CommonExecute mem = new MemberIdCheck();
			mem.execute(request);
			viewPage = "common_result.jsp";
		} else if (gubun.equals("infoUpdate")) {
			CommonExecute mem = new MemberUpdate();
			mem.execute(request);
			viewPage = "common_alert.jsp";
		} else if (gubun.equals("pwUpdate")) {
			CommonExecute mem = new MemberPwUpdate();
			mem.execute(request);
			viewPage = "common_alert.jsp";
		} else if (gubun.equals("leave")) {
			CommonExecute mem = new MemberLeave();
			mem.execute(request);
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
