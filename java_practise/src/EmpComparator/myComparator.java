package EmpComparator;

import java.util.Comparator;

public class myComparator implements Comparator
{

	@Override
	public int compare(Object obj1, Object obj2) 
	{
		Employee  e1=(Employee) obj1;
		Employee  e2=(Employee) obj2;
		
		String ename1= e1.name;
		String ename2= e2.name;
		
		return ename1.compareTo(ename2);
		
	}

}
