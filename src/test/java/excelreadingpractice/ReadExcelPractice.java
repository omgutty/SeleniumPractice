package excelreadingpractice;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ReadExcelPractice {

	@Test
	public void readexcelpractice() throws IOException {

		XSSFWorkbook wb = new XSSFWorkbook(System.getProperty("user.dir") + "/testdata/TestData2.xlsx");

		XSSFSheet sheet = wb.getSheet("RegisterationDetails");

		int totalrows = sheet.getPhysicalNumberOfRows();
		System.out.println("Total number of rows present : " + totalrows);
		/*
		 * int totalcoloum = sheet.getRow(0).getPhysicalNumberOfCells();
		 * System.out.println("Total coloum for row first index :  " + totalcoloum);
		 */
		for (int i = 0; i < totalrows; i++) {

			String name = sheet.getRow(i).getCell(0).getStringCellValue();
			String email = sheet.getRow(i).getCell(1).getStringCellValue();
			String password = sheet.getRow(i).getCell(2).getStringCellValue();
			String phoneNumber = sheet.getRow(i).getCell(3).getStringCellValue();
			boolean status = sheet.getRow(i).getCell(4).getBooleanCellValue();
			System.out.println("Details are " + name + " " + email + " " + password + " " + phoneNumber + " " + status);

			// System.out.println(name);
			System.out.println("__________________________");
		}

		wb.close();
	}

}
