package datepickerscenarios;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import helper.Utility;

public class DatePicker5 {

	public static void main(String[] args) {

		WebDriver driver = Utility.startBrowser("Chrome","https://seleniumpractise.blogspot.com/2016/08/how-to-handle-calendar-in-selenium.html");

		driver.findElement(By.id("datepicker")).click();

		driver.findElement(By.xpath("//span[text()='Next']")).click();
		
			
		Utility.selectValuesFromList(driver,By.xpath("//table[contains(@class,'calendar')]//a"), "30");
		
		Utility.selectValuesFromList(driver,By.id("id"), "30");
		
		Utility.selectValuesFromList(driver,By.name("name"), "30");
		
		Utility.selectValuesFromList(driver,"//table[contains(@class,'calendar')]//a", "30");
		
	}

}
