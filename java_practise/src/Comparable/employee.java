package Comparable;

public class employee implements Comparable
{

 String name;
 int eid;
 
 public employee(String name, int eid)
 {
	this.name= name;
	this.eid= eid;
 }
 
public String toString()
{
	
	return name+ "_ _ _ _ " +eid;
	
}
	
	@Override
	public int compareTo(Object obj) 
	{
		int emp_id1= this.eid;
		employee e=(employee) obj;
		int emp_id2= e.eid;
		
		if(emp_id1<emp_id2)
		{
			return -1;
		}
		else if(emp_id1>emp_id2)
		{
			return +1;			
		}
		else
		{
			return 0;
		}
		
	}
	
}
