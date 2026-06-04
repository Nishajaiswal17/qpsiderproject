package Functional;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

public class admin2 {
	 @Parameters("url")
	    @Test(priority = 0, groups = "smoke")
	 public void main(String url) {
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get(url);
	        driver.close();
		 
	        
	 }
	 @Parameters("url1")
	 @Test(priority = 1, groups = "smoke")
	 public void main2(String url1) {
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get(url1);
	        driver.close();
		 
	
	 }
}
