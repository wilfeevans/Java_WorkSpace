package Exception;

public class CustomizedExceptionCreation extends RuntimeException
{
	String str;
	
	CustomizedExceptionCreation(String str)
	{
		this.str=str;
		
	}

	public static void main(String[] args) 
	{
		
		throw new CustomizedExceptionCreation("my exception ");
		
		
		
		
	}
	
		
	
	
	
	
		
		
		
		
		

	

}
