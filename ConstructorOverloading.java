//Constructor Demo

import java.io.*;
class Person
{
	int pid,phno;
	String pname,address,qual;
	Person()//default constructor
	{
		pid=0;
		pname="Not Assigned";
		System.out.println("Default Constructor: " +pid+ " " +pname);

	}
	Person(int id, String n) //parameterized constructor
	{
		pid=id;
		pname=n;
		System.out.println("parameterized costructor:"+pid+" "+pname);
	}
	Person(int ph,String ads,String q) //parameteried constructor
	{
		phno=ph;
		address=ads;
		qual=q;
		System.out.println("parameterized costructor:"+phno+" "+address+" "+qual);
	}
		
	
}
class ConstructorOverloading
{
	public static void main(String args[])
	{
		Person p=new Person();//Automatically called constructor
		Person p1=new Person(6795,"Devi");
		Person p2=new Person(23456,"KKD","B.Tech");                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     

	}
}
