//addition of two numbers java program
import java.io.*;
import java.util.*;
class Fibonacci
{
	public static void main(String args[])
	{
		Scanner s=new Scanner(System.in);
		System.out.print("Enter the number:");
		int n=s.nextInt();
		int a=0,b=1,sum=0,c;
		while(a<=n)
		{
			
			if(a%2==0)
			{
				sum+=a;
			}
			c=a+b;
			a=b;
			b=c;
			
		}
		System.out.println("Sum of Even Terms of Fibonacci Series is :"+sum);
	}
}
		                                                                                                                                                                                 
