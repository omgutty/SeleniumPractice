package handlealerts;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import helper.Utility;

public class HandleJSAlert2 {

	public static void main(String[] args) throws InterruptedException, IOException 
	{
		
	WebDriver driver=Utility.startBrowser("https://the-internet.herokuapp.com/javascript_alerts");
		
	driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
	
	// We cant even capture screenshot if alert in open
	
	File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	
	FileHandler.copy(src, new File("./Sample.png"));
	
	}

}
