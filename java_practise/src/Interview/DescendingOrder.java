package Interview;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

public class DescendingOrder {

	public static void main(String[] args) 
	{
	
	    int[] array1 = {7483743,85585585,-84844,22452,-216171,332222,-12111119};
	    int[] array2 = {356336,172272,-122343,1389393,-2333349};
	    
	    TreeSet<Integer>  ts= new TreeSet<>();
	    for(int i=0; i<array1.length; i++)
	    {
	    	ts.add(array1[i]);
	    }
		
	    for(int i=0; i<array2.length; i++)
	    {
	    	ts.add(array2[i]);
	    }
	    	
	    System.out.println("AscendingOrder = " + ts);
	   
	    List<Integer> list = new ArrayList<>();
	    for(Integer value :ts)
	    {
	    	 list.add(value);
	    	
	    }
	    
	    Collections.reverse(list);
	    System.out.println("Descending Order = " +list);
	    
	    
	    
	}
	
}
	class myComparator implements Comparator
	{
	     public int compare(Object obj1, Object obj2)
	     {
	    	 Integer I1 = new Integer((int)obj1);
	    	 Integer I2 = new Integer((int)obj2);
	    	 return  I2.compareTo(I1);
	     }
	     
		
	}


