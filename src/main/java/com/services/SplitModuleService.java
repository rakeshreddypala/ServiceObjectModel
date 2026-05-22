package com.services;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class SplitModuleService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	//Configuration common
	public  String
	sitecorePageName = "splitModuleAutomationPage",
	sitecoreEditorialSelectSplitModule  = "Split Module",
	sitecoreSplitModuleName = "SplitModuleTestAutomation",
	sitecoreSplitModuleRegister="Split Modules",
	sitecoreSplitModuleCardImage = "SplitModuleCardImage",
	sitecoreSplitModuleCardVideo = "SplitModuleCardVideo",
	sitecoreImageVideoConfiguration = "image",//applicable for only steyr and ih
	sitecoreSplitModuleType = "dual",
	//details
	sitecoreEyeBrow = Constants.SITECORE_DEFAULT_EYEBROW,
	sitecoreTitle = Constants.SITECORE_DEFAULT_TITLE,
	sitecoreBodyText = Constants.SITECORE_DEFAULT_BODYTEXT,
	sitecorePrimaryCtaUrl = Constants.SITECORE_DEFAULT_PRIMARYCTA_URL,
	sitecoreSecondaryCtaUrl = Constants.SITECORE_DEFAULT_SECONDARYCTA_URL,
	sitecoreExternalLinkVideoUrl = Constants.SITECORE_DEFAULT_VIDEO_URL,
	verifyPrimaryCTATitle = Constants.VERIFY_DEFAULT_PRIMARY_CTA_TITLE,
	verifySecondaryCTATitle = Constants.VERIFY_DEFAULT_SECONDARY_CTA_TITLE;

	
	//Configuration common By
	public  By
	bySitecoreOptionSplitModule = By.xpath("//div[@class='scPopup'][2]//td[text()='Split Module']"),
	bySitecoreSplitModuleCard = By.xpath("//div[@class='scPopup'][2]//td[text()='Split Module Card']"),
	bySitecoreEyebrow,
	bySitecoreTitle = By.xpath("//td[@class='scEditorFieldMarkerInputCell']//textarea[@class='scContentControlMemo']"),
	bySitecoreShowEditor = By.xpath("//a[text()='Show editor']"),
	bySitecorePrimaryCTA = By.xpath("//table[@class='scEditorSectionPanel'][3]//table[@class='scEditorFieldMarker'][1]//a[4]"),
	bySitecoreSecondaryCTA = By.xpath("//table[@class='scEditorSectionPanel'][3]//table[@class='scEditorFieldMarker'][2]//a[4]"),
	byVerifyEyebrow = By.xpath("//p[@class='split-module__eyebrow']"),
	byVerifyTitle = By.xpath("//h3[@class='split-module__title']"),
	byVerifyPrimaryCTA = By.xpath("//a[text()='Primary CTA description']"),
	byVerifySecondaryCTA = By.xpath("//a[text()='Secondary CTA description']"),
	byVerifyBodyText,
	byImageBroswe = By.xpath("//table[@class='scEditorFieldMarker'][1]//a[text()='Browse']"),
	byBrowseSampleImage = By.xpath("//a[text()='agriculture-card']"),
	byImageBrowseDAM = By.xpath("//table[@class='scEditorFieldMarker'][1]//a[text()='Browse Sitecore DAM']"),
	byDamImageLink = By.xpath("(//input[@class='scContentControlImage'])[1]"),
	bySplitCardInsertExternalLink=By.xpath("//table[@class='scEditorFieldMarker'][3]//a[text()='Insert external link']"),
	bySitecoreVideoCheckBox = By.xpath("//input[@class='scContentControlCheckbox']"),
	byVerifyCarouselRight = By.xpath("//button[@aria-label='nextslide / item']"),
	byVerifyCarouselLeft = By.xpath("//button[@aria-label='previousslide / item']"),
	byVerifyCarouselPlay = By.xpath("(//div[@class='media-carousel-card__slide-video-play-button'])[2]"),
	byVerifyVideoPlay = By.xpath("//button[@title='Play (k)']"),
	byVerifyVideoPause = By.xpath("//button[@title='Pause (k)']"),
	byVerifyCurrentTime = By.xpath("//span[@class='ytp-time-current']"),
	byVerifyIframeVideo=By.xpath(" //iframe[contains(@id,'widget')]");



	//Local
	String media;
	String frontEndUrl = "https://qa.casece.com/en/trainingsite/"+sitecorePageName;
	String image;
	String damVerifyImagePrefix = "//img[contains(@src,'";
	String damVerifyImageSuffix = "')]";
	By byMedia;
	By bySitecoreSplitModule;
	By bySitecoreSplitModuleCardImage;
	By bySitecoreSplitModuleCardVideo;
	By byEditorialSelectSplitModule;
	By bySitecoreSplitModuleName = By.xpath("//span[text()='" + sitecoreSplitModuleName + "']");
	By bySiteCoreSplitModuleTitleExperienceEditor = By.xpath("//span[text()='"+sitecoreTitle+"']");

	public SplitModuleService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void initializeLocalVariables()throws Exception{
		bySitecoreSplitModule = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+
										 sitecoreSplitModuleRegister+
										 Constants.SITECORE_TREE_NODE_SUFFIX);
		bySitecoreSplitModuleCardImage = By.xpath("//span[text()='"+sitecoreSplitModuleCardImage+"']");
		bySitecoreSplitModuleCardVideo = By.xpath("//span[text()='"+sitecoreSplitModuleCardVideo+"']");
		byEditorialSelectSplitModule = By.xpath("//span[text()='"+sitecoreEditorialSelectSplitModule+"']");
		bySitecoreSplitModuleName = By.xpath("//span[text()='" + sitecoreSplitModuleName + "']");
		bySiteCoreSplitModuleTitleExperienceEditor = By.xpath("//span[text()='"+sitecoreTitle+"']");
		frontEndUrl = getFrontEndUrlPrefix()+sitecorePageName;

	}	
	public ResponseFromPage createSplitModule() throws Exception {
		ResponseFromPage responseFromPage = new ResponseFromPage(false, "cannot create split module");
		if(sitecoreSplitModuleType.equals("single")) {
			responseFromPage = createSplitModuleSingle();
		}
		else {
			responseFromPage = createSplitModuleDual();
		}			
		if (!responseFromPage.isTrue())return responseFromPage;
		return responseFromPage;
	}
	//Split Module for Case CE, New Holland CE
	public ResponseFromPage createSplitModuleDual() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = createSplitModuleFolder();
		if (!responseFromPage.isTrue())return responseFromPage;			
		responseFromPage = insertDataInSplitModuleDual();
		if (!responseFromPage.isTrue())return responseFromPage;
		turnMedia("image");
		responseFromPage = createCardMedia();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = insertDataInCardMedia();
		if (!responseFromPage.isTrue())return responseFromPage;
		turnMedia("video");
		responseFromPage = createCardMedia();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = insertDataInCardMedia();
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true, "Split Module is created successfully");
	}		
	//Split Module for Case IH, Steyr
	public ResponseFromPage createSplitModuleSingle() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = createSplitModuleFolder();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = insertDataInSplitModuleSingle();
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true, "Split Module is created successfully");
	}
	public ResponseFromPage insertSplitModuleIntoPage() throws Exception {
		ResponseFromPage responseFromPage;
		By byPage = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+sitecorePageName+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = recreatePage(sitecorePageName);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openInExperienceEditor("Split module page",byPage);
		if(!responseFromPage.isTrue()) return responseFromPage;
//		responseFromPage = LockAndEditInExperienceEditor("Split Module");
//		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = addSplitModule();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Split Module is successfully insserted into the page");		
	}	
	private ResponseFromPage addSplitModule() throws Exception {
		ResponseFromPage responseFromPage;	
		responseFromPage = quickInsertBelowInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering(sitecoreEditorialSelectSplitModule,byEditorialSelectSplitModule);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent(sitecoreSplitModuleName,bySitecoreSplitModuleName);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(10000);
		WebElement isSplitModuleVisible = isVisible(bySiteCoreSplitModuleTitleExperienceEditor);
		if(isSplitModuleVisible==null) return new ResponseFromPage(false,"Split module is not appeared on exp editor");
//		responseFromPage = saveInExperienceEditor();
//		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true,"Split Module is added successfully ");
	}

	private ResponseFromPage createSplitModuleFolder() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage =  reachAutomationSite();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openAnyNode("Data");
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = isRelativeNode(sitecoreSplitModuleRegister);
		if (!responseFromPage.isTrue()) {
			responseFromPage = insertSplitModule();
		}
		else {
			responseFromPage = openAnyNode(sitecoreSplitModuleRegister);
			if(!responseFromPage.isTrue()) return responseFromPage;
			WebElement splitModule = isVisible(bySitecoreSplitModuleName);
			if (splitModule != null) {
				responseFromPage = 	approveIfNotApproved(sitecoreSplitModuleName,bySitecoreSplitModuleName);
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage =new ResponseFromPage(true, "Split Module already exists");
			}
			else {
				responseFromPage = insertSplitModule();
			}
		}
		return responseFromPage;
	}
	private ResponseFromPage insertSplitModule() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement elementSplitModule = isClickable(bySitecoreSplitModule);	
		if (elementSplitModule == null) return new ResponseFromPage(false, "cannot click split folder button");
		contextClick(elementSplitModule);
		responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Split Module", bySitecoreOptionSplitModule);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = enterNameForNewItem(sitecoreSplitModuleName, "Split Module Test");
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = saveAndApprove("Split Module");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true, sitecoreSplitModuleName+" is created successfully");
	}
	private void turnMedia(String to) {
		switch(to) {
		case "image":
			media = sitecoreSplitModuleCardImage;
			byMedia = bySitecoreSplitModuleCardImage;
			break;
		case "video":
			media = sitecoreSplitModuleCardVideo;
			byMedia = bySitecoreSplitModuleCardVideo;
			break;
		}
	}
	private ResponseFromPage createCardMedia() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = isRelativeNode(sitecoreSplitModuleName);
		if (!responseFromPage.isTrue()) {
			responseFromPage = insertCardMedia();
		}
		else {
			responseFromPage = openAnyNode(sitecoreSplitModuleName);
			if(!responseFromPage.isTrue()) return responseFromPage;
			WebElement splitModuleCard = isVisible(byMedia);
			if (splitModuleCard != null) {
				responseFromPage = 	approveIfNotApproved(media,byMedia);
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage =new ResponseFromPage(true, "Split Module card"+media+" already exists");
			}
			else {
				responseFromPage = insertCardMedia();
			}
		}
		return responseFromPage;
	}
	private ResponseFromPage insertCardMedia() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement elementSplitModuleAutomation = isClickable(bySitecoreSplitModuleName);	
		if (elementSplitModuleAutomation == null) return new ResponseFromPage(false, "cannot click split module automation button");
		contextClick(elementSplitModuleAutomation);
		responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Split Module card", bySitecoreSplitModuleCard);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = enterNameForNewItem(media, "Split Module card "+media);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = saveAndApprove("Split Module Card");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true, media+" is created successfully");
	}
	private ResponseFromPage insertDataInCardMedia() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = LockAndEdit(media,byMedia);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		if(media.equals(sitecoreSplitModuleCardImage)) {
			responseFromPage = editImageDAM( byImageBrowseDAM, byDamImageLink);
			if (!responseFromPage.isTrue())return responseFromPage;
			image = responseFromPage.getExtentMessage();
		}		
		if(media.equals(sitecoreSplitModuleCardVideo)) {
			responseFromPage = editVideo(bySplitCardInsertExternalLink,sitecoreExternalLinkVideoUrl,bySitecoreVideoCheckBox);	
		if (!responseFromPage.isTrue())return responseFromPage;
		}
		responseFromPage = saveAndApprove("Split Module card "+media);
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true,"insert card"+media+" image details for "+getBrandName()+" is successfull");
	}
	private ResponseFromPage insertDataInSplitModuleDual() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = LockAndEdit(sitecoreSplitModuleName,bySitecoreSplitModuleName);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
