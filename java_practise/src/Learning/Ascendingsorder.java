package Learning;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ascendingsorder {

	public static void main(String[] args) 
	{
	      
		int[] a = {10,45,5,99,44,93,95};
		int[] b = {34,14,79,34,67,45,97,77};

		/* List<Integer> list = new ArrayList<>();
		 
		 for(int i:a) list.add(i);
		 for(int i:b) list.add(i);
		 
		Collections.sort(list);
	    System.out.print(list +" "); */
		
		//Format 1
		/*
		Set<Integer> ts= new TreeSet<Integer>();
		
		for(int i: a)ts.add(i);
		for(int i:b)ts.add(i);
		System.out.println(ts);
		*/
		
		//Format 2
		List<Integer> list = new ArrayList<Integer>();
		
		for(int i:a) list.add(i);
		for(int i:b) list.add(i);
		
		Collections.sort(list);
		System.out.println("Ascensing Order: " +list);
		
		Collections.reverse(list);
		System.out.println("Descending Order:" +list);
		
		
		
		
		
		
		
				
		
}

}
