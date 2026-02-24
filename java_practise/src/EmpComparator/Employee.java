package EmpComparator;

public class Employee implements Comparable
{

		public String name;
		public int id;
		
		Employee(String name, int id)
		{
			 this.name= name;
			 this.id= id;
		}
		
		
		public String toString()
		{
			return name +"============="+ id;
		}
		

		
			@Override
			public int compareTo(Object obj) 
			{
				  Integer id1= this.id;
				  Employee e=(Employee) obj;
				  Integer id2=e.id;
				   if(id1<id2)
				   {
					   return +1;
				   }
				  
				   else if(id1>id2)
				   {
					   return -1;
				   }
				   
				   else
				   {
					   return id1.compareTo(id2);
				   }
				
			        
				
			}
			
			
		
		
		

}

