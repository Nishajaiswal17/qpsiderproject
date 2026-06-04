
package SameButDifferentData;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Samediffdata {
	
	@DataProvider(name="dwslogin")
	public Object[][] sender(){
		Object [][]obj=new Object[3][2];
		obj[0][0]="nisha@123gmail.com";
		obj[0][1]="nisha@1";
		obj[1][0]="nisha@12gmail.com";
		obj[1][1]="nisha@2";
		obj[2][0]="nisha@1gmail.com";
		obj[2][1]="nisha@3";
		
		
		
		
		
		return obj;
		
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
