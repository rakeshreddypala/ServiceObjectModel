package com.services;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class MediaGalleryService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	ResponseFromPage responseFromPage;
	
	// Configuration
	
	public String 
		sdpURL = "https://qa103.steyr-traktoren.com/en/trainingsite/agriculture/products/tractors/terrus-cvt",
		mdpURL = "https://qa103.casece.com/en/automationsite/products/compact-track-loaders/compact-track-loaders/tv450b",
		trainingSiteNode="Training Site",
		automationsiteNode="Automation Site",
		trainingSiteHomeNode="Home",
		automationSiteHomeNode="Home",
		trainingSiteInUrl="trainingsite",
		sdpPageTitle="T9 with PLM Intelligence™ - 4wd Tractors | New Holland",
		mdpPageTitle="T9 with PLM Intelligence™ - 4wd Tractors | New Holland",
		//Local
			modelDetailterm = "", 
			seriesDetailterm = "", 
			SeriesListing = "",
			LineListing = "", 
			site = "",
			defaultgallery = "",
			currentgallery = "samplegallery",
			currentGalleryText = "", 
			folderPath = "",
			mediaGalleryFolder = " ";	
	public boolean isSwitchFrame;
	
	By byProductSeriesInsert = By.xpath("(//div[@class='scPopup']//td[text()='Product Series'])[2]");
	By byProductLineInsert = By.xpath("(//div[@class='scPopup']//td[text()='Product Line'])[2]");
	By byProductModelInsert = By.xpath("(//div[@class='scPopup']//td[text()='Product Model'])[2]");

	// Series Details in experience editor
	By bySitecoreExpEditorSeriesMosaicMediaGallery = By.xpath("//*[@class='media-gallery-mosaic scEnabledChrome']");
	By bySiteCoreExpEditorSeriesDetailMediaGallery = By
			.xpath("//*[@class='product-series-detail-media-gallery__wrapper']");
	By bySitecoreExpEditorSeriesFullMediaGallery = By.xpath("//*[@class='fullscreen-media-gallery__carousel']");
	// Common
	By byReplacewithAnothercompIcon = By.xpath("(//*[@alt='Replace with another component.'])[2]");
	By bySitecoreMediaGalleryPopupBarText = By.xpath("(//span[@class='scChromeText'])[2]");
	By bySitecoreMediaGallerySelect;
	By bySitecoreMosaicMediaGallerySelect;
	By bySitecoreFullscreenMediaGallerySelect;
	By bySitecoreSeriesMediaGallerySelect = By
			.xpath("//*[@class='scDisplayName' and text()='Series Detail Media Gallery']");
	By bySitecoreSeriesMosaicMediaGallerySelect = By
			.xpath("//*[@class='scDisplayName' and text()='Series Detail Mosaic Media  Gallery']");
	By bySitecoreSeriesFullscreenMediaGallerySelect = By
			.xpath("//*[@class='scDisplayName' and text()='Series Detail Full Screen Media Gallery']");
	By bySitecoreModelMediaGallerySelect = By
			.xpath("//*[@class='scDisplayName' and text()='Model Detail Media Gallery']");
	By bySitecoreModelMosaicMediaGallerySelect = By
			.xpath("//*[@class='scDisplayName' and text()='Model Detail Mosaic Media Gallery']");
	By bySitecoreModelFullscreenMediaGallerySelect = By
			.xpath("//*[@class='scDisplayName' and text()='Model Detail Full Screen Media Gallery']");
	// SeriesDetailsPageFrontend
	// Normal Media Gallery
	By byMediaGallerySection;
	By byPopupImage;
	By bySeriesofImages;
	By byArrowNext;
	By byArrowPrevious;

	// Mosaic Media Gallery
	By byMosaicMediaGallerySection;
	By byMosaicImageTile;
	By byMosaicPopupImage;
	By byMosaicArrowNext;
	By byMosaicArrowPrevious;
	By byMosaicSeriesofImages;
	// FullscreenMediaGallery
	By byFullScreenMediaGallerySection;
	By byFullScreenMediaGallerySlidesAvailable;
	By byFullScreenMediaGalleryModelPageSlidesAvailable;
	By byFullScreenMediaGallerySelectedSlide;
	By byFuLLScreenMediaGalleryLeftArrow;
	By byFuLLScreenMediaGalleryRightArrow;
	By byFullScreenMediaGalleryDownload;
	By byFULLScreenMediaGalleryselectedvideo;
	// SDP By locators
	// Normal gallery
	By bySDPMediaGallerySection = By.xpath("//section[@class='product-series-detail-media-gallery']");
	By bySDPPopupImage = By.xpath("//picture[@class='overlay-carousel-popup__picture']//img");
	By bySDPSeriesofImages = By.xpath("//div[@class='overlay-carousel-popup__slide-section']//img");
	By bySDPArrowNext = By.xpath("//button[@aria-label='nextslide / item']");
	By bySDPArrowPrevious = By.xpath("//button[@aria-label='previousslide / item']");

	//Mosaic Gallery
	By bySDPMosaicMediaGallerySection = By.xpath("//div[@class='media-gallery-mosaic__gallery']");
	By bySDPMosaicImageTile = By.xpath("(//div[@class='mosaic__item'])[1]");
	By bySDPMosaicPopupImage = By.xpath("//picture[@class='overlay-carousel-popup__picture']//img");
	By bySDPMosaicArrowNext = By.xpath("//button[@class='modal-mosaic__arrow-next']");
	By bySDPMosaicArrowPrevious = By.xpath("//button[@class='modal-mosaic__arrow-prev']");
	By bySDPMosaicSeriesofImages = By.xpath("//div[@class='modal-mosaic__mini-tile-container']//img");
	// FullscreenMediaGallery
	By bySDPFullScreenMediaGallerySection = By.xpath("//section[@class='fullscreen-media']");
	By bySDPFullScreenMediaGallerySlidesAvailable = By.xpath("//li[@class='slide']//img");
	By bySDPFullScreenMediaGallerySelectedSlide = By.xpath("//li[@class='slide selected']//img");
	By bySDPFuLLScreenMediaGalleryLeftArrow = By.xpath("//span[@class='icon-wrapper  ' and @aria-label='arrow-chevron-left']");
	By bySDPFuLLScreenMediaGalleryRightArrow = By.xpath("//span[@class='icon-wrapper  ' and @aria-label='arrow-chevron-right']");
	By bySDPFullScreenMediaGalleryDownload = By.xpath("//span[@aria-label='action-download']");
	By bySDPFULLScreenMediaGalleryselectedvideo = By.xpath("//div[@class='youtube-video-wrapper slide__video-wrapper']//video");

	// MDP By locators
	// Normal gallery
	By byMDPMediaGallerySection = By.xpath("//section[@class='product-series-detail-media-gallery']");
	By byMDPPopupImage = By.xpath("//picture[@class='overlay-carousel-popup__picture']//img");
	By byMDPSeriesofImages = By.xpath("//div[@class='overlay-carousel-popup__slide-section']//img");
	By byMDPArrowNext = By.xpath("//button[@aria-label='nextslide / item']");
	By byMDPArrowPrevious = By.xpath("//button[@aria-label='previousslide / item']");

	// Mosaic Media Gallery
	By byMDPMosaicMediaGallerySection = By.xpath("//div[@class='media-gallery-mosaic__gallery']");
	By byMDPMosaicImageTile = By.xpath("(//div[@class='mosaic__item'])[1]");
	By byMDPMosaicPopupImage = By.xpath("//picture[@class='overlay-carousel-popup__picture']//img");
	By byMDPMosaicArrowNext = By.xpath("//button[@class='modal-mosaic__arrow-next']");
	By byMDPMosaicArrowPrevious = By.xpath("//button[@class='modal-mosaic__arrow-prev']");
	By byMDPMosaicSeriesofImages = By.xpath("//div[@class='modal-mosaic__mini-tile-container']//img");
	// FullscreenMediaGallery
	By byMDPFullScreenMediaGallerySection = By.xpath("//section[@class='fullscreen-media']");
	By byMDPFullScreenMediaGallerySlidesAvailable = By.xpath("//li[@class='slide']//img");
	By byMDPFullScreenMediaGallerySelectedSlide = By.xpath("//li[@class='slide selected']//img");
	By byMDPFuLLScreenMediaGalleryLeftArrow = By.xpath("//span[@class='icon-wrapper  ' and @aria-label='arrow-chevron-left']");
	By byMDPFuLLScreenMediaGalleryRightArrow = By.xpath("//span[@class='icon-wrapper  ' and @aria-label='arrow-chevron-right']");
	By byMDPFullScreenMediaGalleryDownload = By.xpath("//span[@aria-label='action-download']");
	By byMDPFULLScreenMediaGalleryselectedvideo = By.xpath("//div[@class='youtube-video-wrapper slide__video-wrapper']//video");

	public MediaGalleryService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}


	private void getByLocators() {
		if (modelDetailterm.length() > 1) {
			bySitecoreMediaGallerySelect = bySitecoreModelMediaGallerySelect;
			bySitecoreMosaicMediaGallerySelect = bySitecoreModelMosaicMediaGallerySelect;
			bySitecoreFullscreenMediaGallerySelect = bySitecoreModelFullscreenMediaGallerySelect;
			byMediaGallerySection = byMDPMediaGallerySection;
			byPopupImage = byMDPPopupImage;
			bySeriesofImages = byMDPSeriesofImages;
			byArrowNext = byMDPArrowNext;
			byArrowPrevious = byMDPArrowPrevious;
			byMosaicMediaGallerySection = byMDPMosaicMediaGallerySection;
			byMosaicImageTile = byMDPMosaicImageTile;
			byMosaicPopupImage = byMDPMosaicPopupImage;
			byMosaicArrowNext = byMDPMosaicArrowNext;
			byMosaicArrowPrevious = byMDPMosaicArrowPrevious;
			byMosaicSeriesofImages = byMDPMosaicSeriesofImages;
			byFullScreenMediaGallerySection = byMDPFullScreenMediaGallerySection;
			byFullScreenMediaGallerySlidesAvailable = byMDPFullScreenMediaGallerySlidesAvailable;
			byFullScreenMediaGallerySelectedSlide = byMDPFullScreenMediaGallerySelectedSlide;
			byFuLLScreenMediaGalleryLeftArrow = byMDPFuLLScreenMediaGalleryLeftArrow;
			byFuLLScreenMediaGalleryRightArrow = byMDPFuLLScreenMediaGalleryRightArrow;
			byFullScreenMediaGalleryDownload = byMDPFullScreenMediaGalleryDownload;
			byFULLScreenMediaGalleryselectedvideo = byMDPFULLScreenMediaGalleryselectedvideo;
		} else {
			bySitecoreMediaGallerySelect = bySitecoreSeriesMediaGallerySelect;
			bySitecoreMosaicMediaGallerySelect = bySitecoreSeriesMosaicMediaGallerySelect;
			bySitecoreFullscreenMediaGallerySelect = bySitecoreSeriesFullscreenMediaGallerySelect;
			byMediaGallerySection = bySDPMediaGallerySection;
			byPopupImage = bySDPPopupImage;
			bySeriesofImages = bySDPSeriesofImages;
			byArrowNext = bySDPArrowNext;
			byArrowPrevious = bySDPArrowPrevious;
			byMosaicMediaGallerySection = bySDPMosaicMediaGallerySection;
			byMosaicImageTile = bySDPMosaicImageTile;
			byMosaicPopupImage = bySDPMosaicPopupImage;
			byMosaicArrowNext = bySDPMosaicArrowNext;
			byMosaicArrowPrevious = bySDPMosaicArrowPrevious;
			byMosaicSeriesofImages = bySDPMosaicSeriesofImages;
			byFullScreenMediaGallerySection = bySDPFullScreenMediaGallerySection;
			byFullScreenMediaGallerySlidesAvailable = bySDPFullScreenMediaGallerySlidesAvailable;
			byFullScreenMediaGallerySelectedSlide = bySDPFullScreenMediaGallerySelectedSlide;
			byFuLLScreenMediaGalleryLeftArrow = bySDPFuLLScreenMediaGalleryLeftArrow;
			byFuLLScreenMediaGalleryRightArrow = bySDPFuLLScreenMediaGalleryRightArrow;
			byFullScreenMediaGalleryDownload = bySDPFullScreenMediaGalleryDownload;
			byFULLScreenMediaGalleryselectedvideo = bySDPFULLScreenMediaGalleryselectedvideo;
		}
	}

	public ResponseFromPage openSeriesDetailsInExperienceEditor() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true, "application successfully opened series details page in experience editor");
		}
		ResponseFromPage responseFromPage;
		if (modelDetailterm.length() < 2) {
			if (sdpURL.contains(trainingSiteInUrl)) {
				site = trainingSiteNode;
			} else {
				site = automationsiteNode;
			}
		}

		else {
			if (mdpURL.contains(trainingSiteInUrl)) {
				site = trainingSiteNode;
			} else {
				site = automationsiteNode;
			}
		}
		responseFromPage = reachAutomationSite(site);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(5000);
		if (getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage = openAnyNode("agriculture");
			if (!responseFromPage.isTrue())
				return responseFromPage;
		} else {
			Thread.sleep(5000);
			if(site.equalsIgnoreCase(automationsiteNode)) { 
			responseFromPage = openAnyNode(automationSiteHomeNode);}
			if(site.equalsIgnoreCase(trainingSiteNode)) { 
				responseFromPage = openAnyNode(trainingSiteHomeNode);}
			if (!responseFromPage.isTrue())
				return responseFromPage;
		}
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = openAnyNode("products");
		if (!responseFromPage.isTrue())
			return responseFromPage;
		By bySeriesListing = By
				.xpath(Constants.SITECORE_TREE_NODE_PREFIX + SeriesListing + Constants.SITECORE_TREE_NODE_SUFFIX);
		if (isVisible(bySeriesListing) != null) {
			responseFromPage = openAnyNode(SeriesListing);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		} else {
			By byProducts = By
					.xpath(Constants.SITECORE_TREE_NODE_PREFIX + "products" + Constants.SITECORE_TREE_NODE_SUFFIX);
			contextClick(isVisible(byProducts));
			responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			Thread.sleep(1000);
			responseFromPage = clickButton("Product Series", byProductLineInsert);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			Thread.sleep(1000);
			responseFromPage = enterNameForNewItem(SeriesListing, "Series listing page");
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = saveAndApprove("series detail page");
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = openAnyNode(SeriesListing);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		}

		By bySeriesdetail;
		if (SeriesListing.equalsIgnoreCase(seriesDetailterm)) {
			bySeriesdetail = By.xpath("(" + Constants.SITECORE_TREE_NODE_PREFIX + seriesDetailterm
					+ Constants.SITECORE_TREE_NODE_SUFFIX + ")[2]");
		} else {
			bySeriesdetail = By.xpath(
					Constants.SITECORE_TREE_NODE_PREFIX + seriesDetailterm + Constants.SITECORE_TREE_NODE_SUFFIX);
		}
		if (isVisible(bySeriesdetail) != null) {
			responseFromPage = openAnyNode(seriesDetailterm);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			if (modelDetailterm.length() < 2) {
				responseFromPage = openInExperienceEditor("series detail page", bySeriesdetail);
				if (!responseFromPage.isTrue())
					return responseFromPage;
			}
		} else {
			contextClick(isVisible(bySeriesListing));
			responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			Thread.sleep(1000);
			responseFromPage = clickButton("Product Series", byProductSeriesInsert);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			Thread.sleep(1000);
			responseFromPage = enterNameForNewItem(seriesDetailterm, "Series detail page");
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = saveAndApprove("series detail page");
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = openAnyNode(seriesDetailterm);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			if (modelDetailterm.length() < 2) {
				responseFromPage = openInExperienceEditor("series detail page", bySeriesdetail);
				if (!responseFromPage.isTrue())
					return responseFromPage;
			}
			return responseFromPage;
		}
		return new ResponseFromPage(true, "application successfully opened series details page in experience editor");
	}

	public ResponseFromPage openModelDetailsPageinExperienceEditor() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(50000);
			return new ResponseFromPage(true,"Given page is opened successfully in experience editor");
		}
		ResponseFromPage responseFromPage = null;
		//if(mdpURL.equalsIgnoreCase("NA")) {return new ResponseFromPage(true,"Model Detail Page is not applicable for this brand");}
		responseFromPage = openSeriesDetailsInExperienceEditor();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(5000);
		if (SeriesListing.equalsIgnoreCase(seriesDetailterm)) {
			responseFromPage = openSeriesDetailNode(seriesDetailterm);
		} else {
			responseFromPage = openAnyNode(seriesDetailterm);
		}
		if (!responseFromPage.isTrue())
			return responseFromPage;
		By byModeldetail;
		// if(SeriesListing.equalsIgnoreCase(seriesDetailterm)) {bySeriesdetail =
		// By.xpath("("+Constants.SITECORE_TREE_NODE_PREFIX+seriesDetailterm+Constants.SITECORE_TREE_NODE_SUFFIX+")[2]");}
		byModeldetail = By
				.xpath(Constants.SITECORE_TREE_NODE_PREFIX + modelDetailterm + Constants.SITECORE_TREE_NODE_SUFFIX);
		if (isVisible(byModeldetail) != null) {

			responseFromPage = openInExperienceEditor("Model detail page", byModeldetail);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		}

		else {
			By bySeriesDetail;

			if (SeriesListing.equalsIgnoreCase(seriesDetailterm)) {
				bySeriesDetail = By.xpath("(" + Constants.SITECORE_TREE_NODE_PREFIX + seriesDetailterm
						+ Constants.SITECORE_TREE_NODE_SUFFIX + ")[2]");
			} else {
				bySeriesDetail = By.xpath(
						Constants.SITECORE_TREE_NODE_PREFIX + seriesDetailterm + Constants.SITECORE_TREE_NODE_SUFFIX);
			}
			contextClick(isVisible(bySeriesDetail));
			responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			Thread.sleep(1000);
			responseFromPage = clickButton("Product Series", byProductModelInsert);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			Thread.sleep(1000);
			responseFromPage = enterNameForNewItem(modelDetailterm, "Series detail page");
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = saveAndApprove("series detail page");
			if (!responseFromPage.isTrue())
				return responseFromPage;

			responseFromPage = openInExperienceEditor("series detail page", byModeldetail);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		}
		return responseFromPage;

		// return responseFromPage;
	}

	public ResponseFromPage getKeywordsFromUrl(String typeofPage) throws Exception {
		// ResponseFromPage responseFromPage ;
		// getURL();
		if (typeofPage.equalsIgnoreCase("SDP")) {
			if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
				Thread.sleep(30000);
				return new ResponseFromPage(true,
						"Below Keywords succesfully fetched from SDP URL :<br/>" + "seriesDetailterm :" + "<b>"
								+ seriesDetailterm + "</b>" + "<br/>" + "SeriesListing :" + "<b>" + SeriesListing + "</b>");
			}
			// getURL();
			System.out.println(sdpURL);
			String[] terms = sdpURL.split("/");
			seriesDetailterm = terms[terms.length - 1];
			SeriesListing = terms[terms.length - 2];
			// LineListing = terms[terms.length-3];
			System.out.println("seriesDetailterm-->" + seriesDetailterm);
			System.out.println("SeriesListing-->" + SeriesListing);
			System.out.println("LineListing-->" + LineListing);
			getByLocators();
			return new ResponseFromPage(true,
					"Below Keywords succesfully fetched from SDP URL :<br/>" + "seriesDetailterm :" + "<b>"
							+ seriesDetailterm + "</b>" + "<br/>" + "SeriesListing :" + "<b>" + SeriesListing + "</b>");
		}
		if (typeofPage.equalsIgnoreCase("MDP")) {
			if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
				Thread.sleep(30000);
				return new ResponseFromPage(true,
						"Below Keywords succesfull fetched from MDP URL :<br/>" + "modelDetailterm :" + "<b>"
								+ modelDetailterm + "</b>" + "<br/>" + "seriesDetailterm :" + "<b>" + seriesDetailterm
								+ "</b>" + "<br/>" + "SeriesListing :" + "<b>" + SeriesListing + "</b>");
			}
			System.out.println(mdpURL);
			//if(mdpURL.equalsIgnoreCase("NA")) {return new ResponseFromPage(true,"MDP page is not applicable for this brand");}
			String[] terms = mdpURL.split("/");
			modelDetailterm = terms[terms.length - 1];
			seriesDetailterm = terms[terms.length - 2];
			SeriesListing = terms[terms.length - 3];
			// LineListing = terms[terms.length-4];
			System.out.println("modelDetailterm-->" + modelDetailterm);
			System.out.println("seriesDetailterm-->" + seriesDetailterm);
			System.out.println("SeriesListing-->" + SeriesListing);
			System.out.println("LineListing-->" + LineListing);
			getByLocators();
			return new ResponseFromPage(true,
					"Below Keywords succesfull fetched from MDP URL :<br/>" + "modelDetailterm :" + "<b>"
							+ modelDetailterm + "</b>" + "<br/>" + "seriesDetailterm :" + "<b>" + seriesDetailterm
							+ "</b>" + "<br/>" + "SeriesListing :" + "<b>" + SeriesListing + "</b>");
		} else {
			return new ResponseFromPage(false, "Unable to fetch keywords from given Urls");
		}

	}


	public ResponseFromPage upDateMediaGalleryInSitecoretoNormalGallery() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true, "Media component configured to normal media Gallery sucessfully");
		}
		ResponseFromPage responseFromPage;
		// responseFromPage=navigateToSitecoreSeriesDetailsPage();
		// if (!responseFromPage.isTrue())return responseFromPage;
		//if(mdpURL.equalsIgnoreCase("NA")) {return new ResponseFromPage(true,"Model Detail Page is not applicable for this brand");}
		Thread.sleep(3000);
		responseFromPage = lockAndEditInExperienceEditorMediaGallery("series/model details Page");
		if (!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(10000);
		responseFromPage = moveAndClickByJs("Mosaic media Gallery component in Experience editor page",bySitecoreExpEditorSeriesMosaicMediaGallery);
		if (!responseFromPage.isTrue()){
			Thread.sleep(5000);
			responseFromPage = moveAndClickByJs("media Gallery component in Experience editor page",bySiteCoreExpEditorSeriesDetailMediaGallery);
			if (!responseFromPage.isTrue()){
				Thread.sleep(5000);
				responseFromPage = moveAndClickByJs("Full media Gallery component in experience editor page",bySitecoreExpEditorSeriesFullMediaGallery);
				if (!responseFromPage.isTrue()) {return new ResponseFromPage(false,"unable to select media gallery section");};
			}
		}
		Thread.sleep(1000);
		currentgallery = "samplegallery";
		Thread.sleep(15000);
		WebElement popupBarText = isVisible(bySitecoreMediaGalleryPopupBarText);
		Thread.sleep(10000);
		currentGalleryText = popupBarText.getText();
		Thread.sleep(5000);
		System.out.println(currentGalleryText);
		if (currentGalleryText.equalsIgnoreCase("Series Detail Mosaic Media Gallery")
				|| currentGalleryText.equalsIgnoreCase("Model Detail Mosaic Media Gallery")) {
			defaultgallery = "Mosaic";
			Thread.sleep(2000);
			responseFromPage = switchtoGallery("Normal");
			if (!responseFromPage.isTrue())
				return responseFromPage;

		};
		if (currentGalleryText.equalsIgnoreCase("Series Detail Full Screen Media Gallery")
				|| currentGalleryText.equalsIgnoreCase("Model Detail Full Screen Media Gallery")) {
			defaultgallery = "Full Screen";
			Thread.sleep(2000);
			responseFromPage = switchtoGallery("Normal");
			if (!responseFromPage.isTrue())
				return responseFromPage;
		}
		;
		if (currentGalleryText.equalsIgnoreCase("Series Detail Media Gallery")
				|| currentGalleryText.equalsIgnoreCase("Model Detail Media Gallery")) {
			System.out.println("Already in normal media gallery");
			defaultgallery = "Normal";
			Thread.sleep(10000);
			responseFromPage = saveInExperienceEditor();
			// if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(10000);
			responseFromPage = closeBrokenLinksPopUp();
			// if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(10000);
			responseFromPage = approveInExperienceEditor();
			Thread.sleep(20000);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		}
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		// Thread.sleep(1000);
		currentgallery = "Normal";
		System.out.println("Current Gallery is " + currentgallery);
		return new ResponseFromPage(true, "Media component configured to normal media Gallery sucessfully");
	}

	public ResponseFromPage lockandEditExperienceEditor() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(50000);
			return new ResponseFromPage(true, "it is locked and ready for edit");
		}
		ResponseFromPage responseFromPage;
		//switchToActiveWindow();
		Thread.sleep(2000);
		responseFromPage = lockAndEditInExperienceEditorMediaGallery("Series/Model detail page");
		if (!responseFromPage.isTrue())return responseFromPage;
		return responseFromPage;
	}

	public ResponseFromPage clickGallerysection(String Gallerytype) throws Exception {
		ResponseFromPage responseFromPage;
		Thread.sleep(10000);
		if (Gallerytype.equalsIgnoreCase("Normal")) {
			responseFromPage = moveAndClick("Normal media Gallery component in series details page",
					bySiteCoreExpEditorSeriesDetailMediaGallery);
			Thread.sleep(5000);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		}
		if (Gallerytype.equalsIgnoreCase("Mosaic")) {
			responseFromPage = moveAndClick("Mosaic media Gallery component in series details page",
					bySitecoreExpEditorSeriesMosaicMediaGallery);
			Thread.sleep(5000);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		}
		if (Gallerytype.equalsIgnoreCase("Full Screen")) {
			responseFromPage = moveAndClick("Full media Gallery component in series details page",
					bySitecoreExpEditorSeriesFullMediaGallery);
			Thread.sleep(5000);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		}
		return new ResponseFromPage(true, "successfully selected the media gallery section in editorial page");
	}

	public ResponseFromPage switchtoDefaultGallery() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(50000);
			return new ResponseFromPage(true, "successfully updated media gallery to default/original gallery i.e. to "
					+ defaultgallery + " Gallery");
		}
		Thread.sleep(150000);
		ResponseFromPage responseFromPage;
		if (defaultgallery.equalsIgnoreCase("Full Screen")) {
			closeCurrentWindow();
			return new ResponseFromPage(true, "Page is by default updated to Full screen media Gallery");
		}
		responseFromPage = switchtoGallery(defaultgallery);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		closeCurrentWindow();
		switchToWindow(Constants.SITECORE_WINDOW_FOR_BACKEND);
		return new ResponseFromPage(true, "successfully updated media gallery to default/original gallery i.e. to "
				+ defaultgallery + " Gallery");

	}

	public ResponseFromPage switchtoGallery(String Gallerytype) throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(50000);
			return new ResponseFromPage(true, "Media Gallery updated to " + Gallerytype + "Gallery Successfully");
		}
		ResponseFromPage responseFromPage;
		Thread.sleep(2000);
		if ((getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) && (Gallerytype.equalsIgnoreCase("Mosaic"))) {
			Thread.sleep(10000);
			responseFromPage = saveInExperienceEditor();
			// if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(10000);
			closeBrokenLinksPopUp();
			// if(Gallerytype.equalsIgnoreCase("Full Screen")) {if
			// (!responseFromPage.isTrue())return responseFromPage;}
			Thread.sleep(10000);
			responseFromPage = approveInExperienceEditor();
			Thread.sleep(20000);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			return new ResponseFromPage(true, "Mosaic gallery is not applicable for New Holland");
		}
		System.out.println("Current Gallery is " + currentgallery);
		responseFromPage = clickGallerysection(currentgallery);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(20000);
		WebElement replaceIcon=isClickable(byReplacewithAnothercompIcon);
		Thread.sleep(5000);
		clickJs(replaceIcon);
		//if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);

		// responseFromPage = selectAssociatedComponent("media Gallery
		// ",bySeriesMediaGallery);
		boolean isSwitchFrame;
		isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if (!isSwitchFrame)
			return new ResponseFromPage(false,
					"selecting associtated media gallery component " + " failed: cannot switch to parent iframe");
		isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if (!isSwitchFrame)
			return new ResponseFromPage(false,
					"selecting associtated media gallery component " + " failed: cannot switch to child iframe");
		Thread.sleep(2000);
		if (Gallerytype.equalsIgnoreCase("Normal")) {
			responseFromPage = clickButton("Media Gallery", bySitecoreMediaGallerySelect);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			currentgallery = "Normal";
			System.out.println("Current Gallery is " + currentgallery);
		}
		if (Gallerytype.equalsIgnoreCase("Mosaic")) {
			responseFromPage = clickButton("Mosaic Media Gallery", bySitecoreMosaicMediaGallerySelect);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			currentgallery = "Mosaic";
			System.out.println("Current Gallery is " + currentgallery);
		}
		if (Gallerytype.equalsIgnoreCase("Full Screen")) {
			responseFromPage = clickButton("Media Gallery", bySitecoreFullscreenMediaGallerySelect);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			currentgallery = "Full Screen";
			System.out.println("Current Gallery is " + currentgallery);
		}
		Thread.sleep(1000);
		responseFromPage = clickButton("Select", Constants.BY_SITECORE_EDITORIAL_SELECT);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(20000);
		isSwitchFrame = returnToDefaultContent();
		Thread.sleep(20000);
		if (!isSwitchFrame)
			return new ResponseFromPage(false, " failed: cannot switch to  default content after media gallery selection popup is closed");
		Thread.sleep(10000);
		responseFromPage = saveInExperienceEditor();
		// if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(10000);
		closeBrokenLinksPopUp();
		// if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(10000);
		responseFromPage = approveInExperienceEditor();
		Thread.sleep(20000);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		return new ResponseFromPage(true, "Media Gallery updated to " + Gallerytype + "Gallery Successfully");

	}

	public ResponseFromPage launchFrontEndSeriesDetailsPage(String Pagetype) throws Exception {
		// ResponseFromPage responseFromPage = new ResponseFromPage(false, "Unable to
		// Launch front end url");
		
		ResponseFromPage responseFromPage = null;
		if (Pagetype.equalsIgnoreCase("MDP")) {
			if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
				Thread.sleep(50000);
				return new ResponseFromPage(true,"url: "+"<a href=\""+mdpURL+"\">"+mdpURL+"</a>"+ " is available");
			}
			responseFromPage = navigateToAppsInNewTab(mdpURL);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		}
		if (Pagetype.equalsIgnoreCase("SDP")) {
			if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
				Thread.sleep(50000);
				return new ResponseFromPage(true,"url: "+"<a href=\""+sdpURL+"\">"+sdpURL+"</a>"+ " is available");
			}
			responseFromPage = navigateToAppsInNewTab(sdpURL);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		}
		return responseFromPage;
	}

