package handlealerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import helper.Utility;

public class HandleJSAlert3 {

	public static void main(String[] args) throws InterruptedException 
	{
		
	WebDriver driver=Utility.startBrowser("https://the-internet.herokuapp.com/javascript_alerts");
		
	driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
	
	Alert alt=driver.switchTo().alert();
	
	String text=alt.getText();
	
	System.out.println("Text Captured From Alert is "+text);
	
	alt.dismiss();
	
	String result=driver.findElement(By.xpath("//p[@id='result']")).getText();
	
	System.out.println(result);
	
	}

}
