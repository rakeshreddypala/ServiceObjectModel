package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.NavigationBarService;
import com.utils.Constants;

public class NavigationBar extends TestTemplate {
	NavigationBarService  navigationBarService; 
		
	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser, String brandName,ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		navigationBarService = new NavigationBarService(driver);
		navigationBarService.setBrandName(brandName);
		navigationBarService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_NAVIGATION_BAR,
				  Constants.CONFIGURATION_SHEET_NAVIGATION_BAR,
				  NavigationBarService.class,navigationBarService);
		navigationBarService.getByLocators(Constants.CONFIGURATION_FILE_PATH_NAVIGATION_BAR,
			      Constants.BYLOCATORS_SHEET_NAVIGATION_BAR,
			      NavigationBarService.class,navigationBarService);
		
		
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	
	@Test(priority = 1)
	public void navigateTonavigationBar()throws Throwable {
		responseFromPage =  navigationBarService.checkForApplicableBrands("12345");
		skip();
		responseFromPage =  navigationBarService.navigateToFrontEnd();
		log();
		} 
	@Test(priority = 2)
	public void verifyNavigationBarDropdown()throws Throwable{
		checkAndSkip();
		responseFromPage =  navigationBarService.verifyDropdownInNavigationBar();
		log();
	}
	@Test(priority = 3)
	public void verifyTabsOnNavigationBar()throws Throwable{
		checkAndSkip();
		responseFromPage =  navigationBarService.verifyTabsPresentOnNavigationBar();
		log();
	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}
}
