package optionsclassdemo2;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class PracticFiledownalod2 {

	public static void main(String[] args) {
		
		
		ChromeOptions options = new ChromeOptions();
		Map<String, Object> obj = new HashMap<String, Object>();
		obj.put("download.default_directory", System.getProperty("user.dir")+"./Failedfile");
		options.setExperimentalOption("prefs", obj);
		WebDriver driver= new ChromeDriver(options);
		
		driver.get("https://the-internet.herokuapp.com/download");
		driver.findElement(By.xpath("//a[normalize-space()='bb.txt']")).click();
		
		
	
		

	}

}
