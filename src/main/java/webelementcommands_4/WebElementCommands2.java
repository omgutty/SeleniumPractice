package webelementcommands_4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementCommands2 {

	public static void main(String[] args) throws InterruptedException 
	{
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://freelance-learn-automation.vercel.app/login");
		
		driver.findElement(By.className("submit-btn")).click();
		
		String errorMessage=driver.findElement(By.className("errorMessage")).getText();
		
		System.out.println("Msg is "+errorMessage);
		
	}

}
