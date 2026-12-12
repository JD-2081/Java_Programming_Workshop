import java.io.*;
import java.util.*;

class TokenizerDemo // Changed class name to prevent conflict
{
	public static void main(String args[])
	{
		/*String str = "I Love Java Programming";
		StringTokenizer st = new StringTokenizer(str);*/
		String str = "I,Love,Java,Programming";
		StringTokenizer st = new StringTokenizer(str,",");
		
		while(st.hasMoreTokens())
		{
			System.out.println(st.nextToken());
			System.out.println(st.countTokens());
		}
	}
}
