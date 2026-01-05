package handlealerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import helper.Utility;

public class HandleJSAlert4 {

	public static void main(String[] args) throws InterruptedException 
	{
		
	WebDriver driver=Utility.startBrowser("Chrome","https://the-internet.herokuapp.com/javascript_alerts");
		
	driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
	
	Alert alt=driver.switchTo().alert();
	
	String text=alt.getText();
	
	System.out.println("Text Captured From Alert is "+text);
	
	// You wont see sendKeys on Chrome and Edge but you can see on Firefox and Safari
	alt.sendKeys("TestNG");
	
	Thread.sleep(2000);
	
	alt.accept();
	
	String result=driver.findElement(By.xpath("//p[@id='result']")).getText();
	
	System.out.println(result);
	
	}

}
