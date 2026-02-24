package Comparable;

import java.util.TreeSet;

public class comparatorDemo {

	public static void main(String[] args) 
	{
	TreeSet t= new TreeSet(new myComparator());
	t.add("D");
	t.add(new StringBuffer("ABCD"));
	t.add(new StringBuffer("AA"));
	t.add("B");
	t.add(new StringBuffer("CC"));
	System.out.println(t);
	
	

	}

}
