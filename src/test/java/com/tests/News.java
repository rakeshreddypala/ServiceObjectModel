package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.NewsService;
import com.utils.Constants;
import com.utils.ResponseFromPage;

public class News extends TestTemplate {
	NewsService  newsService;
	 	
	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser, String brandName,ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		newsService = new NewsService(driver);
		newsService.setBrandName(brandName);
		newsService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_NEWS,
									 Constants.CONFIGURATION_SHEET_NEWS,
									 NewsService.class,newsService);
		newsService.getByLocators(Constants.CONFIGURATION_FILE_PATH_NEWS,
								  Constants.BYLOCATORS_SHEET_NEWS,
								  NewsService.class,newsService);
		newsService.initializeLocalVariables();
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}

	@Test(priority = 1)
	public void createNewsMainPage()throws Throwable {
		responseFromPage = newsService.checkForApplicableBrands("12345");
		skip();
		responseFromPage = newsService.enableBackend();
		failAndSkip();
		responseFromPage = newsService.createNewsMainPage();
		log();
		} 

	@Test(priority = 2)
	public void verifyDetailsInMainPage()throws Throwable {
		responseFromPage = newsService.verifyDetailsOfNewsMainPage();
		log();
	}
	@Test(priority = 3)
	public void createNewsDetailPages()throws Throwable {
		responseFromPage = newsService.createNewsDetailPages();
		log();		
	}
	@Test(priority = 4)
	public void verifyDateOrderOfDetailCards()throws Throwable {
		responseFromPage = newsService.verifyDateOrderOfNewsDetailCards();
		log();
	}
	@Test(priority = 5)
	public void verifyDetailsOfNewsDetailCards()throws Throwable {
		responseFromPage = newsService.verifyDetailsOfNewsDetailCard();
		log();
	}
	@Test(priority = 6)
	public void verifyImageOfNewsDetailCardInNewsMainPage()throws Throwable {
		responseFromPage = newsService.verifyImageOfNewsDetailCardInNewsMainPage();
		log();
	}
	@Test(priority = 7)
	public void verifyVideoOfNewsDetailCardInNewsMainPage()throws Throwable {
		if(Constants.VIDEO_VERIFICAION_ENABLE.equals("yes")) {
			responseFromPage = newsService.verifyVideoOfNewsDetailCardInNewsMainPage();
		}
		else {
			responseFromPage =  new ResponseFromPage(true,"<B>"+"Video play and pause functionality is bypassed for this instance"+"</B>");
		}
		log();
	}
	@Test(priority = 8)
	public void verifyRandomFilterInFrontEnd()throws Throwable {
		responseFromPage = newsService.verifyRandomFilterInFrontEnd();
		log();
	}
	@Test(priority = 9)
	public void verifyResetFilters()throws Throwable {
		responseFromPage = newsService.verifyResetFilters();
		log();
	}
	@Test(priority = 10)
	public void verifyDetailsInNewsDetailPage()throws Throwable {
		responseFromPage = newsService.verifyDetailsInNewsDetailPage();
		log();
	}
	@Test(priority = 11)
	public void verifyImageInNewsDetailPage()throws Throwable {
		responseFromPage = newsService.verifyImageInNewsDetailPage();
		log();
	}
	@Test(priority = 12)
	public void verifyVideoInNewsDetailPage()throws Throwable {
		if(Constants.VIDEO_VERIFICAION_ENABLE.equals("yes")) {
			responseFromPage = newsService.verifyVideoInNewsDetailPage();	
		}
		else {
			responseFromPage =  new ResponseFromPage(true,"<B>"+"Video play and pause functionality is bypassed for this instance"+"</B>");
		}	
		log();
	}
	@Test(priority = 13)
	public void verifyBreadcrumbTitleInNewsDetailPage()throws Throwable {
		responseFromPage = newsService.verifyBreadcrumbTitleInNewsDetailPage();
		log();
	}
	@Test(priority = 14)
	public void verifyLatestNewsList()throws Throwable {
		responseFromPage = newsService.verifyLatestNewsListInNewsDetailPage();
		log();
	}
	@Test(priority = 15)
	public void verifyCategoryFilter()throws Throwable {
		responseFromPage = newsService.verifyCategoryFilter();
		log();
	}
	@Test(priority = 16)
	public void verifyHideFilterInMainPage()throws Throwable {
		responseFromPage = newsService.hideFilter();
		log();
		responseFromPage = newsService.verifyHideFilter();
		log();
		responseFromPage = newsService.unhideAllFilters();
		log();
		responseFromPage = newsService.verifyUnhideAllFilters();
		log();
	}

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(NewsService.class,newsService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}	
}
