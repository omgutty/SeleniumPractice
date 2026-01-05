package webelementcommands_4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementCommands {

	public static void main(String[] args) throws InterruptedException 
	{
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://freelance-learn-automation.vercel.app/login");
		
		WebElement username=driver.findElement(By.name("email1"));
		
		String placeHolderValue=username.getAttribute("placeholder");
		
		System.out.println("Placeholder is "+placeHolderValue);
		
		String cssValue=username.getCssValue("border");
		
		System.out.println("Border is "+cssValue);
		
		
	}

}
