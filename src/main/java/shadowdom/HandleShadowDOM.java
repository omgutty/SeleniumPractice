package shadowdom;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;

import helper.Utility;

public class HandleShadowDOM {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver= Utility.startBrowser("https://selectorshub.com/xpath-practice-page/");
		
		SearchContext sc=driver.findElement(By.cssSelector("#userName")).getShadowRoot();
		
		Thread.sleep(2000);
		
		sc.findElement(By.cssSelector("#kils")).sendKeys("Selenium");
		
		
	}

}
