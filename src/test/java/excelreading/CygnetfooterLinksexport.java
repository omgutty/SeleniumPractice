package excelreading;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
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

@Test
public class CygnetfooterLinksexport {
	
	public void CygnetFooterLinksexportintoExcel() throws FileNotFoundException, IOException {
		
		WebDriver driver= Utility.startBrowser("Chrome", "https://www.cygnet.one/");
		
		
		List<WebElement >  links =driver.findElements(By.xpath("//div[@class='footer-ac-menu']//div[@class='accordion-item']/h2"));
		System.out.println("LOG : info= captured Links");
		
		XSSFWorkbook wb= new XSSFWorkbook(new FileInputStream(System.getProperty("user.dir")+"/testdata/CygetAddress.xlsx"));
		System.out.println("LOG:INFO - Workbook Loaded");
		
		XSSFSheet sheet= wb.createSheet("footerlinks");
		
		System.out.println("LOG:INFO - sheet created ");
		
		for(int i=0; i<links.size();i++) {
			String link= links.get(i).getText();
			//driver.findElement(By.xpath("//div[@class='footer-ac-menu']//div[@class='accordion-item']/h2")).click();
			System.out.println("Links : "+link);
			//WebElement e= driver.findElement(By.xpath("//span[normalize-space()='"+link+"]"));
			//e.click();
			//div[@class='footer-ac-menu']/div//following-sibling::div[@class='accordion-content-item']/div[1]
			//driver.findElement(By.xpath("//h2[contains(@id,'accordionhead')]//button[@type='button']")).click();
			//
			//System.out.println(s);
			//String address=links.get(i).getAttribute("p");
			
			driver.findElement(By.xpath("//h2[@id='accordionheadingIndiaList_1']//button[@type='button']")).click();
			String s=driver.findElement(By.xpath("//div[@class='footer-ac-menu']//div[@class='accordion-item']/div")).getText();
			System.out.println(s);
			driver.findElement(By.xpath("//h2[@id='accordionheadingIndiaList_2']//button[@type='button']")).click();
			String s1=driver.findElement(By.xpath("//div[@class='footer-ac-menu']//div[@class='accordion-item']/div")).getText();
			System.out.println(s1);
			XSSFRow row1= sheet.createRow(i);
			row1.createCell(0).setCellValue(link);
			row1.createCell(1).setCellValue(s);
			
			System.out.println("LOG: info- adding cell data");
			
		}
		wb.write(new FileOutputStream(System.getProperty("user.dir")+"/testdata/CygetAddress.xlsx"));
		
		System.out.println("LOG:INFO - Sheet Updated");
		
		wb.close();
		
		System.out.println("LOG:INFO - Closing the workbook");
		
		
		driver.quit();
		
	}

	
	
}
