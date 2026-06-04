package MessageWithReport;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestngPrintStatment {
	  @Test(priority = 0, groups = "functional")
	    public void tc_003() {
	        Reporter.log("i am automation enginger", true);
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get("https://www.royalchallengers.com/");
	        driver.close();
	      
	    }
	    
	    @Test(priority = 1, groups = "functional")
	    public void tc_004() {
	    	 Reporter.log("i am qa enginger", false);
	       
	        WebDriver driver = new FirefoxDriver();
	      driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get("https://www.kings.com/");
	        driver.close();
	      
	    }
	    @Test
	    public void tc_005() {
	    	Reporter.log("i am Software Engingeer", true);
	       
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get("https://www.royalenfield.com/in/en/home/");
	        driver.close();
	    }
	    
	    @Test(priority = 1, groups = "regression")
	    public void tc_006() {
	    	Reporter.log("i am Software Engingeer", false);
	    	
	    WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://www.chennaisuperkings.com/");
        driver.close();
	}
}
	


