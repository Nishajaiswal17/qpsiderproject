package DDF;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class RealTinmWordProperties {
	public  static WebDriver driver=null;
	 public void main() throws FileNotFoundException {
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream(".\\src\\test\\resources\\Configuration.properties");
		
		String browser=prop.getProperty("browser");
		String url=prop.getProperty("url");
		
		String username=prop.getProperty("username");
		String password=prop.getProperty("password");


       
		if(browser.equalsIgnoreCase("chrome")) {
			 driver=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			 driver=new FirefoxDriver();
		}
		
		else if(browser.equals("edge")) {
			driver=new EdgeDriver();
		}
		else {
		driver=new ChromeDriver();
		}
		
		         driver.manage().window().maximize();
		         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			    driver.get(url);
	   	 driver.findElement(By.className("ico-login")).click();
		 driver.findElement(By.id("Email")).sendKeys(username);
       driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.id("RememberMe")).click();
		driver.findElement(By.className("login-button")).click();
		driver.close();
		
	
	
		
	
   
	
	}

}



