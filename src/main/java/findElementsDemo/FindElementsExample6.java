package findElementsDemo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsExample6 
{

	public static void main(String[] args) throws InterruptedException 
	{	
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://freelance-learn-automation.vercel.app/signup");
		
		Thread.sleep(2000);
		
		List<WebElement> allCheckboxes=driver.findElements(By.xpath("//label[@class='interest']"));
		
		// for loop
		
		for(int i=0;i<allCheckboxes.size();i++)
		{
			
			WebElement ele=allCheckboxes.get(i);
			
			String text=ele.getText();
			
			System.out.println("Text From Checkboxes "+text);
			
			if(text.equalsIgnoreCase("Selenium")) 
			{
				ele.click();
				
				break;
			}
			
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
	}

}
