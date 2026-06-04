package System;



	import static org.testng.Assert.fail;
	import java.time.Duration;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.Test;

	public class leave {
	    @Test(priority = 0, groups = "system")
	    public void tc_007() {
	        System.out.println("Iam tc_007");
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get("https://www.nike.in/");
	        driver.close();
	        fail();
	    }
	    
	    @Test(priority = 1, groups = "system")
	    public void tc_008() {
	        System.out.println("Iam tc_008");
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get("https://www.woodlandworldwide.com/");
	        driver.close();
	        fail();
	    }
	}


