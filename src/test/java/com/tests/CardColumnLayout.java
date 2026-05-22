package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.CardColumnLayoutService;
import com.utils.Constants;
import com.utils.ResponseFromPage;

public class CardColumnLayout extends TestTemplate {
	CardColumnLayoutService cardColumnLayoutService;

	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser,String brandName, ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		cardColumnLayoutService = new  CardColumnLayoutService(driver);
		cardColumnLayoutService.setBrandName(brandName);
		cardColumnLayoutService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_CARD_COLUMN_LAYOUT,
				Constants.CONFIGURATION_SHEET_CARD_COLUMN_LAYOUT,
				CardColumnLayoutService.class,cardColumnLayoutService);
		cardColumnLayoutService.getByLocators(Constants.CONFIGURATION_FILE_PATH_CARD_COLUMN_LAYOUT,
				Constants.BYLOCATORS_SHEET_CARD_COLUMN_LAYOUT,
				CardColumnLayoutService.class,cardColumnLayoutService);
		cardColumnLayoutService.intializeLocalVariables();
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}

	@Test(priority = 1)
	public void navigateToSitecore()throws Throwable {
		responseFromPage =  cardColumnLayoutService.checkForApplicableBrands("12345");
		skip();
		responseFromPage =  cardColumnLayoutService.enableBackend();
		failAndSkip();
		responseFromPage =  cardColumnLayoutService.reachAutomationSite();
		log();
		responseFromPage =  cardColumnLayoutService.addCardColumnLayout();
		log();	
	}
	@Test(priority = 2)
	public void navigateToFrontEnd()throws Throwable {
		checkAndSkip();
		responseFromPage =  cardColumnLayoutService.navigateToFrontEnd();
		log();
		responseFromPage =  cardColumnLayoutService.verifyTitle(cardColumnLayoutService.getTitleOfPage(cardColumnLayoutService.getBrandName()));
		log();
		responseFromPage =  cardColumnLayoutService.verifyCardColumnLayoutComponent("Card Column Layout");
		log();
		if(Constants.VIDEO_VERIFICAION_ENABLE.equals("yes")) {
			responseFromPage =  cardColumnLayoutService.videoValidation();
		}
		else {
			responseFromPage =  new ResponseFromPage(true,"<B>"+"Video play and pause functionality is bypassed for this instance"+"</B>");
		}	
		log();
	}
	@Test(priority = 3)
	public void editComponentAndValidate()throws Throwable {
		checkAndSkip();
		responseFromPage =  cardColumnLayoutService.editCardColumnLayout();
		log();
		responseFromPage =  cardColumnLayoutService.navigateToFrontEnd();
		log();
		responseFromPage =  cardColumnLayoutService.verifyComponentChanges();
		log();

	}
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(CardColumnLayoutService.class,cardColumnLayoutService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}
}
