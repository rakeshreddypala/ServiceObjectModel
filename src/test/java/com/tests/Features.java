package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.FeaturesService;
import com.utils.Constants;

public class Features extends TestTemplate {
	FeaturesService featuresService;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		featuresService = new FeaturesService(driver);
		featuresService.setBrandName(brandName);
		featuresService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_FEATURES,
				Constants.CONFIGURATION_SHEET_FEATURES,
				FeaturesService.class,featuresService);
		featuresService.getByLocators(Constants.CONFIGURATION_FILE_PATH_FEATURES,
				Constants.BYLOCATORS_SHEET_FEATURES,
				FeaturesService.class,featuresService);
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}

	@Test(priority = 1,enabled=true)
	public void verifyFeaturesComponent()throws Throwable {
		responseFromPage=featuresService.checkForApplicableBrands("12345");
		skip();
		responseFromPage=featuresService.navigateToApplication();
		log();
		responseFromPage=featuresService.navigateToFeatureSection();
		log();
	}
	@Test(priority = 2,enabled=true)
	public void verifyOptionsunderFeaturesComponent()throws Throwable {
		checkAndSkip();
		responseFromPage=featuresService.verifyOptions();
		log();
		responseFromPage=featuresService.verifyOptionsNavigaion();
		log();
		responseFromPage=featuresService.verifyScrollToBottomAndTop();
		log();
		
	}
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}
}
