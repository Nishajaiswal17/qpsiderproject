package DDF;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import com.crm.baseClass.ExcelBAseClass;

public class Fetechdata {
	public static void main(String[]args) {
		
	
	
	
	
	
	
	ExcelBAseClass.multipledata( excelurl.url(),sheet());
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