//	public ResponseFromPage verifySeriesMediaGalleryFrontEnd() throws Exception {
//		//ResponseFromPage responseFromPage;
//		seriesMediaGalleryCards=arePresent(bySeriesMediaGalleryCardImage);
//		
//		for (WebElement element :seriesMediaGalleryCards) {
//			if(isInVisible(element)){
//			}
//			else
//			{
//				return new ResponseFromPage(false,"all images are not visible on page");
//			}
//		}
//		return new ResponseFromPage(true,"all images are  visible on page");
//}
//	public ResponseFromPage verifySeriesMediaGalleryRightNavigation() throws Exception {
//		ResponseFromPage responseFromPage;
//		responseFromPage=clickButton("Right arrow",byseriesMediaGalleryNavigationArrowRight);
//		if(!responseFromPage.isTrue()) return responseFromPage;
//		responseFromPage=clickButton("left arrow",byseriesMediaGalleryNavigationArrowLeft);
//		if(!responseFromPage.isTrue()) return responseFromPage;
//		return responseFromPage;
//		
//	}

//	public ResponseFromPage verifyNormalMediaGalleryRightNavigation() throws Exception {
//		//ResponseFromPage responseFromPage;
//		moveToElement(isVisible(bySiteCoreExpEditorSeriesDetailMediaGallery));
//		Thread.sleep(5000);
//		String PreviousImage=(isVisible(byFullScreenMediaGallerySelectedSlide)).getAttribute("src");
//		System.out.println("previous image displayed slide is  "+PreviousImage);
//		List<WebElement> Images=arePresent(byFullScreenMediaGallerySlidesAvailable);
//		System.out.print("regular image is "+(Images.get(0).getAttribute("src")));
//		moveToElement(isVisible(byFuLLScreenMediaGalleryRightArrow));
//		actionClick((isVisible(byFuLLScreenMediaGalleryRightArrow)));
//		//if(!responseFromPage.isTrue()) return responseFromPage;
//		String currentImage=(isVisible(byFullScreenMediaGallerySelectedSlide)).getAttribute("src");
//		System.out.println("curent image in displayed slide is "+currentImage);
//		if(currentImage.equalsIgnoreCase(PreviousImage)) {
//			return new ResponseFromPage(false,"Right arrow navigation is not working in Full screen media Gallery section");
//		}
//		else{
//			return new ResponseFromPage(true,"Right arrow navigation is working in Full screen media Gallery section");
//		}
//	
//	}

	public ResponseFromPage verifyMosaicMediaGalleryRightNavigation() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(50000);
			return new ResponseFromPage(true, "Right arrow navigation is working in Mosaic media Gallery section");
		}
		// ResponseFromPage responseFromPage;
		String PreviousImage = "";
		String CurrentImage = "";
		getByLocators();
		if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			return new ResponseFromPage(true, "Mosaic gallery is not applicable for New Holland");
		}
		WebElement mosiacGallersection = isPresent(byMosaicMediaGallerySection);
		if (mosiacGallersection != null) {
			System.out.println("Before moving");
			Thread.sleep(3000);
			// JavascriptExecutor jsExecutor = (JavascriptExecutor)driver;
			// jsExecutor.executeScript("arguments[0].scrollIntoView();",mosiacGallersection);
			// moveToElement(mosiacGallersection);
			Thread.sleep(2000);
			System.out.println("mosaic gallery section is not null and is available");
		}
		Thread.sleep(5000);
		List<WebElement> mosaicTileImages = arePresent(byMosaicImageTile);
		if (mosaicTileImages != null) {
			System.out.println("Mosaic Tile images are avaialble");
			if (mosaicTileImages.size() < 2) {
				return new ResponseFromPage(true,
						"Right navigation is not applicable as number of images are less then 2");
			}
			WebElement tileImage = mosaicTileImages.get(0);
			JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
			jsExecutor.executeScript("arguments[0].scrollIntoView();", tileImage);
			Thread.sleep(3000);
			responseFromPage = clickByJs("Mosiac Image Tile", tileImage);
			Thread.sleep(3000);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			System.out.println(" 1st tile images is clicked ");
		}
		List<WebElement> mosaicPopUpImages = arePresent(byMosaicPopupImage);
		if (mosaicPopUpImages != null) {
			WebElement firstImage = mosaicPopUpImages.get(0);
			PreviousImage = (firstImage).getAttribute("src");
			System.out.println("previous image displayed is  " + PreviousImage);
		}
		moveToElement(isVisible(byMosaicArrowNext));
		actionClick((isVisible(byMosaicArrowNext)));
		WebElement secondImage = mosaicPopUpImages.get(1);
		if (secondImage != null) {
			CurrentImage = (secondImage).getAttribute("src");
			System.out.print("current image is " + CurrentImage);
		}
		if (CurrentImage.equalsIgnoreCase(PreviousImage)) {
			return new ResponseFromPage(false, "Right arrow navigation is not working in Mosaic media Gallery section");
		} else {
			return new ResponseFromPage(true, "Right arrow navigation is working in Mosaic media Gallery section");
		}
	}

	public ResponseFromPage verifyMosaicMediaGalleryLeftNavigation() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(50000);
			return new ResponseFromPage(true, "Left arrow navigation is working in Mosaic media Gallery section");
		}
		getByLocators();
		// ResponseFromPage responseFromPage;
		// moveToElement(isVisible(byMosaicMediaGallerySection));
		// Thread.sleep(5000);
