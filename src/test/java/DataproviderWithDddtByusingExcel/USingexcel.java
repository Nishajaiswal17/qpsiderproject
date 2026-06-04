package DataproviderWithDddtByusingExcel;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.crm.baseClass.ExcelBAseClass;
import com.crm.baseClass.Path;

public class USingexcel {
	
	@DataProvider(name="dwslogin")
	public Object[][]sender() throws EncryptedDocumentException, IOException{
		Object [][]obj=new Object[3][2];
		FileInputStream fis=new FileInputStream(Path.getDwsLogin());
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Sheet1");
		obj[0][1]=sh.getRow(0).getCell(0).toString();
		obj[0][1]=sh.getRow(1).getCell(0).toString();
		obj[1][0]=sh.getRow(1).getCell(0).toString();
		obj[1][1]=sh.getRow(0).getCell(0).toString();
		
		String[][]obj1= ExcelBAseClass.multipledata(Path.getDwsLogin(), "Sheet1");
		
		
		return obj1;
		
	}
	@Test(dataProvider="dwslogin")
	public void receiver(String username,String password) {
		System.out.println(username);
		System.out.println(password);
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	    driver.get("https://demowebshop.tricentis.com/");
		 driver.findElement(By.className("ico-login")).click();
		  driver.findElement(By.id("Email")).sendKeys(username);
	     driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.id("RememberMe")).click();
		driver.findElement(By.className("login-button")).click();
		
	}

}

	
	


