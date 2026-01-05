package capturescreenshots;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import helper.Utility;

public class practice_screenshot2 {

	public static void main(String[] args) {
		
		WebDriver driver= Utility.startBrowser("https://www.perplexity.ai/");
		
		//TakesScreenshot ts= (TakesScreenshot)driver;
		
		//File src= ts.getScreenshotAs(OutputType.FILE);
		
		//File destination= new File(System.getProperty("user.dir")+"/Screenshots/Screenshot_"+Utility.getCurrentDateTime()+".png");
		
		try {
			FileHandler.copy(((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE), new File(System.getProperty("user.dir")+"/Screenshots/Screenshot_"+Utility.getCurrentDateTime()+".png"));
		} catch (IOException e) {
			e.printStackTrace();
			System.out.println(e+"Failed to capture the screen shot,  destination path is thowing error ");
		}
		
		
		driver.quit();
	}

}
