package com.tests;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.NewsBlogService;
import com.utils.Constants;
public class NewsBlog extends TestTemplate{
	NewsBlogService  newsBlogService;

	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser,String brandName, ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		newsBlogService = new  NewsBlogService(driver);
		newsBlogService.setBrandName(brandName);
		newsBlogService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_NEWS_BLOG,
				Constants.CONFIGURATION_SHEET_NEWS_BLOG,
				NewsBlogService.class,newsBlogService);
		newsBlogService.getByLocators(Constants.CONFIGURATION_FILE_PATH_NEWS_BLOG,
				Constants.BYLOCATORS_SHEET_PRODUCT_NEWS_BLOG,
				NewsBlogService.class,newsBlogService);
		newsBlogService.initializeLocalVariables();
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	@Test(priority = 1)
	public void navigateToSitecore()throws Throwable {
		responseFromPage = newsBlogService.checkForApplicableBrands("1234");
		skip();
		responseFromPage =  newsBlogService.enableBackend();
		failAndSkip();
		responseFromPage =  newsBlogService.reachAutomationSite();
		log();
		responseFromPage =  newsBlogService.addNewsBlog();
		log();
	}
	@Test(priority = 2)
	public void navigateToFrontEnd()throws Throwable {
		checkAndSkip();
		responseFromPage = newsBlogService.checkForApplicableBrands("1234");
		skip();
		responseFromPage =  newsBlogService.navigateToFrontEnd();
		log();
		responseFromPage =  newsBlogService.verifyTitlePage(newsBlogService.verifyPageTitle);
		log();
		responseFromPage =  newsBlogService.verifyNewsBlogComponent("News Blog");
		log();
	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(NewsBlogService.class,newsBlogService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}	
}
