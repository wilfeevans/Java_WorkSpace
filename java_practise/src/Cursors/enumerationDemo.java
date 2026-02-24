package Cursors;

import java.util.Enumeration;
import java.util.Vector;

public class enumerationDemo {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		
		Vector v= new Vector();
		v.addElement(20);
		v.addElement(4);
		v.addElement(32);
		v.addElement(72);
		v.addElement(21);
		v.addElement(59);
		System.out.println(v);
		Enumeration e= v.elements();
		while(e.hasMoreElements())
		{
			Integer i=(Integer) e.nextElement();	
			if(i%2==0)
			{
				System.out.println(i);
			}
			
			
		}
		System.out.println(v);
		
		
		
		
		
		
		
		
		
		

	}

}
