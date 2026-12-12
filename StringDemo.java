//String Demo

import java.io.*;
import java.lang.*;
class StringDemo
{
	public static void main(String args[])
	{
		String college="Aditya University";
		//To findout Length
		System.out.println("Length is: "+college.length());
		//Character at specific index
		System.out.println("Character at Index: "+college.charAt(7));
		//substring
		System.out.println("Substring of given string is: "+college.substring(0,6));
		//comparsion
		String s1="hello";
		String s2="hi";
		System.out.println("Case Sensitive: "+s1.equals(s2));
		System.out.println("Ignore case: " +s1.equalsIgnoreCase(s2));
	}
}

