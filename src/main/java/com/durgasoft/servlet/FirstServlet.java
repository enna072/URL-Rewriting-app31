package com.durgasoft.servlet;

import jakarta.servlet.http.HttpServlet;
import java.io.IOException;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import jakarta.servlet.http.HttpSession;
/**
 * Servlet implementation class FirstServlet
 */
@WebServlet("/first")
public class FirstServlet extends HttpServlet implements Servlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		// get the data from the request object
		String accNo=request.getParameter("accNo");
		String accHolderName=request.getParameter("accHolderName");
		
		//get the HttpSession object
		HttpSession httpSession=request.getSession();
		//store the data in the HttpSession object
		httpSession.setAttribute("accNo",accNo);
		httpSession.setAttribute("accHolderName", accHolderName);
		
	
		out.println("<html>");
		out.println("<body>");
		out.println("<h1 style='color:red' align='center'>Durga banking service<h1>");
		out.println("<h2 style='color:blue' align='center'>Deposite form continuation</h2>");
		out.println("<form method='post' action='"+response.encodeURL("./second")+"'>");//or "<form method='post' action='./second;"+httpSession.getID()+"'>"
		out.println("<table align='center'>");
		out.println("<tr><th>Account Type:</th><td><input type='text' name='accType'></td></tr>");
		out.println("<tr><th>Account Branch:</th><td><input type='text' name='accBranch'></td></tr>");
		out.println("<tr><td><input type='submit' value='Next'></td></tr>");
		out.println("</table></form></body></html>");
		
		
	}

}