//		System.out.println("waiting 10s");
//		Thread.sleep(10000);
		responseFromPage = editDetails();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = saveAndApprove("Split Module");
		return new ResponseFromPage(true,"insert details for "+getBrandName()+" is successfull");
	}
	private ResponseFromPage insertDataInSplitModuleSingle() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = LockAndEdit(sitecoreSplitModuleName,bySitecoreSplitModuleName);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		if(sitecoreImageVideoConfiguration.equals("image")) {
			responseFromPage = editImageDAM( byImageBrowseDAM, byDamImageLink);
			if (!responseFromPage.isTrue())return responseFromPage;
			image = responseFromPage.getExtentMessage();
			WebElement checkVideo = isClickable(bySitecoreVideoCheckBox);
			if(checkVideo==null) return new ResponseFromPage(false,"check video is not clickable");
			if(getAttribute(checkVideo,"checked")!=null) 
				click(checkVideo);
		}			
		if(sitecoreImageVideoConfiguration.equals("video")) {
			responseFromPage = editVideo(bySplitCardInsertExternalLink,sitecoreExternalLinkVideoUrl,bySitecoreVideoCheckBox);
			if (!responseFromPage.isTrue())return responseFromPage;
		}
		Thread.sleep(1000);
		responseFromPage = editDetails();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = saveAndApprove("Split Module");
		return new ResponseFromPage(true,"insert details for "+getBrandName()+" is successfull");
	}
	private ResponseFromPage editDetails() throws Exception {
		ResponseFromPage responseFromPage;
		// Eyebrow
		responseFromPage = enterDetails(sitecoreEyeBrow, "Eyebrow", bySitecoreEyebrow);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Title
		responseFromPage = enterDetails(sitecoreTitle, "Title", bySitecoreTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Body Text
		responseFromPage = editBodyText(sitecoreBodyText,"body text for split module",bySitecoreShowEditor);
		if (!responseFromPage.isTrue())return responseFromPage;		
		// Primary CTA
		responseFromPage = editCTA(sitecorePrimaryCtaUrl,"Split Module","Primary",bySitecorePrimaryCTA);
		if (!responseFromPage.isTrue())return responseFromPage;
		// SecondaryCTA		
		responseFromPage = editCTA(sitecoreSecondaryCtaUrl,"Split Module","Secondary",bySitecoreSecondaryCTA);
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true,"details are entered successfully");
	}
	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		return responseFromPage;
	}
	public ResponseFromPage verifyDetails() throws Exception {
		ResponseFromPage responseFromPage;
		Thread.sleep(5000);
		// Eyebrow 
		responseFromPage = verifyDetail(sitecoreEyeBrow,"eyebrow",byVerifyEyebrow);
		if (!responseFromPage.isTrue())return responseFromPage;	
		Thread.sleep(2000);
		responseFromPage = verifyDetail(sitecoreTitle, "Title", byVerifyTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Body Text 
		Thread.sleep(2000);
		responseFromPage = verifyDetail(sitecoreBodyText,"body text for split module",byVerifyBodyText);
		if (!responseFromPage.isTrue())return responseFromPage;		
		// Primary CTA 
		Thread.sleep(2000);
		responseFromPage = verifyCTA(verifyPrimaryCTATitle,"Split Module","Primary",byVerifyPrimaryCTA);
		if (!responseFromPage.isTrue())return responseFromPage;
		browseBack();
		// SecondaryCTA	
		Thread.sleep(2000);	
		responseFromPage = verifyCTA(verifySecondaryCTATitle,"Split Module","Secondary",byVerifySecondaryCTA);
		if (!responseFromPage.isTrue())return responseFromPage;
		browseBack();
		return new ResponseFromPage(true,"details are verified successfully in frontend");
	}
	public ResponseFromPage verifyImage()throws Exception {
		if(sitecoreSplitModuleType.equals("single")&&sitecoreImageVideoConfiguration.equals("video"))
			return new ResponseFromPage(true,"image verification is not applicable ");
		ResponseFromPage responseFromPage = new ResponseFromPage(true,"image is verified successfully in frontend");
		WebElement imageFrontend = isPresent(By.xpath(damVerifyImagePrefix+image+damVerifyImageSuffix));
		if (imageFrontend == null) 
			return new ResponseFromPage(false,"image is not matching backend expected image: "+image);		
		return responseFromPage;		
	}
	public ResponseFromPage verifyVideo()throws Exception {
		ResponseFromPage responseFromPage;
		if(sitecoreSplitModuleType.equals("single")) {
			responseFromPage = verifyVideoSingle();
		}
		else {
			responseFromPage = verifyVideoDual();
		}			
		return responseFromPage;
	}
	public ResponseFromPage verifyVideoSingle()throws Exception {
		if(sitecoreImageVideoConfiguration.equals("image"))
			return new ResponseFromPage(true,"video verification is not applicable ");
		ResponseFromPage responseFromPage;
		responseFromPage = verifyVideoScrollDown(byVerifyCarouselPlay, byVerifyIframeVideo, byVerifyCurrentTime);
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true,"video is verified successfully in frontend");
//		refresh();
//		ResponseFromPage responseFromPage;
//		String currentTimeBefore="0:00";
//		String currentTimeAfter;
//		double difference;
//		Thread.sleep(3000);
//		responseFromPage = clickButton("Carousel Play",byVerifyCarouselPlay);
//		if (!responseFromPage.isTrue())return responseFromPage;
////		scrollBottom();
//		Thread.sleep(5000);
////		scrollTop();
//		responseFromPage = clickButton("Video Pause",byVerifyIframeVideo);
//		if (!responseFromPage.isTrue())return responseFromPage;
//		responseFromPage = getCurrentTime(byVerifyCurrentTime);
//		if (!responseFromPage.isTrue())return responseFromPage;
//		currentTimeAfter = responseFromPage.getMessage();
//		System.out.println(currentTimeAfter);
//		difference = getTimeDifference(currentTimeBefore, currentTimeAfter);
//		System.out.println("difference is "+difference);
//		if(difference<4) return new ResponseFromPage(false,"video dint pause when navigated down");
//		Thread.sleep(1000);
//		return new ResponseFromPage(true,"video is verified successfully in frontend");
	}
