package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.CanWeHelpService;
import com.utils.Constants;

public class CanWeHelp extends TestTemplate {
	CanWeHelpService canWeHelpService;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		canWeHelpService = new CanWeHelpService(driver);
		canWeHelpService.setBrandName(brandName);
		canWeHelpService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_CAN_WE_HELP,
				Constants.CONFIGURATION_SHEET_CAN_WE_HELP, CanWeHelpService.class, canWeHelpService);
		canWeHelpService.getByLocators(Constants.CONFIGURATION_FILE_PATH_CAN_WE_HELP,
				Constants.BYLOCATORS_SHEET_CAN_WE_HELP, CanWeHelpService.class, canWeHelpService);
	}

	@BeforeMethod
	public void refreshLog() {
		log = "";
	}

	@Test(priority = 1)
	public void createCanWeHelpBackend() throws Throwable {
		responseFromPage = canWeHelpService.checkForApplicableBrands("3");
		skip();
		responseFromPage = canWeHelpService.enableBackend();
		failAndSkip();
		responseFromPage = canWeHelpService.createDataSourceCanWeHelp();
		log();
		responseFromPage = canWeHelpService.addComponentInExperienceEditor();
		log();
	}


	@Test(priority = 2)
	public void verifyCanWeHelpFrontEnd() throws Throwable {
		checkAndSkip();
		responseFromPage = canWeHelpService.navigateToFrontendApplication(canWeHelpService.getUrl(canWeHelpService.getBrandName()));
		log();
		responseFromPage = canWeHelpService.verifyCanWeHelpComponent("Can We Help");
		log();
//		responseFromPage = canWeHelpService.logOutSitecoreBackend();
//		log();

	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(CanWeHelpService.class,canWeHelpService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}	

}
