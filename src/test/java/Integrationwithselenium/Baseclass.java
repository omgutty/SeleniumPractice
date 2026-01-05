package Integrationwithselenium;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import helper.Utility;

public class Baseclass {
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
}
