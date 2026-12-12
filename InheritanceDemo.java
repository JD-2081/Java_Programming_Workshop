//Inheritance Demo  Single Level Inheritenace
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
	Child(int pin, String c)
	{
		super(pin,c);
		System.out.println("Pincode is: "+pincode);
		System.out.println("City is : "+city);
	}
			
}

class InheritanceDemo
{
	public static void main(String[] args)
	{
		Child c =new Child(534146,"KKD");
	}
}
