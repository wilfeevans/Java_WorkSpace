package String;

public class StringBufferProcess {

	public static void main(String[] args) 
	{
	
		String s1= "You cannot change me";
		final String s2="You cannot";
		String s3=s2 + " " + "change me";
		System.out.println(s3);
		System.out.println(s3==s1);
		
	     String s5= "you cannot";
		 String s6=" change me";
		 		 
		 String s7= s5 + s6;
		 System.out.println(s1==s7);
		 
		 String s8= "You cannot" +" " + "change me";
		 System.out.println(s8==s1);
		 
		 
		
		

	}

}
