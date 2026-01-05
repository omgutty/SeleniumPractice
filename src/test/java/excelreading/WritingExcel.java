package excelreading;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class WritingExcel 
{
	
	@Test
	public void readExcel() throws IOException
	{
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.naukri.com/");
		
		List<WebElement> allLinks= driver.findElements(By.xpath("//div[@class='nI-gNb-column']//a"));
		
		System.out.println("LOG:INFO - Captured Links");
		
		XSSFWorkbook wb=new XSSFWorkbook(new FileInputStream(System.getProperty("user.dir")+"/TestData/TestData.xlsx"));
		
		System.out.println("LOG:INFO - Workbook Loaded");
		
		XSSFSheet sh1=wb.createSheet("Scrapping");
		
		System.out.println("LOG:INFO - Created Sheet");
		
		for(int i=0;i<allLinks.size();i++)
		{
			String linkText=allLinks.get(i).getText();
			
			String href=allLinks.get(i).getAttribute("href");
			
			XSSFRow r1=sh1.createRow(i);
			
			r1.createCell(0).setCellValue(linkText);
			
			r1.createCell(1).setCellValue(href);
			
			System.out.println("LOG:INFO - Adding Cell Data");
			
		}
		
		wb.write(new FileOutputStream(System.getProperty("user.dir")+"/TestData/TestData2.xlsx"));
		
		System.out.println("LOG:INFO - Sheet Updated");
		
		wb.close();
		
		System.out.println("LOG:INFO - Closing the workbook");
	
	}

}
