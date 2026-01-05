package xpathusage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithXPath {

	public static void main(String[] args) 
	{
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://freelance-learn-automation.vercel.app/login");
		
		driver.findElement(By.xpath("//input[contains(@id,'email')]")).sendKeys("admin@email.com");
		
		driver.findElement(By.cssSelector("input[placeholder='Enter Password']")).sendKeys("admin@123");
		
		

	}

}
