package Constructor;

public class constructorprog {

	String name;
	int age;
	
	constructorprog(String name, int age)
	{
	 this.name=name;
	 this.age=age;			
	}
	
	public static void main(String[] args) 
	{
			
		constructorprog stud1= new constructorprog("Raghul", 34);
		System.out.println(stud1.name);
		System.out.println(stud1.age);
		constructorprog stud2= new constructorprog("Sam", 34);
		System.out.print(stud2.name);
		System.out.print(stud2.age);
		
		
		
		
		
		
		
		
		
		

	}

}
