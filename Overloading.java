import java.io.*;
class Addcal
{
	int add(int a,int b)
	{
		return a+b;
	}
	int add(int a,int b,int c)
	{
		return a=b+c;
	}
	double add(double a,double b)
	{
		return a+b;
	}
	int add(char a,char b)
	{
		return a+b;
	}
	float add(float a,float b, float c, float d)
	{
		return a+b+c+d;
	}
}
class Overloading
{
	public static void main(String args[])
	{
		Addcal a=new Addcal();                                                                                                                       
		System.out.println("Add 2 int numbers: "+a.add(10,20));
		System.out.println("Add 3 int numbers: "+a.add(10,30,40));
		System.out.println("Add 2 double numbers: "+a.add(2030.67,2065.78));
		System.out.println("Add 2 Char Values: "+a.add('a','b'));
		System.out.println("Add 4 float numbers: "+a.add(2.5f,6.5f,8.7f,9.0f));

	}
}

	