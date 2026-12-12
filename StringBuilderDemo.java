// String Builder Demo
import java.io.*;
import java.util.*;
class StringBuilderDemo
{
	public static void main(String args[])
	{
		StringBuffer sb=new StringBuffer("Hello");
		sb.append(" World");
		sb.insert(5," java");
		sb.replace(0,5,"hi");
		sb.reverse();
		System.out.println(sb);
	}
}
	