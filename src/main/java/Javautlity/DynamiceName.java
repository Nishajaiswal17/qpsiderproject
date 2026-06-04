package Javautlity;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class DynamiceName {
	public static String dynmaicnameWithdateAndTime(String name) {
		 String dynamic=LocalDateTime.now().toString().replaceAll(":","-");
		 String filename=name+dynamic;
		 return filename;
		
	}
	 public static void takeWebPAgeScreenshot(WebDriver driver,String path) throws IOException {
		 TakesScreenshot tes=(TakesScreenshot)driver;
			File from=tes.getScreenshotAs(OutputType.FILE);
			File to=new File("C:\\seleinum\\com.crm.seleniumE7\\src\\ScreenShot22\\dwshome.png");
			FileHandler.copy(from, to);
		 

}
}
