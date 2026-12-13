package com.institution;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
    public LoginServlet() {
        //super();
  
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {

		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		//doGet(request, response);
		
		//get username and password
				String username = request.getParameter("username");
				String password = request.getParameter("password");
				
				//Validate Credentials
				if("Kim Chaeyoung".equals(username) && "Chae@1102".equals(password)){
					response.sendRedirect("WelcomeServlet");
				}else {
					response.setContentType("text/html");
					
					PrintWriter out = response.getWriter();
			        out.println("<h2>Invalid Username or Password</h2>");
		            out.println("<a href='Login.html'>Try Again</a>");
				}
	}

}
