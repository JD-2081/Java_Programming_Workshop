//Describing about person details and qualification

import java.io.*;
class Person
{
	int pid,phno;
	string pname,qual,ads;
	void personDetails()
	{
		pid=101;
		pname="Devi";
		ads="KKD";
		phno=2345612901;
		System.out.println("Person Details are: "+pid+ " "+pname+" "+edu+" "+ads+" "+phno);
	}
	void qualificationDetails()
	{
		qual="B.tech";
		System.out.prinln("Qualification Details are: " +qual);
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