package mail;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class MailTest
 */
@WebServlet("/MailTest")
public class MailTest extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public MailTest() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
 		String fromUserEmail = "wingh12345654321@gmail.com";
		String fromUserPassword = "axzo quau ybhk tblw";

		SendMail sm = new SendMail(fromUserEmail, fromUserPassword);
		String toUserEmail ="zoo205@naver.com";
		String mailTitle ="임시 비밀번호를 발송합니다.";
		String mailContent ="새로운 비밀번호는 1234 입니다.";

		boolean tf = sm.sendPassword(toUserEmail, mailTitle, mailContent);
		System.out.println(" mail 성공여부 :"+tf);

		request.setAttribute("t_msg", tf);
		request.setAttribute("t_url", "Index");
		RequestDispatcher rd = request.getRequestDispatcher("common_alert.jsp");
		rd.forward(request, response);
	}


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
