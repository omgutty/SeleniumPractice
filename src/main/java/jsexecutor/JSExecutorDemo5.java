package jsexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import helper.Utility;

public class JSExecutorDemo5 {

	/*
	 *  Whenever you need additional func which selenium does not support by default
	 *  you can take help of JS and execute within ur script using JSExecutor
	 * 
	 * 
	 */
	
	public static void main(String[] args) throws InterruptedException 
	{
		
		WebDriver driver=Utility.startBrowser("https://manos.malihu.gr/repository/custom-scrollbar/demo/examples/complete_examples.html");
		
		WebElement ele=driver.findElement(By.tagName("textarea"));
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		Thread.sleep(2000);
		
		js.executeScript("arguments[0].scrollIntoView(true)",ele);
		
		Thread.sleep(2000);
		
		js.executeScript("arguments[0].value='arguments[1]",ele,"Om");

		
		
	}

}
