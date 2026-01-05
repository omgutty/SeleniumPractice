package findElementsDemo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsExample8 
{

	public static void main(String[] args) throws InterruptedException 
	{	
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.naukri.com/");
		
		List<WebElement> allLinks=driver.findElements(By.xpath("//a[@href]"));
		
		int count=allLinks.size();
		
		System.out.println("Number of links on this page "+count);
		
		for(WebElement ele:allLinks)
		{
			
			Thread.sleep(100);
			
			String href=ele.getAttribute("href");	
			
			System.out.println("Link href "+href);
			
			System.out.println("************");
		}
		
	}

}
