//Hierarchal Inheritance and Hybrid InheritanceDemo
import java.io.*;
class Parent
{
	int pincode;
	String city;
	Parent(int p, String c)
	{
		pincode=p;
		city=c;
	}
}
class Child1 extends Parent
{
	String collegename;
	Child1(int pin, String c, String college)
	{
		super(pin,c);
		collegename=college;
		
	}
	void display()
	{
		System.out.println("Child1 class Details");
		System.out.println("Pincode is: " + pincode);
        	System.out.println("City is: " + city);
        	System.out.println("College Name is: " + collegename);
	}
			
}
class Child2 extends Parent
{
	String stuname;
	Child2(int pin, String c, String name)
	{
		super(pin,c);
		stuname=name;
	}
	void display()
	{
		System.out.println("Child2 class Details");
		System.out.println("Pincode is: " + pincode);
        	System.out.println("City is: " + city);
        	System.out.println("Student Name is: " + stuname);
	}
			
}



class HierarchalInheritance
{
	public static void main(String[] args)
	{
		Child1 c1 = new Child1(
            534146, "RJY", "ABC College");
	c1.display();
	Child2 c2 = new Child2(
            533004, "KKD", "devi");
	c2.display();

	}
	
}
