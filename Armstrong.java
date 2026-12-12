//Armstrong java program
import java.io.*;
import java.util.*;
class Armstrong
{
	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the Number:");
		int n=s.nextInt();
		int rem,sum=0;
		while(n>0)
		{
			rem=n%10;
			n=n/10;
			sum+=rem*rem*rem;
		}
		System.out.println("Armstrong of the given is:"+sum);
	}
}
