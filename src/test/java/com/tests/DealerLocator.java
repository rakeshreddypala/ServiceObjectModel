package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.DealerLocatorService;
import com.utils.Constants;

public class DealerLocator extends TestTemplate {
	DealerLocatorService  dealerLocatorService;

	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser, String brandName,ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		dealerLocatorService = new DealerLocatorService(driver);
		dealerLocatorService.setBrandName(brandName);
		dealerLocatorService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_DEALER_LOCATOR,
				Constants.CONFIGURATION_SHEET_DEALER_LOCATOR,
				DealerLocatorService.class,dealerLocatorService);
		dealerLocatorService.getByLocators(Constants.CONFIGURATION_FILE_PATH_DEALER_LOCATOR,
				Constants.BYLOCATORS_SHEET_DEALER_LOCATOR,
				DealerLocatorService.class,dealerLocatorService);
		dealerLocatorService.initializeLocalVariables();
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	@Test(priority = 1)
	public void navigateToSitecoreBackend()throws Throwable {
		responseFromPage =  dealerLocatorService.checkForApplicableBrands("12345");
		skip();
		responseFromPage =  dealerLocatorService.enableBackend();
		failAndSkip();
		responseFromPage = dealerLocatorService.reachAutomationSite();
		log();
	}
	@Test(priority = 2)
	public void createDealerLocatorLandingPage()throws Throwable {
		checkAndSkip();
		responseFromPage = dealerLocatorService.createLandingPage();
		log();	
		responseFromPage = dealerLocatorService.dealerLocatorSettings();
		log();
		responseFromPage = dealerLocatorService.savePublishAndCheckIn("Dealer Locator Settings");
		log();
	} 
	@Test(priority = 3)
	public void verifyDealerLocatorPageInFrontend()throws Throwable {
		checkAndSkip();
		responseFromPage = dealerLocatorService.navigateToFrontEnd();
		log();
		responseFromPage = dealerLocatorService.verifyMapZoomInZoomOut("Google Maps");
		log();
		responseFromPage = dealerLocatorService.verifyTitle(dealerLocatorService.getTitleOfPage(dealerLocatorService.getBrandName()));
		log();
		responseFromPage = dealerLocatorService.verifyTitleBreadcrumbBarAndDescription(dealerLocatorService.getBrandName());
		log();
	} 
	@Test(priority = 4)
	public void verifySearchMethodsInFrontend()throws Throwable {
		checkAndSkip();
		responseFromPage = dealerLocatorService.verifySearchMethod(DealerLocatorService.SEARCH_METHOD_SEARCH_BY_COUNTRY);
		log();
		responseFromPage = dealerLocatorService.verifySearchMethod(DealerLocatorService.SEARCH_METHOD_COUNTRY_AND_SEARCH_BY_LOCATION);
		log();
		responseFromPage = dealerLocatorService.verifySearchMethod(DealerLocatorService.SEARCH_METHOD_SEARCH_BY_LOCATION);
		log();
		responseFromPage = dealerLocatorService.verifySearchMethod(DealerLocatorService.SEARCH_METHOD_NO_SEARCH);
		log();
		responseFromPage = dealerLocatorService.verifySearchMethod(DealerLocatorService.SEARCH_METHOD_COUNTRY_AND_REGION);
		log();
	} 
	@Test(priority = 5)
	public void verifyDealerDetails()throws Throwable {
		checkAndSkip();
		responseFromPage = dealerLocatorService.verifyFiltersInURL(dealerLocatorService.getBrandName());
		log();
		responseFromPage = dealerLocatorService.verifyMaxCountAndRadiustest();
		log();
		responseFromPage = dealerLocatorService.verifyDealerDetails(dealerLocatorService.getBrandName());
		log();
		responseFromPage = dealerLocatorService.verifyDealerDetailPage(dealerLocatorService.getBrandName());
		log();
		responseFromPage = dealerLocatorService.verifySocialMediaBarInDealerDetailPage(dealerLocatorService.getBrandName());
		log();	
	} 	
	@Test(priority = 6)
	public void verifyEquipmentFilters()throws Throwable {
		checkAndSkip();
		responseFromPage = dealerLocatorService.verifyEquipmentFilter(dealerLocatorService.getBrandName());
		log();	
		responseFromPage = dealerLocatorService.verifyAppliedFilterAndResetFilter(dealerLocatorService.getBrandName());
		log();	
	} 

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(DealerLocatorService.class,dealerLocatorService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}
}
