package datepickerscenarios;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import helper.Utility;

public class DatePicker4 {

	public static void main(String[] args) {

		WebDriver driver = Utility.startBrowser("Chrome","https://seleniumpractise.blogspot.com/2016/08/how-to-handle-calendar-in-selenium.html");

		driver.findElement(By.id("datepicker")).click();

		driver.findElement(By.xpath("//span[text()='Next']")).click();
		
		Utility.selectValuesFromList(driver, "//table[contains(@class,'calendar')]//a", "30");

	}

}
