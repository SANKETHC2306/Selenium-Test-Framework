package com.orangehrm.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.LoggerManager;

public class BaseClass {

	protected static Properties prop; // protected bcz this can used inside the same package and
								// this can be used inside other class by using this class name
								// in child classes.
//	protected static WebDriver driver;
//	private static ActionDriver actionDriver;
	
	//For creating thread local
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>(); 
	private static ThreadLocal<ActionDriver> actionDriver = new ThreadLocal<>(); 

	
	
	public static final Logger logger = LoggerManager.getLogger(BaseClass.class);

	@BeforeSuite
	public void loadConfig() throws IOException {
		// Load configuration files
		prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir") +"/src/main/resources/config.properties");
		prop.load(fis);
		logger.info("Config.properties file loaded");
		
		//Start  the extent report
		//ExtentManager.getReporter();  --- this has been implemented in test listener
	}

	@BeforeMethod
	public void setup() throws IOException {
		System.out.println("Setting up WebDriver for:" + this.getClass().getSimpleName());
		launchBrowser();
		configureBrowser();
		staticWait(2);
		logger.info("WebDriver Initialized and Browser Maximized");
		logger.trace("This is Trace Message");
		logger.error("This is Error Message");
		logger.debug("This is debug message");
		logger.fatal("This is fatal message");
		logger.warn("This is warn  message");

		
		/*//Initialize the actionDriver object once
		if(actionDriver==null) {
		actionDriver=	new ActionDriver(driver);
		logger.info("ActionDriver instance is created. " + Thread.currentThread().getId());
		}*/
		
		
		//Initialize actionDriver for the current thread
		actionDriver.set(new ActionDriver(getDriver()));
		logger.info("ActionDriver initialized for thread. " +Thread.currentThread().getId());
	}

	// Initialize the WebDriver based on browser defined in config.properties file
	private synchronized void  launchBrowser() {

		String browser = prop.getProperty("browser");
		
		if (browser.equalsIgnoreCase("Chrome")) {
			
			//Create ChromeOptions
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--headless=new");  //Run chrome in headless mode
			options.addArguments("--disable-gpu"); //Disable GPU for headless mode
			options.addArguments("--window-size=1920,1080"); 
			options.addArguments("--disable-notifications"); //Disable broswer notifications
			options.addArguments("--no-sandbox"); //Required for some CI environments
			options.addArguments("--disable-dev-shm-usage"); //Resolve issues in resources
			
			//driver = new ChromeDriver();
			driver.set(new ChromeDriver(options));           //New changes as per thread
			ExtentManager.registerDriver(getDriver());
		} else if (browser.equalsIgnoreCase("firefox")) {
			
			//Create FirefoxOptions
			FirefoxOptions options = new FirefoxOptions();
			options.addArguments("--headless");  //Run chrome in headless mode
			options.addArguments("--disable-gpu"); //Disable GPU for headless mode
			options.addArguments("--window=1920"); // Set browser width
			options.addArguments("--height=1080"); // Set browser height
			options.addArguments("--disable-notifications"); //Disable broswer notifications
			options.addArguments("--no-sandbox"); //Required for some CI environments
			options.addArguments("--disable-dev-shm-usage"); //Resolve issues in resources
			
			//driver = new FirefoxDriver();
			driver.set(new FirefoxDriver(options));            //New changes as per thread
			ExtentManager.registerDriver(getDriver());
		} else if (browser.equalsIgnoreCase("edge")) {
			
			//Create EdgeOptions
			EdgeOptions options = new EdgeOptions();
			options.addArguments("--headless");  //Run chrome in headless mode
			options.addArguments("--disable-gpu"); //Disable GPU for headless mode
			options.addArguments("--window-size=1920,1080"); // Set window size
			options.addArguments("--disable-notifications"); //Disable broswer notifications
			options.addArguments("--no-sandbox"); //Required for some CI environments
			options.addArguments("--disable-dev-shm-usage"); //Resolve issues in resources
			
			
			//driver = new EdgeDriver();
			driver.set(new EdgeDriver(options));				 //New changes as per thread
			ExtentManager.registerDriver(getDriver());
			
		} else {
			throw new IllegalArgumentException("Browser not supported:" + browser);
		}

	}

	// Configure browser settings such as implicit wait maximize the browser and
	// navigate to url
	private void configureBrowser() {
		// Implicit wait
		int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

		// Maximize the browser
		getDriver().manage().window().maximize();

		// Navigate to URL
		try {
			getDriver().get(prop.getProperty("url"));
		} catch (Exception e) {
			System.out.println("Failed to navigate to the URL:" + e.getMessage());
		}
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			try {
				getDriver().quit();
			} catch (Exception e) {
				System.out.println("Unable to quit the driver:" + e.getMessage());
			}
		}
		System.out.println("WebDriver instance is closed");
		driver.remove();
		actionDriver.remove();
//		driver = null;
//		actionDriver = null;
		//ExtentManager.endTest();  --- this has been implemented in test listener
	}
	/*
	//Getter method for prop
	public static Properties getProp() {
		return prop;
	}
	
	//Driver getter method
	public WebDriver getDriver() {
		return driver;
	}*/
	
	//Getter method  for WebDriver 
	public static  WebDriver getDriver() {
		if(driver.get()==null) {
			System.out.println("WebDriver is not initialized");
			throw new IllegalStateException("WebDriver is not initialized");
		}
		return driver.get();
	}
	
	//Getter method  for ActionDriver 
	public static  ActionDriver getActionDriver() {
		if(actionDriver.get()==null) {
			System.out.println("ActionDriver is not initialized");
			throw new IllegalStateException("WebDriver is not initialized");
		}
		return actionDriver.get();
	}
	
	//Getter method for prop
		public static Properties getProp() {
			return prop;
		}
		
		
	//Driver setter method
	public void setDriver(ThreadLocal<WebDriver> driver) {
		this.driver = driver;  
	}
	
	//Static wait for pause
	public void staticWait(int seconds) {
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
	}

}
