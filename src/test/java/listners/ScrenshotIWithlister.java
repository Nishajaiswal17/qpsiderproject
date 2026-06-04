package listners;

import static org.testng.Assert.fail;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Javautlity.DynamiceName;

@Listeners(com.crm.listeners.screenSCCLass.class)

public class ScrenshotIWithlister  {
	
	@Test(priority=0)
	public void main1() {
		Reporter.log("main1",true);
		
	}
	
	@Test(priority=1)
	public void main2() {
		Reporter.log("main2",true);
		fail();
	}
	
	@Test(priority=2,dependsOnMethods="main2")
	public void main3() {
		Reporter.log("main3",true);
	}

}
