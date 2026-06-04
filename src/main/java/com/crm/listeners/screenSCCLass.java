 package com.crm.listeners;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.crm.baseClass.BASe;


public class screenSCCLass  implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log("onteststart",true);
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("ontestsuccess",true);
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name=result.getMethod().getMethodName();
		System.out.println("name of the method getting fail:"+name);
		WebDriver driver=BASe.driver;
		Reporter.log("ontestfailur",true);
		TakesScreenshot ts= (TakesScreenshot)driver;
		File  from=ts.getScreenshotAs(OutputType.FILE);
		File to=new File(".\\src\\test\\resources\\Screenshot\\DynamiceName.png");
		try {
			FileHandler.copy(from, to);
			} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			}
		
		
	}

	@Override
	
	public void onTestSkipped(ITestResult result) {
		Reporter.log("ontestskiiped",true);
	
	}

	@Override
	public void onStart(ITestContext context) {
		Reporter.log("ontestart",true);
		
	}
	
		

	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("onfinish",true);
		
		
	}
	

}
