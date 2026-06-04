package Functional;




	import java.time.Duration;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

	public class Homepage{
	    @Test(priority = 0, groups = "functional")
	    public void tc_003() {
	        System.out.println("Iam tc_003");
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get("https://www.royalchallengers.com/");
	        driver.close();
	      
	    }
	    
	    @Test(priority = 1, groups = "functional")
	    public void tc_004() {
	        System.out.println("Iam tc_004");
	        WebDriver driver = new FirefoxDriver();
	      driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get("https://www.kings.com/");
	        driver.close();
	      
	    }
	}


