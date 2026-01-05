package handleframes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import helper.Utility;

public class HandleFrames {
	
	/*
	 *  Where you have seen method overloading in Selenium?
	 *  
	 *  while switching to frame
	 * 
	 */

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver=Utility.startBrowser("https://www.redbus.in/");

		driver.findElement(By.xpath("//div[text()='Account']")).click();
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//button[text()='Log in']")).click();
		
		Thread.sleep(3000);
		
		//driver.switchTo().frame(0); // not recommended if application have multiple frames
		
		//driver.switchTo().frame("name or id"); // use only if you find id or name which is not dynamic
		
		WebElement frameElement=driver.findElement(By.xpath("//iframe[@title='Sign in with Google Button']"));
		
		driver.switchTo().frame(frameElement); // recommended
		
		driver.findElement(By.xpath("//span[text()='Sign in with Google']")).click();
		
		// this will change the focus to main frame or main content
		driver.switchTo().defaultContent();
		
	}

}
