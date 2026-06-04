package Pom;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.crm.pom.Homepageone;

public class pomindirectacccess {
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
			    
			    Homepageone one=new Homepageone(driver);
			    one.loginlink().click();
			    one.getEmail().sendKeys(username);
			    one.getpassword().sendKeys(password);
			    one.getlogin().click();
			    one.getbook().click();
			    
			    
	
			    
			   
			   
			    

}
}
