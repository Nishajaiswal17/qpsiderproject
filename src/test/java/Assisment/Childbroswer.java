package Assisment;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.crm.baseClass.BASe;

public class Childbroswer  extends BASe{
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
	    	String facebook_url = "https://www.facebook.com/nopCommerce";
			if(actual_url.equals(facebook_url)) {
	    		Thread.sleep(1000);
	    	 driver.findElement(By.xpath("//span[text()='Create new account']")).click();
	    		  Thread.sleep(4000);
	    		//  Set<String>childs1=driver.getWindowHandles();
	    		  //(String str1:childs1) {
	    		   // 	driver.switchTo().window(str1);
	    		    	 WebElement Name=driver.findElement(By.xpath("//input[@type='text'])[1]"));
	    		    	 Name.sendKeys("nisha");
	    		    }
			}
	    		    			 
	    		   
	    		    
	    		
	    	
	    		 
	    	
	    	}
	    
	    }
	 
	    
		
		
	


