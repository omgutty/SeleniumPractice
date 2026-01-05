package dataProviderPractice;

import org.testng.annotations.DataProvider;

public class DataProvidersPractice {
	
	@DataProvider (name="logindataname")
	public static Object[][] logindata(){
		
		Object[][] arr= new Object[1][2];
		
		arr[0][0]= "admin@email.com";
		arr[0][1]="admin@123";
		
		return arr;
	}

}
