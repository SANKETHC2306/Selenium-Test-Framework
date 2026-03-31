package com.orangehrm.pages;

import java.util.Base64;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class LoginPage {

	//here we are taking the previous classes that are created which can be used in the present  class,
	//so we are importing now.
	private ActionDriver actionDriver;
	
	//Define locators using by class
	
	private By userNameField = By.name("username");
	private By passwordField = By.name("password");
	private By loginButton = By.xpath("//button[@type='submit']");
	private By errorMessage = By.xpath("//p[text()='Invalid credentials']");
	
	//Initialize the action driver object by passing webdriver instance
	/*public LoginPage(WebDriver driver) {
		this.actionDriver= new ActionDriver(driver);
	}*/
	
	public LoginPage(WebDriver driver) {
		this.actionDriver = BaseClass.getActionDriver();
	}
	//Method to perform login
	public void login(String username, String password) {
		actionDriver.enterText(userNameField, username);
		actionDriver.enterText(passwordField, password);
		actionDriver.click(loginButton);
	}
	
	//Method to check if error message is displayed
	public boolean isErrorMessageDisplayed() {
		return actionDriver.isDisplayed(errorMessage);
	}
	
	//Method to get the text from error message
	public String getErrorMessageText() {
		return actionDriver.getText(errorMessage);
	}
	
	//verify if error message is correct or not
	public boolean verifyErrorMessage(String expectedError) {
		return actionDriver.compareText(errorMessage, expectedError);
	}
}
