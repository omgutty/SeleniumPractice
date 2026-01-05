package assignments;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WA2 {

	public static void main(String[] args) {
		
		//initilizing the browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		//driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(10));
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));//implicitly waiting 
		
		driver.get("https://seleniumpractise.blogspot.com/2025/03/title-changes-after-few-seconds.html");
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(40));
		
		String title= "Selenium";
		boolean status=wait.until(ExpectedConditions.titleIs(title));
		
		if(status) {
			System.out.println(title+" Title is verified  ");
		}else {
			System.out.println(title +"Title is not verified and matched");
		}
		driver.quit();
	}

}
