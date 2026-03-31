package com.orangeHRM.test;

import java.io.IOException;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;


public class DummyClass2 extends BaseClass {

	 
	@Test
	public void dummyTest() {
		//ExtentManager.startTest("Start dummy2 Test");   --- this has been implemented in test listener
		String title = getDriver().getTitle();
		ExtentManager.logStep("Verifying the title");
		assert title.equals("OrangeHRM"): "Test Failed - Title is not Matching";
		
		System.out.println("Test Passed - Title is Matching");
		ExtentManager.logStep("Validation Successful");
	}
}
