package handlewindows;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import helper.Utility;

public class HandleMultipleTabsWindows2 
{

	public static void main(String[] args) throws InterruptedException 
	{
		
		
		WebDriver driver=Utility.startBrowser("https://freelance-learn-automation.vercel.app/login");
		
		driver.manage().window().maximize();
		
		String parentWindowHandle=driver.getWindowHandle();

		System.out.println("Parent Window Handle "+parentWindowHandle);
		
		List<WebElement> allFooterLinks=driver.findElements(By.xpath("//div[@class='footer-div']//a"));
		
		for(WebElement ele:allFooterLinks)
		{
			ele.click();
			
			Thread.sleep(1000);
		}
		
		Set<String> allWindow=driver.getWindowHandles();
		
		String expectedTitle="Facebook";
		
		for(String child:allWindow)
		{
			driver.switchTo().window(child);
			
			String title=driver.getTitle();
			
			if(title.contains(expectedTitle))
			{
				System.out.println("Found Desired Tab With Title");
				break;
			}
			
		}
		
		driver.findElement(By.xpath("(//input[@name='email'])[2]")).sendKeys("mukesh@gmail.com");
		
		driver.findElement(By.xpath("(//input[@name='pass'])[2]")).sendKeys("sample");
		
		driver.switchTo().window(parentWindowHandle);
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
