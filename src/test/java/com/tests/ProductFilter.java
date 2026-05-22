package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.ProductFilterService;
import com.utils.Constants;

public class ProductFilter extends TestTemplate {
	ProductFilterService  productFilterService;
 		
	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser, String brandName,ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		productFilterService = new ProductFilterService(driver);
		productFilterService.setBrandName(brandName);
		productFilterService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_PRODUCTFILTER,
				  Constants.CONFIGURATION_SHEET_PRODUCTFILTER,
				  ProductFilterService.class,productFilterService);
		productFilterService.getByLocators(Constants.CONFIGURATION_FILE_PATH_PRODUCTFILTER,
			      Constants.BYLOCATORS_SHEET_PRODUCTFILTER,
			      ProductFilterService.class,productFilterService);
		
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}

	@Test(priority = 1)
	public void verifyProductFilterTestCases()throws Throwable {
		responseFromPage =  productFilterService.checkForApplicableBrands("23");
		skip();
		responseFromPage =  productFilterService.navigateToFrontEnd();
		log();
		responseFromPage =  productFilterService.verifyProductFilter();
		log();
		} 

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}
}
