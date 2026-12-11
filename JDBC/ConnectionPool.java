package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Vector;

public class ConnectionPool 
{
	private String driver;
	private String dburl;
	private String dbuname;
	private String dbpwd;
	
	Vector <Connection> v = new Vector<>();

	public ConnectionPool(String driver, String dburl, String dbuname, String dbpwd) 
	{
		this.driver = driver;
		this.dburl = dburl;
		this.dbuname = dbuname;
		this.dbpwd = dbpwd;		
	}
	
	void con_Initialization()
	{
		System.out.println("Create '5 ' Connection object");
		
		IO.println("Before:" + v.size());
		
		while(v.size()<5)
		{
			try
			{
				Class.forName(driver);
				Connection con = DriverManager.getConnection(dburl, dbuname, dbpwd);
				v.add(con);
				
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
		
		IO.println("After :"+ v.size());
		
		for(Object data : v)
		{
			IO.println(data);
		}
		
		
	}
	
	public Connection con_Acquisition()
	{
		Connection con = null;
		
		con = v.get(0);
	    v.remove(0);
		
		return con;
	}
	
	void con_return(Connection con)
	{
		IO.println("Adding Connection Object to Vector");
		v.add(con);
		IO.println("After Adding the Return Connection");
		
		for(Object data : v)
		{
			IO.println(data);
		}
	}
	

	
}
