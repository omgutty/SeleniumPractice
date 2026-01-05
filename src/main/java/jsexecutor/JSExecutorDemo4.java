package jsexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import helper.Utility;

public class JSExecutorDemo4 {

	/*
	 *  Whenever you need additional func which selenium does not support by default
	 *  you can take help of JS and execute within ur script using JSExecutor
	 * 
	 * 
	 */
	
	public static void main(String[] args) 
	{
		
		WebDriver driver=Utility.startBrowser("https://login.yahoo.com/");
		
		WebElement element=driver.findElement(By.id("persistent"));
		
		//document.getElementById("persistent").click();
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		//js.executeScript("document.getElementById('persistent').click();");
		
		js.executeScript("arguments[0].click();", element);
		
		

	}

}
