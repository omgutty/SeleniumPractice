package testngasserts;

import org.testng.annotations.Test;

public class TestNGDependency 
{
	
	@Test
	public void loginApp()
	{
		System.out.println("Login Done");
		
		//Assert.assertTrue(false);
	}
	
	@Test(dependsOnMethods = "loginApp")
	public void logoutApp()
	{
		System.out.println("Logout Done");
	}

}
