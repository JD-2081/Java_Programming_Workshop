//Constructor Demo

import java.io.*;
class Person
{
	int pid;
	String pname;
	Person()//default constructor
	{
		pid=0;
		pname="Not Assigned";
		System.out.println("Default Constructor: " +pid+ " " +pname);

	}
	/*void display()//method
	{
		System.out.println("Default Constructor: " +pid+ " " +pname);
	}*/
}
class Constructor
{
	public static void main(String args[])
	{
		Person p=new Person();//Automatically called constructor
		//p.display();
	}
}
