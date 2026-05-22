package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.LazyLoadService;
import com.utils.Constants;

public class LazyLoad extends TestTemplate {
	LazyLoadService  lazyLoadService;
		
	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser, String brandName,ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		lazyLoadService = new LazyLoadService(driver);
		lazyLoadService.setBrandName(brandName);
		lazyLoadService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_LAZYLOAD,
				  Constants.CONFIGURATION_SHEET_LAZYLOAD,
				  LazyLoadService.class,lazyLoadService);
		lazyLoadService.getByLocators(Constants.CONFIGURATION_FILE_PATH_LAZYLOAD,
			      Constants.BYLOCATORS_SHEET_LAZYLOAD,
			      LazyLoadService.class,lazyLoadService);
		
		
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	@Parameters({"brandName"})
	@Test(priority = 1)
	public void navigateToFrontEnd()throws Throwable {
		responseFromPage =  lazyLoadService.checkForApplicableBrands("12345");
		skip();
		responseFromPage =  lazyLoadService.navigateToFrontEnd();
		log();		
		} 
	@Test(priority = 2)
	public void verifyLazyload()throws Throwable {
		checkAndSkip();
		responseFromPage =  lazyLoadService.verifylazyLoad();
		log();
		} 
	
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}	
}
