package Map;

import java.util.HashMap;
import java.util.WeakHashMap;

public class HashMapDemos {

	public static void main(String[] args) throws InterruptedException
	{
		// TODO Auto-generated method stub
		
		WeakHashMap m= new WeakHashMap();
		Temp t= new Temp();
		m.put(t, "Durga");
		System.out.println(m);
		
		t= null;
		System.gc();
		
		Thread.sleep(1000);
		System.out.println(m);
		
		

	}

}
