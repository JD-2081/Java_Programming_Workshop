//Collection Framework-LinkedList Demo
import java.io.*;
import java.util.*;

class LinkedListDemo
{
	public static void main(String[] args)
	{
		//create
		LinkedList<Integer> lin=new LinkedList<>();
		lin.add(4);
		lin.add(789);
		lin.add(25367);
		lin.add(231);
		//read
		System.out.println("The LinkedList Elements are: "+lin);
		System.out.println("The First Element is: "+lin.get(0));
	
		//update
		lin.set(2,8976);
		System.out.println("The LinkedList elements after updation: "+lin);
	
		//Remove
		lin.remove(Integer.valueOf(789));
		System.out.println("The LinkedList elements after Deletion: "+lin);
	}
}


	
	
	
	