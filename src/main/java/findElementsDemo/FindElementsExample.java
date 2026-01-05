package findElementsDemo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsExample 
{

	public static void main(String[] args) throws InterruptedException 
	{	
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://freelance-learn-automation.vercel.app/signup");
		
		Thread.sleep(2000);
		
		List<WebElement> allCheckboxes=driver.findElements(By.xpath("//label[@class='interest']"));
		
		int count=allCheckboxes.size();
		
		System.out.println("Number of checkboxes "+count);
		
		if(count>5)
		{
			System.out.println("Validation 1 - Passed");
		}
		else
		{
			System.out.println("Validation 1 - Failed");
		}
		

	}

}
