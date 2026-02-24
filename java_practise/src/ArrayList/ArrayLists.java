package ArrayList;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.SortedSet;

public class ArrayLists {

	public static void main(String[] args) 
	{
	
		ArrayList al= new ArrayList();
		al.add("s");
		al.add("d");
		al.add("b");
		al.add("z");
		al.add("c");
		
		System.out.println(al);
		Collections.sort(al);
		System.out.println(al);
				
		System.out.println(Collections.binarySearch(al,"y"));
		
				
		
		
		
		

	}

}
