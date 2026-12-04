package com.pack1;

import java.sql.SQLException;
import java.util.Scanner;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

public class JdbcApp6 
{
	static String driver = "oracle.jdbc.OracleDriver";
	static String dburl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String dbuname = "batch60";
	static String dbpwd = "123";
	Scanner sc = new Scanner(System.in);
	
	void meth1()
	{
		System.out.println("Implementing the JdbcRowSet");
		
		try
		{
			RowSetFactory rsf = RowSetProvider.newFactory();
			JdbcRowSet jrs = rsf.createJdbcRowSet();
			jrs.setUrl(dburl);
			jrs.setUsername(dbuname);
			jrs.setPassword(dbpwd);
			jrs.setCommand("select * from employee");
			jrs.execute();
			
			jrs.afterLast();
			while(jrs.previous())
			{
				IO.println(jrs.getString(1)+" "+ jrs.getString(2)+" "+jrs.getString(3)+" "+jrs.getInt(4)+" "+jrs.getString(5));
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
			
		}
	}
	
	void meth2()
	{
		IO.println("Implementing  CachedRowSet");
		
		try 
		{
			RowSetFactory rsf= RowSetProvider.newFactory();
			CachedRowSet crs = rsf.createCachedRowSet();
			crs.setUrl(dburl);
			crs.setUsername(dbuname);
			crs.setPassword(dbpwd);
			crs.setCommand("select eid , efname , esal from employee");
			crs.execute();
			
			IO.println("Enter the eid to update: ");
			String eid = sc.nextLine();
			
			IO.println("Enter the salary u want to update:");
			int salary = Integer.parseInt(sc.nextLine());
			
			int count =1;
			while(crs.next())
			{
				IO.println(count);
				if(eid.equals(crs.getString(1)))
				{
					crs.updateInt("esal" , salary);
					crs.updateRow();
					
					IO.println("Data updated!!");
					break;
				}
				count ++;
			
			}
			crs.acceptChanges();
			System.out.println("Do you want to view the updated data? [Y/N]");
			
			char choice = sc.nextLine().charAt(0);
			
			switch(choice)
			{
				case 'Y','y' ->
				{
					crs.absolute(count);
					IO.println(crs.getString(1)+" "+crs.getString(2)+" "+crs.getInt(3));
				}
				case 'N' ,'n' ->
				{
					IO.println("Thank you");
					System.exit(0);
				}
				default ->
				{
					IO.println("Invalid Choice");
				}
				
			}
			
		}
		
		catch (SQLException e) 
		{ 
			e.printStackTrace();
		}
	}
			
	
	public static void main(String[] args) 
	{
		JdbcApp6 obj = new JdbcApp6();
		//obj.meth1();
		obj.meth2();
	}

}
