package excelreading;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ExcelReadingDemo 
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
		
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"/TestData/TestData.xlsx");
		
		XSSFWorkbook wb=new XSSFWorkbook(fis);
		
		XSSFSheet sh1=wb.getSheet("RegisterationDetails");
		
		XSSFRow r1=sh1.getRow(0);
		
		XSSFCell c1=r1.getCell(0);
		
		String value=c1.getStringCellValue();
		
		System.out.println("Excel values "+value);
		
		wb.close();
	
	}

}
