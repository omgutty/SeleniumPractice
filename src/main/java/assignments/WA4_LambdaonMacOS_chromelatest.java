package assignments;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class WA4_LambdaonMacOS_chromelatest {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions browserOptions = new ChromeOptions();
		
		//browserOptions.setPlatformName("Windows 10");
		//browserOptions.setBrowserVersion("dev");
		
		browserOptions.setPlatformName("MacOS Big Sur");
		browserOptions.setBrowserVersion("latest");
		
		//browserOptions.setPlatformName("Linux");
		//browserOptions.setBrowserVersion("latest");
		
		HashMap<String, Object> ltOptions = new HashMap<String, Object>();
		ltOptions.put("username", "omgutty");
		ltOptions.put("accessKey", "LT_Fnvr2FFx6EtgTiRRCBIpfoj18zgvt9CgdOK1mMV6UZ7qLzQ");
		ltOptions.put("project", "Selenium test by om");
		ltOptions.put("w3c", true);
		ltOptions.put("plugin", "java-java");
		ltOptions.put("build", "test1");
		browserOptions.setCapability("LT:Options", ltOptions);
		String hub= "https://hub.lambdatest.com/wd/hub";
		URL huburl;
		WebDriver driver=null;
		try {
			huburl = new URL(hub);
			driver= new RemoteWebDriver(huburl, browserOptions);
			
		} catch (MalformedURLException e) {
			e.printStackTrace();
		}
		driver.get("https://www.saucedemo.com/v1/index.html");
		driver.manage().window().maximize();
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		Thread.sleep(3000);
		driver.quit();
		
		//ran in lambda 
		//result link:  
		//https://automation.lambdatest.com/share?shareId=VD71QB9TXQ3VQ88EDRUK4HAJ0VZY5GEWFYM5YUHAN48RFP7VEVES98H6PCCK8O22&isThemeEnabled=true&themeVersion=v2
	}

}
