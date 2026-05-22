package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.UserExperienceService;
import com.utils.Constants;

public class UserExperience extends TestTemplate {	
	UserExperienceService userExperience;
 	
	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser, String brandName,ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		userExperience = new UserExperienceService(driver);
		userExperience.setBrandName(brandName);
		
		userExperience.getConfiguration(Constants.CONFIGURATION_FILE_PATH_USER_EXPERIENCE,
										Constants.CONFIGURATION_SHEET_USER_EXPERIENCE,
										UserExperienceService.class,userExperience);
		userExperience.getByLocators(Constants.CONFIGURATION_FILE_PATH_USER_EXPERIENCE,
									 Constants.BYLOCATORS_SHEET_USER_EXPERIENCE,
									 UserExperienceService.class,userExperience);
        userExperience.initializeLocalVariables();
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}

	@Test(priority = 1)
	public void navigateToSitecoreBackend()throws Throwable {
		responseFromPage = userExperience.checkForApplicableBrands("3");
		skip();
		responseFromPage = userExperience.enableBackend();
		failAndSkip();
		responseFromPage = userExperience.addUserExperienceComponent();
		log();
		responseFromPage = userExperience.approveInExperienceEditor();
		log();
		}
	
	@Test(priority = 2)
	public void navigateToFrontend()throws Throwable {
		checkAndSkip();
		responseFromPage = userExperience.navigateToFrontEnd();
		log();
	}

   @Test(priority = 3)
	public void verifyUserExperienceComponentOnFrontend()throws Throwable {
	   checkAndSkip();
	   responseFromPage = userExperience.verifyComponentInFrontend("User Experience");
	   log();
	}
   
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(UserExperienceService.class,userExperience, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	} 
}
