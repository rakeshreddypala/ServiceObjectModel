package com.tests;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.CrmFormService;
import com.utils.Constants;
public class CrmForm extends TestTemplate{
	CrmFormService  form;

	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser,String brandName, ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		form = new  CrmFormService(driver);
		form.setBrandName(brandName);
		form.initializeNetworkTab();
		form.getConfiguration(Constants.CONFIGURATION_FILE_PATH_CRMFORM,
				Constants.CONFIGURATION_SHEET_CRMFORM,
				CrmFormService.class,form);
		form.getByLocators(Constants.CONFIGURATION_FILE_PATH_CRMFORM,
				Constants.BYLOCATORS_SHEET_CRMFORM,
				CrmFormService.class,form);
		form.intializeLocalVariables();
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}

	@Test(priority = 1)
	public void navigateToBackEnd()throws Throwable {
		responseFromPage = form.checkForApplicableBrands("1234");
		skip();
		responseFromPage = form.enableBackend();
		failAndSkip();
		responseFromPage=form.verifyGDPRPopup();
		log();
	}
	@Test(priority = 2)
	public void verifyPositiveCase()throws Throwable {
		checkAndSkip();
		responseFromPage=form.verifyCRMFormSubmission();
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
		logOutBackendSafely(CrmFormService.class,form, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}
}
