package InterviewPractise;

public class ReverseWord {

	public static void main(String[] args)
	{
	    //Program 1
		 String str= "Java Is Easy";
		 
		 String[] st = str.split("");
		 {
		    for(int i=str.length()-1; i>=0; i--)
		    {
		    	 System.out.print(st[i]);
		    }
		 }
		 
		 
		 //Program 2
		 
		  System.out.println();
		  char[] s = str.toCharArray();
		  for(int i=str.length()-1; i>=0; i--)
		    {
		    	 System.out.print(s[i]);
		    }  
		  
		  StringBuffer sb= new StringBuffer(str);
		  sb.reverse();
		  System.out.println();
		  System.out.println(sb);
		
		
		
		

	}

}
