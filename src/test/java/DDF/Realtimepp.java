package DDF;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.decorators.WebDriverDecorator;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;

public class Realtimepp {
	@Test
	public  void main() throws IOException {
	Properties prop=new Properties();
	FileInputStream fis=new FileInputStream(".\\src\\test\\resources\\Configuration.properties");
	prop.load(fis);
	
	String browser=prop.getProperty("browser");
	String url=prop.getProperty("url");
	
	String username=prop.getProperty("username");
	String password=prop.getProperty("password");
	WebDriver driver=new ChromeDriver();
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

