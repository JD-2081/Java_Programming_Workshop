// String Buffer Demo
import java.io.*;
import java.util.*;
class StringBufferDemo
{
	public static void main(String args[])
	{
		StringBuffer sb=new StringBuffer("Hello");
		sb.append(" World");
		sb.insert(5," java");
		sb.replace(0,5,"hi");
		System.out.println(sb);
	}
}
	