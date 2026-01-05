package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import helper.Utility;

public class DragandDrop {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver= Utility.startBrowser("https://dhtmlx.com/docs/products/dhtmlxTree/");
		
		Actions act= new Actions(driver);
		
		
		
		WebElement frameElement= driver.findElement(By.xpath("//iframe[@class='js-iframe active']"));
		driver.switchTo().frame(frameElement); 
		
		WebElement law= driver.findElement(By.xpath("//span[text()='Lawrence Block']"));
		
	 	WebElement des= driver.findElement(By.xpath("//li[text()='Zend Framework in Action']"));
		
	 	act.clickAndHold(law).moveToElement(des).release().build().perform();
		
		Thread.sleep(2000);
		
	}

}
