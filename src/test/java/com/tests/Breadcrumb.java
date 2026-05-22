package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.BreadcrumbService;
import com.utils.Constants;
import com.utils.ResponseFromPage;

public class Breadcrumb extends TestTemplate {
	BreadcrumbService breadcrumbService;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(), 1);
		breadcrumbService = new BreadcrumbService(driver);
		breadcrumbService.setBrandName(brandName);
		breadcrumbService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_BREADCRUMB,
				Constants.CONFIGURATION_SHEET_BREADCRUMB, BreadcrumbService.class, breadcrumbService);
		breadcrumbService.getByLocators(Constants.CONFIGURATION_FILE_PATH_BREADCRUMB,
				Constants.BYLOCATORS_SHEET_BREADCRUMB, BreadcrumbService.class, breadcrumbService);
		breadcrumbService.setBrowser(browser);
	}

	@BeforeMethod
	public void refreshLog() {
		log = "";
	}

	@Test(priority = 1)
	public void changeColorInBackend() throws Throwable {
		responseFromPage = breadcrumbService.checkForApplicableBrands("12345");
		skip();
		responseFromPage = breadcrumbService.enableBackend();
		failAndSkip();
		responseFromPage = breadcrumbService.applyColorChanges();
		log();
	}

	@Test(priority = 2)
	public void navigateToFrontend() throws Throwable {
		checkAndSkip();
		responseFromPage = breadcrumbService
				.navigateToFrontendApplication(breadcrumbService.getUrl(breadcrumbService.getBrandName()));
		log();
	}

	@Test(priority = 3)
	public void verifyBreadcrumbInNormalView() throws Throwable {
		checkAndSkip();
		responseFromPage = breadcrumbService.closeWarningMessage();
		log();
		responseFromPage = breadcrumbService.verifyBreadcrumb();
		log();
	}

	@Test(priority = 4)
	public void verifyBreadCrumbInMobileView() throws Throwable {
		checkAndSkip();
		Thread.sleep(2000);
		if (breadcrumbService.getBrowser().contains("firefox")) {
			System.out.println("I am at Firefox");
			responseFromPage = new ResponseFromPage(true, "Mobile View Validation is bypassed for Firefox");
			log();
		} else {
			breadcrumbService.getDimension();
			responseFromPage = breadcrumbService.verifyBreadcrumbInMobileView();
			log();
		}

	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable {
		logOutBackendSafely(BreadcrumbService.class, breadcrumbService,
				context.getName() + "_" + this.getClass().getSimpleName());
		quitBrowserSafely();
	}
}
