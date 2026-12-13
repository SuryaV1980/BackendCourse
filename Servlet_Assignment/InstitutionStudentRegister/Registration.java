package com.Institution;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class Registration
 */
@WebServlet("/Registration")
public class Registration extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Registration() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		

        // Step 1: Retrieve form values

        String studentName =
                request.getParameter("studentName");

        String email =
                request.getParameter("email");

        String phone =
                request.getParameter("phone");

        String course =
                request.getParameter("course");


        // Step 2: Set response content type

        response.setContentType("text/html");


        // Step 3: Get PrintWriter object

        PrintWriter out = response.getWriter();
        // Step 4: Display student details

        out.println("<html>");
        out.println("<body>");

        out.println("<h2>Registration Successful!</h2>");

        out.println("<h3>Student Details</h3>");

        out.println("<p>Name: " + studentName + "</p>");

        out.println("<p>Email: " + email + "</p>");

        out.println("<p>Phone: " + phone + "</p>");

        out.println("<p>Course: " + course + "</p>");

        out.println("</body>");
        out.println("</html>");
	}

}