//	public ResponseFromPage verifyVideoDual()throws Exception {
//		refresh();
//		ResponseFromPage responseFromPage; 
//		String currentTimeBefore="0:00";
//		String currentTimeAfter;
//		double difference;
//		Thread.sleep(3000);
//		responseFromPage = clickButton("Carousel navigate right",byVerifyCarouselRight);
//		if (!responseFromPage.isTrue())return responseFromPage;
//		Thread.sleep(3000);
//		responseFromPage = clickButton("Carousel Play",byVerifyCarouselPlay);
//		if (!responseFromPage.isTrue())return responseFromPage;
//		Thread.sleep(500);
//		responseFromPage = clickButton("Carousel navigate left",byVerifyCarouselLeft);
//		if (!responseFromPage.isTrue())return responseFromPage;
//		Thread.sleep(5000);
//		responseFromPage = clickButton("Carousel navigate right",byVerifyCarouselRight);
//		if (!responseFromPage.isTrue())return responseFromPage;
//		Thread.sleep(1000);
//		responseFromPage = getCurrentTime(byVerifyCurrentTime);
//		if (!responseFromPage.isTrue())return responseFromPage;
//		currentTimeAfter = responseFromPage.getMessage();
//		System.out.println(currentTimeAfter);
//		difference = getTimeDifference(currentTimeBefore, currentTimeAfter);
//		System.out.println("difference is "+difference);
//		if(difference>5) return new ResponseFromPage(false,"video dint pause when carousel has navigated");
//		Thread.sleep(1000);
//		return new ResponseFromPage(true,"video is verified successfully in frontend");	
//	}
	public ResponseFromPage verifyVideoDual()throws Exception {
		refresh();
		ResponseFromPage responseFromPage; 
		String currentTimeBefore="0:00";
		String currentTimeAfter;
		double difference;
		Thread.sleep(3000);
		responseFromPage = clickButton("Carousel navigate right",byVerifyCarouselRight);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		responseFromPage = clickButton("Carousel Play",byVerifyCarouselPlay);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(500);
		responseFromPage = clickButton("Carousel navigate left",byVerifyCarouselLeft);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		responseFromPage = clickButton("Carousel navigate right",byVerifyCarouselRight);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = getCurrentTime(byVerifyCurrentTime);
		if (!responseFromPage.isTrue())return responseFromPage;
		currentTimeAfter = responseFromPage.getMessage();
		System.out.println(currentTimeAfter);
		difference = getTimeDifference(currentTimeBefore, currentTimeAfter);
		System.out.println("difference is "+difference);
		if(difference>5) return new ResponseFromPage(false,"video dint pause when carousel has navigated");
		Thread.sleep(1000);
		return new ResponseFromPage(true,"video is verified successfully in frontend");	
	}
	private ResponseFromPage getCurrentTime(By byCurrentTime) throws Exception{
		WebElement element;
		String currentTime;
		boolean isSwitchFrame;
		isSwitchFrame=switchToFrameBy(byVerifyIframeVideo);
		if(!isSwitchFrame) return new ResponseFromPage(false,"verifying the video in split module of "+getBrandName()+" failed: cannot switch to parent iframe");
		element = isPresent(byCurrentTime);
		if(element!=null) {
//			clickByJs("video", By.xpath("//div[@id='player']"));
//			WebElement player = isPresent(By.xpath("//div[@aria-label='YouTube Video Player']"));
//			if(player!=null) {
//				System.out.println("player is present");
//				clickByJs("player",player);
//			}
			currentTime=getText(element);
//			Thread.sleep(1000);
			System.out.println("current time is  "+currentTime);
			isSwitchFrame=returnToDefaultContent();
			if(!isSwitchFrame) return new ResponseFromPage(false,"verifying the video in split module of "+getBrandName()+" failed: cannot switch to default content");
			return new ResponseFromPage(true,currentTime);
		}
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"verifying the video in split module of "+getBrandName()+" failed: cannot switch to default content");
		return new ResponseFromPage(false,"current time cannot be extracted");
	}
	private double getTimeDifference(String beforeTime, String afterTime) throws Exception{
		System.out.println("#####################");
		System.out.println("before time: "+beforeTime);
		System.out.println("after time: "+ afterTime);
		 DateFormat formatter = new SimpleDateFormat("mm:ss");
		 Date dateBefore = (Date)formatter.parse(beforeTime);
		 Date dateAfter = (Date)formatter.parse(afterTime);
		 double difference = (double)(dateAfter.getTime()-dateBefore.getTime())/1000.0;
		 return difference;
		  
	}
}
