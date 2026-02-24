package Interview;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DuplicateCharacters {

	public static void main(String[] args) 
	{
	
		 //Write a program to find and print the duplicate characters in a string along with their counts.
		
		String str = "jfdjfdfkfjkdfjdfjdkfjdkfueueuureureur";
	     int count =0;
		 Pattern p= Pattern.compile("u");
		 Matcher m= p.matcher(str);
		 while(m.find())
		 {
			System.out.println(m.group());
			 count ++;
			 
		 }
            
		    		  
		 System.out.println("Total count of U is:"+count);
	}

}
