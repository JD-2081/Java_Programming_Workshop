//Exception Handling Demo
import java.io.*;
class ExceptionalHandlingDemo
{
	static void checkage(int age) throws ArithmeticException
	{
		if(age<18)
		{
			throw new ArithmeticException("Access Denied: Age must be greater than 18");
		}
		else
		{
			System.out.println("Welcome! you are eligiable for vote cast");
		}
	}
	public static void main(String args[])
	{
		try
		{
			checkage(17);
		}
		catch(ArithmeticException e)
		{
			System.out.println("Caught the exception: "+e.getMessage());
		}
		finally
		{
			System.out.println("Finally block Execution Done");
		}
	}
}
