package ShadowDom;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnShadowDom 
{
	
	public static void main(String[] args) throws InterruptedException 
	{
	WebDriver driver = new ChromeDriver();
	driver.get("https://books-pwakit.appspot.com/explore");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
	
	SearchContext shadow0 = driver.findElement(By.cssSelector("book-app[apptitle='BOOKS']")).getShadowRoot();	
	Thread.sleep(1000);
	shadow0.findElement(By.cssSelector("#input")).sendKeys("Welcome");
		
	
	SearchContext shadow00 = driver.findElement(By.cssSelector("book-app[apptitle='BOOKS']")).getShadowRoot();
	Thread.sleep(1000);
	SearchContext shadow01 = shadow00.findElement(By.cssSelector("book-explore[class='_page']")).getShadowRoot();
	Thread.sleep(1000);
	SearchContext shadow02 = shadow01.findElement(By.cssSelector(" section:nth-child(2) > ul:nth-child(1) > li:nth-child(1) > book-item:nth-child(1)")).getShadowRoot();
	Thread.sleep(1000);
	WebElement ele = shadow00.findElement(By.cssSelector("div[class='info']>book-image:first-of-type"));
		
	((JavascriptExecutor)driver).executeScript("arguments[0].click()",ele);
	
	
	
	
	
	}
}
