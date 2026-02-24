package GarbageCollectionLearn;

import java.util.WeakHashMap;

public class WeakHashLearn {

	public static void main(String[] args)
	{
	
		WeakHashMap map = new WeakHashMap();
		Thread t= new Thread();
		map.put(t, "sample");
		System.out.println(map);
		t=null;
		System.gc();
		
		System.out.println(map);
		
		
		

	}
	

	static class Thread
	{
		public String toString()
		{
			return "hello";
		}

		
		public void finalize()
		{
			System.out.println("Finalize Method");
		}

	}

	
	
}


