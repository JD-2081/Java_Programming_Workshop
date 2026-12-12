//Collection Framework--HashSet CRUD
import java.io.*;
import java.util.*;
class HashSetDemo
{
	public static void main(String[] args)
	{
		HashSet<String> hs=new HashSet<>();
		hs.add("Sparrow");
		hs.add("peacock");
		hs.add("Pigeion");
		hs.add("Rabbit");
		hs.add("Cow");
		System.out.println(hs);
		//Read
		System.out.println("Read the Elements: ");
		for(String x:hs)
		{
			System.out.println(x);
		}
		
		//Update
		hs.remove("pigeon");
		System.out.println("Updated element is: "+hs.add("parrot"));
		System.out.println(hs);
		
		//delete
		hs.remove("parrot");;
		System.out.println("After Deletion: "+hs);
	}
}

		
		