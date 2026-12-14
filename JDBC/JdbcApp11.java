package com.pack1;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ParameterMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.Scanner;

public class JdbcApp11 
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
    	try
    	{   		
    		Connection con = getCon();
    		
    		PreparedStatement pstm1 = con.prepareStatement("select EFNAME , ELNAME from employee where EID = ? ");
    		
    		pstm1.setString(1, "102");
     		
    		ResultSet rs =pstm1.executeQuery();
    		    		
//    		if(rs.next())
//    		{
//    			String firstName =rs.getString("EFNAME");
//    			String lastName = rs.getString("ELNAME");
//    			
//    			
//    		}
    		IO.println("DatabaseMetaData");
    		DatabaseMetaData dmd = con.getMetaData();
    		System.out.println(dmd.getDatabaseProductName());
    		System.out.println(dmd.getDatabaseProductVersion());
    		System.out.println(dmd.getDriverName());
    		IO.println(dmd.getDriverVersion());
    		IO.println(dmd.getUserName());
    		IO.println(dmd.supportsStoredProcedures());
    		
    		IO.println("ParameterMetaData");
    		ParameterMetaData pstmd = pstm1.getParameterMetaData();
    		IO.println(pstmd.getParameterCount());
    		IO.println(pstmd.getParameterType(1));
    		IO.println(pstmd.getParameterMode(1));
    		IO.println(pstmd.isNullable(1));
    		
    		IO.println("ResultSetMetaData");
    		
    		ResultSetMetaData rsmd = rs.getMetaData();
    		IO.println(rsmd.getColumnCount());
    		IO.println(rsmd.getColumnName(1));
    		IO.println(rsmd.getColumnDisplaySize(1));
    		IO.println(rsmd.getColumnName(2));
    		IO.println(rsmd.getColumnDisplaySize(2));
    		IO.println(rsmd.isAutoIncrement(2));
    		IO.println(rsmd.getColumnClassName(2));
    		
    		
    	}
    	catch(Exception e)
    	{
    		e.printStackTrace();
    	}
    }
	
	
	

	
	

	public static void main(String[] args) 
	{
		JdbcApp11 obj = new JdbcApp11();
		obj.meth1();
	}

}
