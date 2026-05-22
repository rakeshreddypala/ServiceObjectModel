package com.tests;


import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.RedirectionFromEditorialPageService;
import com.utils.Constants;

public class RedirectionFromEditorialPage extends TestTemplate {
	RedirectionFromEditorialPageService  redirectionFromEditorialPageService;

	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser,String brandName, ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		redirectionFromEditorialPageService = new  RedirectionFromEditorialPageService(driver);
		redirectionFromEditorialPageService.setBrandName(brandName);
		redirectionFromEditorialPageService.getConfiguration(
				Constants.CONFIGURATION_FILE_PATH_REDIRECTION_FROM_EDITORIAL_PAGE,
				Constants.CONFIGURATION_SHEET_REDIRECTION_FROM_EDITORIAL_PAGE,
				RedirectionFromEditorialPageService.class,redirectionFromEditorialPageService);
	
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}

	@Test(priority = 1)
	public void verify404PageInEditorialPage()throws Throwable 
	{	
		responseFromPage = redirectionFromEditorialPageService.checkForApplicableBrands("12345");
		skip();
		responseFromPage=redirectionFromEditorialPageService.navigateToApps(redirectionFromEditorialPageService.editorialPageUrl);
		log();
		responseFromPage=redirectionFromEditorialPageService.verifyTitlePage(redirectionFromEditorialPageService.editorialPageTitle);
		log();
		responseFromPage=redirectionFromEditorialPageService.navigateToApps(redirectionFromEditorialPageService.editorialPageUrl404);
		log();
		responseFromPage=redirectionFromEditorialPageService.verifyTitlePage(redirectionFromEditorialPageService.editorialPageTitle404);
		log();
		responseFromPage=redirectionFromEditorialPageService.browseBackWithoutUrl();
		log();
		responseFromPage=redirectionFromEditorialPageService.verifyTitlePage(redirectionFromEditorialPageService.editorialPageTitle);
		log();		
	}
	
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}
}
