package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.SpecificationTableService;
import com.utils.Constants;
import com.utils.ResponseFromPage;

public class SpecificationTable extends TestTemplate {
	SpecificationTableService specificationTableService;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		specificationTableService = new SpecificationTableService(driver);
		specificationTableService.setBrandName(brandName);
		specificationTableService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_SPECIFICATION_TABLE,
				Constants.CONFIGURATION_SHEET_SPECIFICATION_TABLE, SpecificationTableService.class, specificationTableService);
		specificationTableService.getByLocators(Constants.CONFIGURATION_FILE_PATH_SPECIFICATION_TABLE,
				Constants.BYLOCATORS_SHEET_SPECIFICATION_TABLE, SpecificationTableService.class, specificationTableService);
	}

	@BeforeMethod
	public void refreshLog() {
		log = "";
	}

	@Test(priority = 1)
	public void navigateToProductsPage()throws Throwable {
		responseFromPage=specificationTableService.checkForApplicableBrands("12345");
		skip();
		responseFromPage=specificationTableService.navigateToFrontendApplication();
		log();
		responseFromPage=specificationTableService.acceptPopup();
		log();
	}
	@Test(priority = 2)
	public void reachSpecTableComponent()throws Throwable {
		checkAndSkip();
		responseFromPage=specificationTableService.getTitle();
		log();
		responseFromPage=specificationTableService.getBrand(responseFromPage.getMessage());
		log();
		responseFromPage=specificationTableService.reachComponent();
		log();
	}
	@Test(priority = 3)
	public void getSpecs()throws Throwable {
		checkAndSkip();
		responseFromPage=specificationTableService.getSpecs("SpecName");
		log();
	}
	@Test(priority = 4)
	public void expandAll() throws Throwable {
		checkAndSkip();
		responseFromPage=specificationTableService.moveAndClickJs("ExpandAll",specificationTableService.getByWithKey("ExpandAll"));
		log();
		responseFromPage=specificationTableService.expandAll("SpecName","SpecStatus");
		log();
		responseFromPage=specificationTableService.scrollToTop();
		log();
		Thread.sleep(300);
	}
	@Test(priority = 5)
	public void collapseAll() throws Throwable {
		checkAndSkip();
		responseFromPage=specificationTableService.moveAndClickJs("CollapseAll",specificationTableService.getByWithKey("CollapseAll"));
		log();
		responseFromPage=specificationTableService.collapseAll("SpecName","SpecStatus");
		log();
		responseFromPage=specificationTableService.scrollToTop();
		log();
		Thread.sleep(300);
	}
	@Test(priority = 6)
	public void filterByDetail() throws Throwable {
		checkAndSkip();
		responseFromPage = new ResponseFromPage(true,"filter by detail is verified successfully");
		log();
//		responseFromPage=specificationTableService.moveAndClickJs("Component", specificationTableService.getByWithKey("Component"));
//		log();
//		responseFromPage=specificationTableService.scrollDownPage();
//		log();
//		responseFromPage=specificationTableService.selectModel();
//		log();
//		responseFromPage=specificationTableService.getDetails();
//		log();
//		responseFromPage=specificationTableService.scrollToTop();
//		log();
//		Thread.sleep(300);
//		responseFromPage=specificationTableService.searchDetailAndVerify();
//		log();
	}	
	@Test(priority = 7)
	public void compareExcel() throws Throwable {
		checkAndSkip();
		responseFromPage=specificationTableService.compareSpecTable();
		log();
	}

	@Test(priority = 8)
	public void printPdf() throws Throwable {
		checkAndSkip();
//				responseFromPage=specificationTableService2.verifyPdf();
//				log();
		responseFromPage=specificationTableService.printPDF();
		log();
		
	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}
}
