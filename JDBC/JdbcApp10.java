package com.pack1;

import java.sql.Connection;

public class JdbcApp10 
{

	static String driver = "oracle.jdbc.OracleDriver";
	static String dburl ="jdbc:oracle:thin:@localhost:1521:FREE";
	static String dbuname="batch60";
	static String pwd ="123";
	
	void meth1()
	{
		IO.println("Initializing the Connection pool");
		
		ConnectionPool cp = new ConnectionPool(driver, dburl,dbuname, pwd);
		
		cp.con_Initialization();
		
		IO.println("----------user1---------");
		Connection con1= cp.con_Acquisition();
		IO.println("After Asssigning Connection Object to user 1 :"+cp.v.size());
		
		IO.println("----------user2---------");
		Connection con2= cp.con_Acquisition();
		IO.println("After Asssigning Connection Object to user 2 :"+cp.v.size());
		
		IO.println("----------user3---------");
		Connection con3= cp.con_Acquisition();
		IO.println("After Asssigning Connection Object to user 3 :"+cp.v.size());
		
		cp.con_return(con1);
		cp.con_return(con2);
		cp.con_return(con3);
	}
		
	
	public static void main(String[] args) 
	{
		JdbcApp10 obj = new JdbcApp10();
		obj.meth1();

	}

}
