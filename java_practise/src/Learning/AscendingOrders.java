package Learning;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

public class AscendingOrders {

	public static TreeSet ts;
	public static void main(String[] args) 
	{
		      int[] value= {31,12,52,15,72,27,73,24};
		      ts= new TreeSet(new myComparator());
		      
		      for(int i=0; i<value.length; i++)
		      {			  
			         ts.add(value[i]); 			 		  
		      
		      }
		  
		  System.out.println(ts);
	     
   	}
	
	
		
	
	
}
