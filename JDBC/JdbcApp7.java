package com.pack1;


import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;
import java.util.Scanner;

public class JdbcApp7 
{

	static String driver="oracle.jdbc.OracleDriver";
	static String dburl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String dbuname = "batch60";
	static String dbpwd =" 123";
	
	Scanner sc = new Scanner(System.in);
	
	void meth1()
	{
		IO.println("Implementing CallableStatement");
		try
		{
			Class.forName(driver);
			Connection con = DriverManager.getConnection(dburl, dbuname, dbpwd);
			CallableStatement cstm= con.prepareCall("{call insertEmpData(?,?,?,?,?)}");
			
			IO.println("Enter eid:");
			String eId = sc.nextLine();
			IO.println("Enter eName:");
			String eName = sc.nextLine();
			
			IO.println("Enter eDesg:");
			String eDesg = sc.nextLine();
			IO.println("Enter eBsal:");
			int eBsal = Integer.parseInt(sc.nextLine());
			float eTsal = (float) (eBsal+(eBsal*0.35)+(eBsal*0.10));
			
			cstm.setString(1,eId);
			cstm.setString(2,eName);
			cstm.setString(3,eDesg);
			cstm.setInt(4,eBsal);
			cstm.setFloat(5,eTsal);
			
			boolean flag = cstm.execute();
			IO.println("Flag===>"+flag+"( "+cstm.getUpdateCount()+")");
			IO.println("Data inserted!!");
			
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	
	
	
	void meth2()
	{
		IO.println("Implementing the mathod 2");
		try
		{
			Class.forName(driver);
			Connection con = DriverManager.getConnection(dburl,dbuname,dbpwd);
			CallableStatement cstm = con.prepareCall("{call retriveEmpData(?,?,?,?,?)}");
			IO.println("Enter the eid:");
			String eid = sc.nextLine();
			
			cstm.setString(1, eid);
			cstm.registerOutParameter(2, Types.VARCHAR);
			cstm.registerOutParameter(3, Types.VARCHAR);
			cstm.registerOutParameter(4, Types.NUMERIC);
			cstm.registerOutParameter(5, Types.FLOAT);
			
			cstm.execute();
			IO.println("------------Employee data-----------");
			
			IO.println("Employee eId:"+eid);
			IO.println("Employee name:"+cstm.getString(2));
			IO.println("Employee Degignation:"+cstm.getString(3));
			IO.println("Employee Basic sal:"+cstm.getInt(4));
			IO.println("Employee Totalsal:"+cstm.getFloat(5));
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	void meth3()
	{
		IO.println("Implementing the Callable Statement using Function");
		
		try
		{
			Class.forName(driver);
			Connection con = DriverManager.getConnection(dburl,dbuname,dbpwd);
			CallableStatement cstm = con.prepareCall("{call ?:=retriveTsal(?)}");
			
			IO.println("Enter the eid:");
			String eid = sc.nextLine();
			
			cstm.setString(2, eid);
			cstm.registerOutParameter(1, Types.FLOAT);
			cstm.execute();
			
			IO.println("------data----------");
			
			IO.println("Employee "+ eid+ " and salary is:"+cstm.getFloat(1));
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) 
	{
		JdbcApp7 obj = new JdbcApp7();
		//obj.meth1();
		//obj.meth2();
		obj.meth3();
	}

}
