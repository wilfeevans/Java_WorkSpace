package EmpComparator;

import java.util.TreeSet;

public class ClassCastExceptionLearn {

	public static void main(String[] args) 
	{
	   TreeSet t= new TreeSet();
	   t.add(new String("AA"));
	   //String Buffer does'nt implement default natural sorting order
	     //only String and Wrapper Classes are implemented with Comparable interfaces
	     
	   t.add(new StringBuffer("KK"));
	   t.add("SS");
	   
	   System.out.println(t);

	}

}
