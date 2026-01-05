package selectdropdown_5;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandleDropDown3 {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://freelance-learn-automation.vercel.app/signup");
		
		Thread.sleep(2000);
		
		WebElement statedropdown=driver.findElement(By.name("state"));
		
		Select state=new Select(statedropdown);
		
		List<WebElement> allStateNames=state.getOptions();
		
		int count=allStateNames.size();
		
		System.out.println("Number of states in dropdown "+count);
		
	
		boolean status=false;
		
		// 30
		for(int i=0;i<count;i++)
		{
			
			WebElement ele=allStateNames.get(i);
			
			String stateName=ele.getText();
			
			System.out.println("State Name Is "+stateName);
			
			Thread.sleep(500);
			
			if(stateName.equalsIgnoreCase("Goa"))
			{
				status=true;
				break;
			}
			
			
		}
		
		if(status)
		{
				System.out.println("Value is present in the dropdown");
		}
		else
		{
			System.out.println("Value is not present in the dropdown");
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
