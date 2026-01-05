package jsexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import helper.Utility;

public class JSExecutorDemo3 {

	/*
	 *  Whenever you need additional func which selenium does not support by default
	 *  you can take help of JS and execute within ur script using JSExecutor
	 * 
	 * 
	 */
	
	public static void main(String[] args) 
	{
		
		WebDriver driver=Utility.startBrowser("https://manos.malihu.gr/repository/custom-scrollbar/demo/examples/complete_examples.html");
		
		driver.findElement(By.xpath("//a[normalize-space()='Project on Github']")).click();
	}

}
