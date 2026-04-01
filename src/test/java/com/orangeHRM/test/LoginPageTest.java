package com.orangeHRM.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.DataProviders;
import com.orangehrm.utilities.ExtentManager;

public class LoginPageTest extends BaseClass {  //BaseClass because we can access the drivers
	
	private LoginPage loginPage;
	private HomePage homePage;
	
	@BeforeMethod
	public void setupPages() {
		loginPage = new LoginPage(getDriver());
		homePage = new HomePage(getDriver());
	}
	
	@Test(dataProvider="ValidLoginData", dataProviderClass = DataProviders.class)
	public void verifyValidLoginTest(String username, String password) {
		//ExtentManager.startTest("Valid Login Test");  --- this has been implemented in test listener
		System.out.println("Running testMethod1 on thread: " + Thread.currentThread().getId());
		ExtentManager.logStep("Navigating to login page entering username and password");
		loginPage.login(username, password);
		ExtentManager.logStep("Verifying admin tab is visible or not");
		Assert.assertTrue(homePage.isAdminTabVisible(), "Admin tab should be visible after successfull login");
		ExtentManager.logStep("Validation Successful");
		homePage.LogOut();
		ExtentManager.logStep("Logged out Successfully");
		staticWait(2); // Wait
	}

	@Test(dataProvider="InValidLoginData", dataProviderClass = DataProviders.class)
	public void invalidLoginTest(String username, String password) {
		//ExtentManager.startTest("In-Valid Login Test");  --- this has been implemented in test listener
		System.out.println("Running testMethod2 on thread: " + Thread.currentThread().getId());
		ExtentManager.logStep("Navigating to login page entering username and password");
		loginPage.login(username, password);
		String expectedErrorMessage = "Invalid credentials";
		Assert.assertTrue(loginPage.verifyErrorMessage(expectedErrorMessage),"Test failed Invalid Error message");
		ExtentManager.logStep("Validation Successful");
		ExtentManager.logStep("Logged out Successfully");
		staticWait(2);
	}
}
