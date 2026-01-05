package handlealerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import helper.Utility;

public class HandleJSAlert {

	public static void main(String[] args) throws InterruptedException 
	{
		
	WebDriver driver=Utility.startBrowser("https://the-internet.herokuapp.com/javascript_alerts");
		
	driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
	
	Thread.sleep(2000);
	
	Alert alt=driver.switchTo().alert();
	
	// returns the text of alert
	String alertText=alt.getText();
	
	System.out.println("Text of alert is "+alertText);
	
	if(alertText.contains("Alert"))
	{
		System.out.println("Validation Pass");
	}
	else
	{
		System.out.println("Validation Fail");
	}
	
	// click on ok button
	alt.accept();
	
	// cancel or no button
	//alt.dismiss();
	
	// type on prompt
	//alt.sendKeys("");
	
	
	
	}

}
