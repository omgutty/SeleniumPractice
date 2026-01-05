package dataproviderexamples;

import org.testng.annotations.DataProvider;

public class DataProviders 
{
	
	@DataProvider(name="logindata")
	public static Object[][] getLoginData()
	{
		System.out.println("Test Data Getting Ready");
		
		Object[][] arr=new Object[4][2];
		
		arr[0][0]="admin@email.com";
		arr[0][1]="admin@123";
		
		arr[1][0]="mukesh@gmail.com";
		arr[1][1]="admin@123";
		
		arr[2][0]="ankur@gmail.com";
		arr[2][1]="admin@123";
		
		arr[3][0]="om@gmail.com";
		arr[3][1]="admin@123";
		
		System.out.println("Test Data Ready For Test");
		
		return arr;
	}
	
	
	@DataProvider(name="RegisterUser")
	public static Object[][] getRegistrationData()
	{
		System.out.println("Test Data Getting Ready");
		
		Object[][] arr=new Object[2][7];
		
		arr[0][0]="Ankur Shah";
		arr[0][1]="Ankur@gmail.com";
		arr[0][2]="admin@123";
		arr[0][3]="Java";
		arr[0][4]="Male";
		arr[0][5]="Karnataka";
		arr[0][6]="Singing";
		
		arr[1][0]="Sumika";
		arr[1][1]="Sumika@gmaill.com";
		arr[1][2]="admin@123";
		arr[1][3]="Selenium";
		arr[1][4]="Female";
		arr[1][5]="MP";
		arr[1][6]="Dancing";
		
		
		System.out.println("Test Data Ready For Test");
		
		return arr;
	}
	

}
