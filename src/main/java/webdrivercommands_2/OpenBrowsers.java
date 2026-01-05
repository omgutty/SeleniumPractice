package webdrivercommands_2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class OpenBrowsers {

	public static void main(String[] args) throws InterruptedException {
		
		// chrome browser
		WebDriver driver4= new ChromeDriver();
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		Thread.sleep(5000);
		driver.quit();
		driver.close();
		
		
		// firefox broswer
		WebDriver driver1 = new FirefoxDriver();
		driver1.get("https://www.google.com");
		Thread.sleep(5000);
		driver1.quit();
		
		//safari browser
		WebDriver driver2 = new EdgeDriver();
		driver2.get("https://www.google.com");
		Thread.sleep(5000);
		driver2.quit();
		
		
		

	}

}
