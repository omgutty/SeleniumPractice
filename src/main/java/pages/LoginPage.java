package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	
	private By useremail= By.xpath("//input[@id='email1']");
	private By passwordlocator= By.xpath("//input[@id='password1']");
	private By signinbutton= By.xpath("//button[normalize-space()='Sign in']");
	private By sectiontitle  = By.xpath("//h2[normalize-space()='Sign In']");
	private By NewUserSignupLink= By.xpath("//a[normalize-space()='New user? Signup']");
	private By socialmedialinks= By.xpath("//div[@id='login_container']/div//a");
	private By footersocialmedialinks= By.xpath("//div[@class='social-btns']/following::a");
	
	
	public void login(String username, String password) {
		driver.findElement(useremail).sendKeys(username);
		driver.findElement(passwordlocator).sendKeys(password);
		driver.findElement(signinbutton).click();
	}
	
}
