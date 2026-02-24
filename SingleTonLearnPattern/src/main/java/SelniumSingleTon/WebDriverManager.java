package SelniumSingleTon;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverManager 
{
	private static WebDriverManager instance;
	private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
	
	private WebDriverManager()
	{
		
	}
	
	public static void initDriver(String browser)
	{
		switch (browser) {
		case "chrome": 
			     tlDriver.set(new ChromeDriver());
			     break;
			     
	    case "firefox":
		         tlDriver.set(new FirefoxDriver());
		         break;
			
	    case "edge":
	         tlDriver.set(new EdgeDriver());
	         break;
			
		default:
			throw new IllegalArgumentException("No Browser Available: " + browser);
		}
		
		
	}
	
	public static WebDriverManager getInstance(String browser)
	{
		if(instance==null)
		{
			synchronized (WebDriverManager.class) {
				if(instance==null)
				{
					instance = new WebDriverManager();
					
				}
			}
		}
		
		if(tlDriver.get()==null)
		{
			initDriver(browser);
		}
		 return instance;
	}
	
	
	public WebDriver getDriver()
	{
		return tlDriver.get();
	}
	
	public static void quitBrowser()
	{
		if(tlDriver.get()!=null)
		{
			tlDriver.get().quit();
			tlDriver.remove();
			
		}
	}
	
	
	
	
	

}
