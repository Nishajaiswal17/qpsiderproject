package AssertionHardAssert;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AssertqualsMethod {
	@Test
	public void main() {
		String expected_url="https://demowebshop.tricentis.com/";
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		String actual_url=driver.getCurrentUrl();
		assertEquals(actual_url,expected_url);
		System.out.println("i am dws page ");
		driver.close();
		
		//assertEquals(actual_url,expected_url," url are not equals");  //when it is println jab dono equals  nhe hoge ( url are not equals)
		;
		
		
	}

}
