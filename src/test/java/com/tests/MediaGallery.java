package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.MediaGalleryService;
import com.utils.Constants;
import com.utils.ResponseFromPage;

public class MediaGallery extends TestTemplate {
	MediaGalleryService mediaGalleryService;

	@BeforeClass
	@Parameters({ "browser", "brandName" })
	public void specifications(String browser, String brandName, ITestContext context) throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),2);
		mediaGalleryService = new MediaGalleryService(driver);
		mediaGalleryService.setBrandName(brandName);
		mediaGalleryService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_MEDIA_GALLERY,
										   Constants.CONFIGURATION_SHEET_MEDIA_GALLERY,
										   MediaGalleryService.class,mediaGalleryService);
		mediaGalleryService.getByLocators(Constants.CONFIGURATION_FILE_PATH_MEDIA_GALLERY,
										Constants.BYLOCATORS_SHEET_MEDIA_GALLERY,
										MediaGalleryService.class,mediaGalleryService);
		mediaGalleryService.mediaGalleryFolder = Constants.AUTOMATION_DOWNLOADS_PATH
												+context.getName().replace(" ", "_").replace(":","_");
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}

	@Test(priority = 1,enabled=true)
	public void mediaGalleryValidation()throws Throwable {
		responseFromPage = mediaGalleryService.checkForApplicableBrands("1345");
		skip();
		responseFromPage =  mediaGalleryService.enableBackend();
		failAndSkip();
		responseFromPage =  mediaGalleryService.getKeywordsFromUrl("SDP");
		log();
		responseFromPage =  mediaGalleryService.openSeriesDetailsInExperienceEditor();
		log();
		responseFromPage =  mediaGalleryService.upDateMediaGalleryInSitecoretoNormalGallery();
		log();	
		responseFromPage =  mediaGalleryService.launchFrontEndSeriesDetailsPage("SDP");
		log();
		responseFromPage =  mediaGalleryService.verifyMediaGalleryRightNavigation();
		log();
		responseFromPage =  mediaGalleryService.verifyMediaGalleryLeftNavigation();
		log();
		responseFromPage =  mediaGalleryService.verifyMediaGalleryRandomImageSelection();
		log();
		
		}

	@Test(priority = 2,enabled=true)
	public void mosaicmediaGalleryValidation()throws Throwable {
		checkAndSkip();
		responseFromPage =  mediaGalleryService.switchToExperienceEditor("SDP");
		log();
		responseFromPage =  mediaGalleryService.lockandEditExperienceEditor();
		log();
		responseFromPage =  mediaGalleryService.switchtoGallery("Mosaic");
		log();
		responseFromPage =  mediaGalleryService.launchFrontEndSeriesDetailsPage("SDP");
		log();
		responseFromPage =  mediaGalleryService.verifyMosaicMediaGalleryRightNavigation();
		log();
		responseFromPage =  mediaGalleryService.verifyMosaicMediaGalleryLeftNavigation();
		log();
		responseFromPage =  mediaGalleryService.verifyMosaicMediaGalleryRandomImageSelection();
		log();
	}
	
	@Test(priority = 3,enabled=true)
	public void fullScreenMediaGalleryValidation()throws Throwable {
		checkAndSkip();
		responseFromPage =  mediaGalleryService.switchToExperienceEditor("SDP");
		log();
		responseFromPage =  mediaGalleryService.lockandEditExperienceEditor();
		log();
		responseFromPage =  mediaGalleryService.switchtoGallery("Full Screen");
		log();
		responseFromPage =  mediaGalleryService.launchFrontEndSeriesDetailsPage("SDP");
		log();
		responseFromPage =  mediaGalleryService.verifyFullScreenMediaGalleryRightNavigation();
		log();
		responseFromPage =  mediaGalleryService.verifyFullScreenMediaGalleryLeftNavigation();
		log();
		responseFromPage =  mediaGalleryService.verifyFullScreenMediaGalleryDownloadImageClick();
		log();
		responseFromPage =  mediaGalleryService.switchToExperienceEditor("SDP");
		log();
		responseFromPage =  mediaGalleryService.lockandEditExperienceEditor();
		log();
		responseFromPage =  mediaGalleryService.switchtoDefaultGallery();
		log();
	}
	
	@Test(priority = 4,enabled=true)
	public void mediaGalleryValidationinModelDetailPage()throws Throwable {
		checkAndSkip();	
		if (mediaGalleryService.mdpURL.equalsIgnoreCase("NA")) {
			responseFromPage=new ResponseFromPage(true,"Model detail page is not applicable for this brand");
			log();
		}
		else {
		responseFromPage =  mediaGalleryService.enableBackend();
		log();
		responseFromPage =  mediaGalleryService.getKeywordsFromUrl("MDP");
		log();
		responseFromPage =  mediaGalleryService.openModelDetailsPageinExperienceEditor();
		log();
		responseFromPage =  mediaGalleryService.upDateMediaGalleryInSitecoretoNormalGallery();
		log();	
		responseFromPage =  mediaGalleryService.launchFrontEndSeriesDetailsPage("MDP");
		log();
		responseFromPage =  mediaGalleryService.verifyMediaGalleryRightNavigation();
		log();
		responseFromPage =  mediaGalleryService.verifyMediaGalleryLeftNavigation();
		log();
		responseFromPage =  mediaGalleryService.verifyMediaGalleryRandomImageSelection();
		log();}
	
		}

	@Test(priority = 5,enabled=true)
	public void mosaicmediaGalleryValidationinModelDetailsPage()throws Throwable {
		checkAndSkip();
		if (mediaGalleryService.mdpURL.equalsIgnoreCase("NA")) {
			responseFromPage=new ResponseFromPage(true,"Model detail page is not applicable for this brand");
			log();
		}
		else {
		responseFromPage =  mediaGalleryService.switchToExperienceEditor("MDP");
		log();
		responseFromPage =  mediaGalleryService.lockandEditExperienceEditor();
		log();
		responseFromPage =  mediaGalleryService.switchtoGallery("Mosaic");
		log();
		responseFromPage =  mediaGalleryService.launchFrontEndSeriesDetailsPage("MDP");
		log();
		responseFromPage =  mediaGalleryService.verifyMosaicMediaGalleryRightNavigation();
		log();
		responseFromPage =  mediaGalleryService.verifyMosaicMediaGalleryLeftNavigation();
		log();
		responseFromPage =  mediaGalleryService.verifyMosaicMediaGalleryRandomImageSelection();
		log();
		}
	}
	
	
	@Test(priority = 6,enabled=true)
	public void fullScreenMediaGalleryValidationinModelDetailPage()throws Throwable {
		checkAndSkip();
		if (mediaGalleryService.mdpURL.equalsIgnoreCase("NA")) {
			responseFromPage=new ResponseFromPage(true,"Model detail page is not applicable for this brand");
			log();
		}
		else {
		responseFromPage =  mediaGalleryService.switchToExperienceEditor("MDP");
		log();
		responseFromPage =  mediaGalleryService.lockandEditExperienceEditor();
		log();
		responseFromPage =  mediaGalleryService.switchtoGallery("Full Screen");
		log();
		responseFromPage =  mediaGalleryService.launchFrontEndSeriesDetailsPage("MDP");
		log();
		responseFromPage =  mediaGalleryService.verifyFullScreenMediaGalleryRightNavigation();
		log();
		responseFromPage =  mediaGalleryService.verifyFullScreenMediaGalleryLeftNavigation();
		log();
		responseFromPage =  mediaGalleryService.verifyFullScreenMediaGalleryDownloadImageClick();
		log();
		responseFromPage =  mediaGalleryService.switchToExperienceEditor("MDP");
		log();
		responseFromPage =  mediaGalleryService.lockandEditExperienceEditor();
		log();
		responseFromPage =  mediaGalleryService.switchtoDefaultGallery();
		log();
		}
	}
	
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(MediaGalleryService.class,mediaGalleryService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	}
}