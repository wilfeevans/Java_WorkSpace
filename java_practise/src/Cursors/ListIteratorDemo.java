package Cursors;

import java.util.LinkedList;
import java.util.ListIterator;

public class ListIteratorDemo {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		LinkedList l= new LinkedList();
		l.add("Chiru");
		l.add("Naga");
		l.add("Balaya");
		l.add("Panther");
		System.out.println(l);
		
		ListIterator itr= l.listIterator();
		while(itr.hasNext())
		{
			String str=(String) itr.next();
			
			if(str.equals("Chiru"))
			{
				itr.add("Tiger");
			}
			else if(str.equals("Naga"))
			{
				itr.set("Wolf");
			}
			else if(str.equals("Balaya"))
			{
				itr.remove();
			}
		}
		
		System.out.println(l);
		

	}

}
