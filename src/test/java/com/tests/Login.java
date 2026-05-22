package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.LoginService;
import com.utils.Constants;

public class Login extends TestTemplate {;
	LoginService loginService;

	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser, String brandName,ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		loginService=new LoginService(driver);
		loginService.setBrandName(brandName);
		loginService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_LOGIN,
				Constants.CONFIGURATION_SHEET_LOGIN,
				LoginService.class,loginService);
		loginService.getByLocators(Constants.CONFIGURATION_FILE_PATH_LOGIN,
				Constants.BYLOCATORS_SHEET_LOGIN,
				LoginService.class,loginService);
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	@Parameters({"brandName"})
	@Test(priority = 1)
	public void navigateToLoginPage()throws Throwable {
		responseFromPage = loginService.checkForApplicableBrands("24");
		skip();
		responseFromPage =  loginService.navigateToApps(loginService.getUrl(loginService.getBrandName()));
		log();
		responseFromPage =  loginService.verifyTitle(loginService.getTitleOfPage());
		log();
		responseFromPage =  loginService.navigateToLogin();
		log();
	} 
	@Test(priority = 2)
	public void loginWithCredentials()throws Throwable {
		checkAndSkip();
//		responseFromPage =  loginService.refreshPage(loginService.getTitleOfPage());
//		log();
		responseFromPage =  loginService.loginWithCredentials();
		log();
	} 
	@Test(priority = 3)
	public void verifyLoginSuccess()throws Throwable {
		checkAndSkip();
		responseFromPage =  loginService.verifyLogin();
		log();
	} 

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}
}
