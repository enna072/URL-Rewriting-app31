package com.durgasoft.servlet;

import jakarta.servlet.http.HttpServlet;
import java.io.IOException;
import java.io.PrintWriter;
import com.durgasoft.service.*;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/deposit")
public class DepositServlet extends HttpServlet implements Servlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		try {
			int depAmt=Integer.parseInt(request.getParameter("depAmt"));
			String depName=request.getParameter("depName");
			
			
			//get the data from HttpSession object
			HttpSession httpSession =request.getSession();
			String accNo=(String)httpSession.getAttribute("accNo");
			String accHolderName=(String)httpSession.getAttribute("accHolderName");
			String accType=(String)httpSession.getAttribute("accType");
			String accBranch=(String)httpSession.getAttribute("accBranch");
			
			//Store the data in the Database
			TransactionService txService=new TransactionService();
			int totalAmount=txService.deposit(accNo, depAmt);
			
			
			out.println(String.format("""
					<html>
					<body>
					<h1 style='color:red' align='center'> Durga Bankign Service</h1>
					<h2 style='color:blue' align='center'>Deposit form</h2>
					<table border='1' align='center'>
						<tr><th>Account Number</th><td>%s</td></tr>
						<tr><th>Account Holder Name</th><td>%s</td></tr>
						<tr><th>Account Type</th><td>%s</td></tr>
						<tr><th>Account Branch</th><td>%s</td></tr>
						<tr><th>Transaction type</th><td>Deposit</td></tr>
						<tr><th>Deposit Ammount</th><td>%d</td></tr>
						<tr><th>Depositor Name</th><td>%s</td></tr>
						<tr><th>Total amount</th><td>%d</td></tr>
						<tr><th>Transaction Status</th><td>Success</td></tr>
					</table>
					</body>
					</html>
					""",accNo,accHolderName,accType,accBranch,depAmt,depName,totalAmount));
			
			
			
			
		}catch(Exception e) {
				e.printStackTrace();
		}
	}

}
