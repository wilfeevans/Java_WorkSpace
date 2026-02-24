package Map;

import java.util.HashMap;
import java.util.IdentityHashMap;

public class HashMapDemo {

	public static void main(String[] args) 
	{
		// This program gives the demo about how hashmap and identity hashmap behaves for the same scenario
		
		IdentityHashMap m= new IdentityHashMap();
		Integer I1=new Integer(10);
		Integer I2=new Integer(10);
		m.put(I1, "Durga");
		m.put(I2,"Software");
		System.out.println(m);
		
		
		
		
		

	}

}
