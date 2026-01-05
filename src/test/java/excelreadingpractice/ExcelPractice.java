package excelreadingpractice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ExcelPractice {
	
	
	@Test
	public void readexceltest() throws IOException {
		
		FileInputStream fis= new FileInputStream(System.getProperty("user.dir")+"/testdata/TestData2.xlsx");
		
		XSSFWorkbook wb= new XSSFWorkbook(fis);
		
		XSSFSheet sheet= wb.getSheet("RegisterationDetails");
		
		XSSFRow row= sheet.getRow(0);
		XSSFCell cell= row.getCell(0);
		
		
		String name = cell.getStringCellValue();
		
		System.out.println("First cell "+name);
		
		wb.close();
		
	}

	

	@Test 
	public void readexceltestenhanced() throws IOException {
		
			
		XSSFWorkbook wb= new XSSFWorkbook(new FileInputStream(System.getProperty("user.dir")+"/testdata/TestData2.xlsx"));
		
		String name = wb.getSheet("RegisterationDetails").getRow(0).getCell(0).getStringCellValue();
		
		System.out.println("First cell "+name);
		
		wb.close();
		
	}
}
