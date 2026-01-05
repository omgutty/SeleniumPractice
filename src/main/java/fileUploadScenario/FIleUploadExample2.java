package fileUploadScenario;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FIleUploadExample2 {
	
	/*
	 *  file which you want to upload doc pdf images maintain in your project
	 *  
	 *  even for download scenarios - maintain downloadable files in your project root
	 *  
	 *  AutoIT -au3 - exe > trigger using Java - Video
	 * 
	 */

	public static void main(String[] args) 
	{	
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/upload");
		
		//driver.findElement(By.id("file-upload")).click(); // dont click

		driver.findElement(By.id("file-upload")).sendKeys(System.getProperty("user.dir")+"/testdata/abstraction,inheritence, encapsulation.docx"); // . might not work in all OS
		
		driver.findElement(By.id("file-submit")).click();
		
		
	}

}
