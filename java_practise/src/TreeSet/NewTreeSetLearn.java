package TreeSet;

import java.util.TreeSet;

public class NewTreeSetLearn {

	public static void main(String[] args) 
	{
	
		TreeSet ts=new TreeSet();
		ts.add("w");
		ts.add("A");
		ts.add("Z");
		ts.add("B");
		ts.add("X");
		
		System.out.println("Ascending order");
		System.out.println(ts);
		System.out.println("Descending Order");
		System.out.println(ts.descendingSet());
		
		TreeSet<Integer> tss= new TreeSet<>();
		tss.add(12);
		tss.add(56);
		tss.add(15);
		tss.add(97);
		tss.add(9);
		System.out.println(tss);
		System.out.println(tss.lower(56));
		System.out.println(tss.higher(12));
		System.out.println(tss.floor(12));
		System.out.println(tss.ceiling(56));
		System.out.println(tss.headSet(15));
		System.out.println(tss.tailSet(15));
		System.out.println(tss.subSet(15, 97));
		
		
		
		
		
		
		
		

	}

}
