package com.orangehrm.listeners;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Base64;

import org.testng.IAnnotationTransformer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.RetryAnalyzer;

public class TestListener implements ITestListener, IAnnotationTransformer {

	
	@Override
	public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
		annotation.setRetryAnalyzer(RetryAnalyzer.class);
	}


	//trigger when the test start
	@Override
	public void onTestStart(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		//Start logging in Extent report
		ExtentManager.startTest(testName);
		ExtentManager.logStep("Test Started:" + testName);
		
	}

	
	//Triggered when a test succeeds
	@Override
	public void onTestSuccess(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Test  Passed Successfully!","Test End:" +testName+"-  Test Passed");
		
	}

	
	//Triggered when a test fails
	@Override
	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		String failureMessage = result.getThrowable().getMessage();
		ExtentManager.logStep(failureMessage);
		ExtentManager.logFailure(BaseClass.getDriver(), "Test Failed!","Test End:" +testName+" - Test Failed");

	}

	
	//Triggered when a test skips
	@Override
	public void onTestSkipped(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		ExtentManager.logSkip("Test skip" + testName);
	}

	
	//Triggered when a suite starts
	@Override
	public void onStart(ITestContext context) {
		//Initialize the extent reports
		ExtentManager.getReporter();
	}

	
	//triggered when the suite ends
	@Override
	public void onFinish(ITestContext context) {
		//Flush the extent report
		ExtentManager.endTest();
	}
	
	

}
