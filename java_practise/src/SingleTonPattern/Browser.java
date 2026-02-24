package SingleTonPattern;

public class Browser
{
	//Singleton Pattern will hold a private instance variable
	private static Browser browser;
	
	//Singleton Pattern will hold a private constructor
	
	private Browser()
	{
		
		
	}
	
    // Singleton constructor will hold a static method
	
	public static Browser getInstance()
	{
		if(browser==null)
		{
			synchronized(Browser.class)
			{
				if(browser==null)
				{
					browser = new Browser();
				}
			}
			
		}
		
		return browser;
		
	}
	
	public void displayMessage()
	{
		System.out.println("Browser Info");
		
	}
	

}