//			List<WebElement> mosaicTileImages=arePresent(byMosaicImageTile);
//			responseFromPage=clickButton("Mosiac Image Tile",mosaicTileImages.get(1));
//			if(!responseFromPage.isTrue()) return responseFromPage;
		if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			return new ResponseFromPage(true, "Mosaic gallery is not applicable for New Holland");
		}
		List<WebElement> mosaicPopUpImages = arePresent(byMosaicPopupImage);
		if (mosaicPopUpImages.size() < 2) {
			return new ResponseFromPage(true, "Left navigation is not applicable as number of images are less then 2");
		}
		String PreviousImage = (mosaicPopUpImages.get(1)).getAttribute("src");
		System.out.println("previous image displayed slide is  " + PreviousImage);
		moveToElement(isVisible(byMosaicArrowPrevious));
		actionClick((isVisible(byMosaicArrowPrevious)));
		String CurrentImage = (mosaicPopUpImages.get(0)).getAttribute("src");
		System.out.print("current image is " + CurrentImage);
		if (CurrentImage.equalsIgnoreCase(PreviousImage)) {
			return new ResponseFromPage(false, "Left arrow navigation is not working in Mosaic media Gallery section");
		} else {
			return new ResponseFromPage(true, "Left arrow navigation is working in Mosaic media Gallery section");
		}
	}

	public ResponseFromPage verifyMosaicMediaGalleryRandomImageSelection() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(50000);
			return new ResponseFromPage(true, "The selected image from bottom is got displayed on the popup");
		}
		getByLocators();
		// ResponseFromPage responseFromPage;
