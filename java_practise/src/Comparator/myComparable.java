package Comparator;

public class myComparable implements Comparable
{
	int num1;
	myComparable(int num1)
	{
		this.num1= num1;
	}
	

	@Override
	public int compareTo(Object obj1) {
		Integer num2 = (Integer) obj1;
		if(num1<num2)
		{
			return -1;
		}
		
		else if(num1 > num2)
		{
			return +1;
		}
		
		else
		{
			return 0;
		}
		
	}
	
	

}
