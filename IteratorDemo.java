//Collection FrameWork-Iterator Demo
import java.io.*;
import java.util.*;
class IteratorDemo
{
	public static void main(String args[])
	{
		ArrayList<Integer>ali=new ArrayList<>();
		ali.add(10);
		ali.add(20);
		ali.add(30);
		ali.add(40);
		ali.add(50);
		System.out.println("The List of Elements are:" +ali);
		
		Iterator<Integer>itr=ali.iterator();
		while(itr.hasNext())
		{
			int num=itr.next();
			if(num==20)
			{
				itr.remove(); //Safe Removal of an element
			}
		}
		System.out.println("After Safe Removal the list of elements are: "+ali);
	}
}
