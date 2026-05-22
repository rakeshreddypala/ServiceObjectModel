package com.tests;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.SmallHeroBannerService;
import com.utils.Constants;
public class SmallHeroBanner extends TestTemplate{
	SmallHeroBannerService  smallHeroBannerService;

	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser,String brandName, ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		smallHeroBannerService = new  SmallHeroBannerService(driver);
		smallHeroBannerService.setBrandName(brandName);
		smallHeroBannerService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_SMALL_HERO_BANNER,
				Constants.	CONFIGURATION_SHEET_SMALL_HERO_BANNER,
				SmallHeroBannerService.class,smallHeroBannerService);
		smallHeroBannerService.getByLocators(Constants.CONFIGURATION_FILE_PATH_SMALL_HERO_BANNER,
				Constants.BYLOCATORS_SHEET_PRODUCT_SMALL_HERO_BANNER,
				SmallHeroBannerService.class,smallHeroBannerService);
		smallHeroBannerService.initializeLocalVariables();
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	@Test(priority = 1)
	public void navigateToSitecore()throws Throwable {
		responseFromPage = smallHeroBannerService.checkForApplicableBrands("12345");
		skip();
		responseFromPage =  smallHeroBannerService.enableBackend();
		failAndSkip();
		responseFromPage =  smallHeroBannerService.reachAutomationSite();
		log();
		responseFromPage =  smallHeroBannerService.addNewHeroBanner();
		log();
	}
	@Test(priority = 2)
	public void navigateToFrontEnd()throws Throwable {
		checkAndSkip();
		responseFromPage =  smallHeroBannerService.navigateToFrontEnd();
		log();
		responseFromPage =  smallHeroBannerService.verifyTitlePage(smallHeroBannerService.verifyPageTitle);
		log();
		responseFromPage =  smallHeroBannerService.verifySmallHeroBannerComponent("Small Hero Banner");
		log();
	}
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(SmallHeroBannerService.class,smallHeroBannerService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}
}
