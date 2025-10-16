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

@WebServlet("/second")
public class SecondServlet extends HttpServlet implements Servlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		//get the parameter form request object
		String accType=request.getParameter("accType");
		String accBranch=request.getParameter("accBranch");
		
		//now get the HttpSession object
		HttpSession httpSession=request.getSession();
		//now add the data to the httpSession
		httpSession.setAttribute("accType", accType);
		httpSession.setAttribute("accBranch", accBranch);
		
		out.println("<html>");
		out.println("<body>");
		out.println("<h1 style='color:red' align='center'>Durga banking service<h1>");
		out.println("<h2 style='color:blue' align='center'>Deposite form continuation</h2>");
		out.println("<form method='post' action='"+response.encodeURL("./deposit")+"'>");//or "<form method='post' action='./second;"+httpSession.getID()+"'>"
		out.println("<table align='center'>");
		out.println("<tr><th>Deposit Ammount</th><td><input type='text' name='depAmt'></td></tr>");
		out.println("<tr><th>Depositor Name</th><td><input type='text' name='depName'></td></tr>");
		out.println("<tr><td><input type='submit' value='Deposit'></td></tr>");
		out.println("</table></form></body></html>");
	}

}
