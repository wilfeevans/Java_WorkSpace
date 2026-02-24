package PolymorphismLearn;

import java.io.EOFException;

import Exception.nullpointerexception;

public class ChildRef extends ParentRef
{
	
	protected Integer m1()throws NullPointerException
	{
		System.out.println("I am Child with no argument");
		return 0;
		
	}
	
	public void m3(int a)
	{
		System.out.println("I am Child with single argument");
	}
	
	public static void m4(int a, int b)
	{
		
		System.out.println("I am child with double argument");
	}


}
