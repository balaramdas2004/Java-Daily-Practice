package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class JdbcApp5 
{

	static String driver = "oracle.jdbc.OracleDriver";
	static String dburl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String dbuname = "batch60";
	static String dbpwd = "123";
	
	String sqlQuery1 =" select * from employee";
	String sqlQuery2 =" select eid, efname, esal from employee";
	
	static Scanner sc = new Scanner(System.in);
	
	
	public Connection getCon()
	{
		Connection con = null;
		
		try
		{
			Class.forName(driver);
			con = DriverManager.getConnection(dburl,dbuname,dbpwd);
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
	
	void meth1()
	{
		System.out.println("Printing ResultSet types & Mode");
		System.out.println(ResultSet.TYPE_FORWARD_ONLY);
		System.out.println(ResultSet.TYPE_SCROLL_INSENSITIVE);
		System.out.println(ResultSet.TYPE_SCROLL_SENSITIVE);
		
		System.out.println(ResultSet.CONCUR_READ_ONLY);
		System.out.println(ResultSet.CONCUR_UPDATABLE);//108
		
	}
	
	void meth2()
	{
		System.out.println("Implementing Scrollable ResultSet on Statement ====> ReadOnly\n");
		
		Connection con = getCon();
		
		try
		{
			//Statement stm =con.createStatement(1004,1007);
			
			Statement stm = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			ResultSet rs =stm.executeQuery(sqlQuery1);
			rs.afterLast();// move the cursor to the after last row
			
			while(rs.previous())
			{
				System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getString(5));
			}
			System.out.println("........................");
			
			while(rs.next())
			{
				System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getString(5));
				
			}
			System.out.println("........................");
			
			rs.absolute(-5);
			
			System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getString(5));
			
			System.out.println("........................");
			
			rs.relative(3);
						
			System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getString(5));
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	
	void meth3()
	{
		System.out.println("Implementing Scrollable ResultSet on Statement ====> Updatable\n");
		
		Connection con = getCon();
		
		try
		{
			Statement stm =con.createStatement(1004,1008);
			
			ResultSet rs =stm.executeQuery(sqlQuery2);
			
			IO.println("Enter the id u want to update:");
			String uEid = sc.nextLine();
			
			while(rs.next())
			{
				if(uEid.equals(rs.getString(1)))
				{
					System.out.println("inside the if blook");
					IO.println("Enter the update salary:");
					int uSal= Integer.parseInt(sc.nextLine());
					rs.updateInt(3, uSal);
					rs.updateRow();
					IO.println("Data is Updated!!");
					System.out.println("Do you want to View the [Y/N]");
					
					char choice = sc.nextLine().charAt(0);
					
					switch(choice)
					{
					
						case 'Y', 'y' ->
						{
							//rs.absolute(2);
							System.out.println(rs.getString(2)+"===>"+rs.getInt(3));
						}
						
						case 'N','n' ->
						{
							IO.println("Thank you");
						}
						default ->
						{
							IO.println("Invalid choice");
						}
					}
				}
				
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
	public static void main(String []args)
	{
		JdbcApp5 obj = new JdbcApp5();
		obj.meth1();
		obj.meth2();
		obj.meth3();
	}
	
}
