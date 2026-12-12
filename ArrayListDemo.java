//Collection Framework-ArrayList CRUD Demo
import java.io.*;
import java.util.*;

class ArrayListDemo
{
	public static void main(String[] args)
	{
		//Create
		ArrayList<String>ali=new ArrayList<>();
		ali.add("Apple");
		ali.add("Banana");
		ali.add("Grapes");
		
		//Read
		System.out.println("The ArrayList Elemnts are: "+ali);
		System.out.println("First Element is: "+ali.get(0));
		
		//update
		ali.set(1,"Mango");
		System.out.println("The Updated ArrayList Elements are: "+ali);
		
		//delete
		ali.remove("Apple");
		System.out.println("After Deletion ArrayList Elements are: "+ali);
	}
}

		                                      	