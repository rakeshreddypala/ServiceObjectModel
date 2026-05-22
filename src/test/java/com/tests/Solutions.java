package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.SolutionsService;
import com.utils.Constants;

public class Solutions extends TestTemplate {
	SolutionsService solutionsService;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		solutionsService= new SolutionsService(driver);
		solutionsService.setBrandName(brandName);
		solutionsService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_SOLUTIONS,
											Constants.CONFIGURATION_SHEET_SOLUTIONS,
											SolutionsService.class,solutionsService);
		solutionsService.getByLocators(Constants.CONFIGURATION_FILE_PATH_SOLUTIONS,
										 Constants.BYLOCATORS_SHEET_SOLUTIONS,
										 SolutionsService.class,solutionsService);
		solutionsService.initializeLocalVariables();
	}

	@BeforeMethod
	public void refreshLog() {
		log = "";
	}
	
	@Test(priority = 1)
	public void navigateToFrontEnd() throws Throwable {
		responseFromPage = solutionsService.checkForApplicableBrands("15");
		skip();
		responseFromPage=solutionsService.navigateToFrontEnd();
		log();
	}
	@Test(priority = 2)
	public void findAndReachSolutions() throws Throwable {
		checkAndSkip();
		responseFromPage=solutionsService.verifySolutionsSection();
		log();		
	}
	@Test(priority = 3)
	public void verifyCards() throws Throwable {
		checkAndSkip();
		responseFromPage=solutionsService.verifySolutionsCards();
		log();		
	}
	@Test(priority = 4)
	public void verifyLinks() throws Throwable {
		checkAndSkip();
		responseFromPage=solutionsService.verifSolutionsyLinks();
		log();		
	}
	
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}
}
