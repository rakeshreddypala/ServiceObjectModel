package com.tests;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.testng.SkipException;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.executors.PrepareExecutorFile;
import com.logs.Logger;
import com.services.SampleService;
import com.utils.Constants;
import com.utils.ResponseFromPage;

public class PrepareExecutionFile extends Logger {
	public WebDriver driver;
	 ResponseFromPage responseFromPage;
	 SampleService  sampleService;
	 public String log="";

	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	@Test(priority = 1)
	public void prepareExecutionFile()throws Throwable {
		Constants.updateConfigurations();
		Thread.sleep(2000);
		Constants.initializeLoccalVariables();
		Thread.sleep(2000);
		PrepareExecutorFile.prepareXml();
		Thread.sleep(2000);
	}
	public void log() {
		assertTrue(responseFromPage.isTrue(),responseFromPage.getMessage());
		log = logExtent(log,responseFromPage.getMessage());
	}
	public void skip() {
		if (!responseFromPage.isTrue()) {
			log = logExtent(log,responseFromPage.getMessage());
			throw new SkipException("Skipping tests - "+responseFromPage.getMessage());
		}
		else {
			assertTrue(responseFromPage.isTrue(),responseFromPage.getMessage());
			log = logExtent(log,responseFromPage.getMessage());
		}
	}
}
