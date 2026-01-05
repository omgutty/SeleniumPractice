package assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class CountTheElement {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://freelance-learn-automation.vercel.app/login");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("New user? Signup")).click();

		Thread.sleep(2000);

		// count total number of dropdown on Signup page
		int dropdown = driver.findElements(By.tagName("select")).size();
		System.out.println("Total Dropdowns: " + dropdown);

		// Count Total radio buttons on Signup page
		int radiobutton = driver.findElements(By.xpath("//div[@class='genders-div']//input")).size();
		System.out.println("Total Radio Buttons: " + radiobutton);

		// Count Total checkboxes on Signup page
		int checkbox = driver.findElements(By.xpath("//div[contains(@class,'interests')]//input")).size();
		System.out.println("Total Checkboxes: " + checkbox);

		// Validation for checkboxes
		if (checkbox > 5) {
			System.out.println("Total Checkboxes are more than : 5");
		} else {
			System.out.println("Total Checkboxes are less than : 5");
		}

		// verify number of states in state dropdown
		int states = driver.findElements(By.xpath("//select[@id='state']//option")).size();
		if (states > 20) {
			System.out.println("States are more than 20");
		} else {
			System.out.println("States are less than 20");
		}

		Thread.sleep(2000);

		// verify Goa is present in the state drop down by using getoptions method

		WebElement statedropdown = driver.findElement(By.id("state"));

		Select select = new Select(statedropdown);
		List<WebElement> options = select.getOptions();

		boolean flag = false;
		for (WebElement option : options) {
			if (option.getText().equalsIgnoreCase("Goa")) {
				flag = true;
				System.out.println("Goa is present in the state dropdown--getoptions method");
				break;
			}
		}
		if (!flag) {
			System.out.println("Goa is not present in the state dropdown--getoptions method");
		}

		// verify Goa is present in the state dropdown
		List<WebElement> s = driver.findElements(By.xpath("//select[@id='state']//option"));
		boolean found = false;
		for (WebElement state : s) {

			if (state.getText().equalsIgnoreCase("Goa")) {
				found = true;
				break;
			}
		}
		if (found) {
			System.out.println("Goa is present in the state dropdown -- normal method");
		} else {
			System.out.println("Goa is not present in the state dropdown");
		}

		Thread.sleep(2000);
		driver.quit();

		/*
		 * //driver.findelement(By.xpath("//select[@id='state']//option[text()='Goa']"))
		 * .click(); List<WebElement> goa=driver.findElements(By.xpath(
		 * "//select[@id='state']//option[text()='Goa']"));
		 */

		/*
		 * if (goa) { System.out.println("Goa is present in the state dropdown"); } else
		 * { System.out.println("Goa is not present in the state dropdown"); }
		 */

	}

}
