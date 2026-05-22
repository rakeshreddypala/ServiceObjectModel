package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.LoadingIconService;
import com.utils.Constants;

public class LoadingIcon extends TestTemplate {
	LoadingIconService loadingIconService;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		loadingIconService = new LoadingIconService(driver);
		loadingIconService.setBrandName(brandName);
		loadingIconService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_LOADER_ICON,
											Constants.CONFIGURATION_SHEET_LOADER_ICON,
											LoadingIconService.class, loadingIconService);
		loadingIconService.getByLocators(Constants.CONFIGURATION_FILE_PATH_LOADER_ICON,
										 Constants.BYLOCATORS_SHEET_LOADER_ICON,
										 LoadingIconService.class, loadingIconService);
	}

	@BeforeMethod
	public void refreshLog() {
		log = "";
	}

	@Test(priority = 1)
	public void verifyLoadingIconVisibility() throws Throwable {
		responseFromPage = loadingIconService.checkForApplicableBrands("12345");
		skip();
		responseFromPage = loadingIconService.navigateToFrontendApplication();
		log();
		responseFromPage = loadingIconService.verifyTitle(loadingIconService.getTitleOfPage());
		log();
		responseFromPage=loadingIconService.acceptPopup();
		log();
		responseFromPage = loadingIconService.verifyLoadingIconVisible();
		log();

	}

	@Test(priority = 2)
	public void verifyLoadingIconInVisibility() throws Throwable {
		checkAndSkip();
		responseFromPage = loadingIconService.verifyLoadingIconNotVisible();
		log();
	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}
}
