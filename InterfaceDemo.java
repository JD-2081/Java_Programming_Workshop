//Interfaces Demo
import java.io.*;

interface Father
{
	void fatherProperty(); //method declaration
}
interface Mother
{
	void motherProperty();
}
class Child implements Father,Mother
{
	public void fatherProperty()
	{
		System.out.println("Its a Father Property");
	}
	public void motherProperty()
	{
		System.out.println("Its a Mother Property");
	}
}

class InterfaceDemo
{
	public static void main(String args[])
	{
		Child c=new Child();
		c.fatherProperty();
		c.motherProperty();
	}
}
