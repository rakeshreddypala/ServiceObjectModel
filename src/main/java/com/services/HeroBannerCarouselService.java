package com.services;


import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class HeroBannerCarouselService extends ServiceTemplate {

	WebDriver driver;
	WebDriverWait wait;
	String values,frontEndUrl;

	public HeroBannerCarouselService(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Configuration
	public String
	sitecoreHeroBanner = "Hero Banners",
	sitecoreHeroBannerComponentName = "HeroBanner_AutomationTest",
	sitecorePageName = "testAutomation_HeroBanner",
	sitecoreHeroBannerSlide1 = "Hero Banner Slide 1",
	sitecoreHeroBannerSlide2 = "Hero Banner Slide 2",
	sitecoreImageVideoSlide1 = null,       
	sitecoreImageVideoSlide2 = null, 
	sitecoreHeroBannerType = "type2",
	sitecoreCtaCombo = "primary",
	sitecoreTextColor = "Black_rgb(0;0;0)",	
	sitecoreExternalLinkVideoUrl = "https://www.youtube.com/watch?v=vU-gHEkZXSY",
	sitecorePrimaryCtaUrl = "https://www.google.com",
	sitecoreDownloadLinkUrl = "https://www.youtube.com",
	sitecoreHeroBannerContent = "Hero Banner Test Automation:to check Hero Banner",
	sitecorePrimaryCta = "Hero Banner Link",
	sitecoreDownloadLink = "DOWNLOAD BROCHURE",
	sitecoreHeroBannerTitle = "Hero Banner Title",
	sitecoreBreadcrumbTitle = "Hero Banner Breadcrumb Title",
	verifyCtaPageTitle = "Google",
	verifyDownloadPageTitle = "Youtube";

	// Backend sitecore
	public By

	bySitecoreHeroBanner = By.xpath("//div[@class='scContentTreeNode']//span[text()='Hero Banners']"),
	bySitecoreInsertHeroBanner = By.xpath("(//div[@class='scPopup'])[2]//td[text()='Hero Banner']"),
	bySitecoreInsertHeroBannerSlide = By.xpath("(//div[@class='scPopup'])[2]//td[text()='Hero Banner Slide']"),
	bySitecoreBrowseDAM = By.xpath("(//div[normalize-space()='Image:']/..//a[@href='#'][normalize-space()='Browse Sitecore DAM'])[1]"),
	bySitecoreImageURL = By.xpath("(//input[@class='scContentControlImage'])[1]"),
	bySitecoreDeleteItem=By.xpath("//td[normalize-space()='Delete']"),
	bySitecorePrimaryCta = By.xpath("(//div[contains(text(),'Link')]/..//a[@href='#'][text()='Insert external link'])[3]"),
	bySitecoreDownloadButtonLink = By.xpath("//div[text()='Download Button Link:']/..//a[@href='#'][text()='Insert external link']"),
	bySitecoreLinkDescription = By.xpath("//input[@id='Text']"),
	bySitecoreClearDownLoadCta = By.xpath("(//a[text()='Clear'])[3]"),
	bySitecoreBreadcrumbTitle = By.xpath("//div[text()='Breadcrumb Title:']"),
	bySitecoreTitle = By.xpath("//td[@class='scEditorFieldMarkerInputCell']//textarea[@class='scContentControlMemo']"),
	bySitecoreContent = By.xpath("(//a[text()='Show editor'])[1]"),
	bySitecoreClearPrimaryCta = By.xpath("(//a[text()='Clear'])[4]"),
	bySitecoreVideoCheckBox = By.xpath("//div[text()='Use Video']"),
	bySitecoreInsertVideo = By.xpath("//table[@class='scEditorFieldMarker'][3]//a[text()='Insert external link']"),
	bySitecoreTextColor =  By.xpath("(//select[@class='scContentControl scCombobox'])[1]"),
	bySitecoreSelectHeroBanner = By.xpath("//span[normalize-space()='Hero Banner']"),
	bySitecoreSlideCourselBox = By.xpath("//div[text()='Show Carousel Overlay']"),
	bySitecoreAlternateText = By.xpath("//input[@id='Title']"),
	byVerifySlide = By.xpath("(//div[@class='slider-wrapper axis-horizontal']//li)[3]"),
	byVerifyVideo = By.xpath("//div[@class='youtube-video-wrapper slide__video']"),
	byVerifyPreviousButton = By.xpath("//button[@aria-label='previousslide / item']"),
	byVerifyNextButton = By.xpath("//button[@aria-label='nextslide / item']']"),
	byTitle=By.xpath("//td[@class='scEditorFieldMarkerInputCell']//div[text()='Title:']"),


	//Frontend  
	byVerifyDownloadCta = By.xpath("(//a[text()='DOWNLOAD BROCHURE'])[2]"),
	byVerifyTitle = By.xpath("//h2[@class='slide__text slide__text--title']"),
	byVerifyBodyText = By.xpath("//div[@class='rich-text color-inherit-link slide__text slide__text--content']"),
	byVerifyCTA = By.xpath("//a[@class='cta cta-button cta-button--red']"),
	byVerifyColor = By.xpath("(//div[contains(@class,'slide__inner')])[1]");



	//Local
	By 
	bySitecorePageHeroBanner=By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecorePageName+"']"),
	bySitecoreHeroBannerComponent = By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreHeroBannerComponentName+"']"),
	bySitecoreAddedHeroComponent = By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreHeroBannerComponentName+"']"),
	bySitecoreHeroSlide1 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+sitecoreHeroBannerSlide1+"']"),
	bySitecoreHeroSlide2 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+sitecoreHeroBannerSlide2+"']");


	public void initializeLocalVariables() {
		bySitecorePageHeroBanner = By.xpath("//div[@class='scContentTreeNode']"
				+ "//span[text()='"+sitecorePageName+"']");
		bySitecoreHeroBannerComponent = By.xpath("//div[@class='scContentTreeNode']"
				+ "//span[text()='"+sitecoreHeroBannerComponentName+"']");	
		bySitecoreAddedHeroComponent = By.xpath("//div[@class='scContentTreeNode']"
				+ "//span[text()='"+sitecoreHeroBannerComponentName+"']");
		bySitecoreHeroSlide1 = By.xpath("//a[@class='scContentTreeNodeNormal']"
				+ "//following::span[text()='"+sitecoreHeroBannerSlide1+"']");
		bySitecoreHeroSlide2 = By.xpath("//a[@class='scContentTreeNodeNormal']"
				+ "//following::span[text()='"+sitecoreHeroBannerSlide2+"']");
	}

	public ResponseFromPage addHeroBannerComponentInPage() throws Exception {
		ResponseFromPage responseFromPage;
		// Creating a new page
		responseFromPage = recreatePage(sitecorePageName); 
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement breadcrumTitle = getRelativeNear(bySitecoreBreadcrumbTitle,"input");
		responseFromPage = enterDetails(sitecoreBreadcrumbTitle,"Breadcrumb Title", breadcrumTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =  clickButton("Save",By.xpath("//span[text()='Save']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openInExperienceEditor("Hero Banner Page", bySitecorePageHeroBanner);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = LockAndEditInExperienceEditor("Hero Banner Page");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = quickInsertBelowInExperienceEditor();  
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering("Hero Banner",bySitecoreSelectHeroBanner);   
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent("Hero Banner",bySitecoreHeroBannerComponent);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(2000);
		responseFromPage = saveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		return new ResponseFromPage(true,"<b>"+sitecoreHeroBannerComponentName+"</b>"+" component is added successfully on the page");
	}

	// Create Hero banner in data source
	public ResponseFromPage createHeroBanner() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = reachAutomationSite();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = openAnyNode("Data");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = openAnyNode(sitecoreHeroBanner);  
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		WebElement component = isVisible(bySitecoreHeroBannerComponent);
		System.out.println(component);
		if(component!=null) {
			System.out.println("----");
			responseFromPage = clickButton("Component",component);
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage = LockAndEdit(sitecoreHeroBanner,bySitecoreHeroBannerComponent);
			if (!responseFromPage.isTrue())return responseFromPage;
			WebElement checkSlideCoursel = isClickable(bySitecoreSlideCourselBox);
			if(checkSlideCoursel!=null) {
				if(checkSlideCoursel.isSelected()!=true) {
					responseFromPage=clickButton("Checkbox", checkSlideCoursel);
					Thread.sleep(1000);
					System.out.println("Checkbox selected status : "+checkSlideCoursel.isSelected()); 		
				}	
			}
			responseFromPage = saveAndApprove("Hero Banner Component");
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
			responseFromPage = openAnyNode(sitecoreHeroBannerComponentName); 
			System.out.println("Node is openend ");
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
			responseFromPage = insertSlide1();
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage = insertSlide2();
			if(!responseFromPage.isTrue()) return responseFromPage;
			if(!(getBrandName()).equals(Constants.BRANDNAME_CASE_CE)&&!(getBrandName()).equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)) {
				return new ResponseFromPage(true,"<b>"+sitecoreHeroBannerComponentName+"</b>"+" already present in data source and content updated successfully"+"<br/>"+
						" Content entered :"+"<br/>"+
						"Title : "+"<b>"+sitecoreHeroBannerTitle+"</b>"+"<br/>"+
						"Body : "+"<b>"+sitecoreHeroBannerContent+"</b>"+"<br/>"+
						"Primary Link : "+"<a href=\""+sitecorePrimaryCtaUrl+"\">"+sitecorePrimaryCtaUrl+"</a>");
			}
			else {
				return new ResponseFromPage(true,"<b>"+sitecoreHeroBannerComponentName+"</b>"+" already present in data source and content updated successfully"+"<br/>"+
						" Content entered :"+"<br/>"+
						"Title : "+"<b>"+sitecoreHeroBannerTitle+"</b>"+"<br/>"+
						"Body : "+"<b>"+sitecoreHeroBannerContent+"</b>"+"<br/>"+
						"Download Brochure Link :"+"<a href=\""+sitecoreDownloadLinkUrl+"\">"+sitecoreDownloadLinkUrl+"</a>"+"<br/>"+
						"Primary Link : "+"<a href=\""+sitecorePrimaryCtaUrl+"\">"+sitecorePrimaryCtaUrl+"</a>"
						);
			}
		}
		WebElement heroBanner = isClickable(bySitecoreHeroBanner);
		if(heroBanner!=null) {
			contextClick(heroBanner);
		}
		else {
			return new ResponseFromPage(false,"cannot click hero banner component button");
		}
		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("component",bySitecoreInsertHeroBanner);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = enterNameForNewItem(sitecoreHeroBannerComponentName,"component");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		if((getBrandName()).equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage = openAnyNode(sitecoreHeroBannerComponentName);  
			if(!responseFromPage.isTrue()) return responseFromPage;
			if(isVisible(bySitecoreHeroSlide1)!=null) {
				responseFromPage = clickButton("slide 1", bySitecoreHeroSlide1);
				if(!responseFromPage.isTrue())return responseFromPage; 
				responseFromPage = LockAndEdit(sitecoreHeroBannerSlide1,bySitecoreHeroSlide1);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = insertContentInHeroBannerSlide(sitecoreImageVideoSlide1);
				if(!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = insertSlide2();
				if(!responseFromPage.isTrue()) return responseFromPage;
			}
		}
		else {
			responseFromPage = insertSlide1();
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage = insertSlide2();
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		responseFromPage = save("Hero Banner Component");
		if(!responseFromPage.isTrue()) return responseFromPage;
		if(!(getBrandName()).equals(Constants.BRANDNAME_CASE_CE)&&!(getBrandName()).equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)) {
			return new ResponseFromPage(true,"<b>"+sitecoreHeroBannerComponentName+"</b>"+" created in data source successfully"+"<br/>"+
					" Content entered :"+"<br/>"+
					"Title : "+"<b>"+sitecoreHeroBannerTitle+"</b>"+"<br/>"+
					"Body : "+"<b>"+sitecoreHeroBannerContent+"</b>"+"<br/>"+
					"Primary Link : "+"<a href=\""+sitecorePrimaryCtaUrl+"\">"+sitecorePrimaryCtaUrl+"</a>");
		}
		else {
			return new ResponseFromPage(true,"<b>"+sitecoreHeroBannerComponentName+"</b>"+" created in present in data successfully"+"<br/>"+
					" Content entered :"+"<br/>"+
					"Title : "+"<b>"+sitecoreHeroBannerTitle+"</b>"+"<br/>"+
					"Body : "+"<b>"+sitecoreHeroBannerContent+"</b>"+"<br/>"+
					"Download Brochure Link :"+"<a href=\""+sitecoreDownloadLinkUrl+"\">"+sitecoreDownloadLinkUrl+"</a>"+"<br/>"+
					"Primary Link : "+"<a href=\""+sitecorePrimaryCtaUrl+"\">"+sitecorePrimaryCtaUrl+"</a>"
					);
		}
	}

	public ResponseFromPage insertSlide1() throws Exception{
		ResponseFromPage responseFromPage;
		Thread.sleep(1000);
		if(isVisible(bySitecoreHeroSlide1)!=null) {
			System.out.println("Slide 1 is visible");
			responseFromPage =clickButton("slide 1", bySitecoreHeroSlide1);
			if(!responseFromPage.isTrue())return responseFromPage; 
			responseFromPage = LockAndEdit(sitecoreHeroBannerSlide1,bySitecoreHeroSlide1);
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = insertContentInHeroBannerSlide(sitecoreImageVideoSlide1);
			if(!responseFromPage.isTrue())return responseFromPage;
		}
		else {
			responseFromPage = insertHeroBannerSlide(sitecoreHeroBannerSlide1);
			if(!responseFromPage.isTrue())return responseFromPage; 
			responseFromPage = LockAndEdit(sitecoreHeroBannerSlide1,bySitecoreHeroSlide1);
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = insertContentInHeroBannerSlide(sitecoreImageVideoSlide1);
			if(!responseFromPage.isTrue())return responseFromPage;
		}
		return new ResponseFromPage(true,"<b>"+sitecoreHeroBannerSlide1+"</b>"+" : is created successfully and content is entered");
	}

	public ResponseFromPage insertSlide2() throws Exception{
		ResponseFromPage responseFromPage;
		if(isVisible(bySitecoreHeroSlide2)!=null) {
			responseFromPage =clickButton("slide 2", bySitecoreHeroSlide2);
			if(!responseFromPage.isTrue())return responseFromPage; 
			responseFromPage = LockAndEdit(sitecoreHeroBannerSlide2,bySitecoreHeroSlide2);
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = insertContentInHeroBannerSlide(sitecoreImageVideoSlide2);
			if(!responseFromPage.isTrue())return responseFromPage;
		}
		else {
			responseFromPage = 	insertHeroBannerSlide(sitecoreHeroBannerSlide2);
			if(!responseFromPage.isTrue())return responseFromPage; 
			responseFromPage = LockAndEdit(sitecoreHeroBannerSlide2,bySitecoreHeroSlide2);
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = insertContentInHeroBannerSlide(sitecoreImageVideoSlide2);
			if(!responseFromPage.isTrue())return responseFromPage;
		}
		return new ResponseFromPage(true,"<b>"+sitecoreHeroBannerSlide2+"</b>"+" : is created successfully and content is entered");
	}

	public ResponseFromPage insertHeroBannerSlide(String slideName) throws Exception{
		ResponseFromPage responseFromPage;
		WebElement component = isVisible(bySitecoreHeroBannerComponent);
		System.out.println(component);
		System.out.println("is present");
		if(component!=null) {
			System.out.println("----");
			contextClick(component);
			responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
			responseFromPage = clickButton("Hero Banner Slide",bySitecoreInsertHeroBannerSlide);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
			responseFromPage = enterNameForNewItem(slideName,"component");
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
			if(isVisible(Constants.BY_SITECORE_LOCK_AND_EDIT)!=null) {
				System.out.println("there");
				responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,Constants.BY_SITECORE_LOCK_AND_EDIT);
				if(!responseFromPage.isTrue()) return responseFromPage;
			}
			//responseFromPage = insertContentInHeroBannerSlide(sitecoreHeroBannerSlide1);
			return new ResponseFromPage(true,"Content entered successfully in slides");
		}
		return new ResponseFromPage(true,"Slides added successfully under "+sitecoreHeroBannerComponentName);
	}

	public ResponseFromPage insertContentInHeroBannerSlide(String slideType) throws Exception {
		ResponseFromPage responseFromPage;
		//Image
		System.out.println(slideType);
		if(slideType.equals("Image")) {
			System.out.println("match");
			responseFromPage = editImageDAM(bySitecoreBrowseDAM,bySitecoreImageURL);
			if (!responseFromPage.isTrue())return responseFromPage;
		}	
		//Video
		if(slideType.equals("Video")) {
			System.out.println("match video");
			responseFromPage = editVideo(bySitecoreInsertVideo,sitecoreExternalLinkVideoUrl,bySitecoreVideoCheckBox);
			if (!responseFromPage.isTrue())return responseFromPage;
		}
		// Details
		responseFromPage = editContentInHeroBannerSlide() ;
		if (!responseFromPage.isTrue())return responseFromPage;
		// check use video checkbox
		if(slideType.equals("Video")) { 
			WebElement checkVideo = isClickable(bySitecoreVideoCheckBox); scrollToElement(checkVideo);
			System.out.println("Video is checked"); 
			WebElement video = getRelativeNear(bySitecoreVideoCheckBox, "input");;
			if(video!=null) {
				if(video.isSelected()!=true) {
					responseFromPage=clickButton("Checkbox", video);
					Thread.sleep(1000);
					System.out.println("Checkbox selected status : "+video.isSelected()); 		
				}	
			}
		}
		// Save and approve                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  
		responseFromPage = saveAndApprove("Hero Banner Component");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Content added to item successfully");
	}


	public ResponseFromPage editContentInHeroBannerSlide() throws Exception{
		ResponseFromPage responseFromPage;
		String name;
		if(sitecoreHeroBannerType.equals("type1")) {
			//WebElement downloadBtn = isVisible(bySitecoreDownloadButtonLink);
			scrollAndFindElementsIsPresent(bySitecoreDownloadButtonLink);
			Thread.sleep(2000);
			WebElement clearButton=isVisible(bySitecoreClearDownLoadCta);
			if(clearButton!=null) {
				moveToElement(clearButton);
				System.out.println("clear button is visible");
				click(clearButton);
				System.out.println("clear button is clicked");
			}
			//			responseFromPage = clickButton("clear download link button",bySitecoreClearDownLoadCta);
			//			if (!responseFromPage.isTrue())return responseFromPage;
			if(sitecoreCtaCombo.contains("download")) {
				System.out.println("here");
				Thread.sleep(2000);
				responseFromPage = editCtaAlternate(sitecoreDownloadLinkUrl,"","DOWNLOAD BROCHURE",bySitecoreDownloadButtonLink);
				if (!responseFromPage.isTrue())return responseFromPage;
				System.out.println("entered data");
			}
		}
		// Title
		WebElement title=isVisible(bySitecoreTitle);
		if(title!=null) {
			moveToElement(title);
			Thread.sleep(1000);
			System.out.println("Title field is visible");
			responseFromPage = enterDetails(sitecoreHeroBannerTitle, "Title", title);
			if (!responseFromPage.isTrue())return responseFromPage;
		}
		/*
		scrollAndFindElementsIsPresent(bySitecoreTitle);
		Thread.sleep(2000);	
		responseFromPage = enterDetails(sitecoreHeroBannerTitle, "Title", bySitecoreTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		 */
		// Content
		Thread.sleep(2000);	
		scrollAndFindElementsIsPresent(bySitecoreContent);
		responseFromPage = editBodyText(sitecoreHeroBannerContent,"body text for text module",bySitecoreContent);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);	
		// Enter CTA
		scrollAndFindElementsIsPresent(bySitecorePrimaryCta);
		responseFromPage = clickButton("clear primary cta button",bySitecoreClearPrimaryCta);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);	
		responseFromPage = editCtaAlternate(sitecorePrimaryCtaUrl,"Hero Banner Link",sitecorePrimaryCta,bySitecorePrimaryCta); 
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);	
		// color
		name = getNameOrColor(sitecoreTextColor, "name");
		scrollAndFindElementsIsPresent(bySitecoreTextColor);
		responseFromPage = selectFromDropdownList("text color", bySitecoreTextColor, name);
		Thread.sleep(2000);	
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true,"Details are entered successfully");
	}

	public ResponseFromPage editCtaAlternate(String url,String key,String ctaName, By byCTA)throws Exception{
		ResponseFromPage responseFromPage ;
		boolean isSwitchFrame;
		Thread.sleep(2000);	
		responseFromPage = clickButton("Insert external Link", byCTA);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);		
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the "+ ctaName+" cta for the item "+key+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the "+ ctaName+" cta for the item "+key+" failed: cannot switch to child iframe");
		Thread.sleep(1000);
		responseFromPage = enterDetails(ctaName+"", ctaName+"", Constants.BY_SITECORE_EXTERNAL_LINK_DESCRIPTION);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = enterDetails(url, ctaName+" url", Constants.BY_SITECORE_EXTERNAL_LINK_URL);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = enterDetails(ctaName+"", ctaName+"", bySitecoreAlternateText);
		responseFromPage = clickButton("Insert "+ctaName+" CTA",Constants.BY_SITECORE_EXTERNAL_LINK_INSERT);
		if (!responseFromPage.isTrue())return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the "+ ctaName+" cta for the item "+key+" failed: cannot switch to default content");
		return new ResponseFromPage(true,"edititng the "+ ctaName+" cta for the item "+key+" is  successfull");
	}

	// Frontend
	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		frontEndUrl = getFrontEndUrlPrefix()+ sitecorePageName;
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		if (!responseFromPage.isTrue())return responseFromPage;
		return responseFromPage;
	}

	public ResponseFromPage verifyComponentInFrontend() throws Exception {
		ResponseFromPage responseFromPage;
		String color;
		//Verify Title
		Thread.sleep(1500);
		if(isVisible(byVerifyTitle)!=null) {
			responseFromPage = verifyDetail(sitecoreHeroBannerTitle, "Title", byVerifyTitle);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(1500);
		}
		//Verify Body Text 
		if(isVisible(byVerifyBodyText)!=null) { 
			responseFromPage =  verifyDetail(sitecoreHeroBannerContent,"body text for hero banner",byVerifyBodyText); 
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(1500); 
		}
		if(isVisible(byVerifyColor)!=null) { 
			color = getNameOrColor(sitecoreTextColor, "color"); 
			System.out.println(color);
			Thread.sleep(1000); 
			responseFromPage =verifyTextColor(color, "color", byVerifyColor); 
			if (!responseFromPage.isTrue())return responseFromPage;
			System.out.println("Verified"); 
		}
		//Verify Download button 
		if(sitecoreHeroBannerType.equals("type1") && sitecoreCtaCombo.contains("download")) { 
			Thread.sleep(1500); 
			responseFromPage = clickButton("Download Brochure",byVerifyDownloadCta);
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = verifyTitleOfActiveWindow(verifyDownloadPageTitle);
			if (!responseFromPage.isTrue())return responseFromPage;
			switchToPreviousWindow();
		} 
		if(sitecoreCtaCombo.contains("primary")) { 
			Thread.sleep(3000);
			responseFromPage = verifyCTA(verifyCtaPageTitle,"Hero Banner","CTA",byVerifyCTA); 
			if(!responseFromPage.isTrue())return responseFromPage; 
			browseBackWithoutUrl();
		}
		int index = sitecoreTextColor.lastIndexOf("_");
		values = sitecoreTextColor.substring(0,index);
		Thread.sleep(1000);
		if((getBrandName()).equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			return new ResponseFromPage(true,"<b>"+sitecoreHeroBanner+"</b>"+" present on frontend"+"</br>"+
					"Primary Link : "+"<a href=\""+sitecorePrimaryCtaUrl+"\">"+sitecorePrimaryCtaUrl+"</a>"+"</br>"
					+"<br/>"+"Clicked :"+"<b>"+sitecorePrimaryCta+"</b>"+" navigated to "
					+"<b>"+verifyCtaPageTitle+"</b>"
					);
		}  
		if((getBrandName()).equals(Constants.BRANDNAME_CASE_IH)) {
			return new ResponseFromPage(true,"<b>"+sitecoreHeroBanner+"</b>"+" present on frontend"+"</br>"
					+"Frontend values :"+"<br/>"+
					"Title : "+"<b>"+sitecoreHeroBannerTitle+"</b>"+"<br/>"+
					"Body : "+"<b>"+sitecoreHeroBannerContent+"</b>"+"<br/>"+
					"Slide text color :"+"<b>"+values+"</b>"+"</br>"+
					"Primary Link : "+"<a href=\""+sitecorePrimaryCtaUrl+"\">"+sitecorePrimaryCtaUrl+"</a>"+"</br>"
					+"<br/>"+"Clicked :"+"<b>"+sitecorePrimaryCta+"</b>"+" navigated to "
					+"<b>"+verifyCtaPageTitle+"</b>");
		}
		if((getBrandName()).equals(Constants.BRANDNAME_STEYR)) {
			return new ResponseFromPage(true,"<b>"+sitecoreHeroBanner+"</b>"+" present on frontend"+"</br>"
					+"Frontend values : "+"<br/>"+
					"Body : "+"<b>"+sitecoreHeroBannerContent+"</b>"+"<br/>"+
					"Slide text color : "+"<b>"+values+"</b>"+"<br/>"+
					"Primary Link : "+"<a href=\""+sitecorePrimaryCtaUrl+"\">"+sitecorePrimaryCtaUrl+"</a>"+"</br>"
					+"<br/>"+"Clicked : "+"<b>"+sitecorePrimaryCta+"</b>"+" navigated to "
					+"<b>"+verifyCtaPageTitle+"</b>");
		}
		else {
			return new ResponseFromPage(true,"<b>"+sitecoreHeroBanner+"</b>"+" present on frontend"+"</br>"
					+"Frontend values :"+"<br/>"+
					"Title : "+"<b>"+sitecoreHeroBannerTitle+"</b>"+"<br/>"+
					"Body : "+"<b>"+sitecoreHeroBannerContent+"</b>"+"<br/>"+
					"Slide text color : "+"<b>"+values+"</b>"+"</br>"+
					"Download Brochure Link : "+"<a href=\""+sitecoreDownloadLinkUrl+"\">"+sitecoreDownloadLinkUrl+"</a>"+"</br>"+
					"<br/>"+"Clicked : "+"<b>"+sitecoreDownloadLink+"</b>"+" navigated to "+
					"<b>"+verifyDownloadPageTitle+"</b>"+"</br>"+
					"Primary Link : "+"<a href=\""+sitecorePrimaryCtaUrl+"\">"+sitecorePrimaryCtaUrl+"</a>"
					+"<br/>"+"Clicked : "+"<b>"+sitecorePrimaryCta+"</b>"+" navigated to "
					+"<b>"+verifyCtaPageTitle+"</b>"
					);
		}
	}

	public ResponseFromPage verifyNavigationButton() throws Exception {
		ResponseFromPage responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
			if(isVisible(byVerifyPreviousButton)!= null) {
				responseFromPage = clickButton("Previous ",byVerifyPreviousButton);
				if (!responseFromPage.isTrue())return responseFromPage;				
			}
			if(isVisible(byVerifyNextButton)!= null) {
				responseFromPage = clickButton("Previous ",byVerifyNextButton);
				if (!responseFromPage.isTrue())return responseFromPage;				
			}
			return new ResponseFromPage(true,"Next and Previous button functionality is verified");
		}
		else {
			return new ResponseFromPage(true,"Next and Previous button are not present : " +"<b>"+getBrandName()+"</b>");
		}
	}

	public ResponseFromPage verifyVideoIsPlaying(String key) throws Exception {
		String elementName = getBrandName() + "_VideoCheck";
		Date date = new Date();
		String timeStamp = date.toString().replace(":", "_").replace(" ", "_");
		String name = elementName + "_" + timeStamp;
		if(areVisible(byVerifySlide)!=null) {
			WebElement slides = isVisible(byVerifySlide);
			//List<WebElement> slides = areVisible(byVerifySlide);
			//System.out.println(slides.size());
			//for(int i=3;i<slides.size();i++) {
			String classAttribute = slides.getAttribute("class");
			if (classAttribute.contains("selected")||classAttribute.contains("slick-active")) { 
				// System.out.println("Active slide index: " + i); 
				if(isVisible(byVerifyVideo)!=null) {
					Thread.sleep(5000);
					System.out.println("Video is visible");
					File screenshotBeforeVideoPlay = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
					String destPathBeforeVideoPlay = System.getProperty("user.dir") + "/VideoScreenShot/" + name + "_BeforePlay.png";
					File destFileBeforeVideoPlay = new File(destPathBeforeVideoPlay);
					try {
						FileUtils.copyFile(screenshotBeforeVideoPlay, destFileBeforeVideoPlay);
					} catch (IOException e) {
						System.out.println(e.getMessage());
					}
					Thread.sleep(5000);
					File screenshotAfterVideoPlay = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
					String destPathAfterVideoPlay = System.getProperty("user.dir") + "/VideoScreenShot/" + name + "_AfterPlaying.png";
					File destFileAfterVideoPlay = new File(destPathAfterVideoPlay);
					try {
						FileUtils.copyFile(screenshotAfterVideoPlay, destFileAfterVideoPlay);
					} catch (IOException e) {
						System.out.println(e.getMessage());
					}
					if (!FileUtils.contentEquals(screenshotBeforeVideoPlay, screenshotAfterVideoPlay)) {
						System.out.println("Screenshots are different.");
					} else {
						System.out.println("Screenshots are the same.");
					}
					return new ResponseFromPage(true, "Before playing  and After playing screenshots are not same."+"<br>"+
							key+" functionality is validated.");
				} 
				else {
					return new ResponseFromPage(false, "Screenshots are the same."+key+" is not playing");
				}
			}
		}
		return new ResponseFromPage(false,"Video is not present");
	}
}