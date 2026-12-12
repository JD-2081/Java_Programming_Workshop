//Copy Even Numbers into Even text file and Odd Numbers into Odd text file

import java.io.*;
class EvenOddFile
{
	public static void main(String args[]) throws IOException
	{
		int num[]={1,2,3,4,5,6,7,8,9,10};
		FileWriter evenWriter=new FileWriter("Even.txt");
		FileWriter oddWriter=new FileWriter("Odd.txt");
		for(int n: num)
		{
			if(n%2==0)
			{
				evenWriter.write(n+ "\n");
			}
			else
			{
				oddWriter.write(n+ "\n");
			}
		}
		evenWriter.close();
		oddWriter.close();
		System.out.println("Even numbers and odd numbers are copied successfully");	
		
	}
}