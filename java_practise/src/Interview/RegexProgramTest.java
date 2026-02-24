package Interview;

public class RegexProgramTest {

	public static void main(String[] args) 
	{
	
		String[] email = {"user@example.com", "123@abc.org", "abc@xyz", "abc@.com", "@abc.com"};
		
		for(int i=0; i<email.length; i++)
		{
		  
			if(email[i].matches("^\\w+\\@\\w+\\.\\w{2,4}$")==true)
			{
				System.out.println(email[i] +"="+ "Valid");
			}
			else
			{
				System.out.println(email[i] +"="+ "InValid");
			}
			
		}
		
		

		
		
		
		

	}

}
