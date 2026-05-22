package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.FindDealersService;
import com.utils.Constants;

public class FindDealers extends TestTemplate {
	FindDealersService  findDealersService;

	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser,String brandName, ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		findDealersService = new  FindDealersService(driver);
		findDealersService.setBrandName(brandName);
		findDealersService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_FIND_DEALERS,
											Constants.CONFIGURATION_SHEET_FIND_DEALERS,
											FindDealersService.class,findDealersService);
		findDealersService.getByLocators(Constants.CONFIGURATION_FILE_PATH_FIND_DEALERS,
										 Constants.BYLOCATORS_SHEET_FIND_DEALERS,
										 FindDealersService.class,findDealersService);
		findDealersService.initializeLocalVariables();
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	@Test(priority = 1)
	public void navigateToSitecoreBackend()throws Throwable {
		responseFromPage =  findDealersService.checkForApplicableBrands("1235");
		skip();
		responseFromPage =  findDealersService.enableBackend();
		failAndSkip();
		responseFromPage =  findDealersService.reachAutomationSite();
		log();	
	}
	@Test(priority = 2)
	public void createFindDealersComponent()throws Throwable {
		checkAndSkip();
		responseFromPage =  findDealersService.addFindDealersComponent();
		log();
	}
	@Test(priority = 3)
	public void navigateToFrontEnd()throws Throwable {
		checkAndSkip();
		responseFromPage =  findDealersService.navigateToFrontEnd();
		log();
		responseFromPage =  findDealersService.verifyTitle(findDealersService.getTitleOfPage(findDealersService.getBrandName()));
		log();	
	}	
	@Test(priority = 4)
	public void verifyFindDealersComponentOnFrontend()throws Throwable {
		checkAndSkip();
		responseFromPage =  findDealersService.verifyFindDealersComponent("Find Dealers");
		log();
	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(FindDealersService.class,findDealersService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}	
}
