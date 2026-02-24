package BinarySearch;

import java.util.ArrayList;
import java.util.Collections;

public class BInarySearchCustomizedSorting {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		
		ArrayList l= new ArrayList();
		l.add(94);
		l.add(34);
		l.add(73);
		l.add(23);
		l.add(91);
		l.add(97);
		l.add(2);
		l.add(21);
		System.out.println(l);
		Collections.sort(l);
		System.out.println("Ascending Order:" + l);
		Collections.sort(l,new myComparator());
		System.out.println("Descending Order:" + l);
		System.out.println(Collections.binarySearch(l,73, new myComparator()));
		System.out.println(Collections.binarySearch(l,72, new myComparator()));

	}

}
