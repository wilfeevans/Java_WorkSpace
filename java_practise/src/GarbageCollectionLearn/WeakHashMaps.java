package GarbageCollectionLearn;

import java.util.WeakHashMap;

public class WeakHashMaps
{
	public static void main(String[] args) 
	{
	    WeakHashMap  hm= new WeakHashMap();
		temp t=new temp();
		hm.put(t,"Sample");
		System.out.println(hm);
		t=null;
		System.gc();
		System.out.println(hm);
		
	}
	
	
	static class temp
	{
		public String toString()
		{
			return "hello";
		}
		
		public void finalize()
		{
			System.out.println("I am finalize method");
		}
	}


}
