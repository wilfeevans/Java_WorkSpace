package CollectionsBinarySearch;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.TreeSet;

public class BinarySearchDemo {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		
		ArrayList t=new ArrayList();
		t.add(45);
		t.add(12);
		t.add(49);
		t.add(91);
		t.add(71);
		t.add(54);
		t.add(82);
		t.add(94);
		System.out.println("Insertion Order:" + t);
		Collections.sort(t);
		System.out.println("===========Ascending Order=================");
		System.out.println("Ascending Order:" + t);
		System.out.println("***Binary Search for the given value of 54****");
		System.out.println(Collections.binarySearch(t, 54));
		System.out.println("***Binary Search for the given value of 75****");
		System.out.println(Collections.binarySearch(t, 75));
		Collections.sort(t,new myComparator());
		
		System.out.println("===========Dscending Order=================");
		System.out.println("Descending Order:" +t);
		System.out.println("***Binary Search for the given value of 49****");
		System.out.println(Collections.binarySearch(t,49,new myComparator()));
		System.out.println(Collections.binarySearch(t,85,new myComparator()));
		Collections.reverse(t);
		System.out.println(t);
		Collections.sort(t,Collections.reverseOrder());
		System.out.println(t);
		

	}

}
