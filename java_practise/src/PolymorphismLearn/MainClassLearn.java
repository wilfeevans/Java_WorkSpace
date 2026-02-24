package PolymorphismLearn;

import java.io.IOException;

public class MainClassLearn {

	public static void main(String[] args) throws IOException 
	{
		
		ParentRef p1= new ParentRef();
		p1.m1();
		p1.m2(10);
		
		
		ChildRef c1= new ChildRef();
		c1.m1();
		c1.m3(20);
		
		ParentRef pp1= new ChildRef();
		pp1.m1();
		pp1.m2(30);
		
		pp1.m4(20,40);
		

	}

}
