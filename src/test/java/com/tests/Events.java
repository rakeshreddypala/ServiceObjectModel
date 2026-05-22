package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.EventsService;
import com.utils.Constants;
import com.utils.ResponseFromPage;

public class Events extends TestTemplate {
	EventsService eventsService;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		eventsService = new EventsService(driver);
		eventsService.setBrandName(brandName);
		eventsService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_EVENTS,
										   Constants.CONFIGURATION_SHEET_EVENTS,
										   EventsService.class,eventsService);
		eventsService.getByLocators(Constants.CONFIGURATION_FILE_PATH_EVENTS,
										Constants.BYLOCATORS_SHEET_EVENTS,
										EventsService.class,eventsService);
		eventsService.initializeLocalVariables();
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}

	@Test(priority = 1,enabled=true)
	public void createEventsComponent()throws Throwable {
		responseFromPage = eventsService.checkForApplicableBrands("23");
		skip();
		responseFromPage = eventsService.enableBackend();
		failAndSkip();
		responseFromPage = eventsService.createEventsFolder();
		log();
		responseFromPage = eventsService.createEventsMainPage();
		log();
		responseFromPage = eventsService.createNormalEventsCard();
		log();
		responseFromPage = eventsService.createFairEventsCard();
		log();
		responseFromPage = eventsService.createLiveEventsCard();
		log();
		}

	@Test(priority = 2,enabled=true)
	public void verifyLiveEventDetails()throws Throwable {
		checkAndSkip();
		responseFromPage = eventsService.navigateToEventPage("Live");
		log();
		responseFromPage = eventsService.verifyLiveEventImage();
		log();
		responseFromPage = eventsService.verifyLiveEventDetailsPage();
		log();
		responseFromPage = eventsService.verifyEventsDictionaryFeature();
		log();
		responseFromPage = eventsService.verifyEventsfolderBreadCrumbHide();
		log();
		}
	
	@Test(priority = 3,enabled=true)
	public void verifyLiveEventvideo()throws Throwable {
		checkAndSkip();
		if(Constants.VIDEO_VERIFICAION_ENABLE.equals("yes")) {
			responseFromPage = eventsService.navigateToEventPage("video");
			log();
			responseFromPage = eventsService.verifyVideoSingle();
			log();
		}
		else {
			responseFromPage =  new ResponseFromPage(true,"<B>"+"Video play and pause functionality is bypassed for this instance"+"</B>");
			log();
		}
		
	}
	@Test(priority = 4,enabled=true)
	public void verifyNormalEventDetails()throws Throwable {
		checkAndSkip();
		responseFromPage = eventsService.navigateToEventPage("Normal");
		log();
		responseFromPage = eventsService.verifyNormalEventHeroImage();
		log();
		responseFromPage = eventsService.verifyNormalEventDetailsPage();
		log();
		}
	
	@Test(priority = 5,enabled=true)
	public void verifysampleFairEventDetails()throws Throwable {
		checkAndSkip();
		responseFromPage = eventsService.navigateToEventPage("Fair");
		log();
		responseFromPage = eventsService.verifyFairEventHeroImage();
		log();
		responseFromPage = eventsService.verifyFairEventDetailsPage();
		log();
		}
	
	@Test(priority = 6,enabled=true)
	public void verifyMainPageDetails()throws Throwable {
		checkAndSkip();
		responseFromPage = eventsService.navigateToEventPage("Main");
		log();
		responseFromPage = eventsService.verifyLatestEventsFilterInMainPage();
		log();
		responseFromPage = eventsService.verifyPastEventsFilterInMainPage();
		log();
		responseFromPage = eventsService.verifyDetaisInMainPage("Normal");
		log();
		responseFromPage = eventsService.verifyDetaisInMainPage("Fair");
		log();
		responseFromPage = eventsService.verifyDetaisInMainPage("Live");
		log();
		responseFromPage = eventsService.verifyCnhiReadmoreButtonClick();
		log();
		responseFromPage = eventsService.verifyPagination();
		log();
		responseFromPage = eventsService.verifyAbsenceOfPagination();
		log();
		responseFromPage = eventsService.verifyShareAddtoAnyToolClick();
		log();
		}
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(EventsService.class,eventsService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}
}