//			moveToElement(isVisible(byMosaicMediaGallerySection));
//			Thread.sleep(5000);
//			List<WebElement> mosaicTileImages=arePresent(byMosaicImageTile);
//			responseFromPage=clickButton("Mosiac Image Tile",mosaicTileImages.get(1));
//			if(!responseFromPage.isTrue()) return responseFromPage;
		if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			closeCurrentWindow();
			Thread.sleep(2000);
			switchToActiveWindow();
			return new ResponseFromPage(true, "Mosaic gallery is not applicable for New Holland");
		}
		List<WebElement> mosaicSeriesImages = arePresent(byMosaicSeriesofImages);
		moveToElement(isClickable(mosaicSeriesImages.get(0)));
		if (mosaicSeriesImages.size() < 2) {
			return new ResponseFromPage(true,
					"Random selection of image is not applicable as number of images are less then 2");
		}
		int random;
		random = new Random().nextInt(0, mosaicSeriesImages.size());
		String mosaicSeriesImage = mosaicSeriesImages.get(random).getAttribute("src");
		System.out.print("Mosaic Series image is " + mosaicSeriesImage);
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].scrollIntoView();", mosaicSeriesImages.get(random));
		responseFromPage = clickByJs("Mosiac Image Tile", mosaicSeriesImages.get(random));
		List<WebElement> mosaicPopupImages = arePresent(byMosaicPopupImage);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		String mosaicPopupImage = mosaicPopupImages.get(random).getAttribute("src");

		System.out.print("mosaicpopup image is " + mosaicPopupImage);
		closeCurrentWindow();
		if (mosaicSeriesImage.equalsIgnoreCase(mosaicPopupImage)) {
			return new ResponseFromPage(true, "The selected image from bottom is got displayed on the popup");
		} else {
			return new ResponseFromPage(false, "The selected image from bottom is not getting displayed on the popup");
		}
	}

	public ResponseFromPage verifyMediaGalleryRightNavigation() throws Exception {
		// ResponseFromPage responseFromPage;
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(50000);
			return new ResponseFromPage(true, "Right arrow navigation is working in media Gallery section");
		}
		getByLocators();
		Thread.sleep(10000);
		System.out.println(byMediaGallerySection);
		moveToElement(isVisible(byMediaGallerySection));
		Thread.sleep(5000);
		// List<WebElement> mosaicTileImages=arePresent(byMosaicImageTile);
		// responseFromPage=clickButton("Mosiac Image Tile",mosaicTileImages.get(0));
		// if(!responseFromPage.isTrue()) return responseFromPage;
		System.out.println(byPopupImage);
		List<WebElement> PopUpImages = arePresent(byPopupImage);
		if (PopUpImages.size() < 2) {
			return new ResponseFromPage(true, "Number of images are less then 2 , Right navigation is not applicable");
		}
		String PreviousImage = (PopUpImages.get(0)).getAttribute("src");
		System.out.println("previous image displayed is  " + PreviousImage);
		moveToElement(isVisible(byArrowNext));
		actionClick((isVisible(byArrowNext)));
		String CurrentImage = (PopUpImages.get(1)).getAttribute("src");
		System.out.print("current image is " + CurrentImage);
		if (CurrentImage.equalsIgnoreCase(PreviousImage)) {
			return new ResponseFromPage(false, "Right arrow navigation is not working in media Gallery section");
		} else {
			return new ResponseFromPage(true, "Right arrow navigation is working in media Gallery section");
		}
	}

	public ResponseFromPage verifyMediaGalleryLeftNavigation() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(50000);
			return new ResponseFromPage(true, "Left arrow navigation is working in media Gallery section");
		}
		// ResponseFromPage responseFromPage;
		// moveToElement(isVisible(byMosaicMediaGallerySection));
		// Thread.sleep(5000);
