package com.tests;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.FloatingMenuService;
import com.utils.Constants;
public class FloatingMenus extends TestTemplate{
	FloatingMenuService  floatingMenuService;

	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser,String brandName, ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		floatingMenuService = new  FloatingMenuService(driver);
		floatingMenuService.setBrandName(brandName);
		floatingMenuService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_FLOATING_MENU,
				Constants.CONFIGURATION_SHEET_FLOATING_MENU,
				FloatingMenuService.class,floatingMenuService);
		floatingMenuService.getByLocators(Constants.CONFIGURATION_FILE_PATH_FLOATING_MENU,
				Constants.BYLOCATORS_SHEET_FLOATING_MENU,
				FloatingMenuService.class,floatingMenuService);
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	@Test(priority = 1)
	public void verifyBuildAndPrice()throws Throwable {
		responseFromPage = floatingMenuService.checkForApplicableBrands("145");
		skip();
		responseFromPage=floatingMenuService.verifyBuildAndPrice();
		log();
	}
	@Test(priority = 2)
	public void verifyGenericPopUp()throws Throwable {
		checkAndSkip();
		responseFromPage=floatingMenuService.verifyGenericPopUp();
		log();
	}
	@Test(priority = 3)
	public void verifySpecialOffers()throws Throwable {
		checkAndSkip();
		responseFromPage=floatingMenuService.verifySpecialOffers();
		log();
	}
	@Test(priority = 4)
	public void verifyDownloadBrochure()throws Throwable {
		checkAndSkip();
		responseFromPage=floatingMenuService.verifyDownloadBrochure();
		log();
	}
	@Test(priority = 5)
	public void verifyCompareSpecsLink()throws Throwable {
		checkAndSkip();
		responseFromPage=floatingMenuService.verifyCompareSpecsLink();
		log();
	}
	@Test(priority = 6)
	public void verifyChatWithUs()throws Throwable {
		checkAndSkip();
		responseFromPage=floatingMenuService.verifyChatWithUs();
		log();
	}
	@Test(priority = 7)
	public void verifyFindAndOrderParts()throws Throwable {
		checkAndSkip();
		responseFromPage=floatingMenuService.verifyfindAndOrderParts();
		log();
	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}	
}
