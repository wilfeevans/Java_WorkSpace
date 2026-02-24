package TreeSet;

import java.util.TreeSet;

public class TreesetDemo {

	public static void main(String[] args) 
	{
	
		TreeSet t=new TreeSet(new mycomparator());
		t.add(2);
		t.add(4);
		t.add(9);
		t.add(1);
		t.add(7);
		t.add(3);
		t.add(2);
		t.add(3);
		System.out.println(t);
		
	}

}
