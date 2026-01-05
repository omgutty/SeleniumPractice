package waitsinselenium;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class practicewait {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		//timeouts={implicit=0, pageLoad=300000, script=30000}
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//implicit wait will through out the session, it will wait for 20 seconds, for each element 
		//applicable for all 
		// it will poll till 10 seconds, and try to get the element 
		 
		driver.get("https://www.perplexity.ai/");
		
	}

}
