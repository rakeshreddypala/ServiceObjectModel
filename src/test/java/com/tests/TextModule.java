package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.TextModuleService;
import com.utils.Constants;

public class TextModule extends TestTemplate {
	TextModuleService textModuleService;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		textModuleService= new TextModuleService(driver);
		textModuleService.setBrandName(brandName);
		textModuleService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_TEXT_MODULE,
											Constants.CONFIGURATION_SHEET_TEXT_MODULE,
											TextModuleService.class,textModuleService);
		textModuleService.getByLocators(Constants.CONFIGURATION_FILE_PATH_TEXT_MODULE,
										 Constants.BYLOCATORS_SHEET_TEXT_MODULE,
										 TextModuleService.class,textModuleService);
		textModuleService.initializeLocalVariables();
	}

	@BeforeMethod
	public void refreshLog() {
		log = "";
	}
	
	@Test(priority = 1)
	public void createTextModuleBackend() throws Throwable {
		responseFromPage = textModuleService.checkForApplicableBrands("12345");
		skip();
		responseFromPage = textModuleService.enableBackend();
		failAndSkip();
		Thread.sleep(5000);
		responseFromPage=textModuleService.createTextModule();
		log();
		responseFromPage=textModuleService.insertTextModuleIntoPage();
		log();
		Thread.sleep(1000);
		responseFromPage=textModuleService.createGenericPopup();
		log();
//		responseFromPage=textModuleService.addHeroBannerIntoGenericPopup();
//		log();
		responseFromPage=textModuleService.approveInExperienceEditor();
		log();
	}
	@Test(priority = 2)
	public void verifyTextModuleFrontEnd() throws Throwable {
		checkAndSkip();
		responseFromPage=textModuleService.navigateToFrontEnd();
		log();
		responseFromPage=textModuleService.verifyDetails();
		log();
		responseFromPage=textModuleService.verifyImage();
		log();
		responseFromPage=textModuleService.verifyGenericPopup();
		log();
	}
	
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(TextModuleService.class,textModuleService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}
}
