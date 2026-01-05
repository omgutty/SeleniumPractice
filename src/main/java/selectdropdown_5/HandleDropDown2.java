package selectdropdown_5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandleDropDown2 {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://freelance-learn-automation.vercel.app/signup");
		
		Thread.sleep(2000);
		
		//new Select(driver.findElement(By.name("state"))).selectByVisibleText("Karnataka"); 
		
		WebElement hobbiesDD=driver.findElement(By.name("hobbies"));
		
		Select hobbies=new Select(hobbiesDD);
		
		hobbies.selectByVisibleText("Playing");
		
		Thread.sleep(1000);
		
		hobbies.selectByVisibleText("Swimming");
		
		Thread.sleep(1000);
		
		hobbies.selectByVisibleText("Dancing");
	
		Thread.sleep(3000);
		
		hobbies.deselectByVisibleText("Playing");

	}

}
