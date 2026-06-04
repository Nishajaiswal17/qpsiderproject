package DDF;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class MultipleExcelDataFetech {
	@Test
	public void main() throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\admin\\Downloads\\DWSLogin.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Sheet1");
		//String [][]str=new String[10][2];
	//	for(int i=0;i<10;i++) {
	//		for(int j=0;j<2;j++) {
		//		str[i][j]=sh.getRow(i).getCell(j).toString();
		//		System.out.println(str[i][j]);
				
			//}
		//	System.out.println("==============================");
		//}
	
		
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
		 System.out.println(str1[1][0]);
		 System.out.println(str1[1][1]);
		 
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	    driver.get("https://demowebshop.tricentis.com/");
		 driver.findElement(By.className("ico-login")).click();
		 driver.findElement(By.id("Email")).sendKeys(str1[1][0]);
         driver.findElement(By.id("Password")).sendKeys(str1[1][1]);
		driver.findElement(By.id("RememberMe")).click();
		driver.findElement(By.className("login-button")).click();
		
		
		
		
	
		
		
		
	}
}
