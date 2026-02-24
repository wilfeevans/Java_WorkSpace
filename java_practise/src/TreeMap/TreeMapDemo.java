package TreeMap;

import java.util.TreeMap;

public class TreeMapDemo {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		TreeMap m= new TreeMap(new TestingComparator());
		m.put("Durga",101);
		m.put("Wilfred",109);
		m.put("Sweet",107);
		m.put("Lion", 120);
		System.out.println(m);
		

	}

}
