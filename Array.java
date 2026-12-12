//Introduction to an array
import java.io.*;
import java.util.*;
class Array
{
	public static void main(String[] args)
	{
		//int a[]={1,2,3,4,5};
		int a[]=new int[5];
		Scanner s=new Scanner(System.in);
		System.out.print("Enter Array Elements: ");
		for(int i=0;i<5;i++)
		{
			a[i]=s.nextInt();
		}
		System.out.println("Array of Elements are: ");
		for(int j=0;j<5;j++)
		{
			System.out.print(a[j]+" ");
		}

	}
}