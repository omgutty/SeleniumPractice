package wecalogin;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import helper.Utility;
import utility.ExcelUtility;

public class WECAMultiplelogin {
	WebDriver driver;
	@Test (dataProvider = "multipleusers")
	//Make sure number or arguments you are passing in login method should match the data provider excell file column should match 
	public void WECALogin(String username, String Password) {
		
		 driver=  Utility.startBrowser("Chrome", "https://wecaicarus.cloudamber.com/Home/Index");
		
		//driver.get("https://wecaicarus.cloudamber.com/Home/Index");
		//using WebDriver wait 
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='UserName']"))).sendKeys(username);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='Password']"))).sendKeys(Password);
		driver.findElement(By.xpath("//button[@class='btn-login']")).click();
		
		Utility.captureScreenshot(driver);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Log Out']"))).click();
	}

	//When i am using utility, i am getting the null pointer, sheet cell type is getting null. 
	
	@DataProvider (name="multipleusers")
	public Object[][] Logintestdata() {
		//pass file name and sheet name , 
		Object[][] userlist= ExcelUtility.getdata("WECAUsernamePasswords","WECAUsernamePasswords");
		
		return userlist;
		
	}
	
	@AfterMethod
	public void WECALogout() {
		driver.quit();
	}
	
	
	//@DataProvider (name="multipleusers")
	public Object[][] logindataprovider() throws FileNotFoundException, IOException{
		
		
		
		XSSFWorkbook wb= new XSSFWorkbook(new FileInputStream(System.getProperty("user.dir")+"/testdata/WECAUsernamePasswords.xlsx"));
		
		XSSFSheet sheet= wb.getSheet("WECAUsernamePasswords");
		
		int row = sheet.getPhysicalNumberOfRows();
		System.out.println("Rows :"+row);
		int column= sheet.getRow(0).getPhysicalNumberOfCells();
		System.out.println("colums:  :"+column);
		
		Object[][] arr= new Object[row][column];
		
		for (int i=0;i<row;i++) {
			
			for(int j=0;j<column;j++) {
				
				//getting the data from excel and 
				//mapping with object array data provider 
				//getting the string and map with object 
				
				arr[i][j] =sheet.getRow(i).getCell(j).getStringCellValue();
				
				//arr[i][j]=	getcellvalue(sheetname, i, j);
			}
			
		}
		
		//String username =sheet.getRow(0).toString();
		//String pass=sheet.getRow(0).getCell(1).toString();
		System.err.println(arr);
		return arr;
		
	}
	
	
	
	
}
