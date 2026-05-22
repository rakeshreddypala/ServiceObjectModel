package com.tests;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.MarketoFormService;
import com.utils.Constants;
public class MarketoForm extends TestTemplate{
	MarketoFormService  form;

	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser,String brandName, ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		form = new  MarketoFormService(driver);
		form.setBrandName(brandName);
		form.initializeNetworkTab();
		form.getConfiguration(Constants.CONFIGURATION_FILE_PATH_MARKETOFORM,
				Constants.CONFIGURATION_SHEET_MARKETOFORM,
				MarketoFormService.class,form);
		form.getByLocators(Constants.CONFIGURATION_FILE_PATH_MARKETOFORM,
				Constants.BYLOCATORS_SHEET_MARKETOFORM,
				MarketoFormService.class,form);
		form.intializeLocalVariables();
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	@Test(priority = 1)
	public void navigateToBackEnd()throws Throwable {
		responseFromPage = form.checkForApplicableBrands("1245");
		skip();
		responseFromPage = form.enableBackend();
		failAndSkip();
		responseFromPage=form.verifyGDPRPopup();
		log();
	}
	@Test(priority = 2)
	public void verifyPositiveCase()throws Throwable {
		checkAndSkip();
		responseFromPage=form.verifyMarketoFormSubmission();
		log();
	}
	@Test(priority = 3)
	public void verifyNegativeCaseMissingField()throws Throwable {
		checkAndSkip();
		responseFromPage=form.verifyMandatoryFields();
		log();
	}
	@Test(priority = 4)
	public void verifyNegativeCaseInvalidData()throws Throwable {
		checkAndSkip();
		responseFromPage=form.verifyNegativeFlow();
		log();
	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(MarketoFormService.class,form, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}
}
