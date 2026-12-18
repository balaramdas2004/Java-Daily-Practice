package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/fs")
public class EmpServlet extends GenericServlet
{
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException
	{
		PrintWriter pw =res.getWriter();
		res.setContentType("text/html");
		
		String name = req.getParameter("name");
		String empId = req.getParameter("empid");
		String sal = req.getParameter("sal");
		double salary = Double.parseDouble(sal);
		String exp = req.getParameter("expyear");
		int data = Integer.parseInt(exp);
		if(data >= 5)
		{
			salary= salary+ (salary * 0.10);
			
			IO.println("EmpName : "+ name);
			IO.println("EmpId : "+ empId);
			IO.println("EmpSal: "+ salary);
			IO.println("EmpExp: "+ exp);
			
			pw.println("EmpName   "+ name);
			pw.println("EmpId : "+ empId);
			pw.println("EmpSal: "+ salary);
			pw.println("EmpExp: "+ exp);
		}
		else
		{
			IO.println("EmpName : "+ name);
			IO.println("EmpId : "+ empId);
			IO.println("EmpSal: "+ salary);
			IO.println("EmpExp: "+ exp);
			
			pw.println("EmpName   "+ name);
			pw.println("EmpId : "+ empId);
			pw.println("EmpSal: "+ salary);
			pw.println("EmpExp: "+ exp);
		}
		
	}
	
}
