package com.opencart.utils;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtil {
	
	public static String getCellData(String file, String sheetName, int row, int col) {
	       try {
	           FileInputStream fis = new FileInputStream(file);
	           Workbook wb = WorkbookFactory.create(fis);
	           Sheet sheet = wb.getSheet(sheetName);

	           String value = sheet.getRow(row).getCell(col).toString();

	           wb.close();
	           return value;

	       } catch (Exception e) {
	           e.printStackTrace();
	       }
	       return "";
	   }

}
