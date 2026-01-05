package webelementcommands_4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementCommands3 {

	public static void main(String[] args) throws InterruptedException 
	{
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://freelance-learn-automation.vercel.app/login");
		
		// this only works with a tag
		driver.findElement(By.linkText("New user? Signup")).click();
		
		//driver.findElement(By.partialLinkText("New user?")).click();
		
	}

}
