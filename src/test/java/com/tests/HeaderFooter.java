package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.HeaderFooterService;
import com.utils.Constants;

public class HeaderFooter extends TestTemplate {
	HeaderFooterService  headerFooterService;
		
	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser, String brandName,ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		headerFooterService = new HeaderFooterService(driver);
	    headerFooterService.setBrandName(brandName);
	    headerFooterService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_HEADER_FOOTER,
				  Constants.CONFIGURATION_SHEET_HEADER_FOOTER,
				  HeaderFooterService.class,headerFooterService);
	    headerFooterService.getByLocators(Constants.CONFIGURATION_FILE_PATH_HEADER_FOOTER,
			      Constants.BYLOCATORS_SHEET_HEADER_FOOTER,
			      HeaderFooterService.class,headerFooterService);
		
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	
	@Test(priority = 1)
	public void HeaderFooterTestCases()throws Throwable {
		responseFromPage = headerFooterService.checkForApplicableBrands("12345");
		skip();
		responseFromPage = headerFooterService.navigateToFrontEnd();
		log();
		responseFromPage = headerFooterService.verifyHeader();
		log();
		responseFromPage = headerFooterService.verifyFooter();
		log();
		} 

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}
}
