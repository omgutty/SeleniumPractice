package handlealerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import helper.Utility;

public class PracticeAlerts {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = Utility.startBrowser("https://www.selenium.dev/selenium/web/alerts.html#");
		
		driver.manage().window().maximize();

		Thread.sleep(2000);
		
		//Link 1 
		System.out.println("Link 1--->" );
		Utility.findandclick(driver, "//a[@id='alert']");
		
		Thread.sleep(2000);
		
		Alert alt=driver.switchTo().alert();
		
		System.out.println("Text from alert  :   "+alt.getText());
		Thread.sleep(2000);
		alt.accept();
		/*
		//Link 2 
		System.out.println("Link 2--->" );
		driver.findElement(By.id("empty-alert")).click();
		Thread.sleep(2000);
		
		if(!alt.getText().isBlank()) {
			System.out.println("Alert is not blank ");
		}else {
			System.out.println("Alert is blank ");
		}
		
		
		//Link 3 
		System.out.println("Link 3--->" );
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[@id='prompt']")).click();
		//driver.findElement(By.xpath("//a[@id='prompt-with-default']")).click();
		
		Thread.sleep(2000);
		//Alert alt2= driver.switchTo().alert();
		
		
		String s=alt.getText();
				System.out.println(s);
		
		alt.sendKeys(s);
		Thread.sleep(3000);
		
		
		alt.accept();
		
		
		Thread.sleep(2000);
		
		System.out.println("Link 4 two alerts send keys --->" );
		driver.findElement(By.xpath("//a[@id='double-prompt']")).click();
		
		alt.sendKeys("1111");
		alt.accept();
		Thread.sleep(2000);
		alt.sendKeys("2222");
		Thread.sleep(2000);
		alt.accept();
		
		
		System.out.println("Link 5- Slow alart ");
		
		driver.findElement(By.xpath("//a[@id='slow-alert']")).click();
		Thread.sleep(1000);
		System.out.println("Slow text : "+alt.getText());
		alt.accept();
		*/
		System.out.println("Test of a confrim ---->");
		
		driver.findElement(By.id("confirm")).click();
		String text =alt.getText();
		System.out.println(text);
		Thread.sleep(2000);
		
		if (text.equalsIgnoreCase("Are you sure?")) {
			alt.accept();
			Thread.sleep(2000);
			
			if(driver.findElement(By.xpath("//h1[text()='Heading']")).getText().equalsIgnoreCase("Heading")) {
				
				System.out.println("After accepting the Alert : page is loading as expected ");
			}
		}else {
			System.out.println("Test of a confirm alert message is wrong ");
		}
		
		
		
		
		
		
		
		
		
		
		
		
		driver.quit();
		
		

	}

}