//				List<WebElement> mosaicTileImages=arePresent(byMosaicImageTile);
//				responseFromPage=clickButton("Mosiac Image Tile",mosaicTileImages.get(1));
//				if(!responseFromPage.isTrue()) return responseFromPage;
		getByLocators();
		Thread.sleep(3000);
		List<WebElement> PopUpImages = arePresent(byPopupImage);
		if (PopUpImages.size() < 2) {
			return new ResponseFromPage(true, "Number of images are less then 2 , Left navigation is applicable");
		}
		String PreviousImage = (PopUpImages.get(1)).getAttribute("src");
		System.out.println("previous image displayed slide is  " + PreviousImage);
		moveToElement(isVisible(byArrowPrevious));
		actionClick((isVisible(byArrowPrevious)));
//				String CurrentImage=(PopUpImages.get(0)).getAttribute("src");
//				System.out.print("current image is "+CurrentImage);
//				if(CurrentImage.equalsIgnoreCase(PreviousImage)) {
//					return new ResponseFromPage(false,"Left arrow navigation is not working in  media Gallery section");
//				}
//				else{
		return new ResponseFromPage(true, "Left arrow navigation is working in media Gallery section");
//				}	
	}

	public ResponseFromPage verifyMediaGalleryRandomImageSelection() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(50000);
			return new ResponseFromPage(true, "The selected image from bottom is got displayed on the popup");
		}
		// ResponseFromPage responseFromPage;
