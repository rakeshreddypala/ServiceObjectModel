package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.DownloadBrochureService;
import com.utils.Constants;

public class DownloadBrochure extends TestTemplate {
	DownloadBrochureService downloadBrochure;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		downloadBrochure = new DownloadBrochureService(driver);
		downloadBrochure.setBrandName(brandName);

	
	  downloadBrochure.getConfiguration(Constants.CONFIGURATION_FILE_PATH_DOWNLOAD_BROCHURE,
				  							Constants.CONFIGURATION_SHEET_DOWNLOAD_BROCHURE,
				  							DownloadBrochureService.class,downloadBrochure);
	 downloadBrochure.getByLocators(Constants.CONFIGURATION_FILE_PATH_DOWNLOAD_BROCHURE,
		                                 Constants.BYLOCATORS_SHEET_DOWNLOAD_BROCHURE,
		                                 DownloadBrochureService.class,downloadBrochure);
		 
	}

	@BeforeMethod
	public void refreshLog() {
		log = "";
	}

	@Test(priority = 1)
	public void verifyDownloadBrochureComponent() throws Throwable {
		responseFromPage = downloadBrochure.checkForApplicableBrands("12345");
		skip();
		responseFromPage = downloadBrochure.verifyDownloadBrochure();
		log();
		responseFromPage = downloadBrochure.verifyViewButton();
		log();
		responseFromPage = downloadBrochure.verifyDownloadButton();
		log();
		responseFromPage = downloadBrochure.verifyShareButton();
		log();
		
	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}	
}