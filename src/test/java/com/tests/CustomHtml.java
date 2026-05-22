package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.CustomHtmlService;
import com.utils.Constants;

public class CustomHtml extends TestTemplate {
	CustomHtmlService customHtmlService;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		customHtmlService= new CustomHtmlService(driver);
		customHtmlService.setBrandName(brandName);
		customHtmlService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_CUSTOM_HTML,
				Constants.CONFIGURATION_SHEET_CUSTOM_HTML,
				CustomHtmlService.class,customHtmlService);
		customHtmlService.getByLocators(Constants.CONFIGURATION_FILE_PATH_CUSTOM_HTML,
				Constants.BYLOCATORS_SHEET_CUSTOM_HTML,
				CustomHtmlService.class,customHtmlService);
		customHtmlService.initializeLocalVariables();
	}

	@BeforeMethod
	public void refreshLog() {
		log = "";
	}

	@Test(priority = 1)
	public void navigateToSitecoreBackend() throws Throwable {
		responseFromPage = customHtmlService.checkForApplicableBrands("12345");
		skip();
		responseFromPage = customHtmlService.enableBackend();
		failAndSkip();
		responseFromPage=customHtmlService.createCustomComponent();
		log();
		responseFromPage=customHtmlService.insertCustomComponentIntoPage();
		log();
	}
	@Test(priority = 2)
	public void verifyCustomHTMLOnFrontEnd() throws Throwable {
		checkAndSkip();
		responseFromPage=customHtmlService.navigateToFrontEnd();
		log();
		responseFromPage=customHtmlService.verifyDetails();
		log();
	}
	
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(CustomHtmlService.class,customHtmlService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}	
}
