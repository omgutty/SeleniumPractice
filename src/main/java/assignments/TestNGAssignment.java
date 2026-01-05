package assignments;

import java.sql.Driver;
import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import helper.Utility;

public class TestNGAssignment {
	// intilizing in class, so that we can access in all tests.
	WebDriver driver;

	@Test(priority = 1, description = "Verify user login with valid credentials", enabled = true)
	public void LoginWithValidScenario() {
		// Logging in with valid credentials
		driver = Utility.startBrowser("https://freelance-learn-automation.vercel.app/login");
		driver.findElement(By.xpath("//input[@id='email1']")).sendKeys("admin@email.com");
		driver.findElement(By.xpath("//input[@id='password1']")).sendKeys("admin@123");
		driver.findElement(By.xpath("//button[normalize-space()='Sign in']")).click();

		// Comparing the welcome message
		String ActualWelcomeMessge = driver.findElement(By.xpath("//h4[@class='welcomeMessage']")).getText();
		String ExpectedWelcomeMessage = "Welcome Admin Manager to Learn Automation Courses";
		Assert.assertEquals(ActualWelcomeMessge, ExpectedWelcomeMessage);
	}

	@Test(priority = 2, description = "Verify user logging out from application- after login ", enabled = true, dependsOnMethods = "LoginWithValidScenario")
	public void LogoutFromApplication() {

		// logging out
		driver.findElement(By.xpath("//img[@alt='menu']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Sign out']"))).click();

		// verifying user is successfully logged out or not by verifying the login
		// button is displayed after click on signout
		boolean loginButton = driver.findElement(By.xpath("//button[normalize-space()='Sign in']")).isDisplayed();
		Assert.assertTrue("User Successfully logged out", loginButton);

		// closing the driver
		driver.quit();

	}

}

/*
 * System.out.println(welcome); boolean b=welcome.
 * equalsIgnoreCase("Welcome Admin Manager to Learn Automation Courses");
 * 
 * if(b) { System.out.println("string matched"); }else {
 * System.out.println("not matched"); }
 */

//wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//button[normalize-space()='Sign in']"))));
