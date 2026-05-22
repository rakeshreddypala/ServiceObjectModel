package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.HeroBannerService;
import com.utils.Constants;

public class HeroBanner extends TestTemplate {
	HeroBannerService heroBanner;

	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser, String brandName,ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		heroBanner = new HeroBannerService(driver);
		heroBanner.setBrandName(brandName);
		heroBanner.getConfiguration(Constants.CONFIGURATION_FILE_PATH_HERO_BANNER,
				Constants.CONFIGURATION_SHEET_HERO_BANNER,
				HeroBannerService.class,heroBanner);
		heroBanner.getByLocators(Constants.CONFIGURATION_FILE_PATH_HERO_BANNER,
			 Constants.BYLOCATORS_SHEET_HERO_BANNER,
			 HeroBannerService.class,heroBanner);
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}

	@Test(priority = 1)
	public void verifyComponentOnSeriesListingPage() throws Throwable {
		responseFromPage = heroBanner.checkForApplicableBrands("12345");
		skip();
		responseFromPage = heroBanner.verifyHeroBannerOnSeriesListingPage();
		log();
		responseFromPage = heroBanner.verifyCTAPresentInSeriesListingPage();
		log();
	}
	@Test(priority = 2)
	public void verifyComponentOnSeriesDetailPage()throws Throwable {
		checkAndSkip();
		responseFromPage = heroBanner.verifyHeroBannerOnSeriesDetail();
		log();
		responseFromPage = heroBanner.verifyCTAPresentInSeriesDetailPage();
		log();
	}
 
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}	
}
