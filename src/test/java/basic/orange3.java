package basic;


import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class orange3 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Actions ac =new Actions(driver);
		Random rc=new Random();
		//login
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//div[contains(@class,'oxd-form-actions')]/button")).click();
		//click admin
		driver.findElement(By.className("oxd-main-menu-item")).click();
		//add button
		driver.findElement(By.xpath("//div[@class='orangehrm-header-container']/button")).click();
		//create admin Fill all Detais and save
		driver.findElement(By.xpath("//div[@class='oxd-select-wrapper']/div")).click();
		ac.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		
		driver.findElement(By.xpath("(//div[@class='oxd-select-wrapper'])[2]/div")).click();
		ac.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		
		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[3]")).sendKeys("Nisha1233");
		
		driver.findElement(By.xpath("//div[@class='oxd-autocomplete-wrapper']//input")).sendKeys("nisha123");
		Thread.sleep(3000);
		ac.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		

		int randomNo = rc.nextInt(10000);		
		String username="nisha"+randomNo;
		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys(username);
		
		driver.findElement(By.xpath("(//div[@class='oxd-input-group oxd-input-field-bottom-space'])[6]//input")).sendKeys("Suyash04");

		driver.findElement(By.xpath("//div[@class='oxd-form-actions']//button[2]")).click();
		
		//verification
		WebElement createdUser = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='cell' and normalize-space()='"+ username + "']")));
		Assert.assertEquals(createdUser.getText(), username);
		System.out.println("User Created Successfully : " + username);
		
		
		
	}

}


