package Interview;

public class Student {
	
	
	 String name;
	 int age;
	 
	 Student(String name, int age)
	 {
		 this.name = name;
		 this.age = age;
	 }
	 
	 Student(Student s)
	 {
		 this.name = s.name;
		 this.age = s.age;
	 }
	 

	 public void display()
	 {
		 System.out.println("The student name:" + name  +"Age:" +age);
	 }
	public static void main(String[] args) 
	{
	
		 Student st1= new Student("Wilfred",23);
		 st1.display();
		 
		 Student st2 = new Student(st1);
		 st2.age= 45;
		 
		 st2.display();

	}

}
