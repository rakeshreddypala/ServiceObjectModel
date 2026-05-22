package com.tests;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.SkipException;

import com.utils.Constants;
import com.utils.ResponseFromPage;
import com.webDriver.GlobalDriver;

public class TestTemplate {
	public  WebDriver driver;
	public ResponseFromPage responseFromPage;	
	public String log = "";
	public boolean isSkip;
	public String skipMessage;
	
	
	public void getDriver(String browser,String parallelMode,String xmlTestName,int typeOfDriver) throws Exception {
		boolean isDriverAlive = false;
		int noOfAttempts  = 0;
		while(true) {
			try {
				Thread.sleep(2000);
				GlobalDriver Gd = new GlobalDriver(browser, parallelMode, xmlTestName);
				switch(typeOfDriver){
				case 1:
					driver = Gd.getDriver();
					break;
				case 2:
					driver = Gd.getDriverWithDownLoadFolder();
					break;
				}
			} catch (Exception e) {
				System.out.println("exception in initiating "+browser+" for "+xmlTestName);
			}
			Thread.sleep(2000);
			isDriverAlive=isDriverAlive();
			if((isDriverAlive)||noOfAttempts>=3) {
				break;
			}
			else {
				noOfAttempts++;
				System.out.println("attempted "+noOfAttempts+" times for "+browser+" for "+xmlTestName);
			}
		}
		checkAndSkip();
	}

	protected void log() {
		if(isSkip) {
			skip();
		}
		else {
			assertTrue(responseFromPage.isTrue(), responseFromPage.getMessage());
			log = logExtent(log, responseFromPage.getMessage());			
		}
	}	
	protected void skip() {
		if (!responseFromPage.isTrue()||isSkip) {
			if(!isSkip)
				skipMessage = responseFromPage.getMessage();
			System.out.println("in Parent "+skipMessage);
			isSkip = true;
			log = logExtent(log, skipMessage);
			throw new SkipException("Skipping tests - " + skipMessage);
		} else {
			assertTrue(responseFromPage.isTrue(), responseFromPage.getMessage());
			log = logExtent(log, responseFromPage.getMessage());
		}
	}
	protected void failAndSkip() {
		if (!responseFromPage.isTrue()||isSkip) {
			if(!isSkip)
				skipMessage = responseFromPage.getMessage();
			isSkip = true;
			assertTrue(responseFromPage.isTrue(), responseFromPage.getMessage());
			log = logExtent(log, responseFromPage.getMessage());	
		}
		else {
			assertTrue(responseFromPage.isTrue(), responseFromPage.getMessage());
			log = logExtent(log, responseFromPage.getMessage());
		}			
	}
	protected void checkAndSkip() {
		if(!isDriverAlive()) {
			skipMessage = "either the browser is interupted in the previous test case or not initiated properly try to rerun the test case";
			isSkip=true;
		}
		if(isSkip) {
			skip();
		}
	}

	protected String logExtent(String log, String message) {
		System.out.println(message);
		String logMessage = log+"<br />"+message+"<br />";
		return logMessage;
	}
	protected void quitBrowserSafely() {
		if(isDriverAlive()) {
			driver.quit();
		}
		else {
			System.out.println("driver  is  already closed ");
		}
	}
	protected boolean isDriverAlive(){
		boolean isAlive = false;
		try {
			driver.getWindowHandles();
			isAlive=true;
		} catch (Exception e) {
			System.out.println("driver is not alive because of the following error *** "+e.getMessage()+"***");
		}
		return isAlive;
	}
	protected void logOutBackendSafely(Class<?>className,Object obj,String contextName) {
		if(isDriverAlive()) {
			try {
				className.getMethod("logOutSitecoreBackendAtEnd").invoke(obj);
				System.out.println("log out for sitecore is done successfully "+contextName);
			} catch (Exception e) {
				System.out.println("log out for sitecore has an exception "+contextName);
			}
		}
	}
	//Title
	protected boolean verifyPageTitle() {
		boolean isMatch = false;
		try {
			WebDriverWait wait;
			wait = new WebDriverWait(driver, Duration.ofSeconds(Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT));
			String message = "Waiting for title to be  " + "Google"
			+ "will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
			+ " seconds";
			driver.get("https://www.google.com/");
			System.out.println(message);
			isMatch = wait.until(ExpectedConditions.titleIs("Google"));
		} catch (Exception e) {
			System.out.println(e.getMessage());
			System.out.println("title doesnot match");
		}
		System.out.println(isMatch?driver.getTitle():"::wrong title occured:: actual title: "+driver.getTitle()+"expected title: "+"Google");
		return isMatch;
	}
}

