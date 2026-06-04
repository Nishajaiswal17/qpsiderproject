package Assisment;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import com.crm.baseClass.BASe;

public class YouTube  extends BASe{
	
      @Test
     public void allchild() throws InterruptedException, IOException {
	 Actions  act=new Actions(driver);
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
    	String youTube_url = "https://www.youtube.com/user/nopCommerce";
		if(actual_url.contains(youTube_url)) {
    		Thread.sleep(1000);
    		 TakesScreenshot ts = (TakesScreenshot) driver;
           File src = ts.getScreenshotAs(OutputType.FILE);
           Thread.sleep(3000);
     
           File file = new File("./src/test/resources/File1/youtube.png");
           FileHandler.copy(src, file);
         
          WebElement sreach=  driver.findElement(By.name("search_query"));
        		  sreach.sendKeys("mrbeast");
        		  if( sreach.isDisplayed()) {
        			  System.out.println("Search field is displayed");
        			  Thread.sleep(2000);
        			  WebElement btn = driver.findElement(  By.xpath("//button[@title='Search']"));
        			  btn.click();
//        			  Actions act1=new Actions(driver);
//        			//  act1.keyDown(Keys.TAB).perform();
//        			//  Thread.sleep(1000);
//        			// act1.keyDown(Keys.TAB).perform();
//        			// Thread.sleep(1000);
//        			 // act.keyDown(Keys.ENTER).perform();
//        			  Thread.sleep(1000);
//        			 act1.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
        			  
        			  
        			  
        			//  driver.findElement(By.cssSelector(".yt-icon-shape.ytSpecIconShapeHost")).click();
                    
        	          
        		  }
        		  else {
        			  System.out.println("not display");
        		  }
        		  driver.switchTo().window(parentpage);


       }
           


    		
    		
		}
    }
	}

    		
	


