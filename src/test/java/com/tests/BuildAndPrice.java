package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.BuildAndPriceService;
import com.utils.Constants;

public class BuildAndPrice extends TestTemplate {
	BuildAndPriceService buildAndPrice;	

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		buildAndPrice = new BuildAndPriceService(driver);
		buildAndPrice.setBrandName(brandName);
		buildAndPrice.getConfiguration(Constants.CONFIGURATION_FILE_PATH_BUILD_AND_PRICE,
									   Constants.CONFIGURATION_SHEET_BUILD_AND_PRICE,
	                                   BuildAndPriceService.class,buildAndPrice);
		buildAndPrice.getByLocators(Constants.CONFIGURATION_FILE_PATH_BUILD_AND_PRICE,
		                            Constants.BYLOCATORS_SHEET_BUILD_AND_PRICE,
		                            BuildAndPriceService.class,buildAndPrice); 
	}

	@BeforeMethod
	public void refreshLog() {
		log = "";
	}

	@Test(priority = 1)
	public void verifyComponentOnSeriesListingPage() throws Throwable {
		responseFromPage = buildAndPrice.checkForApplicableBrands("1245");
		skip();
		responseFromPage = buildAndPrice.verifyBuildAndPriceInSeriesListingPage();
		log();
	}
	@Test(priority = 2)
	public void verifyComponentOnSeriesDetailPage()throws Throwable {
		checkAndSkip();
		responseFromPage = buildAndPrice.verifyBuildAndPriceInSeriesDetailPageOnHeroBanner();
	    log();
	    responseFromPage = buildAndPrice.verifyBuildAndPriceInSeriesDetailPageOnNavigationBar();
	    log();
	    responseFromPage = buildAndPrice.verifyBuildAndPriceInSeriesDetailPageOnOverViewBar();
	    log();
	}
	
	@Test(priority = 3)
	public void verifyComponentOnModelDetailPage()throws Throwable {
		checkAndSkip();
		responseFromPage = buildAndPrice.verifyBuildAndPriceOnModelDetailPage();
	    log();
	}
	
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}
}