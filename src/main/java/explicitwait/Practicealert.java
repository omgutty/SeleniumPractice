package explicitwait;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import helper.Utility;

public class Practicealert {

	
	public static void main(String[] args) throws InterruptedException {

	WebDriver driver = Utility.startBrowser("https://freelance-learn-automation.vercel.app/login");

		

		// Login
		driver.findElement(By.xpath("//input[contains(@id,'email')]")).sendKeys("admin@email.com");
		// input[@id='email1']
		driver.findElement(By.xpath("//input[contains(@id,'password')]")).sendKeys("admin@123");
		driver.findElement(By.xpath("//button[normalize-space()='Sign in']")).click();

		driver.findElement(By.xpath("//img[@alt='menu']")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[normalize-space()='Practise']"))).click();
		
		
		driver.findElement(By.xpath("//button[normalize-space()='Enable field']")).click();
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Now you can write']"))).sendKeys("Writing a note ");
		
		driver.findElement(By.xpath("//input[@placeholder='Enter your name']")).sendKeys("My name is om ");
		
		driver.findElement(By.xpath("//button[normalize-space()='Hide']")).click();
		
		driver.findElement(By.xpath("//button[normalize-space()='Show']")).click();
		
		//scroll down 
		JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 500)");
		
		//double clicking calling actions class	
		Actions action= new Actions(driver);
		action.doubleClick(driver.findElement(By.xpath("//button[normalize-space()='Double Click me to see magic']"))).perform();
		
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(20));
		//String alertmessge=wait2.until(ExpectedConditions.alertIsPresent()).getText();
		System.out.println(wait2.until(ExpectedConditions.alertIsPresent()).getText());
		wait2.until(ExpectedConditions.alertIsPresent()).accept();
		
		/*
		Alert alt=wait2.until(ExpectedConditions.alertIsPresent());
		System.out.println(alt.getText());
		alt.accept();
		
		*/
		
		
		/*
		 * Alert alt= driver.switchTo().alert(); alt.accept();
		 */
		
		//Scrolling down 
		js.executeScript("window.scrollBy(0, 300)");
		
		
		Actions action1= new Actions(driver);
		action1.contextClick(driver.findElement(By.xpath("//button[text()='Right Click me to see magic']"))).perform();
		
		WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(20));
		String alertmessge2=wait3.until(ExpectedConditions.alertIsPresent()).getText();
		System.out.println(alertmessge2);
		wait3.until(ExpectedConditions.alertIsPresent()).accept();
	
		/*
		 * Alert alt2= driver.switchTo().alert(); alt2.accept();
		 */
		
		Thread.sleep(5000);
		driver.quit();
		
	}

}
