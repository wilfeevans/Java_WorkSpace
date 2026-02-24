package Constructor;

public class StudentConstructor {
	
	String name;
	int age;
	StudentConstructor(String name, int age)
	{
	   this.name=name;
	   this.age=age;
	}
	
	public String toString()
	{
		 
		return (name +"=============="+age);
	}
	
	

	public static void main(String[] args) {
		
		StudentConstructor st1= new StudentConstructor("Wilfred",23);
		StudentConstructor st2= new StudentConstructor("Aayush",21);
        System.out.println(st1.toString());
        System.out.println(st2.toString());
	}

}
