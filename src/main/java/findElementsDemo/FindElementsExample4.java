package findElementsDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsExample4 
{

	public static void main(String[] args) throws InterruptedException 
	{	
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://freelance-learn-automation.vercel.app/signup");
		
		Thread.sleep(2000);
		
		driver.findElements(By.xpath("//label[@class='interest']")).get(0).click();
		
		driver.findElement(By.xpath("//label[@class='interest']")).click();
		
	
	}

}
