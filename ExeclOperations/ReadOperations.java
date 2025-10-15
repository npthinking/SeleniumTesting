package com.ExeclOperations;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadOperations {

	public static void main(String[] args) throws IOException {
		
		// 1. Identify the excel from your system.
		
		FileInputStream ExcelRead = new FileInputStream("C:\\Users\\Shree\\eclipse-workspace\\CoreJava\\src\\com\\ExeclOperations\\DataBase.xlsx");
		
		// 2. Identify the workbook in the excel.
		
		XSSFWorkbook workbook = new XSSFWorkbook(ExcelRead);
		
		// 3. Identify the sheets in the workbook.
		
		XSSFSheet WorkBookSheet = workbook.getSheet("core");
		
		// 4. Identify the rows in the Sheet.
		
		XSSFRow SheetRows = WorkBookSheet.getRow(6);
		
		// 5. Identify the cells in the row.
		
		XSSFCell RowCells = SheetRows.getCell(4);
		
		// 6. to get or retrive the data from cell.
		
		String TestData = RowCells.getStringCellValue();
		System.out.println(TestData);
		

	}

}
