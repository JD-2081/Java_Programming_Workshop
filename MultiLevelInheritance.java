//MultilevelInheritance and Hybrid InheritanceDemo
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
class Child extends Parent
{
	String collegename;
	Child(int pin, String c,String college)
	{
		super(pin,c);
		collegename=college;
		
	}
			
}
class GrandChild extends Child
{
	String stuname;
	GrandChild(int pin, String c, String college, String name)
	{
		super(pin,c,college);
		stuname=name;
	}
	void display()
	{
		System.out.println("Pincode is: " + pincode);
        	System.out.println("City is: " + city);
        	System.out.println("College Name is: " + collegename);
        	System.out.println("Student Name is: " + stuname);
	}
			
}



class MultiLevelInheritance
{
	public static void main(String[] args)
	{
		GrandChild g = new GrandChild(
            534146, "KKD", "ABC College", "Rahul"
        );
	g.display();
	}
	
}
