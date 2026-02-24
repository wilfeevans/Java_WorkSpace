package ArrayList;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.TreeSet;

public class arrayListPractise {

	public static void main(String[] args)
	{
	
		ArrayList al=new ArrayList();
		al.add("A");
		al.add("C");
		al.add("A");
		al.add("D");
		al.add("E");
		al.add("A");
		System.out.println(al);
		al.remove(0);
		System.out.println(al);
		System.out.println(al.get(3));
		al.set(0, "A");
		System.out.println(al);
		al.add(3, "G");
		System.out.println(al);
//		TreeSet t= new TreeSet(al);
//		System.out.println(t.descendingSet());
		
		
		
		

	}

}
