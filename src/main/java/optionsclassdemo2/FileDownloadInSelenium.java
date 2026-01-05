package optionsclassdemo2;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FileDownloadInSelenium {
	
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeOptions opt=new ChromeOptions();
		
		Map<String, Object> settings=new HashMap<String, Object>();
		
		settings.put("download.default_directory", System.getProperty("user.dir")+"/DownloadedFile/");
		
		opt.setExperimentalOption("prefs", settings);
	
		WebDriver driver=new ChromeDriver(opt);
		
		driver.get("https://the-internet.herokuapp.com/download");
		
		driver.findElement(By.xpath("//a[text()='random_data.txt']")).click();
		
		Thread.sleep(2000);
		
		String location=System.getProperty("user.dir")+"/DownloadedFile/";
		
		File src=new File(location);
		
		File[] arr=src.listFiles();
		
		if(arr.length>0)
		{
			System.out.println("File Downloaded");
		}
		else
		{
			System.out.println("File Could Not Download");
		}

	}

}
