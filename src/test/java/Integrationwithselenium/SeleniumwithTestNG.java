package Integrationwithselenium;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import helper.Utility;

public class SeleniumwithTestNG {
	WebDriver driver;

	@BeforeMethod
	public void setup() {
		System.out.println("Running before method - setting up the browser with url ");

		driver = Utility.startBrowser("https://freelance-learn-automation.vercel.app/login");
	}

	@AfterMethod
	public void teardown() {
		System.out.println("Running after method - closing the browser ");

		driver.quit();
	}

	@Test(description = "checking application home page ", groups = "Smoke")
	public void verifyURL() {

		String url = driver.getCurrentUrl();

		Assert.assertTrue(url.contains("login"), "Test is not lading to the right page");

	}

	@Test(description = "checking application title  ", groups = "Smoke")
	public void verifytitle() {

		String title = driver.getTitle();

		Assert.assertTrue(title.contains("Automation"), "Title  is not matching ");

	}

}
