package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.AddToAnyToolService;
import com.utils.Constants;

public class AddToAnyTool extends TestTemplate {
	AddToAnyToolService addToAnyToolService;


	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void initiateAll(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		addToAnyToolService = new AddToAnyToolService(driver);
		addToAnyToolService.setBrandName(brandName);
		addToAnyToolService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_ADDTOANYTOOL,
										   Constants.CONFIGURATION_SHEET_ADDTOANYTOOL,
										   AddToAnyToolService.class,addToAnyToolService);
		addToAnyToolService.getByLocators(Constants.CONFIGURATION_FILE_PATH_ADDTOANYTOOL,
										Constants.BYLOCATORS_SHEET_ADDTOANYTOOL,
										AddToAnyToolService.class,addToAnyToolService);
		addToAnyToolService.initializeLocalVariables();
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}

	@Test(priority = 1,enabled=true)
	public void createBrochuresContainer() throws Throwable {
		responseFromPage = addToAnyToolService.checkForApplicableBrands("1245");
		skip();
		responseFromPage = addToAnyToolService.enableBackend();
		failAndSkip();
		responseFromPage = addToAnyToolService.createBrochuresContainer();
		log();
		responseFromPage = addToAnyToolService.createBrochureCard();
		log();
		responseFromPage = addToAnyToolService.createPageForBrouchers();
		log();
		responseFromPage = addToAnyToolService.insertBrouchersModuleIntoPage();
		log();
		}
	public void verifyBrocureContainer() throws Throwable {
		checkAndSkip();
		responseFromPage = addToAnyToolService.navigateToFrontEnd();
		log();
		responseFromPage = addToAnyToolService.verifyDetails();
		log();
		responseFromPage = addToAnyToolService.verifyDownloadOption();
		log();
		responseFromPage = addToAnyToolService.verifyShareOption();
		log();
	}


	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(AddToAnyToolService.class,addToAnyToolService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}	

}
