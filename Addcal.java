import java.io.*;
class Addcal
{
	int add(int a,b)
	{
		return a+b;
	}
	int add(int a,b,c)
	{
		return a=b+c;
	}
	double add(double a,b)
	{
		return a+b;
	}
	char add(char a,b)
	{
		return a+b;
	}
	float add(float a,b,c,d)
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
		System.out.println("Add 2 double numbers: "a.add(2030.67,2065.78));
		System.out.println("Add 2 Char Values: "a.add(a,b));
		System.out.println("Add 4 float numbers: "a.add(2.5,6.5,8.7,9.0));

	}
}

	