package GarbageCollectionLearn;

import java.util.HashMap;

public class HashMapLearn {

	public static void main(String[] args) 
	{
	
		HashMap map= new HashMap();
		Demo d= new Demo();
		map.put(d, "Sample");
		
		System.out.println(map);
		
		d=null;
		System.gc();
		
		System.out.println(map);
		
		
		
		

	}

}
