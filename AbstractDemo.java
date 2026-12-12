// Abstract classes and methods demo

import java.io.*;
abstract class Shape
{
	double width;
	double height;
	Shape(double width,double height)
	{
		this.width=width;
		this.height=height;
	}
	public final double getWidth()
	{
		return width;
	}
	public final double getHeight()
	{
		return height;
	}
	
	abstract double getArea();
}
class Rectangle extends Shape
{
	Rectangle(double width,double height)
	{
		super(width,height);
	}
	final double getArea()
	{
		return this.getWidth()*this.getHeight();
	}
}
class Square extends Shape
{
	Square(double side)
	{
		super(side,side);
	}
	final double getArea()
	{
		return this.getWidth()*this.getHeight();
	}
}
class AbstractDemo
{
	public static void main(String[] args)
	{
		Shape s1=new Rectangle(10,40);
		Shape s2=new Square(20);
		System.out.println("width of s1: "+s1.getWidth());
		System.out.println("height of s1: "+s1.getHeight());
		System.out.println("width of s2: "+s2.getWidth());
		System.out.println("height of s2: "+s2.getHeight());

		
  		System.out.println("Area of the rectangle is: "+s1.getArea());
		System.out.println("Area of Square is: "+s2.getArea());
	}
}
