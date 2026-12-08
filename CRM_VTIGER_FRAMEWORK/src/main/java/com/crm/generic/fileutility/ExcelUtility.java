package com.crm.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.hssf.usermodel.HSSFWorkbookFactory;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
	public String getDataFromExcel( String sheetname,int rowNum,int cellNum) throws EncryptedDocumentException, IOException {
		FileInputStream fis= new FileInputStream("./TestData/DDTExcel.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		String data=wb.getSheet(sheetname).getRow(rowNum).getCell(cellNum).getStringCellValue();
		wb.close();	
		return data;		
	}
	public int getrowCount( String sheetName) throws EncryptedDocumentException, IOException {
		FileInputStream fis= new FileInputStream("./TestData/DDTExcel.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		 int RowNum=wb.getSheet(sheetName).getLastRowNum();
		 wb.close();
		 return RowNum;
	}
	public void SetDataIntoExcel(String sheetname,int rowNum,int cellNum,String data) throws EncryptedDocumentException, IOException {
		FileInputStream fis= new FileInputStream("./TestData/DDTExcel.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		wb.getSheet(sheetname).getRow(rowNum).createCell(cellNum);
		FileOutputStream fos= new FileOutputStream("./TestData/DDTExcel.xlsx");
		wb.write(fos);
		wb.close();		
	}

}
