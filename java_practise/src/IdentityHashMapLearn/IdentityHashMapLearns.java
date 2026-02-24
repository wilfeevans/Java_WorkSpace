package IdentityHashMapLearn;

import java.util.IdentityHashMap;

public class IdentityHashMapLearns {

	public static void main(String[] args) 
	{
	
		IdentityHashMap map = new IdentityHashMap();
		
		Integer I1= new Integer(10);
		Integer I2= new Integer(10);
		
		map.put(I1,"sam");
		map.put(I2,"David");
		
		System.out.println(map);
		
		
		
		
		

	}

}
