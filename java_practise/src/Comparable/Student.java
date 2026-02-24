package Comparable;

public class Student implements Comparable<Student> {
	
	int id;
	String name;
	int marks;
	   
	Student(int id, String name, int marks)
	{
		this.id=id;
		this.name=name;
		this.marks=marks;
	}
	
	
	@Override
	public int compareTo(Student others) {
		
		 return  Integer.compare(this.marks,others.marks);
	
	}
	
	public String toString()
	{
		return id +"==="+  name  +"===="+  marks;
	}


	
	
	

}
