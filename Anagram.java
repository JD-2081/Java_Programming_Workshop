//Anagram
import java.io.*;
import java.lang.*;
import java.util.Arrays;
class Anagram
{
	public static Boolean isAnagram(String s1,String s2)
	{
		s1=s1.toLowerCase();
		s2=s2.toLowerCase();
		if(s1.length()!=s2.length())
			return false;
		char a1[]=s1.toCharArray();
		char a2[]=s2.toCharArray();
		Arrays.sort(a1);
		Arrays.sort(a2);
		return Arrays.equals(a1,a2);
	}
	public static void main(String args[])
	{
		String s1="CAT";
		String s2="ACT";
		System.out.println(isAnagram(s1,s2)?"Anagram":"Not a Anagram");
	}
}