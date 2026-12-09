package com.lab1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Jdbc_taskday2_task1 
{

	static String driver="oracle.jdbc.OracleDriver";
	static String dburl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String dbuname = "batch60";
	static String dbpwd =" 123";
	
	Scanner sc = new Scanner (System.in);
	
	Connection getCon()
	{
		Connection con = null;
		
		try
		{
			Class.forName(driver);
			con = DriverManager.getConnection(dburl, dbuname, dbpwd);
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
	
	public void meth1()
	{
		IO.println("Welcome to the Portal");
		
		Connection con = getCon();
		
		IO.println("1. Register");
		IO.println("2. Login");
		
		IO.println("Enter your choice:");
		int choice = Integer.parseInt(sc.nextLine());
		
		switch(choice)
		{
		
			case 1 ->
			{
				IO.println("Welcome to register portal:");
				
				try 
				{
					Statement stm = con.createStatement();
					
					IO.println("Enter eId:");
					String eId = sc.nextLine();
					
					IO.println("Enter eName:");
					String eName = sc.nextLine();
					
					IO.println("Enter eSal:");
					double eSal =Double.parseDouble(sc.nextLine());
					
					IO.println("Enter eFname:");
					String eFname = sc.nextLine();
					
					IO.println("Enter eLname:");
					String eLname = sc.nextLine();
					
					IO.println("Enter eMail:");
					String eMail = sc.nextLine();
					
					IO.println("Enter ePhno:");
					long ePhno =Long.parseLong(sc.nextLine());
					
					int rowCount = stm.executeUpdate("INSERT INTO EMPLOYEE_DATA VALUES('"+eId+"', '"+eName+"', "+eSal+", '"+eFname+"', '"+eLname+"', '"+eMail+"',"+ePhno+")");
					
					if(rowCount ==1)
					{
						IO.println("Registration Successfull!!");
					}
					else
					{
						IO.println("Registration Failed!!");
					}
				} 
				catch (SQLException e) 
				{
					e.printStackTrace();
				}
				
		
			}
			
			
			case 2 ->
			{
				IO.println("Welcome to the login portal");
				
				try
				{
					Statement stm = con.createStatement();
					
					IO.println("Enter eId:");
					String eId = sc.nextLine();
					
					IO.println("Enter eName:");
					String eName = sc.nextLine();
					
					ResultSet rs =stm.executeQuery("SELECT * FROM EMPLOYEE_DATA WHERE ID ='"+eId+"' AND NAME = '"+eName+"' ");
					
					if(rs.next())
					{
						IO.println("Login Successfull!!");
						
						while(true)
						{
							System.out.println("1)Show all employees");
							System.out.println("2)Update Email and phNo based on ID");
							System.out.println("3)Delete employee salary");
							System.out.println("4)Incresing 10% salary");
							
							IO.println("Enter your choice :");
							int choice2 = Integer.parseInt(sc.nextLine());	
							switch(choice2)
							{
								case 1 ->
								{
									System.out.println("Show all employees");
									ResultSet rs1 = stm.executeQuery("SELECT * FROM EMPLOYEE_DATA");
									while(rs1.next())
									{
										IO.println(rs1.getString("ID")+" "+rs1.getString("SALARY")+" "+rs1.getString("FNAME")+" "+rs1.getString("LNAME")+" "+rs1.getString("MAILID")+" "+rs1.getLong("PHNO"));
									}
									
								}
								
								case 2 ->
								{
									System.out.println("Update Email and phNo based on ID");
									IO.println("Enter the Eid:");
									String eid = sc.nextLine();
									IO.println("Enter the Updated email:");
									String email = sc.nextLine();
									IO.println("Enter the updaed phno:");
									long phno = Long.parseLong(sc.nextLine());
									int rowCount = stm.executeUpdate("UPDATE EMPLOYEE_DATA SET MAILID = '"+email+"', PHNO ="+phno+" WHERE ID ='"+eid+"'");
									
									if(rowCount ==1)
									{
										IO.println("Record Updated !!");
									}
									else
									{
										IO.println("Record Not Updated !!");
									}
								}
								
								case 3 ->
								{
									IO.println("Delete employee salary");
									IO.println("Enter eId:");
									String Id = sc.nextLine();
									int rowCount = stm.executeUpdate("delete from employee_data where id = '"+Id+"'");
									if(rowCount == 1)
									{
										IO.println(Id +" Record deleted successfully!!");
									}
									else
									{
										IO.println("Deletion Failed!!");
									}
								}
								
								case 4 ->
								{
									
								}
								
								
							}
							
							break;
						}
					}
				}
				catch(Exception e)
				{
					e.printStackTrace();
				}
				
			}
			default ->
			{
				IO.println("Invalid input!!!");
			}
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	public static void main(String[] args) 
	{
		Jdbc_taskday2_task1 obj = new Jdbc_taskday2_task1();
		obj.meth1();
	}

}
