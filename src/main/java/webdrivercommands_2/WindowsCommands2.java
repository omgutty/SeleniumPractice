package webdrivercommands_2;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowsCommands2 {

	public static void main(String[] args) throws InterruptedException 
	{
		
	
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://freelance-learn-automation.vercel.app/login");
		
		System.out.println(driver.manage().window().getSize().getWidth());
		
		System.out.println(driver.manage().window().getSize().getHeight());
		
		driver.manage().window().setSize(new Dimension(driver.manage().window().getSize().getWidth()+200, driver.manage().window().getSize().getHeight()+200));
		
		Thread.sleep(2000);
		
		driver.manage().window().setSize(new Dimension(driver.manage().window().getSize().getWidth()+250, driver.manage().window().getSize().getHeight()+200));
		
		Thread.sleep(2000);
		
		driver.manage().window().setSize(new Dimension(driver.manage().window().getSize().getWidth()+300, driver.manage().window().getSize().getHeight()+200));
		
		Thread.sleep(2000);
		
		driver.manage().window().setSize(new Dimension(driver.manage().window().getSize().getWidth()+350, driver.manage().window().getSize().getHeight()+200));
	
		/*
		Thread.sleep(2000);
		
		driver.manage().window().setSize(new Dimension(300, 200));
		
		Thread.sleep(2000);
		
		driver.manage().window().setSize(new Dimension(400, 200));
		
		Thread.sleep(2000);
		
		driver.manage().window().setSize(new Dimension(500, 200));
		
		Thread.sleep(2000);
		
		driver.manage().window().setSize(new Dimension(600, 200));
		*/
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
