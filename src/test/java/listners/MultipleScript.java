package listners;

import static org.testng.Assert.fail;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(com.crm.listeners.sample.class)

public class MultipleScript {
	@Test(priority=0)
	public void main1() {
		Reporter.log("hii i am main1",true);
	}
	
	@Test(priority=1)
	public void main2() {
		Reporter.log("hii i am main2",true);
		fail();
	}
	//@Test(priority=2,dependsOnMethods="main2")
	@Test(priority=2,enabled=false)
	public void main3() {
		Reporter.log("hii i am main3",true);
		
	}
	

}
