package com.orangeHRM.test;

import java.io.IOException;

import org.testng.SkipException;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.RetryAnalyzer;


public class DummyClass extends BaseClass {

	 
	@Test
	public void dummyTest() {
		//ExtentManager.startTest("Start dummy1 Test");  --- this has been implemented in test listener
		String title = getDriver().getTitle();
		ExtentManager.logStep("Verifying the title");
		assert title.equals("OrangeHRM"): "Test Failed - Title is not Matching";
		
		System.out.println("Test Passed - Title is Matching");
		//ExtentManager.logSkip("This case is skipped");
		 //to skip the test, uncomment below line
		//throw new SkipException("Skippig the test as part of testing");
	}
}
