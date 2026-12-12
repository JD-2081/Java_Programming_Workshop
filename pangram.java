//pangram
import java.io.*;
class Pangram
{
	public static Boolean isPangram(String str)
	{
		boolean[] mark=new boolean[26];
		str=str.toLowerCase();
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(ch>='a' &&ch<='z')
			{
				mark[ch-'a']=true;
			}
		}
		for(Boolean b:mark)
		{
			if(!b)
			{
				return false;
			}
			
		}
		return true;
	}
	public static void main(String[] args)
	{
		String s="The quick brown fox jumps over the lazy dogs";
		System.out.println(isPangram(s)?"Pagram":"Not a Pangram");
	}
	
}	
		