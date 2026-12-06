package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;
import java.util.Scanner;

public class JdbcApp8 
{
	static String driver="oracle.jdbc.OracleDriver";
	static String dburl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String dbuname = "batch60";
	static String dbpwd =" 123";
	
	Scanner sc = new Scanner (System.in);
	
	String sqlQuery1 ="update trainseatavailability set AVAILABLE_SEATS = AVAILABLE_SEATS -1 "
			+ "where TRAIN_ID =? and JOURNEY_DATE =? and CLASS =? and AVAILABLE_SEATS > 0";
	
	String sqlQuery2 ="insert into bookingdetails values(?, ?, ?, ?, ?) ";
	
	String sqlQuery3 ="select PAYMENT_STATUS from customerpayment where CUSTOMER_ID = ?";
	
	//String sqlQuery4 ="select STATUS from bookingdetails where BOOKING_ID =? ";
	
	String sqlQuery4 ="update bookingdetails set STATUS ='Confirmed' where BOOKING_ID =?   ";
	
	public Connection getCon()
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
	
	void bookingTicket()
	{
		IO.println("Implementing Transaction Management");
		
		try
		{
			Connection con = getCon();
			IO.println("con.getAutoCommit: "+ con.getAutoCommit());
			
			con.setAutoCommit(false);//Disable the Auto Commit
			IO.println("con.getAutoCommit: "+ con.getAutoCommit());
			
			PreparedStatement pstm1 = con.prepareStatement(sqlQuery1);
			
			pstm1.setString(1, "12345");
			pstm1.setString(2, "2024-10-10");
			pstm1.setString(3,"SLEEPER");
			
			int rowCount1 = pstm1.executeUpdate();
			
			if(rowCount1 ==0)
			{
				throw new RuntimeException("seat not Locked!!");
			}
			
			IO.println("seat is locked , Waiting for payment confirmation");
			
			Savepoint sp = con.setSavepoint();
			
			
			PreparedStatement pstm2 = con.prepareStatement(sqlQuery2);
			
			pstm2.setString(1,"B101");
			pstm2.setString(2,"12345");
			pstm2.setString(3,"C123");
			pstm2.setInt(4,10);
			pstm2.setString(5,"PAYMENT PENDING");
			
			int rowCount2 = pstm2.executeUpdate();
			
			if(rowCount2 ==0)
			{
				throw new RuntimeException("Boooking failed!!");
			}
			
			IO.println("Checking Payment data! ");
			
			
			PreparedStatement pstm3 = con.prepareStatement(sqlQuery3);
			
			pstm3.setString(1, "C123");
			
			ResultSet rs1 = pstm3.executeQuery();
			
			String status ="Failed";
			
			if(rs1.next())
			{
				status = rs1.getString(1);
			}
			
			if(status.equals("Success"))
			{
				PreparedStatement pstm4 = con.prepareStatement(sqlQuery4);
				pstm4.setString(1, "B101");
				int rowCount3 = pstm4.executeUpdate();
				if(rowCount3 ==0)
				{
					throw new RuntimeException("Critical Error!!");
				}
				
				IO.println("Seat confirmed !!!!......");
				IO.println("Booking done!!");
				con.commit();
			}
			else
			{
				IO.println("transaction Failed!!");
				IO.println("RollBack to the last save point");
				con.rollback(sp);
			}
			//con.commit();
			//con.close();			
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	

	public static void main(String[] args) 
	
	{
		JdbcApp8 obj = new JdbcApp8();
		obj.bookingTicket();
		

	}

}
