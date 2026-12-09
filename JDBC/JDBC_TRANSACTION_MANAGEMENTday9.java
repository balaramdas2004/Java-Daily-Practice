package com.lab1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;


public class JDBC_TRANSACTION_MANAGEMENTday9 
{
	static String driver = "oracle.jdbc.OracleDriver";
    static String dburl = "jdbc:oracle:thin:@localhost:1521:FREE";
    static String dbuname = "batch60";
    static String pwd = "123";
   
    int accountNumber;
    String accountHolderName;
    double accBalance;
    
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
    
    public void TransactionMeth()
    {
    	System.out.println("Welcome to the transaction system");
    	try
    	{
    		Connection con = getCon();
    		IO.println("getAutoCommit : "+con.getAutoCommit());
    		con.setAutoCommit(false);
    		IO.println("getAutoCommit : "+con.getAutoCommit());
    		
    		System.out.println("Enter Sender account number:");
    		int senderAcc = Integer.parseInt(sc.nextLine());
    		System.out.println("Enter Receiver account number:");
    		int receiverAcc = Integer.parseInt(sc.nextLine());
    		System.out.println("Enter transfer amount:");
    		double transAmount = Double.parseDouble(sc.nextLine());
    		
    		if(senderAcc == receiverAcc)
    		{
    			IO.println("Account number should be different ");
    			return;
    		}
    		
    		if(transAmount <= 0)
    		{
    			IO.println("Balance should be greater the 0");
    			return;
    		}
    		
    		IO.println("Check the Sender Account number is exit or not !!! ");
    		PreparedStatement pstm1 = con.prepareStatement(" select ACCOUNTNUMBER, ACCOUNTHOLDER, BALANCE from bankaccount1 where ACCOUNTNUMBER = ? ");
    		pstm1.setInt(1,senderAcc );
    		ResultSet rs =pstm1.executeQuery();
    		
    		double senderBalance = 0;
    		if(rs.next())
    		{
    			senderBalance = rs.getDouble("BALANCE");
    			IO.println("Sender Balance is :"+senderBalance );
    		}
    		
    		else
    		{
    			IO.println("Account not exist");
    			con.rollback();
    			return;
    		}
    		
    		if(transAmount >= senderBalance )
    		{
    			System.out.println("Transaction Failed !!! Insufficient Balance !! ");
    			con.rollback();
    			return;
    		}
    		
    		IO.println("Check the Reciver Account number is exit or not!!");
    		PreparedStatement pstm2 = con.prepareStatement("select ACCOUNTNUMBER, ACCOUNTHOLDER, BALANCE from bankaccount1 where ACCOUNTNUMBER = ? ");
    		
    		pstm2.setInt(1, receiverAcc);
    		
    		ResultSet rs2 = pstm2.executeQuery();
    		
    		double receiverBalance = 0;
    		if(rs2.next())
    		{
    			receiverBalance = rs2.getDouble("BALANCE");
    			IO.println("Receiver Balance is :"+ receiverBalance);
    		}
    		else
    		{
    			IO.println("Accout is not exist");
    			con.rollback();
    			return;
    		}
    		
    		PreparedStatement pstm3 = con.prepareStatement("update bankaccount1 set BALANCE = BALANCE - ? where ACCOUNTNUMBER = ? ");
    		
    		pstm3.setDouble(1, transAmount);
    		pstm3.setInt(2,senderAcc );
    		
    		int rowCount1 = pstm3.executeUpdate();   
    		
    		if(rowCount1 == 0)
    		{
    			throw new RuntimeException("Critical problem !! sender account balance is not deducted!!");		
    		}
    		
    		IO.println("Sender debited money !!");
    		IO.println("Sender now sending the money to the reciver");
    		
    		PreparedStatement pstm4 = con.prepareStatement("update bankaccount1 set balance = balance + ? where ACCOUNTNUMBER = ? ");
    		pstm4.setDouble(1,transAmount );
    		pstm4.setInt(2, receiverAcc);
    		
    		int rowCount2 = pstm4.executeUpdate(); 
    		if(rowCount2 ==0)
    		{
    			throw new RuntimeException("Transaction Failed!!");   			
    		}
    		else
    		{
    			IO.println("Transaction completed!!");
    			con.commit();
    		}   		
    	}
    	catch(Exception e)
    	{
    		e.printStackTrace();	
    	} 
    }

    public static void main(String [] args)
    {
    	JDBC_TRANSACTION_MANAGEMENTday9 obj = new JDBC_TRANSACTION_MANAGEMENTday9();
    	obj.TransactionMeth();
    }

}
