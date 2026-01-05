package cloudtestingwithlt;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class RunningTestOnCloud 
{

	public static void main(String[] args) throws InterruptedException 
	{
		
		ChromeOptions browserOptions = new ChromeOptions();
		
		browserOptions.setPlatformName("Windows 11");
		
		browserOptions.setBrowserVersion("beta");
		
		HashMap<String, Object> ltOptions = new HashMap<String, Object>();
		
		ltOptions.put("username", "add your username");
		
		ltOptions.put("accessKey", "add your access key");
		
		ltOptions.put("project", "SeleniumTestByMukesh");
		
		ltOptions.put("w3c", true);
		
		ltOptions.put("plugin", "java-java");
		
		browserOptions.setCapability("LT:Options", ltOptions);
		
		String hub="https://hub.lambdatest.com/wd/hub";
		
		URL huburl;
		
		WebDriver driver=null;
		
		try 
		{
			huburl = new URL(hub);
			
			driver=new RemoteWebDriver(huburl, browserOptions); // Difference WebDriver and RemoteWebDriver
			
		} catch (MalformedURLException e) 
		{
			
		}
		
		driver.get("https://freelance-learn-automation.vercel.app/login");
		
		driver.findElement(By.id("email1")).sendKeys("admin@email.com");
		
		driver.findElement(By.id("password1")).sendKeys("admin@123");
		
		driver.findElement(By.className("submit-btn")).click();
		
		driver.findElement(By.xpath("//img[contains(@alt, 'menu')]")).click();
		
		Thread.sleep(2000);
				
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
				
		driver.quit();		
				
				
				
				
				
				
				
				
				
				
				
		
		
	}

}
