package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Oragne2 {
	@Test 
	public void main() throws Exception {
	
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	Thread.sleep(4000);
	driver.findElement(By.name("username")).sendKeys("Admin");
	driver.findElement(By.name("password")).sendKeys("admin123");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//button[text()=' Login ']")).click();
	Thread.sleep(2000);
	driver.findElement(By.className("oxd-main-menu-item")).click();
	Thread.sleep(2000);
	driver.findElement(By.className("//button[text()=' Add ']")).click();
	Thread.sleep(2000);
	driver.findElement(By.className("oxd-select-text-input")).click();
	Thread.sleep(2000);
	driver.findElement(By.className("(//oxd-autocomplete-text-input--before")).sendKeys("Ranga  Akunuri");
	Thread.sleep(2000);
	driver.findElement(By.className("oxd-select-text-input")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys("mani234567");
	Thread.sleep(2000);
	driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("mani234567");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	
	    	driver.findElement(By.xpath("(//div[text()='Admin'])[2]"));
	   
	    	
	   
	 
	   
	    	
	    }
}

