package excelreading;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ExcelReadingDemo2 
{
	/*
	 * XSSFWorkbook
	 * XSSFSheet
	 * XSSFRow
	 * XSSFCell
	 * 
	 */
	
	
	@Test
	public void readExcel() throws IOException
	{
		
		XSSFWorkbook wb=new XSSFWorkbook(new FileInputStream(System.getProperty("user.dir")+"/TestData/TestData.xlsx"));
		
		String username=wb.getSheet("LoginDetails").getRow(0).getCell(0).getStringCellValue();
		
		System.out.println("Excel values "+username);
	
		wb.close();
	
	}

}
