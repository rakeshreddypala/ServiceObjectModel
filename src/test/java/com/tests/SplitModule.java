package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.SplitModuleService;
import com.utils.Constants;
import com.utils.ResponseFromPage;

public class SplitModule extends TestTemplate {
	SplitModuleService splitModuleService;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void initiateAll(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		splitModuleService= new SplitModuleService(driver);		
		splitModuleService.setBrandName(brandName);
		splitModuleService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_SPLIT_MODULE,
											Constants.CONFIGURATION_SHEET_SPLIT_MODULE,
											SplitModuleService.class,splitModuleService);
		splitModuleService.getByLocators(Constants.CONFIGURATION_FILE_PATH_SPLIT_MODULE,
										 Constants.BYLOCATORS_SHEET_SPLIT_MODULE,
										 SplitModuleService.class,splitModuleService);
		splitModuleService.initializeLocalVariables();
	}

	@BeforeMethod
	public void refreshLog() {
		log = "";
	}
	
	@Test(priority = 1)
	public void createSplitModuleBackend() throws Throwable {
		responseFromPage = splitModuleService.checkForApplicableBrands("12345");
		System.out.println("in child "+ responseFromPage.getMessage());
		skip();
		responseFromPage = splitModuleService.enableBackend();
		failAndSkip();
		Thread.sleep(5000);	
		responseFromPage=splitModuleService.createSplitModule();
		log();
		responseFromPage=splitModuleService.insertSplitModuleIntoPage();
		log();
		responseFromPage=splitModuleService.createGenericPopup();
		log();
//		responseFromPage=splitModuleService.addHeroBannerIntoGenericPopup();
//		log();
		responseFromPage=splitModuleService.approveInExperienceEditor();
		log();
	}
	@Test(priority = 2)
	public void verifySplitModuleFrontEnd() throws Throwable {
		checkAndSkip();
		responseFromPage=splitModuleService.navigateToFrontEnd();
		log();
		responseFromPage=splitModuleService.verifyDetails();
		log();
		responseFromPage=splitModuleService.verifyImage();
		log();
		if(Constants.VIDEO_VERIFICAION_ENABLE.equals("yes")) {
			responseFromPage=splitModuleService.verifyVideo();
		}
		else {
			responseFromPage =  new ResponseFromPage(true,"<B>"+"Video play and pause functionality is bypassed for this instance"+"</B>");
		}	
		log();
		responseFromPage=splitModuleService.verifyGenericPopup();
		log();
	}
	
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(SplitModuleService.class,splitModuleService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}
}
