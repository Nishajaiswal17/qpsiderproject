package com.crm.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class sample implements ITestListener {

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
		Reporter.log("ontestfailure",true);
	}	

	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log("ontestskipped",true);


	}

	@Override
	public void onStart(ITestContext context) {
		Reporter.log("onstart",true);
	
	}
		

	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("onfinish",true);
		
	}
	

}
