package com.ExeclOperations;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteOperations {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		// 1. Identify the excel from your system.

		FileInputStream ExcelFile = new FileInputStream("C:\\Users\\Shree\\eclipse-workspace\\CoreJava\\src\\com\\ExeclOperations\\DataBase.xlsx");

		// 2. Identify the workbook in the excel.

		XSSFWorkbook workbook = new XSSFWorkbook(ExcelFile);
		
		XSSFSheet workingsheet = workbook.createSheet("Automation");
		XSSFRow SheetOfRow = workingsheet.createRow(9);
		XSSFCell RowOfCell = SheetOfRow.createCell(7);
		RowOfCell.setCellValue("Manual testing");
		
		FileOutputStream SaveExcel = new FileOutputStream("C:\\Users\\Shree\\eclipse-workspace\\CoreJava\\src\\com\\ExeclOperations\\DataBase.xlsx");

		workbook.write(SaveExcel);
	}

}
