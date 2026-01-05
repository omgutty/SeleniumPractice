package assignments;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WA1 {

	public static void main(String[] args) {
	
		//1. intilizing the webdriver
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		//2. Open URL
		driver.get("https://freelance-learn-automation.vercel.app/");
		driver.findElement(By.xpath("//img[@alt='menu']")).click();
		
		//using WebDriver wait 
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Log in']"))).click();
		
		//3 Login 
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[contains(@id,'email')]"))).sendKeys("admin@email.com");
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[contains(@id,'password')]"))).sendKeys("admin@123");
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Sign in']"))).click();
		
		
		//4 mouse over on manage 
		Actions action= new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//span[normalize-space()='Manage']"))).perform();
		
		//clicking on manage category 
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Manage Categories']"))).click();
		
		//switch to the next tab
		wait.until(ExpectedConditions.numberOfWindowsToBe(2));
		Set<String> allWindowHandle=driver.getWindowHandles();
		
		List<String> list=new ArrayList<String>(allWindowHandle);
		String nexttab=list.get(1);
		driver.switchTo().window(nexttab);
		
		//verifying tab is switched 
		System.out.println("Manage categories tab is switched : "+wait
				.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath("//h1[normalize-space()='Manage Categories']"), "Manage Categories")));
		
		//5 updating python to python 4
		String category=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//td[contains(text(),'Python')]"))).getText();
		System.out.println(category+"- Category name is Present in the table and captured");
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//td[normalize-space()='"+category+"']/following::button[@class='action-btn'][1]"))).click();
		
		Alert alt= wait.until(ExpectedConditions.alertIsPresent());
		String categoryudpated= "Python 4";
		alt.sendKeys(categoryudpated);
		alt.accept();
		
		//verifying the updated category name 
		System.out.println("verifying the  category name updated to Python 4 : "+
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//td[normalize-space()='"+categoryudpated+"']"))).getText().equalsIgnoreCase(categoryudpated));
	
		
		//6 updating python 4 to python 
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//td[normalize-space()='"+categoryudpated+"']/following::button[@class='action-btn'][1]"))).click();
		Alert alt2= wait.until(ExpectedConditions.alertIsPresent());
		alt2.sendKeys(category);
		alt2.accept();
		
		//verifying the updated category name again 
		System.out.println("verifying the category name updated back to Python : "+
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//td[normalize-space()='"+category+"']"))).getText().equalsIgnoreCase(category));
				
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt='menu']"))).click();
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Sign out']"))).click();
		
		driver.quit();
		
	}

}
