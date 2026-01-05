package assignments;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



import helper.Utility;


public class Breakout {

	public static void main(String[] args) {
	
		//1. Login to the Application
		String URL="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		WebDriver driver=	Utility.startBrowser(URL);
		Utility.findandsendkey(driver, By.xpath("//input[@placeholder='Username']"), "Admin");
		Utility.findandsendkey(driver, By.xpath("//input[@placeholder='Password']"), "admin123");
		Utility.findandclick(driver, "//button[normalize-space()='Login']");
		
		//2. Navigate to User Management
		Utility.findandclick(driver, "//span[text()='Admin']");
		
		//3. click on add user button
		Utility.findandclick(driver, "//button[normalize-space()='Add']");
		
		//click on user role drop down (We can use either of the Xpath)
		//Utility.findandclick(driver, "//label[text()='User Role']/..//following-sibling::div//div[text()='-- Select --']");
		Utility.findandclick(driver, "//label[text()='User Role']/..//following-sibling::div");
		
		//"initializing" the  Explicit wait 		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
			
		//wait untill drop down data load and click on Admin option
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Admin')]"))).click();
		
		//click on Employee name box and type A letter
		driver.findElement(By.xpath("//input[contains(@placeholder,'Type for hints')]")).sendKeys("ve");
		
		//wait drop down list to load and select name which contains Ranga 
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Vemuri')]"))).click();
	
		//click on status drop down select (We can use either of the Xpath)
		//driver.findElement(By.xpath("//label[text()='Status']/..//following-sibling::div//div[text()='-- Select --']")).click();
		Utility.findandclick(driver, "//label[text()='Status']/..//following-sibling::div");
		
		//wait drop down list to load and click on Enabled 
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Enabled')]"))).click();
		
		//calling the get current date time timestamp utlity and contacting with 					
		String username= "Group1_"+Utility.getCurrentDateTime();
		System.out.println("User Name is : "+username);
		String password="Demo@12345678";
		
		//identify the user name field and send Above Dynamic username
		Utility.findandsendkey(driver, By.xpath("//label[text()='Username']//following::input[1]"), username);
				
		//Identify the password field and send the password 
		Utility.findandsendkey(driver, By.xpath("//label[text()='Password']//following::input[1]"), password);
		Utility.findandsendkey(driver, By.xpath("//label[text()='Password']//following::input[2]"), password);
		Utility.findandclick(driver, "//button[normalize-space()='Save']");
		
		
		//Verify the Record
		//type the username in system user section 
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='oxd-table-filter-area']//label[text()='Username']/..//following-sibling::div/input"))).sendKeys(username);

	
		//driver.findElement(By.xpath("//label[text()='Username']/..//following-sibling::div/input")).sendKeys(username);
		//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[text()='Username']/..//following-sibling::div/input"))).sendKeys(username);
		//elementToBeClickable(By.xpath("//label[text()='Username']/..//following-sibling::div"))).sendKeys(username);
		//Utility.findandsendkey(driver, By.xpath("//label[text()='Username']/..//following-sibling::div"), username);
	
		//click on search button 
		Utility.findandclick(driver, "//button[normalize-space()='Search']");
		
		//4.verify Created user present in table with explicit wait 
		if(wait.until(ExpectedConditions.textToBePresentInElement(driver.findElement(By.xpath("//div[contains(text(),'"+username+"')]")), username))) {
			System.out.println("Created User is searched and user present in the table ");	
		}else {
			System.out.println("Created user is not present in the table after searching");
		}
				
		//Scroll down to perform delele operation 
		JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 500)"); 
        
		//5.Delete the record
		//click on check box of the user
		driver.findElement(By.xpath("//div[contains(text(),'"+username+"')]//preceding::div[1]")).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Delete Selected']"))).click();
		
		//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),'\"+username+\"')]//preceding::div[1]"))).click();
		//Utility.findandclick(driver, "//div[contains(text(),'"+username+"')]//preceding::div[1]");
		//click on delete icon of the user
		//Utility.findandclick(driver, "//div[contains(text(),'"+username+"')]//following::button[contains(@class,'oxd-icon-button')][1]");
		//Utility.findandclick(driver, "//div[contains(text(),'"+username+"')]//following::i[contains(@class,'oxd-icon bi-trash')][1]");
		//div[contains(text(),'Group1_17_11_2025_13_57_28_590')]//following::i[contains(@class,'oxd-icon bi-trash')][1]
		//Utility.findandclick(driver, "//button[normalize-space()='Delete Selected']");
		//button[normalize-space()='Delete Selected']

		
		//clicking on confirmation of delete button from popup.
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Yes, Delete']"))).click();
		
		//6. Verify Deletion
		//type the username in system user section
		 js.executeScript("window.scrollBy(0, -500)"); 
		WebElement usernamesearch= driver.findElement(By.xpath("//div[@class='oxd-table-filter-area']//label[text()='Username']/..//following-sibling::div/input"));
		usernamesearch.clear();
		wait.until(ExpectedConditions.elementToBeClickable(usernamesearch)).sendKeys(username);
	
		
		if (driver.findElement(By.xpath("//span[normalize-space()='No Records Found']")).getText().equalsIgnoreCase("No Records Found")) {
			System.out.println("record is deleted successfully");
		}else {
			System.out.println("searched matching record is present in the list ");
		}
		
		//7.Logging out 
		Utility.findandclick(driver, "//p[@class='oxd-userdropdown-name']");
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Logout']"))).click();
		
		if(wait.until(ExpectedConditions.urlContains(URL))) {
			System.out.println("User successfully logged out and Login page URL is loading ");
		}else {
			System.out.println("after click on logout, sign in page is not loading.");
		}
		
		driver.quit();
		
	}

}
