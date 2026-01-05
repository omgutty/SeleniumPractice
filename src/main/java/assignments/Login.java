package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {

	public static void main(String[] args) throws InterruptedException {
		
		//Initializing the driver.
		WebDriver driver= new ChromeDriver();
		
		//Open the URL, Enter the Credentials and click on login button
		driver.get("https://www.saucedemo.com/v1/index.html");
		driver.manage().window().maximize();
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		
		//After logging in get the current URL
		String title= driver.getCurrentUrl();
		
		//check the condition, current URL is having inventory word in it. 
		if(title.contains("inventory")) {
			System.out.println("After Login- URL contain inventory word: Pass");
		}else {
			System.out.println("After login- URL does not contain inventory word: Fail");
		}
		
		//Wait for two seconds and close the browser.
		Thread.sleep(2000);
		driver.quit();
	}

}
