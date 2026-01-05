package datepickerscenarios;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import helper.Utility;

public class DatePickerPractice {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver =Utility.startBrowser("Chrome", "https://icarus.cloudamber.com/Home/Index");
		
		Thread.sleep(5000);
		
		Utility.findandsendkey(driver, By.id("UserName"), "Administrator");
		Utility.findandsendkey(driver, By.id("Password"), "A#uK_jhy!@p^24yi");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		
		
		 // Wait for the Bus Operations menu to be present
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        //WebElement busMenu = 
        		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@title='Bus Operations']")));
		
		WebElement busoperation= driver.findElement(By.xpath("a[title='Bus Operations']"));
		
		//mouse over 
		 Actions actions = new Actions(driver);
	     actions.moveToElement(busoperation).perform();
	        
		driver.findElement(By.xpath("//a[normalize-space()='All Services']")).click();
		Thread.sleep(3000);
		
		driver.quit();
	}

}
