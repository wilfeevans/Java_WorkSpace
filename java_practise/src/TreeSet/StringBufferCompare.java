package TreeSet;

import java.util.Comparator;
import java.util.TreeSet;

public class StringBufferCompare {

	public static void main(String[] args) 
	{
		TreeSet t= new TreeSet(new customizedSortting());
		t.add(new StringBuffer("B"));
		t.add(new StringBuffer("A"));
		t.add(new StringBuffer("F"));
		t.add(new StringBuffer("S"));
		t.add(new StringBuffer("W"));
		t.add(new StringBuffer("Q"));
		t.add(new StringBuffer("Z"));
		t.add(new StringBuffer("A"));
		System.out.println(t);
		

	}
	
      
		
	

}
