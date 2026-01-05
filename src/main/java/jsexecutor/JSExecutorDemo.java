package jsexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import helper.Utility;

public class JSExecutorDemo {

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
		
		int width=element.getSize().getWidth();
		
		int height=element.getSize().getHeight();
		
		System.out.println("Width "+width+ " Height "+height);
		
		driver.findElement(By.id("persistent")).click();
		

	}

}
