/**
 * 
 * Assignment01::Write a jdbc program as follows:
===========
Table Name:Employee_Info.
Table Columns:-empId,empName,empSalary,empAddress,empMailId,empPhNo.
Note:-Create table Employee_Info from database directly and perform operations based on user choice.(Use Scanner class to take input from user)
       1.Insert data into Employee Table.
       2.Retrieve all Employee data.
       3.Retrieve employee whose name stats with 'S'.
       4.Retrieve employees whose salary between 10000 to 20000.
       5.Update employee salary with the help of eid.
       6.delete employee who is getting maximum salary.
       7.delete employee whose name ends with 'a';
       8.Exit.
Note:Perform these operations contineously until user press 8(Exit).       

 * 
 * 
 * 
 * 
 */


package com.lab1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Jdbc_task1_demo 
{
	
	static String driver="oracle.jdbc.OracleDriver";
	static String dburl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String dbuname = "batch60";
	static String dbpwd =" 123";
	
	Scanner sc = new Scanner(System.in);
	
	public Connection getCon()
	{
		Connection con = null;
		
		try
		{
			Class.forName(driver);
			con = DriverManager.getConnection(dburl,dbuname,dbpwd);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
	
	void meth1()
	{
		IO.println("Welcome to the Employee_Info data base ");
		
		Connection con = getCon();
		
		
		while(true)
		{
			IO.println("\n1.Insert data into Employee Table.");
			IO.println("2.Retrieve all Employee data.");
			IO.println("3.Retrieve employee whose name stats with 'S'.");
			IO.println("4.Retrieve employees whose salary between 10000 to 20000.");
			IO.println("5.Update employee salary with the help of eid");
			IO.println("6.delete employee who is getting maximum salary.");
			IO.println("7.delete employee whose name ends with 'a';");
			IO.println("8.Exit.\n");
			
			IO.println("Enter your choice:");
			int choice = Integer.parseInt(sc.nextLine());
			switch(choice)
			{
				case 1 ->
				{
					IO.println("Insert the data into table");
					IO.println("Enter empId:");
					String eid= sc.nextLine();
					IO.println("Enter empName:");
					String ename = sc.nextLine();
					IO.println("Enter empSalary:");
					int esal = Integer.parseInt(sc.nextLine());
					IO.println("Enter empAddress:");
					String eAdrss = sc.nextLine(); 
					IO.println("Enter empMailId:");
					String eMail = sc.nextLine();
					IO.println("Enter empPhNo:");
					long ePno = Long.parseLong(sc.nextLine());
					try 
					{
						Statement stm  = con.createStatement();
						int rowCount = stm.executeUpdate("insert into employee_info values('"+eid+"','"+ename+"',"+esal+",'"+eAdrss+"','"+eMail+"',"+ePno+")");
						if(rowCount ==1)
						{
							IO.println(eid+" Record Iserted Successfully!!");
							
						}
						else
						{
							IO.println("Insertion Failed!!!");
						}
					} 
					catch (SQLException e) 
					{
						
						e.printStackTrace();
					}
				}
				case 2 ->
				{
					IO.println("Retrive all employee data");
					
					try
					{
						Statement stm =con.createStatement();
						ResultSet rs =stm.executeQuery("SELECT * FROM EMPLOYEE_INFO");
						while(rs.next())
						{
							IO.println(rs.getString(1)+"   "+rs.getString(2)+"    "+rs.getInt(3)+"    "+rs.getString(4)+"     "+ rs.getString(5)+"     "+rs.getLong(6));
						}
						
					}
					catch(Exception e)
					{
						e.printStackTrace();
					}
				}

				case 3 ->
				{
					IO.println("Retrive Employee whose name Start with 'S' ");
					try 
					{
						Statement stm = con.createStatement();
						ResultSet rs = stm.executeQuery("select * from employee_info where upper(empname) like 'S%' ");
						while(rs.next())
						{
							IO.println(rs.getString(1)+"   "+rs.getString(2)+"    "+rs.getInt(3)+"    "+rs.getString(4)+"     "+ rs.getString(5)+"     "+rs.getLong(6));
						
						}
					} 
					catch (SQLException e) 
					{
						e.printStackTrace();
					}
				}

				case 4 ->
				{
					IO.println("Retrieve employees whose salary between 10000 to 20000");
					
					try 
					{
						
						Statement stm = con.createStatement();
						ResultSet rs = stm.executeQuery("SELECT * FROM EMPLOYEE_INFO WHERE EMPSALARY BETWEEN 10000 AND 20000");
						//rs.beforeFirst();
						while(rs.next())
						{
							
							IO.println(rs.getString(1)+"   "+rs.getString(2)+"    "+rs.getInt(3)+"    "+rs.getString(4)+"     "+ rs.getString(5)+"     "+rs.getLong(6));
							
						}
					} 
					catch (SQLException e) 
					{
						e.printStackTrace();
					}
					
				}

				case 5 ->
				{
					IO.println("Update employee salary with the help of eid");
					
					try 
					{
						Statement stm= con.createStatement();
						IO.println("Enter employee id :");
						String eid = sc.nextLine();
						IO.println("Enter Updated Salary:");
						int eSal = Integer.parseInt(sc.nextLine());
					
						int rowCount = stm.executeUpdate("update employee_info set empsalary = "+eSal+" where empid = '"+eid+"' ");
						if(rowCount == 1)
						{
							IO.println(eid+" Record Updated Successfully!!!");
						}
						else
						{
							IO.println("Not Updated!!!");
						}
					} 
					catch (SQLException e) 
					{
						e.printStackTrace();
					}
				}

				case 6 ->
				{
					IO.println("delete employee who is getting maximum salary");
					try
					{
						Statement stm = con.createStatement();
						int rowCount = stm.executeUpdate("DELETE FROM EMPLOYEE_INFO WHERE EMPSALARY = (SELECT MAX (EMPSALARY) FROM EMPLOYEE_INFO) ");
						if(rowCount ==1)
						{
							IO.println("Deletion completed!!");
						}
						else
						{
							IO.println("Deletion Failed!!");
						}
					}
					catch(Exception e)
					{
						e.printStackTrace();
					}
				}

				case 7 ->
				{
					IO.println("Delete employee whose name ends with 'a'");
					try
					{
						Statement stm = con.createStatement();
						int rowCount = stm.executeUpdate("DELETE FROM EMPLOYEE_INFO WHERE UPPER(EMPNAME) LIKE '%A'");
						if(rowCount ==1)
						{
							IO.println("Record successfully Deleted!!");
							
						}
						else
						{
							IO.println("No record found so Record deletion failed!!");
						}
					}
					catch(Exception e)
					{
						e.printStackTrace();
					}
				}

				case 8 ->
				{
					System.out.println("Thank You!!!!");
					System.exit(0);
				}
				default ->
				{
					System.out.println("Invalid Choice");
				}

			}
			
			
		}
				
		
	}
	
	
	
	
	
	
	
	
	
	
	

	public static void main(String[] args) 
	{
		Jdbc_task1_demo obj = new Jdbc_task1_demo();
		obj.meth1();

	}

}
