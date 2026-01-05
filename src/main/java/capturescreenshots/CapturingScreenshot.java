package capturescreenshots;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import helper.Utility;

public class CapturingScreenshot {

	public static void main(String[] args) {
	
		// We will be capturing whenever the test fails and attach to the report - TestNG
		
		WebDriver driver=Utility.startBrowser("https://freelance-learn-automation.vercel.app/login");
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		
		// saves screenshot in some temp location
		File src=ts.getScreenshotAs(OutputType.FILE);
		
		File destination=new File("./Screenshots/Image1.png");
		
		try 
		{
			FileHandler.copy(src, destination);
			
		} catch (IOException e) 
		{
			System.out.println("Failed To Capture Screenshot "+e.getMessage());
		}
		
		

	}

}
