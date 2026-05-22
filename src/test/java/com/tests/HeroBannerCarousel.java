package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.HeroBannerCarouselService;
import com.utils.Constants;

public class HeroBannerCarousel extends TestTemplate {
	HeroBannerCarouselService heroBannerCarousel;
	 	
	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser, String brandName,ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		heroBannerCarousel = new HeroBannerCarouselService(driver);
		heroBannerCarousel.setBrandName(brandName);
		
		heroBannerCarousel.getConfiguration(Constants.CONFIGURATION_FILE_PATH_HERO_BANNER_CAROUSEL,
										Constants.CONFIGURATION_SHEET_HERO_BANNER_CAROUSEL,
										HeroBannerCarouselService.class,heroBannerCarousel);
		heroBannerCarousel.getByLocators(Constants.CONFIGURATION_FILE_PATH_HERO_BANNER_CAROUSEL,
									 Constants.BYLOCATORS_SHEET_HERO_BANNER_CAROUSEL,
									 HeroBannerCarouselService.class,heroBannerCarousel);
		heroBannerCarousel.initializeLocalVariables();
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	@Parameters({"brandName"})
	@Test(priority = 1)
	public void navigateToSitecoreBackend()throws Throwable {
		responseFromPage = heroBannerCarousel.checkForApplicableBrands("12345");
		skip();
		responseFromPage = heroBannerCarousel.enableBackend();
		failAndSkip();
		responseFromPage = heroBannerCarousel.createHeroBanner();
		log();
		responseFromPage = heroBannerCarousel.addHeroBannerComponentInPage();
		log();
		responseFromPage = heroBannerCarousel.approveInExperienceEditor();
		log();
	}
	@Test(priority = 2)
	public void navigateToFrontendAndVerifyComponent()throws Throwable {
		checkAndSkip();
		responseFromPage = heroBannerCarousel.navigateToFrontEnd();
		log();
		responseFromPage = heroBannerCarousel.verifyComponentInFrontend();
		log();
		responseFromPage = heroBannerCarousel.verifyVideoIsPlaying("Video");
		log();
		responseFromPage = heroBannerCarousel.verifyNavigationButton();
		log();
	}
 
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(HeroBannerCarouselService.class,heroBannerCarousel, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}	

}
