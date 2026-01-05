package optionsclassdemo2;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FileDownloadInSelenium2 {
	
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeOptions opt=new ChromeOptions();
		
		Map<String, String> settings=new HashMap<String, String>();
		
		String location=System.getProperty("user.dir")+"/DownloadedFiles/";
		
		settings.put("download.default_directory", location);
		
		opt.setExperimentalOption("prefs", settings);
	
		WebDriver driver=new ChromeDriver(opt);
		
		driver.get("https://the-internet.herokuapp.com/download");
		
		File src=new File(location);
		
		int numberOfFilesBeforeDownload=src.listFiles().length;
		
		System.out.println("Number of files before download "+numberOfFilesBeforeDownload);
		
		driver.findElement(By.xpath("//a[text()='random_data.txt']")).click();
		
		Thread.sleep(5000);
		
		int numberOfFilesAfterDownload=src.listFiles().length;
		
		System.out.println("Number of files after download "+numberOfFilesAfterDownload);

		
		if(numberOfFilesAfterDownload>numberOfFilesBeforeDownload)
		{
			System.out.println("File Downloaded");
		}
		else
		{
			System.out.println("File Could Not Download");
		}

	}

}
