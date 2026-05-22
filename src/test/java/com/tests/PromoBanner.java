package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.PromoBannerService;
import com.utils.Constants;

public class PromoBanner extends TestTemplate {
	PromoBannerService promoBannerService;;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		promoBannerService = new PromoBannerService(driver);
		promoBannerService.setBrandName(brandName);
		
		promoBannerService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_BANNER,
										Constants.CONFIGURATION_SHEET_BANNER,
										PromoBannerService.class,promoBannerService);
		promoBannerService.getByLocators(Constants.CONFIGURATION_FILE_PATH_BANNER,
									 Constants.BYLOCATORS_SHEET_BANNER,
									 PromoBannerService.class,promoBannerService);
		promoBannerService.initializeLocalVariables();
	}

	@BeforeMethod
	public void refreshLog() {
		log = "";
	}

	@Test(priority = 1)
	public void navigateToSitecoreBackend()throws Throwable {
		responseFromPage = promoBannerService.checkForApplicableBrands("34");
		skip();
		responseFromPage = promoBannerService.enableBackend();
		failAndSkip();
		responseFromPage = promoBannerService.createBanner();
		skip();
		responseFromPage = promoBannerService.addBannerComponent();
		log();
		responseFromPage = promoBannerService.approveInExperienceEditor();
		log();
	}
	@Test(priority = 2)
	public void navigateToFrontendAndVerify()throws Throwable {
		checkAndSkip();
		responseFromPage = promoBannerService.navigateToFrontEnd();
		log();
		responseFromPage = promoBannerService.verifyComponentInFrontend();
		log();
	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(PromoBannerService.class,promoBannerService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}
}