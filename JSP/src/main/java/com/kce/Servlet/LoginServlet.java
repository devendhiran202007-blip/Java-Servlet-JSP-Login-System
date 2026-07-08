package com.kce.Servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 String user=request.getParameter("username");
		 String pass=request.getParameter("password");
		 if(user.equalsIgnoreCase("administrator@kce.ac.in")) {
//			 RequestDispatcher rd=request.getRequestDispatcher("AdminServlet");
//			 rd.forward(request, response);
 
			 
			 RequestDispatcher rd=request.getRequestDispatcher("Admin.jsp");
			 rd.forward(request, response);
			 
		 }
		 else {
//			 HttpSession session=request.getSession();
//			 String userdata[]=user.split("@");
//			 session.setAttribute("user:", userdata[0]);
//			 RequestDispatcher rd=request.getRequestDispatcher("UserServlet");
//			 rd.forward(request, response);
			   
			 
//			 String userdata[] = user.split("@");
//			 Cookie c = new Cookie("user", userdata[0]);
//			 response.addCookie(c);
//			 response.sendRedirect("UserServlet");
			 
			String userName=user.split("@")[0];
			request.setAttribute("user",userName);
			RequestDispatcher rd=request.getRequestDispatcher("User.jsp");
			rd.forward(request, response);
			
		 }
		
	}

}
