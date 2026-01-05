package fluentwaitexample;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import com.google.common.base.Function;

public class FluentWaitDemo {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-use-explicit-wait-in-selenium.html");
		
		driver.findElement(By.xpath("//button[normalize-space()='Click me to start timer']")).click();
		
		 Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
			       .withTimeout(Duration.ofSeconds(20))
			       .pollingEvery(Duration.ofMillis(1000))
			       .ignoring(Exception.class);

			   WebElement desiredElement = wait.until(new Function<WebDriver, WebElement>() 
			   {
			     public WebElement apply(WebDriver driver) 
			     {
			    	 
			    	 WebElement ele=driver.findElement(By.xpath("//p[@id='demo']"));
			    	 
			    	 if(ele.getText().contains("WebDriver"))
			    	 {
			    		 System.out.println("Found element with Current text "+ele.getText());
			    		 return ele;
			    	 }
			    	 else
			    	 {
			    		 System.out.println("Current text "+ele.getText());
			    		 return null;
			    	 }
			    	 
			     }
			   });
			   
			   System.out.println("Current State Of Element "+desiredElement.isDisplayed());
			 
		

	}

}
