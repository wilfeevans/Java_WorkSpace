package OverridingLearn;

public class OverrideConcept {

	public static void main(String[] args)
	{
	
		 Parent p= new Parent();
		 Child c= new Child();
		 Parent pp= new Child();
		 System.out.println("Parent Calling");
		 p.properties();
		 p.marriage();
		 
		 System.out.println("Child Calling");
		 c.marriage();
		 
		 System.out.println("Child Preference with Parent reference");
		 pp.marriage();
		 pp.properties();
		

	}

}
