package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;
import java.util.Scanner;

public class JdbcApp9 
{
	
	static String driver = "oracle.jdbc.OracleDriver";
	static String dburl ="jdbc:oracle:thin:@localhost:1521:FREE";
	static String dbuname="batch60";
	static String pwd ="123";
	String movie_id;
	
	Scanner sc = new Scanner(System.in);
	
	Connection getCon()
	{
		Connection con =  null;
		
		try
		{
			Class.forName(driver);
			con = DriverManager.getConnection(dburl,dbuname,pwd);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
	
	
	public void bookTicket()
	{
		IO.println("Welcome to the ticket counter");
		
		try
		{
			Connection con = getCon();
			IO.println("getAutoCommit :"+con.getAutoCommit());
			
			con.setAutoCommit(false);
			IO.println("getAutoCommit :"+con.getAutoCommit());
			
			IO.println("Step 1: Seat availability checked");
			
			PreparedStatement pstm = con.prepareStatement("select AVAILABLE_SEATS from movieseatavailability where MOVIE_ID = ?");
			
			IO.println("Enter the Movie_Id: ");
			movie_id = sc.nextLine();
			
			pstm.setString(1, movie_id);
			ResultSet rs1 = pstm.executeQuery();
			
			int availableSeat = 0;

			if(rs1.next())
			{
			    availableSeat = rs1.getInt("AVAILABLE_SEATS");
			}
			else
			{
			    IO.println("Invalid Movie ID! Movie not found.");
			    con.rollback();
			    return;
			}

			if(availableSeat <= 0)
			{
			    IO.println("Seat not available!!!!");
			    con.rollback();
			    return;
			}
			else
			{
			    IO.println("No of Seat available is: " + availableSeat);
			}
			

			IO.println("Step 2: Starting seat locking operation");
			
			Savepoint sp =con.setSavepoint();
			
			PreparedStatement pstm1 = con.prepareStatement("update movieseatavailability set AVAILABLE_SEATS = AVAILABLE_SEATS - 1 where MOVIE_ID = ? and AVAILABLE_SEATS > 0 ");
			
			//IO.println("Enter/confirm the exact Movie name u want to book ticket:");
			//String movieName = sc.nextLine();
			
			pstm1.setString(1,movie_id );
			
			int rowCount1 = pstm1.executeUpdate();
			
			
			if(rowCount1 == 0)
			{
				throw new RuntimeException("Seat not Locked!!");
				
			}
			
			
			IO.println("Seat is locked successfully!!!");
			
			IO.println("Waiting for payment confirmation");
			
			
			PreparedStatement pstm2  = con.prepareStatement("insert into moviebookingdetails values (?, ?, ?, ? ,?) ");
			
			IO.println("Enter Booking Id:");
			String bookingId = sc.nextLine();
			
			IO.println("Enter Movie Id:");
			String movieId = sc.nextLine();
			
			IO.println("Enter customerId:");
			String customerId = sc.nextLine();
			
			IO.println("Enter seatNumber:");
			int seatNumber = Integer.parseInt(sc.nextLine());
			
			IO.println("Enter Payment Status:");
			String status2 = sc.nextLine();
			
			
			pstm2.setString(1,bookingId);
			pstm2.setString(2,movieId);
			pstm2.setString(3,customerId);
			pstm2.setInt(4, seatNumber);
			pstm2.setString(5,status2);
			
			
			int rowCount2 =  pstm2.executeUpdate();
			
			if(rowCount2 == 0)
			{
				throw new RuntimeException("Booking Failed!!");
			}
			
			IO.println("Seat selection completed , now check the payment data!!");
			
			PreparedStatement pstm3 = con.prepareStatement("select PAYMENT_STATUS from customerpayments where CUSTOMER_ID = ? ");
			pstm3.setString(1, customerId);
			
			ResultSet rs2 = pstm3.executeQuery();
			
			String status = "Failed";
			
			if(rs2.next())
			{
				status = rs2.getString(1);
			}
			
			if(status.equals("Success"))
			{
				PreparedStatement pstm4 = con.prepareStatement("update MOVIEBOOKINGDETAILS set STATUS ='Confirm' where BOOKING_ID = ?");
				
				pstm4.setString(1, bookingId);
				int rowCount3 = pstm4.executeUpdate();
				
				if(rowCount3 == 0)
				{
					throw new RuntimeException("Critical error!!!");
				}
				
				IO.println("Seat Booking Confirm!!");
				IO.println("Booking Done!!!");
				
				con.commit();
				
			}
			else
			{
				IO.println("Transaction Failed!!");
				IO.println("RollBack");
				
				con.rollback(sp);
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	
	
	
	
	
	
	

	public static void main(String[] args) 
	{
		
		JdbcApp9 obj = new JdbcApp9();
		obj.bookTicket();
	}

}
