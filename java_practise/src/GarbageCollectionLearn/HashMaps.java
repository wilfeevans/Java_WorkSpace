package GarbageCollectionLearn;

import java.util.HashMap;

public class HashMaps {

	public static void main(String[] args) 
	{
	    HashMap  hm= new HashMap();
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
