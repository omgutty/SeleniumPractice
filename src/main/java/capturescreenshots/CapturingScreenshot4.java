package capturescreenshots;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import helper.Utility;

public class CapturingScreenshot4 {

	public static void main(String[] args) {
	
		
		WebDriver driver=Utility.startBrowser("https://freelance-learn-automation.vercel.app/login");
		
		Utility.captureScreenshot(driver);
		
		driver.findElement(By.id("email1")).sendKeys("admin@email.com");
		
		Utility.captureScreenshot(driver);
		
		
		

	}

}
