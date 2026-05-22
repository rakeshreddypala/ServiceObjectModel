package com.tests;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.MultiStepFormService;
import com.utils.Constants;
public class MultiStepForm extends TestTemplate{
	MultiStepFormService  form;

	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser,String brandName, ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		form = new  MultiStepFormService(driver);
		form.setBrandName(brandName);
		form.getConfiguration(Constants.CONFIGURATION_FILE_PATH_MULTISTEPFORM,
				Constants.CONFIGURATION_SHEET_MULTISTEPFORM,
				MultiStepFormService.class,form);
		form.getByLocators(Constants.CONFIGURATION_FILE_PATH_MULTISTEPFORM,
				Constants.BYLOCATORS_SHEET_MULTISTEPOFORM,
				MultiStepFormService.class,form);
		form.intializeLocalVariables();
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	
	@Test(priority = 1)
	public void navigateToBackEnd()throws Throwable {
		responseFromPage = form.checkForApplicableBrands("24");
		skip();
		responseFromPage = form.enableBackend();
		failAndSkip();
		responseFromPage=form.verifyGDPRPopup();
		log();

	}
	@Test(priority = 2)
	public void navigateToFrontEnd()throws Throwable {
		checkAndSkip();
		responseFromPage=form.verifyMultistepFormSubmission();
		log();

	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(MultiStepFormService.class,form, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}
}
