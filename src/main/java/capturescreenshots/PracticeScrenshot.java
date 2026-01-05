package capturescreenshots;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import helper.Utility;

public class PracticeScrenshot {

	public static void main(String[] args) {
		
		WebDriver driver= Utility.startBrowser("https://manos.malihu.gr/repository/custom-scrollbar/demo/examples/complete_examples.html");
		
		TakesScreenshot ts= (TakesScreenshot) driver;
		
		//File src=ts.getScreenshotAs(OutputType.FILE);
		
		//File destination= new File(System.setProperty(("user.dir"), "/Screenshot_"+Utility.getCurrentDateTime()+".png"));
		
		try {
			FileHandler.copy(ts.getScreenshotAs(OutputType.FILE), new File(System.setProperty(("user.dir"), "/Screenshot_"+Utility.getCurrentDateTime()+".png")));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}

}
