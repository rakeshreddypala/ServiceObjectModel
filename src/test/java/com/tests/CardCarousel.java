package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.CardcarouselService;
import com.utils.Constants;

public class CardCarousel extends TestTemplate {
	CardcarouselService  cardcarouselService;
	 	
	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser, String brandName,ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		cardcarouselService = new CardcarouselService(driver);
		cardcarouselService.setBrandName(brandName);
		cardcarouselService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_CARDCAROUSEL,
				  Constants.CONFIGURATION_SHEET_CARDCAROUSEL,
				  CardcarouselService.class,cardcarouselService);
		cardcarouselService.getByLocators(Constants.CONFIGURATION_FILE_PATH_CARDCAROUSEL,
			      Constants.BYLOCATORS_SHEET_CARDCAROUSEL,
			      CardcarouselService.class,cardcarouselService);
		cardcarouselService.initializeLocalVariables();
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	@Test(priority = 1)
	public void  navigatetoBackend()throws Throwable {
		responseFromPage = cardcarouselService.checkForApplicableBrands("12345");
		skip();
		responseFromPage = cardcarouselService.enableBackend();
	    failAndSkip();  
	    responseFromPage = cardcarouselService.createcardCarousel();
        log(); 
		responseFromPage = cardcarouselService.addCardcarouselOnPage();
		log();
		
	} 
	@Test(priority = 2)
	public void verifyCardCarousel()throws Throwable {
		checkAndSkip();
		responseFromPage = cardcarouselService.navigateToFrontEnd();
		log();
		responseFromPage = cardcarouselService.verifyCardcarouselOnFrontEnd();
		log();   
	} 			

	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(CardcarouselService.class,cardcarouselService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}
}
