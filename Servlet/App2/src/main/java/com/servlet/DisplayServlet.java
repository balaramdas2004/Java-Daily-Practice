package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/display")
public class DisplayServlet extends GenericServlet
{
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException , IOException
	{
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		String name =req.getParameter("name");
		String age = req.getParameter("age");
		String mobile = req.getParameter("mobile");
		String email = req.getParameter("email");
		String dept = req.getParameter("department");
		String sal = req.getParameter("salary");
		String city = req.getParameter("city");
		String desg =req.getParameter("designation");
		String expe = req.getParameter("experience");
		String join= req.getParameter("joiningDate");
		
		
		IO.println("name : "+ name);
		IO.println("age : "+ age);
		IO.println("mobile : "+ mobile);
		IO.println("email : "+ email);
		IO.println("department : "+ dept);
		IO.println("salary : "+ sal);
		IO.println("city : "+ city);
		IO.println("designation : "+ desg);
		IO.println("experience : "+ expe);
		IO.println("joiningDate : "+ join);
		
		pw.println("<center> <h1>");
		pw.println("name : "+ name+"<br>");
		pw.println("age : "+ age+"<br>");
		pw.println("mobile : "+ mobile+"<br>");
		pw.println("department : "+ dept+"<br>");
		pw.println("salary : "+ sal+"<br>");
		
		pw.println("city : "+ city+"<br>");
		pw.println("designation : "+ desg+"<br>");
		pw.println("experience : "+ expe+"<br>");
		pw.println("joiningDate : "+ join+"<br>");
		
		pw.println("</h1> </center>");
		
	}
}
