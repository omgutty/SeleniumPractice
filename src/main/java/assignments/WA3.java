package assignments;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import helper.Utility;

public class WA3 {

	public static void main(String[] args) {
		
		WebDriver driver=Utility.startBrowser("https://www.selenium.dev/selenium/web/alerts.html#");
		
		//case 1: 
		System.out.println(Utility.captureScreenshotwithstringreturn(driver));
		//System.out.println(Utility.captureScreenshot(driver));
		//this will also print the path, as i have mentioned print the path in method it self, but it will not return 
		
		//case 2: 
		Utility.findandclick(driver, "//a[@id='alert']");
		System.out.println("Text on Alert popup is  : "+Utility.getalerttest(driver)+"-- Clicked on OK");
		
		//case 3: 
		Utility.findandclick(driver, "//a[@id='prompt-with-default']");
		System.out.println("Text on Alert box before dismissing : "+Utility.getalerttestDismiss(driver));
	
		driver.quit();
		
		
	}

}
