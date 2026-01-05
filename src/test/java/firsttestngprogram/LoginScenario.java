package firsttestngprogram;

import org.testng.annotations.Test;

public class LoginScenario 
{
	
	@Test(priority = 1,description = "This test will check login functionality",groups = "Smoke",enabled=true)
	public void loginApp()
	{
		System.out.println("Login To Application");
	}
	
	@Test(priority = 2,description = "This test will check add to cart functionality",groups = "Smoke")
	public void addToCart()
	{
		System.out.println("Add Products To Cart");
	}
	
	@Test(priority = 3,description = "This test will check logout functionality",groups = "Smoke")
	public void logoutApp()
	{
		System.out.println("Logout From Application");
	}


}
