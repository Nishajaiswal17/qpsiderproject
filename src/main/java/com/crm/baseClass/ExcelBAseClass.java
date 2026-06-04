package com.crm.baseClass;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class ExcelBAseClass {
	
	
	public static String singledata(String path,String sheet,int row ,int colom) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\admin\\Downloads\\DWSLogin.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Sheet1");
		String data=sh.getRow(0).getCell(0).toString();
		
		return data;
		
	}

	public static String[][]multipledata(String path,String sheet) throws EncryptedDocumentException, IOException{
	FileInputStream fis=new FileInputStream("C:\\Users\\admin\\Downloads\\DWSLogin.xlsx");
	Workbook wb=WorkbookFactory.create(fis);
	Sheet sh=wb.getSheet("Sheet1");
	int row=sh.getPhysicalNumberOfRows();
	int colom=sh.getRow(0).getPhysicalNumberOfCells();
	System.out.println("row:"+row);
	System.out.println("colom:"+colom);
	String[][]str1=new String[row][colom];
	for(int i=0;i<row;i++) {
		for(int j=0;j<colom;j++) {
			
			str1[i][j]=sh.getRow(i).getCell(j).toString();
			
			
			
		}
		
	}
	return str1;
	

}
}
