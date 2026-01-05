package handlewindows;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import helper.Utility;

public class HandleMultipleTabsWindows 
{

	public static void main(String[] args) throws InterruptedException 
	{
		
		WebDriver driver=Utility.startBrowser("https://freelance-learn-automation.vercel.app/login");
		
		String parentWindowHandle=driver.getWindowHandle();

		System.out.println("Parent Window Handle "+parentWindowHandle);
		
		driver.findElement(By.xpath("//a[contains(@href,'facebook')]")).click();
		
		Set<String> allWindowHandle=driver.getWindowHandles();
		
		System.out.println("All Window Handles "+allWindowHandle);
		
		// Option 1 - Set To List Conversion
		
		List<String> list=new ArrayList<String>(allWindowHandle);
		
		list.get(0); // parent window
		
		String child=list.get(1); // child window
		
		driver.switchTo().window(child);
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//input[@name='email'])[2]")).sendKeys("mukesh@gmail.com");
		
		Thread.sleep(1000);
		
		driver.switchTo().window(parentWindowHandle);
		
		Thread.sleep(1000);
		
		//driver.switchTo().window(list.get(0));
		
		driver.findElement(By.id("email1")).sendKeys("admin@email.com");
		
		Thread.sleep(1000);
		
		driver.switchTo().window(child);
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//input[@name='pass'])[2]")).sendKeys("sample");
		
		driver.quit(); // which exception we will get ?
		
		Thread.sleep(1000);
		
		driver.switchTo().window(parentWindowHandle);
		
		driver.findElement(By.id("password1")).sendKeys("admin@123");
		
		Thread.sleep(1000);
		
		driver.findElement(By.className("submit-btn")).click();
		
		//driver.quit();
		

	}

}
