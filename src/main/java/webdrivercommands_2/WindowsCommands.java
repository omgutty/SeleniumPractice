package webdrivercommands_2;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowsCommands {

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
		
		driver.manage().window().maximize();
		
		driver.manage().window().minimize();
		
		driver.manage().window().maximize();
		
		driver.manage().window().minimize();
	
		driver.manage().window().maximize();
		
		driver.manage().window().minimize();
		
		driver.manage().window().fullscreen();
		
		Dimension dimen=new Dimension(200, 200);
		
		driver.manage().window().setSize(dimen);
		
		// explore positions
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
