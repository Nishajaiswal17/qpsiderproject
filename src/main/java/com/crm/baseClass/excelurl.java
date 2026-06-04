package com.crm.baseClass;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class excelurl {

		public void  url() throws FileNotFoundException {
		FileInputStream fis=new FileInputStream("C:\\Users\\admin\\Downloads\\DWSLogin.xlsx");
		
		
	}
	public void sheet() throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\admin\\Downloads\\DWSLogin.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Sheet1");
		
	}

	
	

}
