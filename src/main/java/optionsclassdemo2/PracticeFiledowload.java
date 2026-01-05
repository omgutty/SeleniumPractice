package optionsclassdemo2;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class PracticeFiledowload {

	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeOptions opt= new ChromeOptions();
		Map<String, Object >	setting= new HashMap<String, Object>();
		//setting.put("download.default_directory", System.getProperty("user.dir")+"/DownloadedFile/");
		setting.put("download.default_directory", System.getProperty("user.dir")+"/FailedFile/");
	
		//setting.put("download.prompt_for_download",false);
		//setting.put("directory_upgrate", true);
		
		//if i put another folder, it is methode overloading , istead of first folder, it will keep the file in second folder right,
		
		//Q- My downloaded file storing in temp file, not the actual file name is not showing 
		//Q- after changing the map string instead of object, my file is not showing in the folder
		//Q- when i add the put methode overloaded with different folder, nothing is showing in folder
		//Q- Script is downlading but after refreshing also , file is not visible 
		//Q- when i change the location path in script, which is not created in dir, it is opening the folder of desktop. 
		//Q- when i keep the folder name same in script and folder name, it is downloading but not showing. 
		
		opt.setExperimentalOption("prefs", setting);
		WebDriver driver=new ChromeDriver(opt);
		//ChromeDriver driver= new ChromeDriver(opt);
		driver.get("https://the-internet.herokuapp.com/download");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[normalize-space()='random_data.txt']")).click();
		Thread.sleep(5000);
		
		driver.quit();
		
	
		

	}

}
