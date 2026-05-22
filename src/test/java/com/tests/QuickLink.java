package com.tests;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.QuickLinksService;
import com.utils.Constants;
public class QuickLink extends TestTemplate{
	QuickLinksService  quickLinksService;

	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser,String brandName, ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		quickLinksService = new  QuickLinksService(driver);
		quickLinksService.setBrandName(brandName);
		quickLinksService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_SMALL_QUICK_LINKS,
				Constants.CONFIGURATION_SHEET_QUICK_LINKS,
				QuickLinksService.class,quickLinksService);
		quickLinksService.getByLocators(Constants.CONFIGURATION_FILE_PATH_SMALL_QUICK_LINKS,
				Constants.BYLOCATORS_SHEET_PRODUCT_QUICK_LINKS,
				QuickLinksService.class,quickLinksService);
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	
	@Test(priority = 1)
	public void navigateToFrontEnd()throws Throwable {
		responseFromPage = quickLinksService.checkForApplicableBrands("1345");
		skip();
		responseFromPage=quickLinksService.navigateToApps(quickLinksService.verifyfrontEndUrl);
		log();
		responseFromPage=quickLinksService.verifyQuickLinks();
		log();
	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}	
}
