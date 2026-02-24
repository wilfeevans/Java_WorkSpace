package GarbageCollectionLearn;

import java.util.WeakHashMap;

public class WeakHashMapLearn {

	public static void main(String[] args) throws InterruptedException 
	{
	
		WeakHashMap wmap= new WeakHashMap();
		Demo d= new Demo();
		wmap.put(d, "Sample");
		
		System.out.println(wmap);
		
		d=null;
		System.gc();
		
		Thread.sleep(5000);
		System.out.println(wmap);


	}

}
