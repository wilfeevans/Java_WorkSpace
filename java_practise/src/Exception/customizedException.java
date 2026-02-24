package Exception;

class oldageexp  extends RuntimeException
{
	oldageexp(String str)
	{
		super(str);
	}
}
class youngageexp extends RuntimeException
{
	youngageexp(String str)
	{
		super(str);
	}
	
}
class customizedException 
{

	public static void main(String[] args) 
	{
	
		int i= Integer.parseInt("70");
		
		if(i>60) 
		{
			throw new oldageexp("very old age");
		}
		
		else if(i<18)
		{
			throw new youngageexp("very young age");
		}
		
		else
		{
			System.out.println(" please do not register");
		}
		

	}

}
