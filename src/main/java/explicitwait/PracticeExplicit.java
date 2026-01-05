package explicitwait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import helper.Utility;

public class PracticeExplicit {

	
	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver =  Utility.startBrowser("https://seleniumpractise.blogspot.com/2016/08/how-to-use-explicit-wait-in-selenium.html");
		driver.findElement(By.xpath("//button[normalize-space()='Click me to start timer']")).click();
		
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(30));
		
		String text= "hi";
		boolean status = false;
		try {
			wait.until(ExpectedConditions.textToBe(By.xpath("//p[@id='demo']"), text));
			status=true;
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		if(status) {
			System.out.println(" text is present ");
		}else {
			System.out.println("txt is not present ");
		}
		
	}

}
