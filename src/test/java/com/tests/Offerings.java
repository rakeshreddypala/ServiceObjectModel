package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.OfferingsService;
import com.utils.Constants;

public class Offerings extends TestTemplate {
	OfferingsService offeringsService;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		offeringsService = new OfferingsService(driver);
		offeringsService.setBrandName(brandName);
		offeringsService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_OFFERINGS,
										   Constants.CONFIGURATION_SHEET_OFFERINGS,
										   OfferingsService.class,offeringsService);
		offeringsService.getByLocators(Constants.CONFIGURATION_FILE_PATH_OFFERINGS,
										Constants.BYLOCATORS_SHEET_OFFERINGS,
										OfferingsService.class,offeringsService);
		offeringsService.initializeLocalVariables();
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}

	@Test(priority = 1,enabled=true)
	public void CreateOfferingsContainer() throws Throwable {
		responseFromPage = offeringsService.checkForApplicableBrands("34");
		skip();
		responseFromPage =  offeringsService.enableBackend();
		failAndSkip();
		responseFromPage = offeringsService.CreateOfferingsContainer();
		log();
		responseFromPage = offeringsService.CreateOfferingsCard();
		log();
		responseFromPage = offeringsService.CreatePageForOfferings();
		log();
		responseFromPage = offeringsService.insertOfferingsModuleIntoPage();
		log();
		responseFromPage = offeringsService.navigateToFrontEnd();
		log();
		responseFromPage = offeringsService.verifyDetails();
		log();
		}

	@Test(priority = 2,enabled=true)
	public void verifyImages() throws Throwable {
		checkAndSkip();
		responseFromPage = offeringsService.checkForApplicableBrands("34");
		skip();
		responseFromPage = offeringsService.verifyImages();
		log();
	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(OfferingsService.class,offeringsService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}
}
