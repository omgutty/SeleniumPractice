package explicitwait;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitDemo3 {

	public static void main(String[] args) {
		
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-use-explicit-wait-in-selenium.html");
		
		driver.findElement(By.xpath("//button[normalize-space()='Click me to start timer']")).click();
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		
		wait.until(ExpectedConditions.titleContains("Success"));
		
		Alert alt=wait.until(ExpectedConditions.alertIsPresent());
		
		alt.accept();
		
		alt.dismiss();
		
		alt.sendKeys("Shilpa");
		
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("xpath")));
		
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("")));
		
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.id("")));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("")));
		
	}

}
