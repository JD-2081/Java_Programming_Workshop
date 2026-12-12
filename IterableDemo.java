//Collection FrameWork-Iterable 
import java.io.*;
import java.util.*;
class IterableDemo
{
	public static void main(String[] args)
	{
		ArrayList<Integer> ali=new ArrayList<>();
		ali.add(30);
		ali.add(40);
		ali.add(50);
		ali.add(60);
		System.out.println("The ArrayList Elements are: "+ali);
		for(int num:ali)
		{
			System.out.println(num);
		}
	}
}
	