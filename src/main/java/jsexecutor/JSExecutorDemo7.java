package jsexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import helper.Utility;

public class JSExecutorDemo7 {

	/*
	 *  Whenever you need additional func which selenium does not support by default
	 *  you can take help of JS and execute within ur script using JSExecutor
	 * 
	 * 
	 */
	
	public static void main(String[] args) 
	{
		
		WebDriver driver=Utility.startBrowser("https://freelance-learn-automation.vercel.app/login");
		
		Utility.highLightElement(driver, driver.findElement(By.id("email1"))).sendKeys("admin@email.com");
		
		Utility.highLightElement(driver, driver.findElement(By.id("password1"))).sendKeys("admin@123");
		
		Utility.highLightElement(driver, driver.findElement(By.className("submit-btn"))).click();
		
		

	}

}
