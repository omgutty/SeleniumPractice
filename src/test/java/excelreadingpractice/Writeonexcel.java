package excelreadingpractice;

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
import org.testng.annotations.Test;

import helper.Utility;

public class Writeonexcel {
	
	
	@Test
	public void GetLinksWriteOnExcel() throws IOException {
		
		WebDriver driver= Utility.startBrowser("Chrome", "https://www.naukri.com/");
		
		
		List<WebElement> links= driver.findElements(By.xpath("//div[@class='nI-gNb-column']//a"));
		
		System.out.println("LOG : INFO - Captured the links");
		
		//setting the excel work book
		XSSFWorkbook workbook= new XSSFWorkbook(new FileInputStream(System.getProperty("user.dir")+"/testdata/BottomLinksofNaukri.xlsx"));
		
		System.out.println("LOG : INFO - Work book Loaded");
		
		XSSFSheet sheet= workbook.createSheet("Linkssss2");
	
		System.out.println("LOG : INFO - Sheet  created");
		
		for (int i=0;i<links.size();i++) {
			
			String name=links.get(i).getText();
			String linkname= links.get(i).getAttribute("href");
			XSSFRow Row= sheet.createRow(i);
			
			Row.createCell(0).setCellValue(name);
			Row.createCell(1).setCellValue(linkname);
			
			System.out.println("LOG : INFO - Cell data Added");
			//System.out.println(name+"   "+linkname);
		}
		//Writing the values into excel 
		workbook.write(new FileOutputStream(System.getProperty("user.dir")+"/testdata/BottomLinksofNaukri.xlsx"));
		
		System.out.println("LOG:INFO - Sheet Updated");
		
		workbook.close();
		
	}

}
