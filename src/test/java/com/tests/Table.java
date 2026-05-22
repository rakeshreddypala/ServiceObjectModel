package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.TableService;
import com.utils.Constants;

public class Table extends TestTemplate {
	TableService tableService;
	
	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		tableService = new TableService(driver);
		tableService.setBrandName(brandName);
		tableService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_TABLE,
				Constants.CONFIGURATION_SHEET_TABLE, TableService.class, tableService);
		tableService.getByLocators(Constants.CONFIGURATION_FILE_PATH_TABLE, Constants.BYLOCATORS_SHEET_TABLE,
				TableService.class, tableService);
		tableService.initializeLocalVariables();
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	@Test(priority = 1)
	public void navigateToSitecoreBackend()throws Throwable {
		responseFromPage = tableService.checkForApplicableBrands("12345");
		skip();
		responseFromPage = tableService.enableBackend();
		failAndSkip();
				
	}
	@Test(priority = 2)
	public void createTablesComponent()throws Throwable {
		checkAndSkip();
		responseFromPage=tableService.createTable();
		log();	
		responseFromPage=tableService.accordianAddContent();
		log();
		responseFromPage=tableService.row2AddContent();
		log();
		responseFromPage=tableService.row3AddContent();
		log();
	}
	@Test(priority = 3)
	public void addComponentInExperienceEditor()throws Throwable {
		checkAndSkip();
		responseFromPage=tableService.addTableComponent();
		log();
		
	}
	@Test(priority = 4)
	public void navigateAndVerifyInFrontEnd() throws Throwable {
		checkAndSkip();
		responseFromPage = tableService.navigateToFrontendApplication();
		log();
		responseFromPage=tableService.verifyTableComponent("Table");
		log();
		responseFromPage=tableService.verifyToolTip();
		log();
	   responseFromPage=tableService.rightArrowsNavigation();
		log();
		responseFromPage=tableService.leftArrowsNavigation();
		log();
		responseFromPage=tableService.compareSpecTable();
		log();

	}
	@Test(priority = 5)
	public void editTableComponentAndValidate() throws Throwable {
		checkAndSkip();
		responseFromPage = tableService.editTableComponent();
		log();
		responseFromPage=tableService.disableExcel();
		log();
		responseFromPage=tableService.navigateToFrontendApplication();
		log();
		responseFromPage=tableService.verifyTableComponentEditsForExpand();
		log();
		responseFromPage=tableService.verifyTableComponentEditsForExcel();
		log();
		responseFromPage=tableService.searchDetailAndVerify();
		log();
		responseFromPage=tableService.printPDF();
		log();
	}
	@Test(priority = 5)
	public void revertTableComponent() throws Exception {
		checkAndSkip();
		responseFromPage=tableService.revertTableComponentEdits();
		log();
		responseFromPage=tableService.enableExcel();
		log();
	}
	
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(TableService.class,tableService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}
}
