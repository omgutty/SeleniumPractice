package explicitwait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitDemo2 {

	public static void main(String[] args) {
		
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-use-explicit-wait-in-selenium.html");
		
		driver.findElement(By.xpath("//button[normalize-space()='Click me to start timer']")).click();
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		
		boolean status=false;
		
		try 
		{
			wait.until(ExpectedConditions.textToBe(By.xpath("//p[@id='demo']"), "Mukesh"));
			status=true;
			
		} catch (TimeoutException e) 
		{
			System.out.println(e.getMessage());
		}

		if(status)
		{
			System.out.println("Text is present");
		}
		else
		{
			System.out.println("Text is not present");
		}
		
	}

}
