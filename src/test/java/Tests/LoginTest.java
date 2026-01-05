package Tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import helper.Utility;
import pages.LoginPage;

public class LoginTest {

	WebDriver driver;

	@Test
	public void logintest() {
		driver = Utility.startBrowser("Chrome", "https://freelance-learn-automation.vercel.app/login");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.login("admin@email.com", "admin@123");

	}

	@Test
	public void verifyfooterlinks() {

	}

	@AfterMethod
	public void closingbrowser() {
		driver.quit();
	}
}
