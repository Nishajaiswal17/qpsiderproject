package Assisment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.baseClass.BASe;

public class Digital extends BASe {
	@Test
	public void mainn() throws InterruptedException {

        driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
        Thread.sleep(1000);

        // Adding products into shopping cart//
        driver.findElement(By.xpath("(//input[@value='Add to cart'])[1]")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("(//input[@value='Add to cart'])[3]")).click();
        Thread.sleep(2000);
      
        driver.findElement(By.linkText("Shopping cart")).click();
        
        // Identifying the products having highest price//
        List<WebElement> item = driver.findElements(By.className("product-subtotal"));
        double max = 0;
        int index = 0;
        for (int i = 0; i < item.size(); i++) {
            // Get item price//
            String priceText = item.get(i).getText();
            priceText = priceText.replace("$", "").replace(",", ""); // 
            double price = Double.parseDouble(priceText);

            if (price > max) {
                max = price;
                index = i;
            }
        }
        Thread.sleep(1000);

        // Removing the product having highest price and updating the cart//
        driver.findElements(By.name("removefromcart")).get(index).click();
        Thread.sleep(1000);
        driver.findElement(By.name("updatecart")).click();
        Thread.sleep(1000);
        // Verify product removed successfully

        List<WebElement> updatedItems = driver.findElements(By.className("product-subtotal"));

        boolean removed = true;

        for (WebElement ele : updatedItems) {

            String updatedPrice = ele.getText();
            updatedPrice = updatedPrice.replace("$", "").replace(",", "");

            double price = Double.parseDouble(updatedPrice);

            if (price == max) {

                removed = false;
                break;
            }
            if (removed) {
                System.out.println("Highest price product removed successfully");
            } else {
                System.out.println("Product is not removed");
            }
            
            
            
        }
    	


	      
	

	
	}
}
	


