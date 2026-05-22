package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.SiteswitchService;
import com.utils.Constants;

public class SiteSwitch extends TestTemplate {
	SiteswitchService siteswitchService;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		siteswitchService = new SiteswitchService(driver);
		siteswitchService.setBrandName(brandName);
		siteswitchService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_SITE_SWITCH,
										   Constants.CONFIGURATION_SHEET_SITE_SWITCH,
										   SiteswitchService.class,siteswitchService);
		siteswitchService.getByLocators(Constants.CONFIGURATION_FILE_PATH_SITE_SWITCH,
										Constants.BYLOCATORS_SHEET_SITE_SWITCH,
										SiteswitchService.class,siteswitchService);
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}

	@Test(priority = 1)
	public void switchtoAgriculture()throws Throwable {
		responseFromPage = siteswitchService.checkForApplicableBrands("3");
		skip();
		responseFromPage=siteswitchService.navigateToApps(siteswitchService.siteSwitchUrl);
		log();
		responseFromPage=siteswitchService.switchtoAgriculture();
		log();
		responseFromPage=siteswitchService.verifyAgriculturePagetitle();
		log();
		}

	@Test(priority = 2)
	public void verifyAgriculturePageUrl()throws Throwable {
		checkAndSkip();
		responseFromPage=siteswitchService.navigateToApps(siteswitchService.siteSwitchUrl);
		log();
		responseFromPage=siteswitchService.switchtoAgriculture();
		log();
		responseFromPage=siteswitchService.verifyAgriculturePageUrl();
		log();
		}
	
	@Test(priority = 3)
	public void verifyAgricultureColourTheme()throws Throwable {
		checkAndSkip();
		responseFromPage=siteswitchService.navigateToApps(siteswitchService.siteSwitchUrl);
		log();
		responseFromPage=siteswitchService.switchtoAgriculture();
		log();
		responseFromPage=siteswitchService.verifyAgricultureColourTheme();
		log();
		}
	
	
	@Test(priority = 4)
	public void switchToSpecialforces()throws Throwable {
		checkAndSkip();
		responseFromPage=siteswitchService.navigateToApps(siteswitchService.siteSwitchUrl);
		log();
		responseFromPage=siteswitchService.switchtoSpecialForces();
		log();
		responseFromPage=siteswitchService.verifySpecialForcesPagetitle();
		log();
	}	
	
	@Test(priority = 5)
	public void verifySpecialForcesPageUrl()throws Throwable {
		checkAndSkip();
		responseFromPage=siteswitchService.navigateToApps(siteswitchService.siteSwitchUrl);
		log();
		responseFromPage=siteswitchService.switchtoSpecialForces();
		log();
		responseFromPage=siteswitchService.verifySpecialForcesPageUrl();
		log();
	}	
	
	@Test(priority = 6)
	public void verifySpecialForcesColorTheme()throws Throwable {
		checkAndSkip();
		responseFromPage=siteswitchService.navigateToApps(siteswitchService.siteSwitchUrl);
		log();
		responseFromPage=siteswitchService.switchtoSpecialForces();
		log();
		responseFromPage=siteswitchService.verifySpecialForcesColorTheme();
		log();
	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}	
}