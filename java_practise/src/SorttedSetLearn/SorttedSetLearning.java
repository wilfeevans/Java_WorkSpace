package SorttedSetLearn;

import java.util.LinkedHashSet;
import java.util.SortedSet;
import java.util.TreeSet;

public class SorttedSetLearning{

	public static void main(String[] args)
	{
	
		SortedSet<String> ts=   new TreeSet();
		
		ts.add("10");
		ts.add("76");
		ts.add("15");
		ts.add("92");
		ts.add("34");   
		ts.add("45");   
		ts.add("77");
		ts.add("32");  //9,10,15,
		ts.add("90");
		ts.add("24");
		ts.add("54");
		
		System.out.println(ts);
		System.out.println(ts.first()); //10
		System.out.println(ts.last());  //92
		System.out.println(ts.headSet("34"));  //10, 15, 24, 32,
		System.out.println(ts.tailSet("34"));  //34, 45, 54, 76, 77, 90, 92
		System.out.println(ts.subSet("34", "92"));  //34,45, 54, 76, 77, 90
		
		

	}

}
