package Cursors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class IteratorDemo {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		ArrayList l=new ArrayList();
		for(int i=0;i<=10;i++)
		{
			l.add(i);
			
		}
		System.out.println(l);
		
		Iterator itr= l.iterator();
		while(itr.hasNext())
		{
			Integer a=(Integer) itr.next();
			
			
			if(a%2==0)
			{
				System.out.println(a);
			}
			else
			{
				itr.remove();
			}
		}
		System.out.println(l);
		
		
		
		
		
		
		
		
		
		
		

	}

}
