package com.pack1;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JdbcApp12 
{
	static String driver = "oracle.jdbc.OracleDriver";
    static String dburl = "jdbc:oracle:thin:@localhost:1521:FREE";
    static String dbuname = "batch60";
    static String pwd = "123";
    
    String sqlQuery1 = "insert into mydata values (?,?)";
    String sqlQuery2 ="select pic_data from mydata where id =?";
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
			PreparedStatement pstm1 = con.prepareStatement("insert into mydata values(?,?)");
			pstm1.setString(1, "101");
			
			FileInputStream fis = new FileInputStream("C:\\Users\\bd965\\Desktop\\MOVIES\\BALARAM__PHOTO.jpg");
			pstm1.setBlob(2,fis,fis.available() );
			
			int rowCount = pstm1.executeUpdate();
			if(rowCount == 0)
			{
				throw new RuntimeException("Image Not insertd");
			}
			else
			{
				System.out.println("Image inserted!!!");
				fis.close();
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			
		}
		
	}
	
	void meth2()
	{
		try
		{
			Connection con = getCon();
			
			PreparedStatement pstm2 = con.prepareStatement(sqlQuery2);
			pstm2.setString(1,"101");
			ResultSet rs = pstm2.executeQuery();
			FileOutputStream fos = new FileOutputStream("C:\\Users\\bd965\\Desktop\\MOVIES\\pic2.bmp");
			if(rs.next())
			{
				Blob b = rs.getBlob(1);
				byte [] arr = b.getBytes(1,(int)b.length());
				fos.write(arr);
				System.out.println("pic data retrive from data base!!!");
			}
			else
			{
				IO.println("Retrive failed!!");
				fos.close();
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	void meth3()
	{
		IO.println("Passing a file into database");
		
		try
		{
			Connection con = getCon();
			PreparedStatement pstm3 = con.prepareStatement("insert into mydata2 values(?,?)");
			pstm3.setString(1,"101");
			FileReader fr = new FileReader("C:\\Users\\bd965\\Desktop\\javaNotes\\Multithreading_mcq-1.txt");
			pstm3.setClob(2, fr);
			
			int rowCount = pstm3.executeUpdate();
			if(rowCount == 0)
			{
				throw new SQLException("File Not inserted!!");
			}
			else
				IO.println("File Inserted");
			
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	  
	void meth4()
	{
		IO.println("Retriving the data from the database");
		try
		{
			Connection con = getCon();
			PreparedStatement pstm4 = con.prepareStatement("select FILE_DATA from mydata2 where id = ?");
			pstm4.setString(1, "101");
			
			ResultSet rs = pstm4.executeQuery();
			if(rs.next())
			{
				Clob b = rs.getClob(1);
				Reader data = b.getCharacterStream();
				BufferedReader br = new BufferedReader(data);
				FileWriter fw = new FileWriter("C:\\Users\\bd965\\Desktop\\javaNotes\\file2.txt");
				String line;
				while((line =br.readLine()) !=null)
				{
					fw.write(line);
				}
				br.close();
				fw.close();
				IO.println("Clob data retrived");
			}
			else
			{
				throw new SQLException ("Invalid Id");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	public static void main(String[] args) 
	{
		JdbcApp12 obj = new JdbcApp12();
		//obj.meth1();insert the file info to the sql database using BLOB
		//obj.meth2();retrieved the data from the sql database and store in a file BLOB
		//obj.meth3();insert the file info to the sql database using CLOB
		obj.meth4();//retrieved the data from the sql database and store in a file CLOB
		

	}

}
