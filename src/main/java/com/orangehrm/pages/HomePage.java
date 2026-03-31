package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class HomePage {

	// here we are taking the previous classes that are created which can be used in
	// the present class,
	// so we are importing now.
	private ActionDriver actionDriver;

	// Define locators using by class
	private By adminTab = By.xpath("//span[text()='Admin']");
	private By userIdButton = By.className("oxd-userdropdown-name");
	private By logOutButton = By.xpath("//a[text()='Logout']");
	private By OrangeHRMlogo = By.xpath("//div[@class='oxd-brand-banner']//img");

	// Initialize the action driver object by passing webdriver instance
	/*public HomePage(WebDriver driver) {
		this.actionDriver = new ActionDriver(driver);
	}
*/
	public HomePage(WebDriver driver) {
		this.actionDriver = BaseClass.getActionDriver();
	}
	// Method to verify if admin tab is visible
	public boolean isAdminTabVisible() {
		return actionDriver.isDisplayed(adminTab);
	}

	// Method to verify if orangeHRMlogo is visible
	public boolean verifyOrangeHRMlogo() {
		return actionDriver.isDisplayed(OrangeHRMlogo);
	}

	// Method to Click on logout
	public void LogOut() {
		actionDriver.click(userIdButton);
		actionDriver.click(logOutButton);
	}
}
