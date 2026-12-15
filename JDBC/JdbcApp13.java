package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;

public class JdbcApp13 
{
	
	static String driver = "oracle.jdbc.OracleDriver";
    static String dburl = "jdbc:oracle:thin:@localhost:1521:FREE";
    static String dbuname = "batch60";
    static String pwd = "123";
    
    Scanner sc = new Scanner(System.in);
    
    Connection getCon()
    {
    	Connection con = null;
    	try
    	{
    		Class.forName(driver);
    		con = DriverManager.getConnection(dburl, dbuname, pwd);	
    		
    	}
    	catch(Exception e)
    	{
    		e.printStackTrace();
    	}
    	return con;
    }
    
    void meth1()
    {
    	System.out.println("Implementing BatchProcessing On Statement");
    	
    	try
    	{
    		Connection con = getCon();
    		Statement stm1 =con.createStatement();
    		
    		System.out.println("How many queries you want  to add to the Batch :");
    		int noOfQuery = Integer.parseInt(sc.nextLine());
    		
    		for(int i =1; i<= noOfQuery; i++)
    		{
    			System.out.println("Enter "+i+" Query");
    			stm1.addBatch(sc.nextLine());
    			
    		}
    		
    		System.out.println("All "+noOfQuery + " added to the batch");
    		int arr[] = stm1.executeBatch();
    		
    		for(int data : arr)
    		{
    			System.out.println("**********"+data+"************");
    		}
    		
    		stm1.clearBatch();
    	}
    	catch(Exception e)
    	{
    		e.printStackTrace();
    	}
    }
	
    void meth2()
    {
    	IO.println("Implementing BAtchProcessing on PreparedStatement");
    	
    	try
    	{
    		Connection con = getCon();
    		PreparedStatement pstm1= con.prepareStatement("insert into emp11 values (?,?)");
    		IO.println("How Many row u want to add:");
    		int noOfRow = Integer.parseInt(sc.nextLine());
    		for(int i = 1; i<= noOfRow; i++)
    		{
    			IO.println("Enter eid :");
    			String eId =sc.nextLine();
    			IO.println("Enter ename:");
    			String eName = sc.nextLine();
    			
    			pstm1.setString(1, eId);
    			pstm1.setString(2, eName);
    			
    			pstm1.addBatch();
    		}
    		
    		IO.println("All " + noOfRow+" added to the Batch");
    		
    		int arr[] = pstm1.executeBatch();
    		
    		for(int data : arr)
    		{
    			IO.println(data);
    		}
    		
    		pstm1.clearBatch();
    	}
    	catch(Exception e)
    	{
    		e.printStackTrace();
    	}
    }
	
	
	
	
	
 
	
	
	
	
	
	
	
	

	public static void main(String[] args) 
	{
		JdbcApp13 obj = new JdbcApp13();
		obj.meth2();

	}

}
