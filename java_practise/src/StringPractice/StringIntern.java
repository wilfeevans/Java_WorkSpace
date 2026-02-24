package StringPractice;

public class StringIntern {

	public static void main(String[] args) 
	{
	// Intern command is used to point the string Obj to point from
		//heap to scp
		
		String str="Wilfred";
		String str1= new String("Wilfred");
		
		//System.out.println(str.hashCode());
		//System.out.println(str1.hashCode());
		//System.out.println(str==str1);
		
		System.out.println(System.identityHashCode(str));
		System.out.println(System.identityHashCode(str1));
		
		//str1.intern();
		System.out.println(str==str1.intern());
		
		System.out.println(System.identityHashCode(str));
		System.out.println(System.identityHashCode(str1.intern()));
		
		

	}

}
