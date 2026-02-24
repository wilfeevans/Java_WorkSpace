package Map;

import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class HashMapLearn extends Thread{

	   static ConcurrentHashMap<String,Integer> hm= new ConcurrentHashMap<String,Integer>();
	   
	   public void run()
	   {
	   hm.put("f",200);
	   }
	
	public static void main(String[] args)
	{
	   
		HashMapLearn hml= new HashMapLearn();
		Thread t= new Thread(hml);
		t.start();
		
		hm.put("c",300);
		hm.put("k",700);
		hm.put("p",900);
		hm.put("s",400);
		hm.put("a",200);
		
	  Set<Entry<String,Integer>> hmo =  hm.entrySet();
		
	        for(Entry<String,Integer> itr: hmo)
	        {
	        	   System.out.println(itr.getKey() +"="+ itr.getValue());
	        }
		

	}

}
