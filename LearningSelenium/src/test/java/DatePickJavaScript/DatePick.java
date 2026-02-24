package DatePickJavaScript;

import java.time.Duration;
import java.time.Month;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePick {

	public static void main(String[] args) throws InterruptedException
	{
		String month = "June";
		String year = "2023";
		String date = "21";
	
		WebDriver driver= new ChromeDriver();
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Switch to frame
		driver.switchTo().frame(driver.findElement(By.className("demo-frame")));
		driver.findElement(By.xpath("//*[@id=\"datepicker\"]")).click();	
		
				
        while(true)
        {
        	
        	WebElement currentMonth = driver.findElement(By.xpath("//div[@class=\"ui-datepicker-title\"]//span[@class=\"ui-datepicker-month\"]"));
    		WebElement currentYear = driver.findElement(By.xpath("//div[@class=\"ui-datepicker-title\"]//span[@class=\"ui-datepicker-year\"]"));
    		
        int givenyear= Integer.parseInt(year);
    	int currentyear = Integer.parseInt(currentYear.getText());
    	
    	int givenmonth = Month.valueOf(month.toUpperCase()).getValue();
    	int currentmonth = Month.valueOf(currentMonth.getText().toUpperCase()).getValue();
    	
        	
        	if(month.equals(currentMonth.getText()) && year.equals(currentYear.getText()))
        	{
        		break;
        	}       	      
        
        	else if(givenyear >currentyear || (givenyear==currentyear && givenmonth>currentmonth))
        	{
        		//WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
        		//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@data-handler='next']"))).click();
        		driver.findElement(By.xpath("//a[@data-handler='next']")).click(); 
        		
        	}
        	
        	else
        	{
        		//WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
        		//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@data-handler='prev']"))).click();
        		driver.findElement(By.xpath("//a[@data-handler='prev']")).click();
        		        		
        	}
        	
        	       	
        }
		
        List<WebElement> dates= driver.findElements(By.xpath("//table[@class=\"ui-datepicker-calendar\"]/tbody/tr/td"));
    	for(WebElement mydate:dates)
    	{
    		 	
    			 if(mydate.getText().equals(date))
    			 {
    				 mydate.click();
    				 break;
    			 }
    		 
    	}
    	
		

	}

}
