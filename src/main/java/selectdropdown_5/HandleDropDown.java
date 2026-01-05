package selectdropdown_5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandleDropDown {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://freelance-learn-automation.vercel.app/signup");
		
		Thread.sleep(2000);
		
		WebElement statedropdown=driver.findElement(By.name("state"));
		
		Select state=new Select(statedropdown);
		
		state.selectByIndex(2); // 3rd value from the dropdown - not recommended even hidden values gets considered
		
		Thread.sleep(2000);
		
		state.selectByValue("Gujarat"); // case sensitive - recommended
		
		Thread.sleep(2000);
		
		state.selectByVisibleText("Karnataka"); // case sensitive - recommended
	

	}

}
