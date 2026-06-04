package Assisment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.crm.baseClass.BASe;

public class FirstAddTheCart  extends BASe{
	
	@Test
	public void test() throws Exception {
		Actions act=new Actions(driver);
		act.scrollByAmount(0, 500).perform();
	
		driver.findElement(By.linkText("$25 Virtual Gift Card")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.className("recipient-name")).sendKeys("nisha");
		Thread.sleep(2000);
		
		driver.findElement(By.className("recipient-email")).sendKeys("jaiswalnisha283@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.className("sender-name")).clear();
		driver.findElement(By.className("sender-name")).sendKeys("anshu");
		Thread.sleep(2000);
		driver.findElement(By.className("sender-email")).clear();
		driver.findElement(By.className("sender-email")).sendKeys("anshu22@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.className("message")).sendKeys("thank you");
		Thread.sleep(2000);
		driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
         driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");
		Thread.sleep(2000);
		
		driver.findElement(By.id("add-to-cart-button-2")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.className("ico-cart")).click();
		List<WebElement> verify = driver.findElements(By.linkText("$25 Virtual Gift Card"));
		if(verify.size()>0) {
			System.out.println("product added successfully");
		}
		else {
			driver.close();
			throw new Exception("product is not added in shopping cart");
		
		
		
		
		
	}
		
	}
}
	


