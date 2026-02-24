package ConcurentHashMap;

import java.util.Iterator;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapLearn implements Runnable {

	public void run() {};
	static ConcurrentHashMap<String,Object>  con =	new ConcurrentHashMap<String,Object>();
	
	class HashMapLearn extends ConcurrentHashMapLearn
	{
	public void run()
	{
		con.put("a",200);
	}
	
	}
	public static void main(String[] args) 
	{
	
	    //Thread t= new Thread();
	   // t.start();
		ConcurrentHashMapLearn conmap= new ConcurrentHashMapLearn();
		HashMapLearn cons= conmap.new HashMapLearn();
	    Thread t = new Thread();
	    t.start();
	    
	    con.put("b", 300);
	    con.put("S",400);
	    con.put("f", 500);
	    
	    
	   Iterator<Entry<String,Object>> itr = con.entrySet().iterator();
	    while(itr.hasNext())
	    {
	    	 Entry<String,Object> itrss = itr.next();
	    	 
	    		 System.out.println(itrss.getKey() +"="+ itrss.getValue());
	    	 
	    	
	    }
	    	
		

	}

}
