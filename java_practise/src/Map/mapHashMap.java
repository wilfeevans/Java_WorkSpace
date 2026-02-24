package Map;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class mapHashMap {

	public static void main(String[] args) 
	{
	
		HashMap h=new HashMap();
		h.put("Wilfred", 101);
		h.put("Sam",104);
		h.put("Jack",107);
		h.put("Peter", 102);
		System.out.println(h);
		h.put("Wilfred", 105);
		System.out.println(h);
		Set s1= h.keySet();
		System.out.println(s1);
		Collection c= h.values();
		System.out.println(c);
		Set s= h.entrySet();
		System.out.println(s);
		
		
		Iterator itr= s.iterator();
		while(itr.hasNext())
		{
			Map.Entry m= (Map.Entry) itr.next();
			
			System.out.println(m.getKey() + "*******" + m.getValue());
			
			if(m.getKey().equals("Wilfred"))
			{
				m.setValue(2000);
			}
			
			
			
		}
		
		System.out.println(h); 
		
		
		
		
		
		
		
		
		
		
		

	}

}
