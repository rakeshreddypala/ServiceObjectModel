package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.STechFeatureService;
import com.utils.Constants;

public class STechFeature extends TestTemplate {
	STechFeatureService  sTechFeatureService; 
		
	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser, String brandName,ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		sTechFeatureService = new STechFeatureService(driver);
		sTechFeatureService.setBrandName(brandName);
		sTechFeatureService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_STECHFEATURE,
				  Constants.CONFIGURATION_SHEET_STECHFEATURE,
				  STechFeatureService.class,sTechFeatureService);
		sTechFeatureService.getByLocators(Constants.CONFIGURATION_FILE_PATH_STECHFEATURE,
			      Constants.BYLOCATORS_SHEET_STECHFEATURE,
			      STechFeatureService.class,sTechFeatureService);
		
		
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	@Parameters({"brandName"})
	@Test(priority = 1)
	public void navigateToFrontend()throws Throwable {
		responseFromPage =  sTechFeatureService.checkForApplicableBrands("3");
		skip();
		responseFromPage =  sTechFeatureService.navigateToFrontEnd();
		log();
		
		} 
	@Test(priority = 2)
	public void verifySTechFeature()throws Throwable {
		checkAndSkip();
		responseFromPage =  sTechFeatureService.verifySTechFeature();
		log();
		} 
	
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}
}
