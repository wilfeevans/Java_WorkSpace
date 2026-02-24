package NavigableSetLearn;

import java.util.TreeSet;

public class NavigableSetLearning {

	public static void main(String[] args) 
	{
	
		  TreeSet   ts= new TreeSet();
		  ts.add(7000);
		  ts.add(5000);
		  ts.add(9000);
		  ts.add(2000);
		  ts.add(6700);
		  
		  System.out.println(ts);  //2000,5000,6700,7000,9000
		  
		  System.out.println(ts.floor(5000));  //5000
		  System.out.println(ts.lower(5000));   //2000
		  System.out.println(ts.ceiling(6700));  //6700
		  System.out.println(ts.higher(7000));   //9000
		  
		  System.out.println(ts.pollFirst());   //2000
		  System.out.println(ts.pollLast());    //9000
		  
		  System.out.println(ts.descendingSet());  //7000,6700,5000
		
		
		

	}

}
