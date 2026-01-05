package optionsclassdemo2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HandleInsecureApp {

	
	/*
	 *  Handle Insecure app
	 *  Handle Expired Certificate
	 *  Handle App which SSL Certificate is invalid
	 *  Handle HTTPS Based app
	 * 
	 * 
	 * 
	 */
	
	public static void main(String[] args) 
	{

		ChromeOptions opt=new ChromeOptions();
		
		opt.setAcceptInsecureCerts(true);
	
		WebDriver driver=new ChromeDriver(opt);
		
		driver.get("https://expired.badssl.com/");
		

	}

}
