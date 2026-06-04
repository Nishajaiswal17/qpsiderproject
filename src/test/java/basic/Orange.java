package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Orange {
	
	@Test
	public void org() throws Exception{
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[text()=' Login ']")).click();
		driver.findElement(By.xpath("//span[text()='Admin']")).click();
		driver.findElement(By.xpath("//button[text()=' Add ']")).click();
		driver.findElement(By.xpath("//div[text()='Admin']")).click();
		driver.findElement(By.xpath("(//input)[2]")).sendKeys("Ranga  Akunuri");
		driver.findElement(By.xpath("//div[text()='Enabled']")).click();
		driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys("mani234567");
		driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("mani234567");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		 try {
		    	driver.findElement(By.xpath("(//div[text()='Admin'])[2]"));
		    	System.out.println("admin page");
		    	
		    }
		    catch(Exception e) {
		    	driver.close();
		    	throw new Exception("testcase fail and i am not admin");
		    }
		
		
		

	 
		
		
		
		
		
	
	}

}
