package Comparable;

import java.util.Arrays;

public class ComparableLearn {

	public static void main(String[] args) 
	{
	    Student[] students= {
		new Student(1, "Wilfred", 790),
		new Student(2, "Sam", 900),
		new Student(3, "Lee", 590),
		new Student(4, "Paul", 950),
		new Student(5, "Davis", 400)
		};
		
		Arrays.sort(students);
		
		System.out.println("Students sorted according to marks");
		for(Student s:students)
		{
			System.out.println(s);
		}
		
		

	}

}
