//Describing about person details and qualification

import java.io.*;
class Person
{
	int pid,phno;
	String pname,qual,ads;
	void personDetails()
	{
		pid=101;
		pname="Devi";
		ads="KKD";
		phno=1230;
		System.out.println("Person Details are: "+pid+ " "+pname+" "+ads+" "+phno);
	}
	void qualificationDetails()
	{
		qual="B.tech";
		System.out.println("Qualification Details are: " +qual);
	}
}
class Main //Here Main is the class name not the Main function
{
	public static void main(String args[])
	{
		Person p=new Person();//object creation
		p.personDetails();
		p.qualificationDetails();
	}
}