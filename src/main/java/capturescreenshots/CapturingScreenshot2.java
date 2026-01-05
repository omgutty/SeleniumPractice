package capturescreenshots;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import helper.Utility;

public class CapturingScreenshot2 {

	public static void main(String[] args) {
	
		
		WebDriver driver=Utility.startBrowser("https://freelance-learn-automation.vercel.app/login");
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		
		File src=ts.getScreenshotAs(OutputType.FILE);
		
		File destination=new File(System.getProperty("user.dir")+"/Screenshots/Screenshot_"+Utility.getCurrentDateTime()+".png");
		
		try 
		{
			FileHandler.copy(ts.getScreenshotAs(OutputType.FILE), destination);
			
		} catch (IOException e) 
		{
			System.out.println("Failed To Capture Screenshot "+e.getMessage());
		}
		
		driver.quit();
		

	}

}
