package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.GenericPopUpService;
import com.utils.Constants;

public class GenericPopup extends TestTemplate {
	GenericPopUpService genericPopUpService;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		genericPopUpService= new GenericPopUpService(driver);
		genericPopUpService.setBrandName(brandName);
		genericPopUpService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_GENERIC_POPUP,
				Constants.CONFIGURATION_SHEET_GENERIC_POPUP,
				GenericPopUpService.class,genericPopUpService);
		genericPopUpService.getByLocators(Constants.CONFIGURATION_FILE_PATH_GENERIC_POPUP,
				Constants.BYLOCATORS_SHEET_GENERIC_POPUP,
				GenericPopUpService.class,genericPopUpService);
		genericPopUpService.initializeLocalVariables();
	}

	@BeforeMethod
	public void refreshLog() {
		log = "";
	}
	@Test(priority = 1)
	public void loginToSitecore() throws Throwable {
		responseFromPage = genericPopUpService.checkForApplicableBrands("12345");
		skip();
		responseFromPage = genericPopUpService.enableBackend();
		failAndSkip();
	}
	@Test(priority = 2)
	public void addComponentOnPage() throws Throwable {
		checkAndSkip();
		responseFromPage=genericPopUpService.insertComponentIntoPage();
		log();
	}
	@Test(priority = 3)
	public void addGenericPopupIntoComponent() throws Throwable {
		checkAndSkip();
		responseFromPage=genericPopUpService.createGenericPopup();
		log();
		responseFromPage=genericPopUpService.addComponentIntoGenericPopup();
		log();
	}
	@Test(priority = 4)
	public void verifyGenericPopupOnFrontend() throws Throwable {
		checkAndSkip();
		responseFromPage=genericPopUpService.navigateToFrontEnd();
		log();
		responseFromPage=genericPopUpService.verifyGenericPopup();
		log();
	}	
	
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(GenericPopUpService.class,genericPopUpService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	} 
}
