package assignments;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import helper.Utility;

public class FlightBooking {

	public static void main(String[] args) throws InterruptedException {

		// calling the URL from Utitlity class
		//WebDriver driver = Utility.startBrowser("https://blazedemo.com/");
		//driver.manage().window().maximize();
			
		//Headless
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--headless=new");
		WebDriver driver=new ChromeDriver(opt);
		driver.get("https://blazedemo.com/");
		driver.manage().window().maximize();

		// From drop down selection
		WebElement fromdropdown = driver.findElement(By.xpath("//select[@name='fromPort']"));
		Select from = new Select(fromdropdown);
		from.selectByValue("Boston");

		// To drop down selection
		WebElement todropdown = driver.findElement(By.xpath("//select[@name='toPort']"));
		Select to = new Select(todropdown);
		to.selectByValue("New York");

		// click on Find flights
		driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
		Thread.sleep(2000);

		// Identify the Luftansa and click on choose the flight button
		driver.findElement(By.xpath("//td[normalize-space()='Lufthansa']/preceding::td[2]")).click();
		Thread.sleep(2000);

		// verify current url
		String durl = driver.getCurrentUrl();
		System.out.println("-- Verifying the URL --");
		Utility.URLcontainsstring(durl, "purchase");
		System.out.println(" ");

		// verify page title
		System.out.println("-- Verifying the page title--");
		String title = driver.getTitle();
		Utility.Titlecontainstring(title, "Purchase");
		System.out.println(" ");

		// verifying Airline name
		System.out.println("-- Verifying Airline name-- ");
		String airline = driver.findElement(By.xpath("//p[contains(text(),'Airline')]")).getText();
		String trimmed = Utility.Trimword(airline);
		Utility.comparestring(trimmed, "United");
		System.out.println(" ");

		// verifying Flight number
		System.out.println("-- Verifying Flight number-- ");
		String flight = driver.findElement(By.xpath("//p[contains(text(),'Flight Number')]")).getText();
		String trimmedflightnumber = Utility.Trimword(flight);
		Utility.comparestring(trimmedflightnumber, "UA954");
		System.out.println(" ");

		// verifying price
		System.out.println("--Verifying price --");
		String price = driver.findElement(By.xpath("//p[contains(text(),'Price')]")).getText();
		String trimmedprice = Utility.Trimword(price);
		Utility.comparestring(trimmedprice, "400");
		System.out.println(" ");

		// verify Arbitrary Fees and Taxes
		System.out.println("-- Verify Arbitrary Fees and Taxes--");
		String tax = driver.findElement(By.xpath("//p[contains(text(),'Taxes')]")).getText();
		String trimmedtax = Utility.Trimword(tax);
		Utility.comparestring(trimmedtax, "514.76");
		System.out.println(" ");

		// Vefify Total cost
		System.out.println("--Verify total Cost--");
		String cost = driver.findElement(By.xpath("//p[contains(text(),'Cost')]")).getText();
		String trimmedcost = Utility.Trimword(cost);
		Utility.comparestring(trimmedcost, "914.76");
		System.out.println(" ");

		// Filling the purchase form
		driver.findElement(By.id("inputName")).sendKeys("Playwright JS");
		driver.findElement(By.xpath("//input[@id='address']")).sendKeys("Bangalore");
		driver.findElement(By.xpath("//input[@id='state']")).sendKeys("Karnataka");

		WebElement cardtype = driver.findElement(By.xpath("//select[@id='cardType']"));
		cardtype.click();
		Select carddropdwon = new Select(cardtype);
		carddropdwon.selectByContainsVisibleText("American Express");
		driver.findElement(By.id("creditCardNumber")).sendKeys("112233445566");
		driver.findElement(By.id("creditCardYear")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("creditCardYear")).sendKeys("2025");
		driver.findElement(By.id("nameOnCard")).sendKeys("PlayWright by Microsoft");

		// verify check box confirmation
		WebElement check = driver.findElement(By.xpath("//input[@id='rememberMe']"));
		check.click();
		if (check.isSelected()) {
			System.out.println("Check box is selected: Pass");
		} else {
			System.out.println("check bos is not selected");
		}
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@value='Purchase Flight']")).click();
		Thread.sleep(2000);
		System.out.println(" ");

		// verify confirmation URL
		String confirmURL = driver.getCurrentUrl();
		Utility.URLcontainsstring(confirmURL, "confirmation");
		System.out.println(" ");

		// Verifying order id
		String OrderID = driver.findElement(By.xpath("//td[text()='Id']/following-sibling::td")).getText();
		if (!OrderID.isBlank() && !OrderID.isEmpty()) {
			System.out.println("Order IS is not null and not empty ");
			System.out.println("Order ID is - " + OrderID);
		} else {
			System.out.println("Order ID is null and empty");
		}

		Thread.sleep(5000);
		driver.quit();
	}
}
