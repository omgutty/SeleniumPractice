package optionsclassdemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import helper.Utility;

public class OptionsDemo {

	/*
	 *  Whenever we have to make browser setting level changes we will go with OptionClass
	 *  
	 *  Chrome - ChromeOptions
	 *  Firefox - FirefoxOptions
	 *  Edge - EdgeOptions
	 *  Safari- SafariOptions
	 * 
	 */
	
	/*
	 *  headless mode
	 *  non gui mode
	 *  background
	 */ 
	
	
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeOptions opt=new ChromeOptions();
		
		opt.addArguments("--headless=new");
	
		WebDriver driver=new ChromeDriver(opt);
		
		driver.get("https://freelance-learn-automation.vercel.app/login");
		
		Thread.sleep(4000);
		System.out.println(driver.getTitle());
		
		System.out.println(driver.getCurrentUrl());
		
		//driver.quit();

	}

}
