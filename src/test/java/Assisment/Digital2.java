package Assisment;



import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.Select;

import org.testng.annotations.Test;



import com.crm.baseClass.BASe;
public class Digital2 extends BASe {
@Test

   public void removeproduct() throws InterruptedException {



		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();

		Thread.sleep(2000);



		for (int i = 0; i < 6; i++) {



			WebElement sortBy = driver.findElement(By.id("products-orderby"));



			Select select = new Select(sortBy);

			select.selectByIndex(i);



			Thread.sleep(2000);

		}



	

		for (int i = 0; i < 3; i++) {



			WebElement display = driver.findElement(By.id("products-pagesize"));



			Select select = new Select(display);

			select.selectByIndex(i);



			Thread.sleep(2000);

		}



		for (int i = 0; i < 2; i++) {



			WebElement view = driver.findElement(By.id("products-viewmode"));



			Select select = new Select(view);

			select.selectByIndex(i);



			Thread.sleep(2000);

		}



		System.out.println("DropDown Menu Verified");

	}

}