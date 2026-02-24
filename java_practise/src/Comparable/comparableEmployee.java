package Comparable;

import java.util.TreeSet;

public class comparableEmployee {

	public static void main(String[] args) 
	{
	
		employee e1= new employee("Wilfred", 104);
		employee e2= new employee("Ravi", 100);
		employee e3= new employee("Cane", 102);
		employee e4= new employee("Bubble", 105);
		employee e5= new employee("Dimple", 103);
		employee e6= new employee("Sample", 109);
		employee e7= new employee("Lample", 107);
		
		TreeSet  t= new TreeSet(new comparatorEmployee());
		t.add(e1);
		t.add(e2);
		t.add(e3);
		t.add(e4);
		t.add(e5);
		t.add(e6);
		t.add(e7);
		System.out.println(t);
		
		
		

	}

}
