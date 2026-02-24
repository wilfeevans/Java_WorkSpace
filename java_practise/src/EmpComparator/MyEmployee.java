package EmpComparator;

import java.util.TreeSet;

public class MyEmployee {

	public static void main(String[] args)
	{
		Employee e1= new Employee("Mik", 62 );
		Employee e2= new Employee("Ant", 23 );
		Employee e3= new Employee("Lept", 45 );
		Employee e4= new Employee("Zink", 92 );
		Employee e5= new Employee("Panther", 24 );
		
		TreeSet t= new TreeSet(new myComparator());
				t.add(e1);
		        t.add(e2);
		        t.add(e3);
		        t.add(e4);
		        t.add(e5);
		        
		        System.out.println(t);

	}

}
