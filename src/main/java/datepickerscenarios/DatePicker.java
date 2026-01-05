package datepickerscenarios;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import helper.Utility;

public class DatePicker {

	public static void main(String[] args) 
	{
		
	WebDriver driver=Utility.startBrowser("Chrome", "https://seleniumpractise.blogspot.com/2016/08/how-to-handle-calendar-in-selenium.html");
	
	
	driver.findElement(By.id("datepicker")).sendKeys("11/25/2025");
	
	

	}

}
