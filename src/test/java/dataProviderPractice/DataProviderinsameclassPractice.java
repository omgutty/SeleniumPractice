package dataProviderPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import helper.Utility;

public class DataProviderinsameclassPractice {
	
	
	//@Parameters({"Browser","Env"})
	@Test (dataProvider = "logindataname",dataProviderClass = DataProvidersPractice.class)
	public void login( String username,String password) {
		
		WebDriver driver= Utility.startBrowser("Chrome","https://freelance-learn-automation.vercel.app/login");		
		driver.findElement(By.xpath("//input[@id='email1']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@id='password1']")).sendKeys(password);
		driver.findElement(By.xpath("//button[normalize-space()='Sign in']")).click();
		
	}
	
	
	
	

}
