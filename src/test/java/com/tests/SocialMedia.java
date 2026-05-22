package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.SocialMediaService;
import com.utils.Constants;

public class SocialMedia extends TestTemplate {
	SocialMediaService socialMediaService;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		socialMediaService= new SocialMediaService(driver);
		socialMediaService.setBrandName(brandName);
		socialMediaService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_SOCIAL_MEDIA,
											Constants.CONFIGURATION_SHEET_SOCIAL_MEDIA,
											SocialMediaService.class,socialMediaService);
		socialMediaService.getByLocators(Constants.CONFIGURATION_FILE_PATH_SOCIAL_MEDIA,
										 Constants.BYLOCATORS_SHEET_SOCIAL_MEDIA,
										 SocialMediaService.class,socialMediaService);
		socialMediaService.initializeLocalVariables();
	}

	@BeforeMethod
	public void refreshLog() {
		log = "";
	}
	
	@Test(priority = 1)
	public void navigateToFrontEnd() throws Throwable {
		responseFromPage = socialMediaService.checkForApplicableBrands("12345");
		skip();
		responseFromPage=socialMediaService.navigateToFrontEnd();
		log();
	}
	@Test(priority = 2)
	public void findAndReachSocialMedia() throws Throwable {
		checkAndSkip();
		responseFromPage=socialMediaService.findAndReachSocialMedia();
		log();		
	}
	@Test(priority = 3)
	public void verifyLinks() throws Throwable {
		checkAndSkip();
		responseFromPage=socialMediaService.verifyLinks();
		log();		
	}
		
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}
}
