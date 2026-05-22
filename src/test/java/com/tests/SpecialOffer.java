package com.tests;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.SpecialOfferService;
import com.utils.Constants;
public class SpecialOffer extends TestTemplate{
	SpecialOfferService  specialOffer;

	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser,String brandName, ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		specialOffer = new  SpecialOfferService(driver);
		specialOffer.setBrandName(brandName);
		specialOffer.getConfiguration(Constants.CONFIGURATION_FILE_PATH_SPECIAL_OFFER,
				Constants.CONFIGURATION_SHEET_SPECIAL_OFFER,
				SpecialOfferService.class,specialOffer);
		specialOffer.getByLocators(Constants.CONFIGURATION_FILE_PATH_SPECIAL_OFFER,
				Constants.BYLOCATORS_SHEET_SPECIAL_OFFER,
				SpecialOfferService.class,specialOffer);
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	
	@Test(priority = 1)
	public void navigateToFrontEnd()throws Throwable {
		responseFromPage = specialOffer.checkForApplicableBrands("12345");
		skip();
		responseFromPage=specialOffer.navigateToApps(specialOffer.verifyfrontEndUrl);
		log();
		responseFromPage=specialOffer.checkOffers();
		log();
		
	}
	
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}
}
