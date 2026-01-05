package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import com.github.javafaker.Faker;

public class NewUser {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://freelance-learn-automation.vercel.app/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//img[@alt='menu']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[normalize-space()='Log in']")).click();
		
		driver.findElement(By.xpath("//a[normalize-space()='New user? Signup']"))	.click();
		
		Thread.sleep(2000);
		
		WebElement signupbutton=driver.findElement(By.xpath("//button[@class='submit-btn']"));
		
		//button[normalize-space()='Sign up']
		
		//Verify signup button is enabled or not
		if( signupbutton.isEnabled())
		{
			System.out.println("Signup button is enabled");
		}
		else
		{
			System.out.println("Signup button is not enabled");
		}
		
		//verify url contains signup
		String url=driver.getCurrentUrl();
		if(url.contains("signup"))
		{
			System.out.println("Signup text is present in URL - Test Passed");
		}
		else
		{
			System.out.println("Signup text is not present in URL - Test Failed");
		}
		
		//generating fake user data
		Faker fake = new Faker();
		String fname=fake.name().firstName();
		System.out.println("Generated First Name: "+fname);
		
		//time stamp to make email unique
		long timestamp=System.currentTimeMillis();
		System.out.println("Generated Timestamp: "+timestamp);
		
		//filling signup form
		driver.findElement(By.id("name")).sendKeys(fname+timestamp);
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys(fname.trim()+timestamp+"@mail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys(fname+timestamp);
		
		driver.findElement(By.xpath("//label[normalize-space()='Selenium']")).click();
		driver.findElement(By.xpath("//input[@id='gender1']")).click();
		
		//select state as Goa
		WebElement drop=driver.findElement(By.xpath("//select[@id='state']"));
		Select select = new Select(drop);
		select.selectByVisibleText("Goa");
		
		//select hobby as Reading
		driver.findElement(By.xpath("//option[@value='Reading']")).click();
		
		//signup button enabled or not
		if(signupbutton.isEnabled())
		{
			System.out.println("Signup button is enabled after filling the form - Test Passed");
		}
		else
		{
			System.out.println("Signup button is not enabled after filling the form - Test Failed");
		}
		
		//click on signup button
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='submit-btn']")).click();
		//signupbutton.click();
		
	
		//verify after signup url contains login
		Thread.sleep(2000);
		String urlafter=driver.getCurrentUrl();
		if(urlafter.contains("login"))
		{
			System.out.println("Login text is present in URL after signup - Test Passed");
		}
		else
		{
			System.out.println("Login text is not present in URL after signup - Test Failed");
		}
		
		
		
		//verify signup success message
		/*
		 * String
		 * message=driver.findElement(By.cssSelector("//div[@role='alert']")).getText();
		 * 
		 * if(message.contains("Signup successful")) {
		 * System.out.println("Signup successful message is displayed - Test Passed"); }
		 * else {
		 * System.out.println("Signup successful message is not displayed - Test Failed"
		 * ); }
		 */
		
		
		
		Thread.sleep(4000);
		driver.quit();
	}

}
