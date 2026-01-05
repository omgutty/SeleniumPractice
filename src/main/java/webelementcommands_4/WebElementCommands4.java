package webelementcommands_4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementCommands4 {

	public static void main(String[] args) throws InterruptedException 
	{
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://freelance-learn-automation.vercel.app/login");
		
		driver.findElement(By.id("email1")).sendKeys("admin@email.com");
		
		driver.findElement(By.id("password1")).sendKeys("admin@123");
		
		driver.findElement(By.className("submit-btn")).click();
		
		driver.findElement(By.xpath("//img[contains(@alt, 'menu')]")).click();
		
		Thread.sleep(2000);
		
		// if this class matches with 3 elements 
		//driver.findElement(By.className("nav-menu-item")).click();
		
		driver.findElement(By.xpath("//button[text()='Sign out']")).click();
		
		Thread.sleep(2000);
		
		if(driver.getCurrentUrl().contains("login"))
		{
			System.out.println("Logout Successful");
		}
		else
		{
			System.out.println("Logout Failed");
		}
		
		
	}

}
