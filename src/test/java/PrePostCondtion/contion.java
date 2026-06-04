package PrePostCondtion;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.crm.baseClass.BASe;

public class contion extends BASe {
	
	@Test()
	public void test() {
		driver.findElement(By.id("small-searchterms")).sendKeys("computer");
		driver.findElement(By.cssSelector("button-1.search-box-button")).click();
		
	}

}

