package IdentityHashMapLearn;

import java.util.IdentityHashMap;

public class IdentityHashMapLearn {

	public static void main(String[] args) 
	{
		IdentityHashMap map= new IdentityHashMap();
		Integer int1= new Integer(10);
		Integer int2= new Integer(10);
		
		map.put(int1,"Durga");
		map.put(int2,"Soft");
		
		System.out.println(map);


	}

}
