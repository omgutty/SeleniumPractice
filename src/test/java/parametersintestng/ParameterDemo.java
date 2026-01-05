package parametersintestng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import helper.Utility;

public class ParameterDemo {
	
	
	//@Optional("https://freelance-learn-automation.vercel.app/login")
	
	
	@Parameters ({"Browser","Env"})
	@Test
	public void Login(@Optional("Chrome") String browsername ,@Optional("https://freelance-learn-automation.vercel.app/login") String Env)
	{
		WebDriver driver= Utility.startBrowser(browsername,Env);
		driver.findElement(By.xpath("//input[@id='email1']")).sendKeys("admin@email.com");
		driver.findElement(By.xpath("//input[@id='password1']")).sendKeys("admin@123");
		driver.findElement(By.xpath("//button[normalize-space()='Sign in']")).click();
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.quit();
		
	}

}
