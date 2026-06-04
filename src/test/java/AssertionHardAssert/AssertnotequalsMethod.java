package AssertionHardAssert;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import java.sql.Driver;

import org.checkerframework.framework.qual.PostconditionAnnotation;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AssertnotequalsMethod {
	public static WebDriver driver =null;
	@BeforeMethod
	public void precontiton() {
		assertNull(driver,"driver does not contain null");
		
	     driver=new ChromeDriver();
	     assertNotNull(driver,"driver contains null data");
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		System.out.println("beforemethod");
		
	}
	
	@Test
	public void main() {
		String expected_url="https://demowebshop.tricentis.com/";
		String actual_url= driver.getCurrentUrl();
		assertEquals(expected_url,actual_url,"i am not in dws");
		 driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("jaiswalnisha283@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("nisha@9200318603");
         driver.findElement(By.id("RememberMe")).click();
         driver.findElement(By.className("login-button")).click();
         String actual_url2=driver.getCurrentUrl();
         assertNotEquals(actual_url2,expected_url,"defect is founf beasue login is sucessfull");
         WebElement forgetpassowrd=driver.findElement(By.className("forgot-password"));
         assertTrue(forgetpassowrd.isDisplayed(),"forgot passowrd ele is not display");
         WebElement email=driver.findElement(By.id("Email"));
         String textvalue=email.getAttribute("value");
         assertFalse(("".equals(textvalue)));
        
        
		
		
		
		
		
		
	}
	@AfterMethod
	public void postconditon() {
		driver.close();
		System.out.println("aftermethod");
		
	}
	

}
