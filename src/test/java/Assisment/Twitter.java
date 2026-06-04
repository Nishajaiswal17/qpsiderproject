package Assisment;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.crm.baseClass.BASe;

public class Twitter extends BASe {
	@Test
	public void allchild() throws InterruptedException {
		Actions act=new Actions(driver);
		act.scrollByAmount(0, 1000).perform();
		String parentpage=driver.getWindowHandle();
	    System.out.println(parentpage);
	    List<WebElement>links=driver.findElements(By.xpath("//a[@target='_blank']"));
	    for(WebElement web:links) {
	    	web.click();
	    	Thread.sleep(2000);
	    }
	    Thread.sleep(1000);
	    Set<String>childs=driver.getWindowHandles();
	    System.out.println(childs);
	    
	    for(String str:childs) {
	    	driver.switchTo().window(str);
	    	String actual_url=driver.getCurrentUrl();
	    	String Twitter_url = "https://x.com/nopCommerce";
			if(actual_url.equals(Twitter_url)) {
	    		Thread.sleep(1000);
	    		WebElement createBtn = driver.findElement(
	                    By.xpath("//span[text()='Create account']"));

	            if (createBtn.isEnabled()) {

	                System.out.println("Create Account button is enabled");
                    createBtn.click();

	                Thread.sleep(3000);
	                driver.findElement(By.name("name")) .sendKeys("Nisha");
                     driver.findElement(By.name("email")).sendKeys("nisha123@gmail.com");

	                System.out.println("fill all the detials");
	            }

	            else {

	                System.out.println("Create Account button is not enabled");
	            }

	           
	            driver.close();

	           
	            driver.switchTo().window(parentpage);

	            
	        }
	    }
	    	
	    	}
	    
	    


}
