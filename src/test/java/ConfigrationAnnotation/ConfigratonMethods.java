package ConfigrationAnnotation;


import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ConfigratonMethods {
	
	@BeforeSuite
	public void beforesuite() {
		System.out.println("beforesuite");
	}
	@BeforeTest
	public void beforetest() {
		System.out.println("beforetest");
	}
	@BeforeClass
	public void beforeclass() {
		System.out.println("beforeclass");
	}
	@BeforeMethod
	public void beforeMethod() {
		System.out.println("beforemethod");
	}
	
	@Test
	public void main1() {
		System.out.println("main1");
		
	}
	@AfterMethod
	public void Aftermethod() {
		System.out.println("aftermethod");
		
	}
	@AfterClass
	public void afterclass() {
     System.out.println("after class ");
	}
	
	@AfterTest
	public void aftertest() {
		System.out.println("aftertest");
	}
	@AfterSuite
	public void Aftershuite() {
		System.out.println("aftershuite");
	}
}


