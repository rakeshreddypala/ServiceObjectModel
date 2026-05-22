package com.tests;

import static com.webDriver.GlobalDriverLegacy.selectBrowser;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.logs.Logger;
import com.services.SampleService;
import com.utils.ResponseFromPage;

public class SampleTest extends Logger {
	public WebDriver driver;
	 ResponseFromPage responseFromPage;
	 SampleService  sampleService;
	 public String log="";
	 public boolean isSkip;
	 public String skipMessage;

	 	
	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser,String brandName, ITestContext context)throws Throwable {
		driver = selectBrowser(browser,context.getSuite().getXmlSuite().getParallel().toString(),context.getName());
		//getGlobalDriver().getDriver();
		super.driver = driver;
		 sampleService = new  SampleService(driver);
		 sampleService.setBrandName(brandName);
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	@Test(priority = 1)
	public void navigateToBoxApp()throws Throwable {
//		responseFromPage = sampleService.checkForApplicableBrands("12345");
//		skip();
//		responseFromPage =  sampleService.enableBackend();
//		failAndSkip();
//		responseFromPage =  sampleService.reachAutomationSite();
//		log();
//		PrepareExecutorFile.prepareXml();

		}

	public void log() {
		if(isSkip) {
			skip();
		}
		else {
			assertTrue(responseFromPage.isTrue(), responseFromPage.getMessage());
			log = logExtent(log, responseFromPage.getMessage());			
		}
	}	
	public void skip() {
		if (!responseFromPage.isTrue()||isSkip) {
			if(!isSkip)
				skipMessage = responseFromPage.getMessage();	
			isSkip = true;
			log = logExtent(log, skipMessage);
			throw new SkipException("Skipping tests - " + skipMessage);
		} else {
			assertTrue(responseFromPage.isTrue(), responseFromPage.getMessage());
			log = logExtent(log, responseFromPage.getMessage());
		}
	}
	public void failAndSkip() {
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
}
