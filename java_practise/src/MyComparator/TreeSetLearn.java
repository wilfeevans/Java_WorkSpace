/**
 * 
 */
package MyComparator;

import java.util.TreeSet;

/**
 * 
 */
public class TreeSetLearn {

	/**
	 * @param args
	 */
	public static void main(String[] args) 
	{
	     TreeSet ts= new TreeSet(new MyComparators());
	     ts.add("W");
	     ts.add("A");
	     ts.add("Z");
	     ts.add("B");
	     ts.add("K");
	     
	     System.out.println(ts);
	     
	     
	}
	
	}
