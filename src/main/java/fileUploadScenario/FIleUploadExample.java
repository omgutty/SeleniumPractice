package fileUploadScenario;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FIleUploadExample {
	
	/*
	 *  file which you want to upload doc pdf images maintain in your project
	 *  
	 *  even for download scenarios - maintain downloadable files in your project root
	 * 
	 * 
	 */

	public static void main(String[] args) {
		
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/upload");
		
		//driver.findElement(By.id("file-upload")).click(); // dont click

		//driver.findElement(By.id("file-upload")).sendKeys("/Users/mukeshotwani/Downloads/Jenkins On AWS.pdf");
		
		driver.findElement(By.id("file-upload")).sendKeys("/Automation Class/LearningMaterial/workspace/selenium/testdata/abstraction,inheritence, encapsulation.docx");
		
		
	}

}
