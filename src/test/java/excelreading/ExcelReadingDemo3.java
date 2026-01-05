package excelreading;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ExcelReadingDemo3 
{
	
	@Test
	public void readExcel() throws IOException
	{
		
		XSSFWorkbook wb=new XSSFWorkbook(new FileInputStream(System.getProperty("user.dir")+"/TestData/TestData.xlsx"));
		
		XSSFSheet sh1=wb.getSheet("RegisterationDetails");
	
		int rows=sh1.getPhysicalNumberOfRows();
		
		for(int i=0;i<rows;i++)
		{
			String names=sh1.getRow(i).getCell(0).getStringCellValue();
			
			String email=sh1.getRow(i).getCell(1).getStringCellValue();
			
			String password=sh1.getRow(i).getCell(2).getStringCellValue();
			
			String phoneNumber=sh1.getRow(i).getCell(3).getStringCellValue();
			
			boolean status=sh1.getRow(i).getCell(4).getBooleanCellValue();
			
			System.out.println("Details are "+names+" "+email+" "+password+" "+phoneNumber+" "+status);
			
			System.out.println("--------------------------------");
		}
		
		
		
		wb.close();
	
	}

}
