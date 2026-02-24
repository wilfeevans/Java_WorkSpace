package NavigableMap;

import java.util.TreeMap;

public class NavigableMaps {

	public static void main(String[] args)
	{
	
		TreeMap<String,String> t= new TreeMap<String,String>();
		t.put("C", "Cat");
		t.put("F", "Fan");
		t.put("S","Swam");
		t.put("W","Wax");
		t.put("Q","Queen");
		t.put("A","Apple");
		t.put("D","Dog");
		System.out.println(t);
		System.out.println(t.descendingMap());
		System.out.println(t.floorKey("W"));
		System.out.println(t.lowerKey("E"));
		System.out.println(t.ceilingKey("Q"));
		System.out.println(t.higherKey("F"));
		System.out.println(t.pollFirstEntry());
		System.out.println(t.pollLastEntry());
		System.out.println(t);
		
		
		
		
		
		

	}

}
