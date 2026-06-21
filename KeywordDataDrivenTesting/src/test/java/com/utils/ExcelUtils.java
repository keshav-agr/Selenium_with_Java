package com.utils;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils 
{
	public static Object[][] getData() throws Exception {
		System.out.println("Reading Excel File...");
		FileInputStream fis = new FileInputStream("src/test/resources/UserDetails.xlsx");

		Workbook wb = new XSSFWorkbook(fis);

		Sheet sheet = wb.getSheetAt(0);
		
		int rows = sheet.getLastRowNum();
		int cols = sheet.getRow(0).getLastCellNum();
		
		System.out.println("Rows =" + rows);
		System.out.println("Cols =" + cols);
		
		Object[][] data = new Object[rows][cols];
		
		for(int i = 1; i <= rows; i++) {
			for(int j = 0; j < cols; j++) {
				System.out.println("Cell [" + i + "][" + j + "] = " +sheet.getRow(i).getCell(j));
				data[i -1][j] = sheet.getRow(i).getCell(j).toString();
			}
		}
		
		System.out.println("Reading Excel File....");
		
		wb.close();
		return data;
	}
}