package com.practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class JdbcaApp_LibraryManagement_Using_method_inside_SwitchCase 
{

	static String driver = "oracle.jdbc.OracleDriver";
	static String dburl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String dbuname = "batch60";
	static String dbpwd = "123";
	static Scanner sc = new Scanner(System.in);

	public Connection getCon() 
	{
		Connection con = null;
		try 
		{
			Class.forName(driver);
			con = DriverManager.getConnection(dburl, dbuname, dbpwd);
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
		return con;
	}

	public void case1() 
	{
		System.out.println("ADDING THE DETAILS TO THE DATABASE");
		try 
		{
			Connection con = getCon();
			PreparedStatement pstm1 = con.prepareStatement("INSERT INTO LIBRARY VALUES (?, ?, ?, ?, ?)");

			System.out.println("Enter the BOOKID:");
			String bId = sc.nextLine();
			System.out.println("Enter the BOOK NAME:");
			String bName = sc.nextLine();
			System.out.println("Enter the AUTHOR NAME :");
			String bAuthor = sc.nextLine();
			System.out.println("Enter the GENERE NAME :");
			String bGenere = sc.nextLine();
			System.out.println("Enter the BOOK COST :");
			double bCost = Double.parseDouble(sc.nextLine());

			pstm1.setString(1, bId);
			pstm1.setString(2, bName);
			pstm1.setString(3, bAuthor);
			pstm1.setString(4, bGenere);
			pstm1.setDouble(5, bCost);

			int rowCount = pstm1.executeUpdate();
			
			if (rowCount == 1) 
			{
				System.out.println(bId + " Record inserted Successfully!!!");
			} 
			else 
			{
				System.out.println("Insertion Failed!!");
			}
			
			con.close();
			
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		catch(NumberFormatException e)
		{
			 System.out.println("invalid Number !! retry again ");
			 case1();
		}
		
	}

	public void case2() 
	{
		System.out.println("RETRIEVE THE DATA FROM THE DATABASE");
		try 
		{
			Connection con = getCon();
			PreparedStatement pstm2 = con.prepareStatement("SELECT * FROM LIBRARY");
			ResultSet rs = pstm2.executeQuery();

			while (rs.next()) 
			{
				System.out.println(rs.getString(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getString(4) + " " + rs.getDouble(5));
			}
			
			con.close();
		} 
		
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}

	public void case3() 
	{
		System.out.println("DELETE THE BOOK DETAILS");
		try 
		{
			Connection con = getCon();
			PreparedStatement pstm3 = con.prepareStatement("DELETE FROM LIBRARY WHERE BOOKID = ?");

			System.out.println("Enter the BOOK ID that you want to delete:");
			String dBid = sc.nextLine();

			pstm3.setString(1, dBid);

			int rowCount = pstm3.executeUpdate();
			
			if (rowCount == 1) 
			{
				System.out.println(dBid + " deleted Successfully!!");
			} 
			else 
			{
				System.out.println("Record not deleted !!");
			}
			con.close();
			
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
	}

	public void case4() 
	{
		System.out.println("DISPLAY THE RESULT");
		try 
		{
			Connection con = getCon();
			PreparedStatement pstm4 = con.prepareStatement("SELECT * FROM LIBRARY WHERE BOOKID = ?");

			System.out.println("Enter the BOOK ID that you want to display:");
			String dBid = sc.nextLine();

			pstm4.setString(1, dBid);
			ResultSet rs = pstm4.executeQuery();

			if (rs.next()) 
			{
				System.out.println(rs.getString(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getString(4) + " " + rs.getDouble(5));
			} 
			else 
			{
				System.out.println("Record not Found!!");
			}
			con.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}

	public static void main(String[] args) 
	{
		JdbcaApp_LibraryManagement_Using_method_inside_SwitchCase obj = new JdbcaApp_LibraryManagement_Using_method_inside_SwitchCase();

		while (true) 
		{
			System.out.println("1. ADDING THE DETAILS TO THE DATABASE");
			System.out.println("2. RETRIEVE THE DATA FROM THE DATABASE");
			System.out.println("3. DELETE THE BOOK DETAILS");
			System.out.println("4. DISPLAY THE RESULT");
			System.out.println("5. EXIT");

			System.out.println("Enter your choice:");
			int choice = Integer.parseInt(sc.nextLine());

			switch (choice) 
			{
				case 1 -> obj.case1();
				case 2 -> obj.case2();
				case 3 -> obj.case3();
				case 4 -> obj.case4();
				case 5 -> 
				{
					System.out.println("EXIT");
					System.exit(0);
				}
				default -> System.out.println("Invalid choice!!");
			}
		}
	}
}