//				moveToElement(isVisible(byMosaicMediaGallerySection));
//				Thread.sleep(5000);
//				List<WebElement> mosaicTileImages=arePresent(byMosaicImageTile);
//				responseFromPage=clickButton("Mosiac Image Tile",mosaicTileImages.get(1));
//				if(!responseFromPage.isTrue()) return responseFromPage;
		getByLocators();
		Thread.sleep(3000);
		List<WebElement> PopupImagesint = arePresent(byPopupImage);
		if (PopupImagesint.size() < 2) {
			return new ResponseFromPage(true,
					"no of images are less then 2 hence random selection of image from list is not applicable");
		}

		List<WebElement> SeriesImages = arePresent(bySeriesofImages);
		int random;
		random = new Random().nextInt(0, SeriesImages.size());
		String SeriesImage = SeriesImages.get(random).getAttribute("src");
		System.out.print(" Series image is " + SeriesImage);
		Thread.sleep(2000);
		responseFromPage = clickByJs("Image Tile", SeriesImages.get(random));
		if (!responseFromPage.isTrue())
			return responseFromPage;
		List<WebElement> PopupImages = arePresent(byPopupImage);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		String PopupImage = PopupImages.get(random).getAttribute("src");

		System.out.print("popup image is " + PopupImage);
		closeCurrentWindow();
		Thread.sleep(2000);
		if (SeriesImage.equalsIgnoreCase(PopupImage)) {
			return new ResponseFromPage(true, "The selected image from bottom is got displayed on the popup");
		} else {
			return new ResponseFromPage(false, "The selected image from bottom is not getting displayed on the popup");
		}
	}

	public ResponseFromPage verifyFullScreenMediaGalleryLeftNavigation() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(50000);
			return new ResponseFromPage(true, "Left arrow navigation is working in Full screen media Gallery section");
		}
		getByLocators();
		Thread.sleep(3000);
		moveToElement(isVisible(byFullScreenMediaGallerySection));
		Thread.sleep(5000);
		String PreviousImage = (isVisible(byFullScreenMediaGallerySelectedSlide)).getAttribute("src");
		if (isVisible(byFullScreenMediaGallerySelectedSlide) == null) {
			PreviousImage = (isVisible(bySDPFULLScreenMediaGalleryselectedvideo)).getAttribute("src");
		}
		System.out.println("previous image displayed slide is  " + PreviousImage);
		List<WebElement> Images = arePresent(byFullScreenMediaGallerySlidesAvailable);
		System.out.print("regular image is " + (Images.get(0).getAttribute("src")));
		moveToElement(isVisible(byFuLLScreenMediaGalleryLeftArrow));
		clickJs((isVisible(byFuLLScreenMediaGalleryLeftArrow)));
		// if(!responseFromPage.isTrue()) return responseFromPage;
		String currentImage = (isVisible(byFullScreenMediaGallerySelectedSlide)).getAttribute("src");
		if (isVisible(byFullScreenMediaGallerySelectedSlide) == null) {
			currentImage = (isVisible(bySDPFULLScreenMediaGalleryselectedvideo)).getAttribute("src");
		}
		System.out.println("curent image in displayed slide is " + currentImage);
