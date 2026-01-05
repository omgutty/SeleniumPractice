package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SauceLoginLogout {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		//WebDriver driver= new FirefoxDriver();
		
		driver.get("https://www.saucedemo.com/v1/index.html");
		driver.manage().window().maximize();
		
		//Login with valid credentials
		driver.findElement(By.xpath("//input[contains(@id,'user')]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//input[contains(@id,'login')]")).click();
		//Thread.sleep(2000);
		
		
		//Logout from application
		driver.findElement(By.xpath("//button[normalize-space()='Open Menu']")).click();
		driver.findElement(By.xpath("//a[contains(@id,'logout')]")).click();
		Thread.sleep(2000);
		
		//Validation
		String url=driver.getCurrentUrl();
		if (url.contains("index.html")) {
			System.out.println("Logout Successful - Test Passed");
		} else {
			System.out.println("Logout Failed - Test Failed");
		}
		
		
		Thread.sleep(2000);
		driver.quit();

	}

}
