package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.HeroSectionService;
import com.utils.Constants;

public class HeroSection extends TestTemplate {
	HeroSectionService heroSectionService;

	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser, String brandName,ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		heroSectionService = new HeroSectionService(driver);
		heroSectionService.setBrandName(brandName);
		heroSectionService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_HERO_SECTION,
				Constants.CONFIGURATION_SHEET_HERO_SECTION,
				HeroSectionService.class,heroSectionService);
		heroSectionService.getByLocators(Constants.CONFIGURATION_FILE_PATH_HERO_SECTION,
			 Constants.BYLOCATORS_SHEET_HERO_SECTION,
			 HeroSectionService.class,heroSectionService);
      
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}

	@Test(priority = 1)
	public void verifyComponentOnSeriesPage()throws Throwable {
		responseFromPage = heroSectionService.checkForApplicableBrands("12345");
		skip();
		responseFromPage = heroSectionService.verifyHeroSectionInSeriesPage();
    	log();
    	responseFromPage = heroSectionService.verifyImageOrCourselInSeriesPage(heroSectionService.verifySeriesName);
    	log();
    	responseFromPage = heroSectionService.verifyBrouchurePresence(heroSectionService.verifySeriesName);
    	log();
    	responseFromPage = heroSectionService.verifyCTAPresent(heroSectionService.verifySeriesName);
    	log();
	}	
	
	@Test(priority = 2)
	public void verifyComponentOnModelPage()throws Throwable {
		checkAndSkip();
		responseFromPage = heroSectionService.verifyHeroSectionInModelPage();
		log();
	    responseFromPage = heroSectionService.verifyImageOrCourselInModelPage(heroSectionService.verifyModelName);
    	log();
    	responseFromPage = heroSectionService.verifyBrouchurePresenceInModelPage(heroSectionService.verifyModelName);
    	log();
    	responseFromPage = heroSectionService.verifyCTAPresentInModelPage(heroSectionService.verifyModelName);
    	log();
	}
	
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}

}
