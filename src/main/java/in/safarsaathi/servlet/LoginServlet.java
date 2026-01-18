package in.safarsaathi.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import in.safarsaathi.dao.SignUpDao;
import in.safarsaathi.pojo.SignUpPojo;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter pw = resp.getWriter();

		String emailId = req.getParameter("email");
		String password = req.getParameter("password");

		try {
			SignUpPojo pojo = SignUpDao.getUserByEmailId(emailId);

			if (pojo != null && password.equals(pojo.getPassword())) {
					System.out.println("login success...");
					resp.sendRedirect("html/index.html");
			} else {
				RequestDispatcher rd = req.getRequestDispatcher("html/response_handling.html");
				System.out.println("Invalid password");
				pw.println("<title>Login denied!</title>");
				pw.println("<div class='wrapper'>");
				pw.println("<div class='container'>");
				pw.println("<h1 class='red'>login  Failed!</h1>");
				pw.println("<p>Invaild username and password</p>");
				pw.println("<a href='html/Login.html' class='btn'>Try again!</a>");
				pw.println("</div></div>");
				rd.include(req, resp);
			}
		}catch(SQLException ex) {
			ex.printStackTrace();
		}
	}

}
