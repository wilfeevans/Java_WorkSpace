package NavigableSet;

import java.util.TreeSet;

public class navigablesets {

	public static void main(String[] args) 
	{
	
		TreeSet<Integer> t= new TreeSet<Integer>();
		t.add(3000);
		t.add(2000);
		t.add(1000);
		t.add(9000);
		t.add(6000);
		t.add(2500);
		t.add(1500);
		t.add(7500);
		System.out.println(t);
		System.out.println(t.descendingSet());
		System.out.println(t.floor(9000));
		System.out.println(t.lower(6000));
		System.out.println(t.higher(1000));
		System.out.println(t.ceiling(2500));
		System.out.println(t.pollFirst());
		System.out.println(t.pollLast());

	}

}
