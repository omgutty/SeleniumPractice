package jsexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import helper.Utility;

public class PracticeJS {

	public static void main(String[] args) {
		
		WebDriver driver= Utility.startBrowser("https://manos.malihu.gr/repository/custom-scrollbar/demo/examples/complete_examples.html");

		JavascriptExecutor js=  (JavascriptExecutor) driver;
		WebElement e= driver.findElement(By.xpath("//div[@id='content-3']//p[1]"));
		
		js.executeScript("arguments[0].scrollIntoView(true)",e);
		js.executeScript("arguments[0].value='arguments[1]'", e,"om");
	}

}
