package Integrationwithselenium;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import helper.Utility;

public class Loginscenario extends Baseclass{

	
	@Test (description="verify log in scenario", groups="Regression")
	public void login() {
		
		driver.findElement(By.xpath("//input[@id='email1']")).sendKeys("admin@email.com");
		driver.findElement(By.xpath("//input[@id='password1']")).sendKeys("admin@123");
		driver.findElement(By.xpath("//button[normalize-space()='Sign in']")).click();
		

		// Comparing the welcome message
		String ActualWelcomeMessge = driver.findElement(By.xpath("//h4[@class='welcomeMessage']")).getText();
		String ExpectedWelcomeMessage = "Welcome Admin Manager to Learn Automation Courses";
		Assert.assertEquals(ActualWelcomeMessge, ExpectedWelcomeMessage);
	}
}
