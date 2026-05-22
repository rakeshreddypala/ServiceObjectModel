package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.RedirectionFromProductPageService;
import com.utils.Constants;

public class RedirectionFromProductPage extends TestTemplate {
	RedirectionFromProductPageService  redirectionFromProductPageService;

	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser,String brandName, ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		redirectionFromProductPageService = new  RedirectionFromProductPageService(driver);
		redirectionFromProductPageService.setBrandName(brandName);
		redirectionFromProductPageService.getConfiguration(
							Constants.CONFIGURATION_FILE_PATH_REDIRECTION_FROM_PRODUCT_PAGE,
							Constants.CONFIGURATION_SHEET_REDIRECTION_FROM_PRODUCT_PAGE,
							RedirectionFromProductPageService.class,redirectionFromProductPageService);
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}

	@Test(priority = 1)
	public void verify404PageInProductPage()throws Throwable {
		responseFromPage = redirectionFromProductPageService.checkForApplicableBrands("12345");
		skip();
		responseFromPage=redirectionFromProductPageService.navigateToApps(redirectionFromProductPageService.productPageUrl);
		log();
		responseFromPage=redirectionFromProductPageService.verifyTitlePage(redirectionFromProductPageService.productPageTitle);
		log();
		responseFromPage=redirectionFromProductPageService.navigateToApps(redirectionFromProductPageService.productPageUrl404);
		log();
		responseFromPage=redirectionFromProductPageService.verifyTitlePage(redirectionFromProductPageService.productPageTitle404);
		log();
		responseFromPage=redirectionFromProductPageService.browseBackWithoutUrl();
		log();
		responseFromPage=redirectionFromProductPageService.verifyTitlePage(redirectionFromProductPageService.productPageTitle);
		log();
	}
		
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}
}
