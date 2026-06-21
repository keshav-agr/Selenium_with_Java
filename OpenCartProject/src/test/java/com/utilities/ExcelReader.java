package com.utilities;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

    public static String getData(int row, int col) throws Exception {

        FileInputStream fis =
                new FileInputStream("TestData/UserDetails1.xlsx");

        XSSFWorkbook wb = new XSSFWorkbook(fis);

        XSSFSheet sheet = wb.getSheet("Sheet1");

        String value =
                sheet.getRow(row).getCell(col).getStringCellValue();

        wb.close();

        return value;
    }
}