package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.SpecCheckService;
import com.utils.Constants;

public class SpecCheck extends TestTemplate {
	SpecCheckService specCheckService;
	 	
	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser, String brandName,ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		specCheckService = new SpecCheckService(driver);
		specCheckService.setBrandName(brandName);
		specCheckService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_SPECCHECK,
				  Constants.CONFIGURATION_SHEET_SPECCHECK,
				  SpecCheckService.class,specCheckService);
		specCheckService.getByLocators(Constants.CONFIGURATION_FILE_PATH_SPECCHECK,
			      Constants.BYLOCATORS_SHEET_SPECCHECK,
			      SpecCheckService.class,specCheckService);
		specCheckService.initializeLocalVariables();
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	
	@Test(priority = 1)
	public void  specCheckTestcases()throws Throwable {
		responseFromPage = specCheckService.checkForApplicableBrands("1245");
		skip();
		responseFromPage = specCheckService.enableBackend();
		failAndSkip();   
		responseFromPage = specCheckService.insertSpecCheckIntoPage();
		log();
		responseFromPage = specCheckService.editSpecCheck();
		log(); 	
		responseFromPage = specCheckService.navigateToFrontEnd();
		log();
		responseFromPage = specCheckService.verifySpecCheckOnFrontEnd();
		log(); 
	}
	
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(SpecCheckService.class,specCheckService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}
}
