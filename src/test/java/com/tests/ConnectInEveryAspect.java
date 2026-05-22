package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.ConnectInEveryAspectService;
import com.utils.Constants;

public class ConnectInEveryAspect extends TestTemplate {
	ConnectInEveryAspectService connectInEveryAspectService;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		connectInEveryAspectService = new ConnectInEveryAspectService(driver);
		connectInEveryAspectService.setBrandName(brandName);
		connectInEveryAspectService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_CONNECT_INEVERY_ASPECT,
				Constants.CONFIGURATION_SHEET_CONNECT_INEVERY_ASPECT, ConnectInEveryAspectService.class, connectInEveryAspectService);
		connectInEveryAspectService.getByLocators(Constants.CONFIGURATION_FILE_PATH_CONNECT_INEVERY_ASPECT,
				Constants.BYLOCATORS_SHEET_CONNECT_INEVERY_ASPECT, ConnectInEveryAspectService.class, connectInEveryAspectService);

	}

	@BeforeMethod
	public void refreshLog() {
		log = "";
	}

	@Test(priority = 1)
	public void navigateToFrontEnd() throws Throwable {
		responseFromPage = connectInEveryAspectService.checkForApplicableBrands("3");
		skip();
		responseFromPage = connectInEveryAspectService.navigateToFrontendApplication();
		log();
	}

	@Test(priority = 2)
	public void verifyComponent() throws Throwable {
		checkAndSkip();
		responseFromPage = connectInEveryAspectService.verifySlides();
		log();
	}

	@Test(priority = 3)
	public void verifyComponentOfRightArrow() throws Throwable {
		checkAndSkip();
		responseFromPage = connectInEveryAspectService.verifyRightArrowData();
		log();

	}

	@Test(priority = 4)
	public void verifyComponentOfLeftArrow() throws Throwable {
		checkAndSkip();
		responseFromPage = connectInEveryAspectService.verifyLeftArrowData();
		log();
	}
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}

}
