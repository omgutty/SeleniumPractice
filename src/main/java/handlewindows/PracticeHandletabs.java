package handlewindows;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import helper.Utility;

public class PracticeHandletabs {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=Utility.startBrowser("https://freelance-learn-automation.vercel.app/login");
		String Mainwindow =driver.getWindowHandle();
		System.out.println("Main window : "+Mainwindow);
		
		//div[@class='social']//a
		WebElement social =driver.findElement(By.xpath("//div[@class='social']"));
		int size=social.findElements(By.tagName("a")).size();
		//System.out.println(size);
		
		for(int i=1;i<=size;i++)
		{
			driver.findElement(By.xpath("//div[@class='social']//a["+i+"]")).click();
		}
		
		//driver.findElement(By.xpath("//a[contains(@href,'youtube')]")).click();
		
		Set <String > allwindows= driver.getWindowHandles();
		
		System.out.println("All windows: "+allwindows);
		
		List<String> list= new ArrayList<String>(allwindows);
		
		int totalwindows=list.size();
		System.out.println("total windows: "+ totalwindows);
		
		for(int j=1;j<=totalwindows-1;j++) {
			driver.switchTo().window(list.get(j));
			Thread.sleep(2000);
			String title =driver.getTitle();
			System.out.println("Page title is : "+ title );
			Thread.sleep(2000);
			driver.close();
		}

		driver.switchTo().window(Mainwindow);
		System.out.println("Main page title : "+driver.getTitle());
		
		Thread.sleep(5000);
		driver.quit();
		
		
		
		
	}

}
