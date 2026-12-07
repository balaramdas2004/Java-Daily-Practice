package com.lab1;

public class Jdbc_Employee 
{
	public int id;
	public String name;
	public int age;
	public double salary;
	
	
	public Jdbc_Employee(int id, String name, int age, double salary)
	{
		this.id = id;
		this.name = name;
		this.age = age;
		this.salary = salary;
		
	}
	
	public String toString()
	{
		return id + "    " + name + "    " + age + "    " + salary;
	}
	

}
