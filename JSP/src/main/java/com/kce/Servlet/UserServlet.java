package com.kce.Servlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UserServlet")
public class UserServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
//		HttpSession session=request.getSession();
//		String user=(String) session.getAttribute("user");
//		response.setContentType("text/html");
//		PrintWriter out=response.getWriter();
//		out.println("<html>");
//        out.println("<body>");
//        out.println("<b>Welcome to User Page</b>");
//        out.println("</body>");
//        out.println("</html>");
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String user = "Guest";
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("user".equals(cookie.getName())) {
                    user = cookie.getValue();
                    break;
                }
            }
        }
        out.println("<html>");
        out.println("<body>");
        out.println("<h2>Welcome " + user + "</h2>");
        out.println("</body>");
        out.println("</html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}