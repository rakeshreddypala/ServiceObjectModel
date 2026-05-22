package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.GalleryCarouselService;
import com.utils.Constants;

public class GalleryCarousels extends TestTemplate {
	GalleryCarouselService galleryCarouselService;
 	
	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser, String brandName,ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		galleryCarouselService = new GalleryCarouselService(driver);
		galleryCarouselService.setBrandName(brandName);
		
		galleryCarouselService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_GALLERY_CAROUSELS,
										Constants.CONFIGURATION_SHEET_GALLERY_CAROUSELS,
										GalleryCarouselService.class,galleryCarouselService);
		galleryCarouselService.getByLocators(Constants.CONFIGURATION_FILE_PATH_GALLERY_CAROUSELS,
									    Constants.BYLOCATORS_SHEET_GALLERY_CAROUSELS,
									    GalleryCarouselService.class,galleryCarouselService);
		galleryCarouselService.initializeLocalVariables();
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}

	@Test(priority = 1)
	public void navigateToSitecoreBackend()throws Throwable {
		responseFromPage = galleryCarouselService.checkForApplicableBrands("3");
		skip();
		responseFromPage = galleryCarouselService.enableBackend();
		failAndSkip();
		responseFromPage = galleryCarouselService.addGalleryCorouselComponent();
		log();
		
		}
	
	@Test(priority = 2)
	public void navigateToFrontend()throws Throwable {
		checkAndSkip();
		responseFromPage = galleryCarouselService.navigateToFrontEnd();
		log();	
	}

   @Test(priority = 3)
	public void verifyGalleryCarouselComponentOnFrontend()throws Throwable {
	   checkAndSkip();
		responseFromPage = galleryCarouselService.verifyComponentInFrontend("Gallery card Carousels");
		log();
//		responseFromPage = galleryCarouselService.logOutSitecoreBackend();
//		log();
		
	}
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		logOutBackendSafely(GalleryCarouselService.class,galleryCarouselService, context.getName()+"_"+this.getClass().getSimpleName());
		quitBrowserSafely();
	} 

}
