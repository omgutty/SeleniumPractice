package breakouttestng;

import java.sql.Timestamp;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import org.testng.annotations.Test;

import helper.Utility;

public class TestNGcase1 {
	WebDriver driver;
	
	@BeforeMethod
	public void open() {
		 driver= Utility.startBrowser("Chrome","https://freelance-learn-automation.vercel.app/login");
	}

	@Test (dataProvider = "Logindata")
	public void Loginfree(String username, String emailid, String password, String Interests,String gender,String state, String Hobbies)
	{
		driver.findElement(By.xpath("//a[normalize-space()='New user? Signup']")).click();
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys(emailid);
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys(password);
		driver.findElement(By.xpath("//label[normalize-space()='"+Interests+"']")).click();	
		
		//selecting the radio button as per the data provider input 
		if (gender.equalsIgnoreCase("Mlae")) {
			driver.findElement(By.xpath("//input[@id='gender1']")).click();
		}else if(gender.contentEquals("Female")) {
			driver.findElement(By.xpath("//input[@id='gender1']")).click();
		}
		
		//Selecting the state drop down as per the data provider input
		WebElement dropdown= driver.findElement(By.xpath("//select[@id='state']"));
		Select sel= new Select(dropdown);
		sel.selectByVisibleText(state);
		
		//clicking on the Hobbies as per the data provider.
		driver.findElement(By.xpath("//option[@value='"+Hobbies+"']")).click();
		
		//Scrolling down  un-till  sign up button visible 
		Actions act= new Actions(driver);
		act.scrollToElement(driver.findElement(By.xpath("//button[normalize-space()='Sign up']"))).perform();
		
		//Clicking on the signup button 
		driver.findElement(By.xpath("//button[normalize-space()='Sign up']")).click();
		
		//Wait untill confirmation popup appear on sign in page 
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),'Signup successfully, Please login!')]")));
		
		//Capture the confirmation message - user successfully created 
		String confimration_message=driver.findElement(By.xpath("//div[contains(text(),'Signup successfully, Please login!')]")).getText();
		
		//captured message asserting 
		Assert.assertEquals(confimration_message, "Signup successfully, Please login!");
		
		//capturing the Login url after user creation and asserting 
		String URL =driver.getCurrentUrl();
		Assert.assertEquals("https://freelance-learn-automation.vercel.app/login", URL);
		 
		
	}
	
	@AfterMethod
	public void close() {
		driver.quit();
	}
		
	//Uncomment below data provider to use this hard coded (Option -1)
	// @DataProvider (name= "Logindata")
	 public  Object[][] getlogin(){
		 System.out.println("Test data getting reaedy");
		 
		 Object[][] arr= new Object[3][7];
		 arr[0][0]= "testuser";
		 arr[0][1]= "test"+Utility.getCurrentDateTime()+"@email.com";
		 arr[0][2]= "test@123";
		 arr[0][3]= "Java";
		 arr[0][4]="Male";
		 arr[0][5]= "Assam";
		 arr[0][6]="Playing";
		 
		 
		 arr[1][0]= "testuser";
		 arr[1][1]= "test"+Utility.getCurrentDateTime()+"@email.com";
		 arr[1][2]= "test@123";
		 arr[1][3]= "AWS";
		 arr[1][4]= "Female";
		 arr[1][5]= "Kerala";
		 arr[1][6]="Reading";
		 
		 
		 arr[2][0]= "testuser";
		 arr[2][1]= "test"+Utility.getCurrentDateTime()+"@email.com";
		 arr[2][2]= "test@123";
		 arr[2][3]= "AWS";
		 arr[2][4]= "Female";
		 arr[2][5]= "Goa";
		 arr[2][6]="Reading";
		 
		 
		 System.out.println("Test data generated");
		 
		 return arr;

	  }
	
		
	}


