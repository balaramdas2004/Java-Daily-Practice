package com.Servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/fs")
public class FirstServletProgram extends GenericServlet
{
	public void service(ServletRequest req , ServletResponse res ) throws IOException, ServletException 
	{
		
		//PrintWriter pw= res.getWriter();
		
		//res.setContentType("text/html");
		
		
		
		String name = req.getParameter("uname");
		String mail =req.getParameter("umail");
		
		IO.println("UserName: "+ name);
		IO.println("User Mail: "+ mail);
		
//		pw.println("<center><h1>");
//		pw.println("<u> UserData </u> </br> </br>");
//		pw.println("UserName: "+ name+"</br> </br>");
//		pw.println("User Mail: "+ mail);
//		pw.println("</h1> </center>");
		
	}

}
