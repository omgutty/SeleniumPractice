package brokenlink;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import helper.Utility;

public class brokenlinkIcarus {

	public static void main(String[] args) throws IOException, InterruptedException, URISyntaxException {
		
		WebDriver driver=	Utility.startBrowser("https://selectorshub.com/xpath-practice-page/");
		//driver = Utility.startBrowser("Chrome", "https://wecaicarus.cloudamber.com/Home/Index");
		/*
		 * driver.findElement(By.xpath("//input[@id='UserName']")).sendKeys(
		 * "bristol_Noc_Admin");
		 * driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("n0Cbr!$213"
		 * );
		 * driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		 */	
		
		//WebDriverWait wait  = new WebDriverWait(driver, Duration.ofSeconds(60));
		 
	//	wait.until(ExpectedConditions.textToBePresentInElement(driver.findElement(By.xpath("//div[@class='RunningBoards-header']")), "Public Service Overview"));
		List<WebElement> links= driver.findElements(By.xpath("//a[@href]"));
		List <String> brokenlink = new ArrayList<String>();
		
		
		
		System.out.println(links.size());
		
		for(WebElement l:links) {
			String href=l.getAttribute("href");
			
			//Q: why URL is striked, deprecated 
			//URL url= new URL(href);
			URI url= new URI(href);
			int code= 0;
			
			HttpURLConnection httpconnect=	(HttpURLConnection) url.toURL().openConnection();
			httpconnect.setConnectTimeout(5000);
			
			
			try {
				httpconnect.connect();
				 code=httpconnect.getResponseCode();
				System.out.println("HREF >>> "+href+"  status code  "+code);
			} catch (IOException e) {
				
				e.printStackTrace();
			}

			Thread.sleep(200);
			
			if (code>=200 && code<=299 || code ==900) {
				System.out.println("Link is valid ");
			}
			
			brokenlink.add(href);
			
		}
		
		if (brokenlink.size()>0) {
			System.out.println("found broken link");
			System.out.println(brokenlink);
		}

	}

}
