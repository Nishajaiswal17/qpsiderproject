package com.crm.baseClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;


public class BASe {
public  static WebDriver driver=null;
 //public static ChromeOptions options;

       @BeforeClass
	public void precondtiton() {
    	  //  ChromeOptions options=new ChromeOptions();
    	 //  options.addArguments("--incognito");
     String browser="chrome";
	if(browser.equalsIgnoreCase("chrome")) {
		 driver=new ChromeDriver();
	}
	else if(browser.equalsIgnoreCase("firefox")) {
		 driver=new FirefoxDriver();
	}
	else if(browser.equals("edge")) {
		driver=new EdgeDriver();
	}
	else {
	driver=new ChromeDriver();
	}
	
	         driver.manage().window().maximize();
	         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		    driver.get("https://demowebshop.tricentis.com/");
	}
       @BeforeMethod
	public  void login() {
		 driver.findElement(By.className("ico-login")).click();
		 driver.findElement(By.id("Email")).sendKeys("jaiswalnisha283@gmail.com");
         driver.findElement(By.id("Password")).sendKeys("nisha@9200318603");
		driver.findElement(By.id("RememberMe")).click();
		driver.findElement(By.className("login-button")).click();
		
	}
       @AfterMethod
	public void logout() {
		driver.findElement(By.xpath("//a[@class='ico-logout']")).click();
		
	}
       @AfterClass
	public  void postcondtion() {
		driver.quit();
	}
		
	
		
	

}



