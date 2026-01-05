package waitsinselenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WaitsExamples 
{

	//timeouts={implicit=0, pageLoad=300000, script=30000}
	
	public static void main(String[] args) 
	{
		WebDriver driver=new ChromeDriver();
		
		// page load
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		
		// script to resolve
		driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(10));
		
		// implicit wait- webelement
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://freelance-learn-automation.vercel.app/login");
		
		// implicit wait check 2 condition - element should be present and element should be visible
		driver.findElement(By.id("sameer")).sendKeys("admin@email.com");
		
		
	}

}
