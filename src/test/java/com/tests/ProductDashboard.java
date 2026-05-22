package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.ProductDashbordService;
import com.utils.Constants;

public class ProductDashboard extends TestTemplate {
	ProductDashbordService  productDashbordService;

	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser,String brandName, ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		productDashbordService= new  ProductDashbordService(driver);
		productDashbordService.setBrandName(brandName);
		productDashbordService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_PRODUCT_DASHBOARD,
												Constants.CONFIGURATION_SHEET_PRODUCT_DASHBOARD,
												ProductDashbordService.class,productDashbordService);
		productDashbordService.getByLocators(Constants.CONFIGURATION_FILE_PATH_PRODUCT_DASHBOARD,
											 Constants.BYLOCATORS_SHEET_PRODUCT_DASHBOARD,
											 ProductDashbordService.class,productDashbordService);
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	@Test(priority = 1)
	public void verifyListOfLinesIsPresent()throws Throwable {   
	responseFromPage = productDashbordService.checkForApplicableBrands("13");
	skip();
	responseFromPage=productDashbordService.verifyListOfLinesPresent();
	log();
	}
	@Test(priority = 2)
	public void verifyListOfSeriesCardIsPresent()throws Throwable { 
	checkAndSkip();
	responseFromPage=productDashbordService.verifyListOfSeriesCardPresent();
	log();
	}
	@Test(priority = 3)
	public void verifySeriesDetailPageIsPresent()throws Throwable {
	checkAndSkip();
	responseFromPage=productDashbordService.verifySeriesDetailPagesPresent();
	log();
	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}
}
