package InterviewPractise;

public class MethodOverloading {

	public static void main(String[] args) 
	{
	   MethodOverloading obj= new MethodOverloading();
	   obj.Student("Wilfred");
	   obj.Student("Wilfred",27);
	   obj.Student("Wilfred", 27, 'M');

	}
	
	public void Student(String name)
	{
		System.out.println("Name:" +name);
		
	}
	
	public void Student(String name, int id)
	{
		System.out.println("Name:" +name  +"ID:" +id);
	}
	
	public void Student(String name, int id, char gender)
	{
		
		System.out.println("Name:" +name +"ID:" +id +"Gender: " +gender);
	}
	
	

}
