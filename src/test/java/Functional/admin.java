package Functional;



	import java.time.Duration;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.testng.annotations.Parameters;
	import org.testng.annotations.Test;

	public class admin {
	    WebDriver driver = null;
	    
	    @Parameters({"browser","url"})
	    @Test(priority = 0, groups = "smoke")
	    public void tc_001(String browser, String url) {
	        System.out.println("Iam tc_001");
	        if(browser.equalsIgnoreCase("chrome")) {
	            driver = new ChromeDriver();
	        }
	        else if(browser.equalsIgnoreCase("firefox")) {
	            driver = new FirefoxDriver();
	        }
	        else if(browser.equalsIgnoreCase("edge")) {
	            driver = new EdgeDriver();
	        }
	        else {
	            driver = new ChromeDriver();
	        }
	        
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get(url);
	        driver.close();
	    }
	    
	    @Parameters({"browser","url"})
	    @Test(priority = 1, groups = "smoke")
	    public void tc_002(String browser, String url) {
	        System.out.println("Iam tc_002");
	        if(browser.equalsIgnoreCase("chrome")) {
	            driver = new ChromeDriver();
	        }
	        else if(browser.equalsIgnoreCase("firefox")) {
	            driver = new FirefoxDriver();
	        }
	        else if(browser.equalsIgnoreCase("edge")) {
	            driver = new EdgeDriver();
	        }
	        else {
	            driver = new ChromeDriver();
	        }
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get(url);
	        driver.close();
	    }
	}


