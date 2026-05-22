package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.SeriesListingService;
import com.utils.Constants;

public class SeriesListing extends TestTemplate {
	 SeriesListingService  seriesListingService; 
		
	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser, String brandName,ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		seriesListingService = new SeriesListingService(driver);
		seriesListingService.setBrandName(brandName);
		seriesListingService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_SERIES_LISTING,
				  Constants.CONFIGURATION_SHEET_SERIESLISTING,
				  SeriesListingService.class,seriesListingService);
		seriesListingService.getByLocators(Constants.CONFIGURATION_FILE_PATH_SERIES_LISTING,
			      Constants.BYLOCATORS_SHEET_SERIESLISTING,
			      SeriesListingService.class,seriesListingService);
		
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}

	@Test(priority = 1)
	public void verifySeriesListingTestCases()throws Throwable {
		responseFromPage =  seriesListingService.checkForApplicableBrands("12345");
		skip();
		responseFromPage =  seriesListingService.navigateToFrontEnd();
		log();
		responseFromPage =  seriesListingService.verifySeriesListing();
		log();
		} 
	
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}
}
