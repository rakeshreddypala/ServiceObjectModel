package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.NextStepService;
import com.utils.Constants;

public class NextStep extends TestTemplate {
	NextStepService nextStepService;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		nextStepService = new NextStepService(driver);
		nextStepService.setBrandName(brandName);
		nextStepService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_NEXT_STEP,
				Constants.CONFIGURATION_SHEET_NEXT_STEP, NextStepService.class, nextStepService);
		nextStepService.getByLocators(Constants.CONFIGURATION_FILE_PATH_NEXT_STEP, Constants.BYLOCATORS_SHEET_NEXT_STEP,
				NextStepService.class, nextStepService);
		nextStepService.initializeLocalVariables();

	}

	@BeforeMethod
	public void refreshLog() {
		log = "";
	}

	@Test(priority = 1)
	public void createNextStepBackend() throws Throwable {
		responseFromPage = nextStepService.checkForApplicableBrands("125");
		skip();
		responseFromPage = nextStepService.enableBackend();
		failAndSkip();
		responseFromPage = nextStepService.createNextStep();
		log();
		responseFromPage = nextStepService.createCard();
		log();
	}

	@Test(priority = 2)
	public void addComponentInExperienceEditor() throws Throwable {
		checkAndSkip();
		responseFromPage = nextStepService.addNextStepsComponent();
		log();

	}

	@Test(priority = 3)
	public void verifyNextStepFrontEnd() throws Throwable {
		checkAndSkip();
		responseFromPage = nextStepService.navigateToFrontendApplication();
		log();
		responseFromPage = nextStepService.verifyTitle(nextStepService.getTitleOfPage(nextStepService.getBrandName()));
		log();
		responseFromPage = nextStepService.verifyValuesInFrontEnd();
		log();
	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(NextStepService.class,nextStepService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}
}
