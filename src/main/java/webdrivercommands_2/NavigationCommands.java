package webdrivercommands_2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationCommands {

	public static void main(String[] args) 
	{
		
		/*
		 *  get method is coming from WebDriver interface
		 *  
		 *  .navigate().to("") is coming from Navigation Interface
		 * 
		 */
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://freelance-learn-automation.vercel.app/login");
		
		driver.get("https://www.selenium.dev/");
		
		driver.get("https://mvnrepository.com/");
		
		driver.get("https://mvnrepository.com/");
		
		driver.navigate().back();
		
		driver.navigate().back();
		
		driver.navigate().back();
		
		driver.navigate().forward();
		
		driver.navigate().forward();
		
		driver.navigate().refresh();
		
		driver.navigate().refresh();
		
		driver.navigate().to("http://www.gmail.com");
		
	}

}
