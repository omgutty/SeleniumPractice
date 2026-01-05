package explicitwait;

import java.beans.Visibility;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import helper.Utility;

public class PracticeExplicit2 {

	
	public static void main(String[] args) throws InterruptedException {
	
		
		  WebDriver driver= Utility.startBrowser("https://www.hyrtutorials.com/p/waits-demo.html");
		  driver.findElement(By.xpath("//button[@id='btn1']")).click();
		  WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10)); 
		 
		  //WebElement a= wait.until(ExpectedConditions.elementToBeClickable(By.id("btn1")));
		  //a.sendKeys("Hihi");
		  
		  wait.until(ExpectedConditions.elementToBeClickable(By
		  .xpath("//h3[normalize-space()='Show the textboxes here:']/input[@id='txt1']"))) 
		  .sendKeys("HHAHA");
		  Thread.sleep(2000);
		 // driver.close();
		 
		  // Q1. why i am getting socket exception here when i close the driver ? , 
		  // I want to close this session and open another seesion to run another test like below
		
		
		 WebDriver driver1= Utility.startBrowser("https://seleniumpractise.blogspot.com/2016/09/how-to-work-with-disable-textbox-or.html");
		 driver1.findElement(By.xpath("//input[@value='Show me']")).click();	
		 WebDriverWait wait2= new WebDriverWait(driver1, Duration.ofSeconds(20));
		 //Q2. can i comment the above wait 2 and use wait for below ?
		 wait2.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='passnew']"))).sendKeys("H");
		

		 Thread.sleep(2000);		
		 driver1.quit();
		
		
	}

}
