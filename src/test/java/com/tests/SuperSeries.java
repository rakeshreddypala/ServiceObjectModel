package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.SuperSeriesService;
import com.utils.Constants;

public class SuperSeries extends TestTemplate {
	SuperSeriesService superSeriesService;

	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser, String brandName,ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		superSeriesService = new SuperSeriesService(driver);
		superSeriesService.setBrandName(brandName);
		superSeriesService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_SUPER_SERIES,
											Constants.CONFIGURATION_SHEET_SUPER_SERIES,
											SuperSeriesService.class,superSeriesService);
		superSeriesService.getByLocators(Constants.CONFIGURATION_FILE_PATH_SUPER_SERIES,
										 Constants.BYLOCATORS_SHEET_SUPER_SERIES,
										 SuperSeriesService.class,superSeriesService);
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	@Test(priority = 1)
	public void verifySeriesCardsinSuperSeriesPage()throws Throwable {
		responseFromPage = superSeriesService.checkForApplicableBrands("2");
		skip();
		responseFromPage=superSeriesService.navigateToApps(superSeriesService.superSeriesUrl);
		log();
		responseFromPage=superSeriesService.verifySeriesCardsinSuperSeriesPage();
		log();
	}

	@Test(priority = 2)
	public void verifyCardRedirectionToDetailUponClick()throws Throwable {
		checkAndSkip();
		responseFromPage=superSeriesService.navigateToApps(superSeriesService.superSeriesUrl);
		log();
		responseFromPage=superSeriesService.verifyCardRedirectionToDetailUponClick();
		log();
	}
		
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}
}