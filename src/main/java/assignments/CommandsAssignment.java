package assignments;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CommandsAssignment {

	public static void main(String[] args) throws InterruptedException {
		
		//Task 1
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.saucedemo.com/v1/");
		driver.manage().window().maximize();
		String Title= driver.getTitle();
		System.out.println("Page Title is : "+ Title);
		
		if(Title.contains("Labs")) {
			System.out.println("Validation 1 is passed");
		}else {
			System.out.println("Validation 1 is failed");
		}
		System.out.println("------------------------");
		Thread.sleep(2000);// wait for 2 seconds
		driver.quit();
		
		//Task 2
		WebDriver driver1= new FirefoxDriver();
		driver1.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver1.manage().window().maximize();
		String TitleHRM =driver1.getTitle();
		System.out.println("Page Title is : "+ TitleHRM);
		
		if (TitleHRM.startsWith("Orange"))
		{
			System.out.println("Validation 2 is passed");
		}else {
			System.out.println("Validation 2 is Failed");
		}
		System.out.println("------------------------");
		Thread.sleep(2000);
		driver1.quit();
		
		//Task 3
		
		WebDriver driver2= new EdgeDriver();
		driver2.get("https://blazedemo.com/");
		driver2.manage().window().maximize();
		String titleblaze= driver2.getTitle();
		System.out.println("Page Title is :"+ titleblaze);
		if (titleblaze.contentEquals("BlazeDemo")) {
			System.out.println("Validation 3 is passed");
		}else {
			System.out.println("Validation 3 is Failed");
		}
		
		Thread.sleep(2000);
		driver2.quit();
		
		
		
		
	}

}
