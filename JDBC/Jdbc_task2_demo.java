/**
 * 
 * Assignment02:
============
You are tasked with developing a Java application that interacts with a relational database using JDBC. The application needs to perform a series of database operations within a single transaction. Your task is to design and implement a Java program that accomplishes the following:
Connect to a database of your choice (e.g., MySQL, Oracle, PostgreSQL) using JDBC.
 
=>create a table and insert records. your table data should represent as below.

Table Name: Employee:
======================
Column name          data type
-----------	    -----------
Id		     number(8)
name		     varchar2(20)
age		     number(3)
salary		     number(8,2)

Employee Data:
==============
1	Naresh	22	23432.6
2	Suresh	23	32222.5
3	Jain	32	43332.6
4	David	27	15009.2
5	Anthony	34	32322.5

Create Employee class:
======================
instance variables:
-------------------
int id;
String name;
int age;
double salary;

retrive the data from employee table and store it in list<Employee> objecct;

using stream get list of employees who are older than 25 years.

Expected output:
---------------- 
3	Jain	32	43332.6
4	David	27	15009.2
5	Anthony	34	32322.5

 * 
 * 
 */

package com.lab1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import java.util.List;
import java.util.Scanner;

public class Jdbc_task2_demo 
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
	
	public List<Jdbc_Employee> getEmployeeData()
	{
		Connection con = getCon();
		
		List<Jdbc_Employee> empList = new ArrayList<>();
		
		try
		{
			Statement stm = con.createStatement();
			ResultSet rs = stm.executeQuery("select * from employee_array");
			while(rs.next())
			{
				
				int id = rs.getInt("ID");
				String name = rs.getString("NAME");
				int age = rs.getInt("AGE");
				double salary = rs.getDouble("SALARY");
				
				Jdbc_Employee obj = new Jdbc_Employee(id,name,age,salary);
				empList.add(obj);
				
			}
			//empList.forEach(IO::println);
			
					
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return empList;
		
	}
	
	public void displayEmployeeData(List<Jdbc_Employee> empData)
	{
		IO.println("All employee Data:");
		for(Jdbc_Employee data : empData)
		{
			IO.println(data);
		}
	}
	
	public void displayEmployeesOlderThan25(List<Jdbc_Employee> datas)
	{
		IO.println("Employee gereter then 25");
		for(Jdbc_Employee data : datas)
		{
			if(data.age > 25)
			{
				IO.println(data);
			}
			
		}
	}
	
	public static void main(String[] args) 
	{
		Jdbc_task2_demo obj = new Jdbc_task2_demo();
		List<Jdbc_Employee> empList = obj.getEmployeeData();
		obj.displayEmployeeData(empList);
		obj.displayEmployeesOlderThan25(empList);

	}

}
