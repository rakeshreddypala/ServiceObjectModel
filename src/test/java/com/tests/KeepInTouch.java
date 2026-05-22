package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.KeepInTouchService;
import com.utils.Constants;

public class KeepInTouch extends TestTemplate {
	KeepInTouchService keepInTouchService;

	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser,String brandName, ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		keepInTouchService = new  KeepInTouchService(driver);
		keepInTouchService.setBrandName(brandName);
		keepInTouchService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_KEEP_IN_TOUCH,
											Constants.CONFIGURATION_SHEET_KEEP_IN_TOUCH,
											KeepInTouchService.class,keepInTouchService);
		keepInTouchService.getByLocators(Constants.CONFIGURATION_FILE_PATH_KEEP_IN_TOUCH,
										 Constants.BYLOCATORS_SHEET_KEEP_IN_TOUCH,
										 KeepInTouchService.class,keepInTouchService);
		keepInTouchService.initializeLocalVariables();
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}

	@Test(priority = 1)
	public void navigateToSitecore()throws Throwable {
		responseFromPage =  keepInTouchService.checkForApplicableBrands("15");
		skip();
		responseFromPage =  keepInTouchService.enableBackend();
		failAndSkip();
		responseFromPage =  keepInTouchService.reachAutomationSite();
		log();
		responseFromPage =  keepInTouchService.addKeepInTouch();
		log();
	}
	@Test(priority = 2)
	public void navigateToFrontEnd()throws Throwable {
		checkAndSkip();
		responseFromPage =  keepInTouchService.navigateToFrontEnd();
		log();
		responseFromPage =  keepInTouchService.verifyTitle(keepInTouchService.getTitleOfPage(keepInTouchService.getBrandName()));
		log();
		responseFromPage =  keepInTouchService.verifyKeepInTouchComponent("Keep In Touch",keepInTouchService.getByWithKey("Keep In Touch"));
		log();
	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(KeepInTouchService.class,keepInTouchService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}	
}
