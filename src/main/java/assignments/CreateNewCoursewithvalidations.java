package assignments;

import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import helper.Utility;

public class CreateNewCoursewithvalidations {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://freelance-learn-automation.vercel.app/login");
		driver.manage().window().maximize();
		
		//validating page is opned successfully.
		String title = driver.getTitle();
		if (title.equalsIgnoreCase("Learn Automation Courses")) {
			Utility.captureScreenshot(driver);
		}else {
			System.out.println("Home page is loaded successfully- verified the title ");
			Utility.captureScreenshot(driver);
		}
		

		// Login
		driver.findElement(By.xpath("//input[contains(@id,'email')]")).sendKeys("admin@email.com");
		driver.findElement(By.xpath("//input[contains(@id,'password')]")).sendKeys("admin@123");
		driver.findElement(By.xpath("//button[normalize-space()='Sign in']")).click();

		Thread.sleep(2000);

		// Navigate to Add new course
		driver.findElement(By.xpath("//span[text()='Manage']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Manage Courses']")).click();

		// click on manage course
		driver.findElement(By.xpath("//button[normalize-space()='Add New Course']")).click();

		// uploading image
		driver.findElement(By.id("thumbnail"))
				.sendKeys(System.getProperty("user.dir") + "/testdata/newcourse image.png");

		// entering the course name
		/*
		 * Scanner sc = new Scanner(System.in);
		 * System.out.print("Enter the Course name you want to create:  "); String
		 * nameValue = sc.nextLine();
		 *
		 */
		 String coursen= "Postman"+System.currentTimeMillis();
		
		
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys(coursen);

		// passing the course name in description with concat
		driver.findElement(By.xpath("//textarea[@id='description']")).sendKeys(coursen + " " + "description");

		// instructor name
		driver.findElement(By.xpath("//input[@id='instructorNameId']")).sendKeys("Om Gutty");

		// price
		driver.findElement(By.xpath("//input[@id='price']")).sendKeys("25000");

		// select start date- sending the direct dates
		// driver.findElement(By.xpath("//input[@name='startDate']")).sendKeys("11/07/2025");

		
		// select start date - using date picker

		String coursestartMonthYear = "November 2025";
		String coursestartDate = "7";

		WebElement startdate = driver.findElement(By.xpath("//input[@name='startDate']"));
		startdate.click();

		String currentMonth;

		do {
			Thread.sleep(1000);
			currentMonth = driver.findElement(By.xpath("//div[@class='react-datepicker__current-month']")).getText();
			System.out.println("Course start month and year : " + currentMonth);
			
			if (!currentMonth.equalsIgnoreCase(coursestartMonthYear)) {
				driver.findElement(By.xpath("//div[contains(@class,'react-datepicker__navigation--next')]")).click();
			}
		} while (!currentMonth.equalsIgnoreCase(coursestartMonthYear));
		// once we are in desired month then selectig  the date
		
		if(driver.findElement(By.xpath("//div[@class='react-datepicker__month']//div[text()='"+coursestartDate+"']")).isDisplayed()) {
			// clicking on the date
			driver.findElement(By.xpath("//div[@class='react-datepicker__month']//div[text()='"+coursestartDate+"']")).click();
			System.out.println("Course start date "+ coursestartDate+" is available and  selected");
			}
		
		
		//String dynamicDateXpath = "//div[@aria-label='Choose Friday, November 7th, 2025']";
		//driver.findElement(By.xpath(dynamicDateXpath)).click();

		// div[@class='react-datepicker']//div[@class='react-datepicker__month-container']//div[@class='react-datepicker__current-month']
		// driver.findElement(By.xpath("//div[@class='react-datepicker']//div[@class='react-datepicker__month-container']//div[@class='react-datepicker__month']/div[@class='react-datepicker__week']//text()='7'")).click();
		// WebElement wrapper= driver.findElement(By.xpath("//
		// div[@class='react-datepicker-wrapper']"));
		// WebElement calendar =
		// driver.findElement(By.xpath("//div[@class='react-datepicker__month-container'].div[2]"));
		// div[@class='react-datepicker__month-container']/div[2]
		// wrapper.findElement(By.xpath("//div[@class='react-datepicker__week']//text()='7'")).click();
		// driver.findElement(By.xpath("//div[@class='react-datepicker__week']//text()='7'")).click();
		// click on next arrow
		// div[@class='react-datepicker']//div[@class='react-datepicker__navigation
		// react-datepicker__navigation--next']"))

		// select end date
		//driver.findElement(By.xpath("//input[@name='endDate']")).sendKeys("12/07/2025");

		String courseEndMonthYear = "December 2025";
		String courseEndDate = "12";
		
		
		WebElement Enddate = driver.findElement(By.xpath("//input[@name='endDate']"));
		Enddate.click();
		String courseendcurrentMonth;
		do {
			Thread.sleep(1000);
			courseendcurrentMonth = driver.findElement(By.xpath("//div[@class='react-datepicker__current-month']")).getText();
			System.out.println("Course end month and year : " + courseendcurrentMonth);
			if (!courseendcurrentMonth.equalsIgnoreCase(courseEndMonthYear)) {
				driver.findElement(By.xpath("//div[contains(@class,'react-datepicker__navigation--next')]")).click();
			}
		} while (!courseendcurrentMonth.equalsIgnoreCase(courseEndMonthYear));
		
		
		if(driver.findElement(By.xpath("//div[@class='react-datepicker__month']//div[text()='"+courseEndDate+"']")).isDisplayed()) {
			driver.findElement(By.xpath("//div[@class='react-datepicker__month']//div[text()='"+courseEndDate+"']")).click();
			System.out.println("course end date "+ courseEndDate+" is available and selected ");
		}
		
		
		
		
		// click on category
		driver.findElement(By.xpath("//button[@class='menu-btn']")).click();
		// click on selenium
		driver.findElement(By.xpath("//button[normalize-space()='Selenium']")).click();
		
		// click on save
		driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
		Thread.sleep(3000);

		// verify course is created

		String course = driver.findElement(By.xpath("//td[text()='" + coursen + "']")).getText();

		if (course.equalsIgnoreCase(coursen)) {
			System.out.println(coursen + "   :  Course is succesffully created and listed on the manage courses");

			// deleting the course which we created

			driver.findElement(
					By.xpath("//td[text()='" + coursen + "']/following::button[@class='action-btn delete-btn']"))
					.click();

			// verify course is present in table or not. after deleting.
			// WebElement cpath=
			// driver.findElement(By.xpath("//tbody/tr[contains(text(),'postman')]"));

			// is it right way to find element after deleting the course
			
			Thread.sleep(3000);
			List<WebElement> courses = driver.findElements(By.xpath("//tr[td[contains(text(),'" + coursen + "')]]"));

			if (courses.size() == 0) {
				System.out.println(coursen + " : Course is deleted successfully.");
			} else {
				System.out.println(coursen + " : Course is still present.");
			}

		} else {
			System.out.println(coursen + "   :  Course is not created and not available on manage course page");
		}
	
		
		// closing scanner
	
		// closing the browser
		Thread.sleep(4000);
		driver.quit();

	}

}