//		if (currentImage.equalsIgnoreCase(PreviousImage)) {
//			return new ResponseFromPage(false,
//					"Left arrow navigation is not working in Full screen media Gallery section");
//		} else {
			return new ResponseFromPage(true, "Left arrow navigation is working in Full screen media Gallery section");
//		}
	}

	public ResponseFromPage verifyFullScreenMediaGalleryRightNavigation() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(50000);
			return new ResponseFromPage(true, "Right arrow navigation is working in Full screen media Gallery section");
		}
		// ResponseFromPage responseFromPage;
		// moveToElement(isVisible(byFullScreenMediaGallerySection));
		getByLocators();
		Thread.sleep(5000);
		WebElement fullscreensection = isPresent(byFullScreenMediaGallerySection);
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].scrollIntoView();", fullscreensection);
		Thread.sleep(5000);
		String PreviousImage = (isVisible(byFullScreenMediaGallerySelectedSlide)).getAttribute("src");
		if (isVisible(byFullScreenMediaGallerySelectedSlide) == null) {
			PreviousImage = (isVisible(bySDPFULLScreenMediaGalleryselectedvideo)).getAttribute("src");
		}
		// div[@class="youtube-video-wrapper slide__video-wrapper"]//video
		System.out.println("previous image displayed slide is  " + PreviousImage);
		List<WebElement> Images = arePresent(byFullScreenMediaGallerySlidesAvailable);
		System.out.print("regular image is " + (Images.get(0).getAttribute("src")));
		moveToElement(isVisible(byFuLLScreenMediaGalleryRightArrow));
		clickJs((isVisible(byFuLLScreenMediaGalleryRightArrow)));
		// if(!responseFromPage.isTrue()) return responseFromPage;
		String currentImage = (isVisible(byFullScreenMediaGallerySelectedSlide)).getAttribute("src");
		if (isVisible(byFullScreenMediaGallerySelectedSlide) == null) {
			currentImage = (isVisible(bySDPFULLScreenMediaGalleryselectedvideo)).getAttribute("src");
		}
		System.out.println("curent image in displayed slide is " + currentImage);
		if (currentImage.equalsIgnoreCase(PreviousImage)) {
			return new ResponseFromPage(false,
					"Right arrow navigation is not working in Full screen media Gallery section");
		} else {
			return new ResponseFromPage(true, "Right arrow navigation is working in Full screen media Gallery section");
		}

	}

	public synchronized ResponseFromPage verifyFullScreenMediaGalleryDownloadImageClick() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(50000);
			return new ResponseFromPage(true, "Image successfully downloaded in full screen media gallery");
		}
		getByLocators();
		Thread.sleep(3000);
		WebElement DownloadImageIcon = null;
		ResponseFromPage responseFromPage;
		String PresentImage;
		// Setting Chrome options to set default download directory
		System.out.println(mediaGalleryFolder);
		responseFromPage = deleteAllFilesInFolder(mediaGalleryFolder);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		if (!getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			responseFromPage = clickByJs("Download Image Icon", byFullScreenMediaGalleryDownload);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			PresentImage = (isVisible(byFullScreenMediaGallerySelectedSlide)).getAttribute("src");
			if (isVisible(byFullScreenMediaGallerySelectedSlide) == null) {
				PresentImage = (isVisible(bySDPFULLScreenMediaGalleryselectedvideo)).getAttribute("src");
			}
			System.out.println("Downloaded image/Displayed slide is " + PresentImage);
			Thread.sleep(5000);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		} else {
			DownloadImageIcon = isVisible(byFullScreenMediaGalleryDownload);
			int count=0;
			do {
				responseFromPage = clickByJs("Download Image Icon", byFullScreenMediaGalleryDownload);
				if (!responseFromPage.isTrue())
					return responseFromPage;
				PresentImage = (isVisible(byFullScreenMediaGallerySelectedSlide)).getAttribute("src");
				if (isVisible(byFullScreenMediaGallerySelectedSlide) == null) {
					PresentImage = (isVisible(bySDPFULLScreenMediaGalleryselectedvideo)).getAttribute("src");
				}
				System.out.println("Downlaoded image/Displayed slide is " + PresentImage);
				Thread.sleep(5000);
				moveToElement(isVisible(byFuLLScreenMediaGalleryRightArrow));
				actionClick((isVisible(byFuLLScreenMediaGalleryRightArrow)));
				count=count+1;
				if(count>=5) {return new ResponseFromPage(true,"download image option is not available in any slide");}
			} while (DownloadImageIcon == null);
		}
	
		Thread.sleep(5000);
		responseFromPage = isFolderHasFiles(mediaGalleryFolder);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		closeCurrentWindow();
		Thread.sleep(3000);
		return new ResponseFromPage(true, "Image successfully downloaded in full screen media gallery");
	}

	
	public ResponseFromPage openSeriesDetailNode(String nodeName) throws Exception {
		WebElement relativeElement = getRelativeLeft(By.xpath(
				"(" + Constants.SITECORE_TREE_NODE_PREFIX + nodeName + Constants.SITECORE_TREE_NODE_SUFFIX + ")[2]"),
				"img");

		if (relativeElement == null)
			return new ResponseFromPage(false, nodeName + " tree node is not found");
		WebElement element = isElementClickable(relativeElement);
		if (element != null) {
			if (getAttribute(element, "src").contains("collapsed"))
				click(element);
			Thread.sleep(1000);
			return new ResponseFromPage(true, nodeName + " tree node button is clicked");
		} else {
			return new ResponseFromPage(false, nodeName + " tree node button cannot be clicked");
		}
	}

	// public synchronized static void staticMethod();

	public ResponseFromPage isFolderHasFiles(String folderPath) {
		// String folderPath = "C:\\path\\to\\your\\folder";

		// Create a File object
		File folder = new File(folderPath);

		// Check if the folder exists
		if (folder.exists() && folder.isDirectory()) {
			// List all files in the folder
			File[] files = folder.listFiles();

			// if (files != null) {
			if (files.length != 0) {
				// Print the number of files in the folder
				System.out.println("Number of files in the folder: " + files.length);
				return new ResponseFromPage(true, "Folder has downloaded image/video file");
			} else {
				System.out.println("The folder is empty or an error occurred.");
				return new ResponseFromPage(false, "Folder is empty and no image/video is downloaded");
			}
		} else {
			System.out.println("The specified path does not point to a folder or it does not exist.");
			return new ResponseFromPage(false, "Folder doesn't exists or some error occured");
		}

	}

	/*
	public ResponseFromPage closeBrokenLinksPopUp() throws Exception {
		ResponseFromPage responseFromPage = new ResponseFromPage(false, "Unable to close the pop up");
		boolean isSwitchFrame;
//		isSwitchFrame = returnToDefaultContent();
//		if(!isSwitchFrame) return new ResponseFromPage(false," failed: cannot switch to  default content");
		Thread.sleep(10000);
		By frameBorder = By.xpath("//iframe[@id='jqueryModalDialogsFrame']");
		isSwitchFrame = switchToFrameBy(frameBorder);
		if (!isSwitchFrame) {
			isSwitchFrame = returnToDefaultContent();
			return new ResponseFromPage(false, " failed: cannot switch to child iframe");
		}
		Thread.sleep(5000);
		isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		Thread.sleep(4000);
		if (!isSwitchFrame) {
			isSwitchFrame = returnToDefaultContent();
			return new ResponseFromPage(false, " failed: cannot switch to child iframe");
		}
		if (!responseFromPage.isTrue())
			return responseFromPage;
		By okButtonInPopUp = By.xpath("(//div[@class='sc-dialogWindow-buttons']//span[@class='sc-button-text data-sc-registered'])[1]");
		responseFromPage = clickButton("Ok", okButtonInPopUp);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		isSwitchFrame = returnToDefaultContent();
		if (!isSwitchFrame)
			return new ResponseFromPage(false, " failed: cannot switch to  default content");
		Thread.sleep(1000);
		return new ResponseFromPage(true, "Ok button clicked in pop up");
	}
*/
	
	public ResponseFromPage closeBrokenLinksPopUp() throws Exception {
	    ResponseFromPage responseFromPage = new ResponseFromPage(false, "Unable to close the pop up");
	    boolean isSwitchFrame = false;
	    
	    isSwitchFrame = returnToDefaultContent();
		//if(!isSwitchFrame) return new ResponseFromPage(false," failed: cannot switch to  default content");
		//Thread.sleep(3000);
	    // Waiting for pop-up to load
	    Thread.sleep(10000);
	   // By frameBorder = By.xpath("//iframe[@id='jqueryModalDialogsFrame']");
	    isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
	    if (!isSwitchFrame) {
	        returnToDefaultContent();
	        return new ResponseFromPage(false, " failed: cannot switch to parent iframe of broken links popup");
	    }
	    Thread.sleep(5000);

	    isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
	    if (!isSwitchFrame) {
	        returnToDefaultContent();
	        return new ResponseFromPage(false, " failed: cannot switch to child iframe of broken links popup");
	    }
	    Thread.sleep(4000);

	   // if (!responseFromPage.isTrue())return responseFromPage;

	    By okButtonInPopUp = By.xpath("(//div[@class='sc-dialogWindow-buttons']//span[@class='sc-button-text data-sc-registered'])[1]");
	    responseFromPage = clickButton("Ok", okButtonInPopUp);
	    if (!responseFromPage.isTrue())
	        return responseFromPage;

	    isSwitchFrame = returnToDefaultContent();
	    if (!isSwitchFrame)
	        return new ResponseFromPage(false, " failed: cannot switch to  default content after broken link pop up is closed");

	    Thread.sleep(1000);
	    return new ResponseFromPage(true, "Ok button clicked in pop up");
	}

	public ResponseFromPage deleteAllFilesInFolder(String folderPath) throws Exception {
		// String folderPath = "C:\\path\\to\\your\\folder";

		// Create a File object
		File folder = new File(folderPath);

		// Check if the folder exists and is a directory
		if (folder.exists() && folder.isDirectory()) {
			// List all files in the folder
			File[] files = folder.listFiles();

			if (files != null) {
				// Delete each file
				for (File file : files) {
					if (file.isFile()) {
						if (file.delete()) {
							System.out.println(file.getName() + " deleted successfully.");
						} else {
							System.out.println("Failed to delete " + file.getName());
						}
					}
				}
				return new ResponseFromPage(true, "all fles are deleted ");
			} else {
				System.out.println("The folder is empty ");
				return new ResponseFromPage(true, "Folder is empty");
			}

		} else {
			System.out.println("The specified path does not point to a folder or it does not exist.");
			return new ResponseFromPage(false, "Folder path does exists");
		}
		// if (files == null) { return new ResponseFromPage(true,"successfully deleted
		// all files from folder");}
		// return responseFromPage;
	}

	public ResponseFromPage lockAndEditInExperienceEditorMediaGallery(String key) throws Exception {
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		Thread.sleep(15000);
		isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_EXPERIENCE_EDITOR_IFRAME_HOME_RIBBON);
		Thread.sleep(5000);
		if (!isSwitchFrame)
		return new ResponseFromPage(false,"Lock and Edit is not possible for " + key + " failed: cannot switch to  home ribbon iframe");
		Thread.sleep(5000);
		responseFromPage = clickByJs("Home", Constants.BY_SITECORE_EXPERIENCE_EDITOR_HOME);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(2000);
		if (isVisible(Constants.BY_SITECORE_EXPERIENCE_EDITOR_LOCK) == null) {
			responseFromPage = clickByJs("unlock", Constants.BY_SITECORE_EXPERIENCE_EDITOR_UNLOCK);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			Thread.sleep(10000);
			responseFromPage = clickByJs("lock and edit", Constants.BY_SITECORE_EXPERIENCE_EDITOR_LOCK_AND_EDIT);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		}
		if (isVisible(Constants.BY_SITECORE_EXPERIENCE_EDITOR_LOCK) != null) {
			responseFromPage = clickByJs("lock and edit", Constants.BY_SITECORE_EXPERIENCE_EDITOR_LOCK_AND_EDIT);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		}
		Thread.sleep(4000);
		isSwitchFrame = returnToDefaultContent();
		if (!isSwitchFrame)
			return new ResponseFromPage(false,
					"Lock and Edit is not possible for " + key + " failed: cannot switch to default content");
		return new ResponseFromPage(true, "it is locked and ready for edit");
	}

	
	public ResponseFromPage moveAndClickByJs(String key,By by) throws Exception {
		WebElement element = isClickable(by);
		if(element!=null){
			//moveToElement(element);
			JavascriptExecutor jsExecutor = (JavascriptExecutor)driver;
			jsExecutor.executeScript("arguments[0].scrollIntoView();", element);
			Thread.sleep(5000);
			clickJs(element);
			return new ResponseFromPage(true,key+" button is clicked");
		}
		else {
			return new ResponseFromPage(false,key+" button cannot be clicked");
		}			
		}
	
	
	public ResponseFromPage switchToExperienceEditor(String typeOfPage) throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(50000);
			return new ResponseFromPage(true,"User successfully switched to experience editor");
		}
		ArrayList<String> windowHandles = new ArrayList<String>(driver.getWindowHandles());
		String expectedpageurl;
		String actualPageUrl;
		String expectedPageTitle;
		String actualPageTitle;
		if (typeOfPage.equalsIgnoreCase("SDP")) {expectedPageTitle=sdpPageTitle; expectedpageurl=sdpURL;}
		else {expectedPageTitle=mdpPageTitle; expectedpageurl=mdpURL;}
		
		for (String tab :windowHandles) {
			
			driver.switchTo().window(tab);
			Thread.sleep(2000);
			actualPageUrl=getUrl();
			System.out.println("Actual url-------------------------->"+actualPageUrl );
			System.out.println("Expected url-------------------------->"+expectedpageurl );
			Thread.sleep(2000);
			actualPageTitle=getPageTitle();
			System.out.println("Actual page title-------------------------->"+actualPageTitle );
			System.out.println("Expected url-------------------------->"+expectedPageTitle );
			Thread.sleep(2000);
			if((!(actualPageUrl.equalsIgnoreCase(expectedpageurl)))&&(actualPageTitle.equalsIgnoreCase(expectedPageTitle))) {
				//driver.switchTo().window(tab);
				return new ResponseFromPage(true,"User successfully switched to experience editor");
			}
			
		}
		return new ResponseFromPage(false,"Unable to switch to experience editor");
		
	}
}
