package in.safarsaathi.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;


import in.safarsaathi.dao.SignUpDao;
import in.safarsaathi.pojo.SignUpPojo;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class SignUpServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter pw=resp.getWriter();
		
		String name=req.getParameter("name");
	    String age=req.getParameter("age");
        String city=req.getParameter("city");
	    String email=req.getParameter("email");
	    String password=req.getParameter("password");
	    
	    SignUpPojo user=new SignUpPojo();
		user.setName(name);
		user.setAge(age);
		user.setCity(city);
		user.setEmail(email);
		user.setPassword(password);
		
		 RequestDispatcher rd=req.getRequestDispatcher("html/response_handling.html"); 
		 
		 try {
		    boolean ans=SignUpDao.addUsers(user);	
		    if(ans==true) {
		    	
		    	pw.println("<title>Registration Sucessful!</title>");
		    	pw.println("<div class='wrapper'>");
		    	pw.println("<div class='container'>");
		    	pw.println("<h1 class='green'>Registration sucessful</h1>");
		    	pw.println("<p>Thanku for deciding to Connect with us ❤️</p>");
		    	pw.println("<p>Now You can Login</p>");
		    	pw.println("<a href='html/Login.html' class='btn'>Go to Home</a>");
		    	pw.println("</div></div>");
		   }
		   
		    else {
		    	pw.println("<title>Sign Up!</title>");
		    	pw.println("<div class='wrapper'>");
		    	pw.println("<div class='container'>");
		    	pw.println("<h1 class='red'>This email is already exist!</h1>");
		    	pw.println("<p>Please try another email</p>");
		    	pw.println("<p>If problem persists,contact support.</p>");
		    	pw.println("<a href='html/Login.html' class='btn'>Login</a>");
		    	pw.println("</div></div>");
		    }
		    }catch(SQLException ex){
		    	pw.println("<title>Server error</title>");
		    	pw.println("<div class='wrapper'>");
		    	pw.println("<div class='container'>");
		    	pw.println("<h1 class='red'>Server error</h1>");
		    	pw.println("<p>"+ex.getMessage()+"</p>");
	
		    	pw.println("<a href='html/SignUp.html' class='btn'>Try again!</a>");
		    	pw.println("</div></div>");
		    }
		
		 finally {
			 pw.flush();
			 rd.include(req, resp);
		 }
	    
	}

}
