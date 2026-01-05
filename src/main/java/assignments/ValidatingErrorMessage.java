package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidatingErrorMessage {

	public static void main(String[] args) throws InterruptedException {

		EmptyLoginAttempt();
		UserNameonly();
		Passwordonly();
		InvalidCredentials();
	}

	private static void InvalidCredentials() throws InterruptedException {

		// TEST FOUR
		// Initialize the Chrome driver
		WebDriver driver = new ChromeDriver();

		// Open the URL
		driver.get("https://freelance-learn-automation.vercel.app/login");
		driver.manage().window().maximize();

		// Entering the User name
		driver.findElement(By.id("email1")).sendKeys("mukesh@gmail.com");

		// Entering password
		driver.findElement(By.id("password1")).sendKeys("mukesh@gmail.com");

		// click on sign in button
		driver.findElement(By.className("submit-btn")).click();

		Thread.sleep(2000);
		String error = driver.findElement(By.className("errorMessage")).getText();

		if (error.equalsIgnoreCase("Email and Password Doesn't match")) {
			System.out.println("Error messsage when username and passowrd both are invalid : " + error);
		} else {
			System.out.println(
					"Error message is wrong when user name and password both are invalid and clicked on submit");
		}

		Thread.sleep(2000);
		driver.quit();
	}

	private static void Passwordonly() throws InterruptedException {

		// TEST THREE
		// Initialize the Chrome driver
		WebDriver driver = new ChromeDriver();

		// Open the URL
		driver.get("https://freelance-learn-automation.vercel.app/login");
		driver.manage().window().maximize();

		// Entering password
		driver.findElement(By.id("password1")).sendKeys("mukesh@gmail.com");

		// click on sign in button
		driver.findElement(By.className("submit-btn")).click();

		String error = driver.findElement(By.className("errorMessage")).getText();

		if (error.equalsIgnoreCase("Email is required")) {
			System.out.println("Error message only when password is entered : " + error);
		} else {
			System.out.println("Error message was wrong  when only entered password and clicked on submit ");
		}

		Thread.sleep(2000);
		driver.quit();

	}

	private static void UserNameonly() throws InterruptedException {

		// TEST TWO
		// Initialize the Chrome driver
		WebDriver driver = new ChromeDriver();

		// Open the URL
		driver.get("https://freelance-learn-automation.vercel.app/login");
		driver.manage().window().maximize();

		// Entering the User name
		driver.findElement(By.id("email1")).sendKeys("mukesh@gmail.com");

		// click on sign in button
		driver.findElement(By.className("submit-btn")).click();
		String error = driver.findElement(By.className("errorMessage")).getText();

		if (error.equalsIgnoreCase("Password is required")) {

			System.out.println("Error message only when user enter username : " + error);
		} else {
			System.out.println("Error message is wrong when only user name is entered and clicked on submit");
		}
		Thread.sleep(2000);
		driver.quit();

	}

	private static void EmptyLoginAttempt() throws InterruptedException {

		// TEST ONE
		// Initialize the Chrome driver
		WebDriver driver = new ChromeDriver();

		// Open the URL
		driver.get("https://freelance-learn-automation.vercel.app/login");
		driver.manage().window().maximize();

		// clicking on sign in button
		driver.findElement(By.className("submit-btn")).click();
		String error = driver.findElement(By.className("errorMessage")).getText();

		if (error.equals("Email and Password is required")) {

			System.out.println("Error message when user name and password is not entered : " + error);
		} else {
			System.out
					.println("Error message wrong - when user name and password is not entered and clicked on submit ");
		}
		Thread.sleep(2000);
		driver.quit();
	}

}
