package InterviewPractise;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DuplicateValue {

	public static void main(String[] args)
	{
	     String str =" hdjkfhdjkfhdjfhdjfjjf";
	     int count=0; 
	     Pattern p= Pattern.compile("h");
	     Matcher m= p.matcher(str);
	     
	     while(m.find())
	     {
	    	 System.out.println(m.group());
	    	 count++;
	     }
	     
	     System.out.println("Duplicate Value :" +count);
	}

}
