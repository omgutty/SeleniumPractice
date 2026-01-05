package dataproviderexamples;

import org.testng.annotations.Test;

public class DDTDemo 
{
	
	@Test(dataProvider = "logindata",dataProviderClass = DataProviders.class)
	public void loginScenario(String username,String password)
	{
		
		System.out.println("Username is :"+username);
		
		System.out.println("Password is :"+password);
		
	}
	
	@Test(dataProvider = "RegisterUser",dataProviderClass = DataProviders.class)
	public void registerUserTest(String name,String email,String password,String interest,String gender,String state,String hobbies)
	{
		System.out.println("Details are "+name+ " "+email+" "+password+" "+interest+" "+gender + " "+state+" "+hobbies);
		
	}
	

}
