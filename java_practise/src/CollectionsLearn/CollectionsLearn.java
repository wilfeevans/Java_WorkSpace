package CollectionsLearn;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class CollectionsLearn {

	public static void main(String[] args) 
	{
	
		ArrayList  arraylist= new ArrayList();
		arraylist.add(34);
		arraylist.add(12);
		arraylist.add(90);
		arraylist.add(45);
		arraylist.add(23);
		arraylist.add(79);
		
		//System.out.println(arraylist);
		Collections.sort(arraylist);
		
		System.out.println(Collections.binarySearch(arraylist, 23));
		System.out.println(arraylist);
		
		Collections.sort(arraylist, new myComparator());
		
		System.out.println(Collections.binarySearch(arraylist, 23, new myComparator()));
		
		//System.out.println(arraylist);
		
		
		
	}
	
	
	
	
	
}




