package findElementsDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsExample5 
{

	public static void main(String[] args) throws InterruptedException 
	{	
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		driver.findElement(By.id("Mukesh")); // this will throw Exception
		
		driver.findElements(By.id("Mukesh")); // this will not throw Exception and we will get empty list
		
	
	}

}
