package webelementcommands_4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementCommands5 {

	public static void main(String[] args) throws InterruptedException 
	{
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://freelance-learn-automation.vercel.app/login");
		
		WebElement username=driver.findElement(By.id("email1"));
		
		if(username.isDisplayed() && username.isEnabled())
		{
			username.sendKeys("admin@email.com");
		}
		
		driver.findElement(By.id("email1")).sendKeys("admin@email.com");
		
	}

}
