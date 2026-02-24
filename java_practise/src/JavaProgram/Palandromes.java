package JavaProgram;

import java.util.Comparator;
import java.util.TreeSet;

public class Palandromes {

	public static void main(String[] args) 
	{
	
		 TreeSet ts= new TreeSet(new myComparators());
		 ts.add("W");
		 ts.add("I");
		 ts.add("L");
		 ts.add("F");
		 ts.add("R");
		 ts.add("E");
		 ts.add("D");
		 System.out.println(ts);
		 
		 

	}

		
}

class myComparators implements Comparator
{

	public int compare(Object obj1, Object obj2) 
	{
		   String str1= obj1.toString();
		   String str2= obj2.toString();
		   return -1;
		
	}
	 
	
}




