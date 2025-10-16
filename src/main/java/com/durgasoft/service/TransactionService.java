package com.durgasoft.service;
import java.sql.*;
public class TransactionService {
	Connection con;
	Statement st;
	public TransactionService() {
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","System","15240");
			st=con.createStatement();
			
		}catch(Exception e) {
			
		}
	}
	public int deposit(String accNo,int depAmt) {
		int totalAmt=0;
		try {
			st.executeUpdate("update account set BALANCE=BALANCE+"+depAmt+" where ACCNO='"+accNo+"'");
			//now get the total balance for the accNo
			ResultSet rs=st.executeQuery("select BALANCE from account where ACCNO='"+accNo+"'");
			rs.next();
			totalAmt=rs.getInt("BALANCE");
		}catch(Exception e) {
			
		}
		return totalAmt;
	}
}
/*
 create table account(
 	ACCNO varchar2(10) Primary Key,
 	BALANCE number(7)	
 );
 
 
 insert into account values('abc123',20000);
 commit;
 select * from account;
*/