package PolymorphismLearn;

import java.io.IOException;

public class ParentRef
{
    protected Number m1()throws IOException
	{
		System.out.println("I am Parent no argument");
		return 0;
	}
	
	public static void m2(int a)
	{
		System.out.println("I am Parent with single argument");
	}

	
	public static void m4(int a, int b)
	{
		System.out.println("I am Parent with double argument");
	}
	
}
