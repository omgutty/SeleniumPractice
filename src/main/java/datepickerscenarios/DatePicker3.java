package datepickerscenarios;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import helper.Utility;

public class DatePicker3 {

	public static void main(String[] args) {

		WebDriver driver = Utility.startBrowser("Chrome",
				"https://seleniumpractise.blogspot.com/2016/08/how-to-handle-calendar-in-selenium.html");

		driver.findElement(By.id("datepicker")).click();

		driver.findElement(By.xpath("//span[text()='Next']")).click();

		List<WebElement> allDates=driver.findElements(By.xpath("//table[contains(@class,'calendar')]//a"));
		
		for(WebElement date:allDates)
		{
			String dateText=date.getText();
			
			System.out.println("Current Dates Are "+dateText);
			
			if(dateText.equalsIgnoreCase("26"))
			{
				date.click();
				
				break;
			}
		}

	}

}
