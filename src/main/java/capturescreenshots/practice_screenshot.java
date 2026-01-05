package capturescreenshots;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import helper.Utility;

public class practice_screenshot {

	public static void main(String[] args) {
		
		WebDriver driver= Utility.startBrowser("https://www.perplexity.ai/");
		
		TakesScreenshot ts= (TakesScreenshot)driver;
		
		File src= ts.getScreenshotAs(OutputType.FILE);
		
		File destination= new File("./Screenshots/Image1.png");
		
		try {
			FileHandler.copy(src, destination);
		} catch (IOException e) {
			e.printStackTrace();
			System.out.println(e+"file destination path is thowing error ");
		}
		
		

	}

}
