package dataproviderexamples;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import utility.ExcelUtility;

public class DDTwithExcel {
	
	
	@Test (dataProvider="dataofusers")
	public void TestDDT(String name,String email, String password, String phone ,String status ) 
	{
	
		System.out.println("user name is :"+ name);
		System.out.println("email name is :"+ email);
		System.out.println("password name is :"+ password);
		System.out.println("phone  number is :"+ phone);
		System.out.println("Status  is :"+ status);
		System.out.println("________________");
	}
	
	
	@DataProvider (name="dataofusers")
	public Object[][] getdata1(){
		
		Object[][] arr1= 
				ExcelUtility.getdata("RegisterationDetails");
		
		
		return arr1;
		
	}

}
