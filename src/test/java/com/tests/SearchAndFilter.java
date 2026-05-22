package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.SearchFilterService;
import com.utils.Constants;

public class SearchAndFilter extends TestTemplate {
	SearchFilterService searchFilterService;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		searchFilterService = new SearchFilterService(driver);
		searchFilterService.setBrandName(brandName);
		searchFilterService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_SEARCH_AND_FILTER,
				Constants.CONFIGURATION_SHEET_SEARCH_AND_FILTER, SearchFilterService.class, searchFilterService);
		searchFilterService.getByLocators(Constants.CONFIGURATION_FILE_PATH_SEARCH_AND_FILTER,
				Constants.BYLOCATORS_SHEET_SEARCH_AND_FILTER, SearchFilterService.class, searchFilterService);
		searchFilterService.initializeLocalVariables();
	}

	@BeforeMethod
	public void refreshLog() {
		log = "";
	}

	@Parameters({ "brandName" })
	@Test(priority = 1)
	public void verifySearchBar() throws Throwable {
		responseFromPage =  searchFilterService.checkForApplicableBrands("12345");
		skip();
		responseFromPage = searchFilterService.navigateToFrontEnd();
		log();
		responseFromPage=searchFilterService.acceptPopup();
		log();
		responseFromPage=searchFilterService.verifyCharAutoSuggestion();
		log();
		
	}
	@Test(priority = 2)
	public void verifyLineListing() throws Throwable {
		checkAndSkip();
		responseFromPage = searchFilterService.verifySearchForLineListing();
		log();

	}
	@Test(priority = 3)
	public void verifyPresenceOfPagination() throws Throwable {
		checkAndSkip();
		responseFromPage = searchFilterService.verifyNewKeyword();
		log();
		responseFromPage = searchFilterService.verifyPaginationPrsence();
		log();
		responseFromPage=searchFilterService.verifyRightArrowOfPagination();
		log();
		responseFromPage=searchFilterService.verifyLeftArrowOfPagination();
		log();
	}
	@Test(priority = 4)
	public void verifyResetFilterAndAbsencePagination() throws Throwable {
		checkAndSkip();
		responseFromPage = searchFilterService.verifyFilter();
		log();
		responseFromPage = searchFilterService.verifyAbsenceOfPagination();
		log();
		responseFromPage=searchFilterService.verifyResetFunctionality();
		log();
	}
	@Test(priority = 5)
	public void verifyOtherContentFilter() throws Throwable {
		checkAndSkip();
		responseFromPage = searchFilterService.verifyFilterForOtherContent();
		log();
	}	
	@Test(priority = 6)
	public void verifySearchForEditorialPage() throws Throwable {
		checkAndSkip();
		responseFromPage = searchFilterService.verifyEditorialPageSearch();
		log();
	}	
	@Test(priority = 7)
	public void verifySearchForSeries() throws Throwable {
		checkAndSkip();
		responseFromPage = searchFilterService.verifySeriesSearch();
		log();
	}
	@Test(priority = 8)
	public void verifySearchForModel() throws Throwable {
		checkAndSkip();
		responseFromPage = searchFilterService.verifyModelSearch();
		log();
	}
	@Test(priority = 9)
	public void verifySearchForNoMatchFound() throws Throwable {
		checkAndSkip();
		responseFromPage = searchFilterService.verifyNoMatchFunctionality();
		log();
	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}
}
