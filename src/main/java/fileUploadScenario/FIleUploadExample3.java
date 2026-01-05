package fileUploadScenario;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import helper.Utility;

public class FIleUploadExample3 {
	
	

	public static void main(String[] args) 
	{	
		WebDriver driver=  Utility.startBrowser("Chrome", "https://the-internet.herokuapp.com/upload");
	//	Utility.uploadFilesusingXpath(driver, "/testdata/abstraction,inheritence, encapsulation.docx", "//input[@id='file-upload']");
		Utility.uploadfile(driver, "/testdata/suffolc operator.xlsx", By.id("file-upload"));
		driver.findElement(By.id("file-submit")).click();
		
		System.out.println(driver.findElement(By.xpath("//div[@id='uploaded-files']")).getText());
		 
		driver.quit();
	}

}
