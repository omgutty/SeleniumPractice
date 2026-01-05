package webdrivercommands_2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverCommands {

	public static void main(String[] args) 
	{
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://freelance-learn-automation.vercel.app/login");
		
		String title=driver.getTitle();

		System.out.println("Title is "+title);
		
		String currentUrl=driver.getCurrentUrl();
		
		System.out.println("URL is "+currentUrl);
		
		driver.get("https://www.selenium.dev/");
		
		String pageSource=driver.getPageSource();
		
		System.out.println("Source of the page "+pageSource);
	
		driver.quit();  // close all tabs and every associated window-session id will be null and you can not use driver now
		
		//driver.close(); // session id will not be null and you can not use later when you have multiple tabs or windows open
		
		
	}

}
