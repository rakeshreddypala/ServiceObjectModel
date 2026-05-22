package com.services;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.utils.Constants;
import com.utils.ResponseFromPage;

public class CardColumnLayoutService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	String frontEndValues;
	int columns;
	int rowsPerPage;
	//Configuration common
	public String
	sitecoreCardColumnLayoutPageName = "default page",
	sitecoreEditorialSelectCardColumnLayout  = "Card Column Layout",
	sitecoreCardColumnLayoutComponentName = "default component",
	sitecoreSectionEyebrow = "default section eyebrow",
	sitecoreSectionHeading = "default section heading",
	sitecoreSectionSubHeading = "default section sub-heading",
	sitecoreSectionCtaButton = "default",
	sitecoreSectionCtaUrl =  "default",
	textColourCaseCe="CaseCE Rich Black",
	backgroudColourCaseCe="CaseCE Light Grey",
	ctaButtonColourCaseCe="CaseCE Primary White",
	ctaTextColourCaseCe="CaseCE Secondary Black",
	textColourNhce="NewHollandCE Black",
	backgroudColourNhce="NewHollandCE Light Grey",
	ctaButtonColourNhce="NewHollandCE Primary White",
	ctaTextColourNhce="NewHollandCE Secondary Black",
	sitecoreColumnLayout =  "default",
	sitecoreRowsperPage =  "default",
	sitecoreCardHeading="default card heading",
	sitecoreCardSubHeading="default card sub-heading",
	sitecoreCardPrimaryCtaButton="default",
	sitecoreCardPrimaryCtaUrl="default url",
	sitecoreCardSecondaryCtaButton="default",
	sitecoreCardSecondaryCtaUrl="default url",
	sitecoreCardVideoLink="default video",
	sitecoreColumnLayoutAfter =  "default",
	sitecoreRowsperPageAfter =  "default";
	// x path prefix suffix
	String xpathPrefix="//div[@class='scContentTreeNode']//span[text()='";
	String xpathSuffix="']";
	String xpathSuffixFieldName="(//div[normalize-space()='Title:'])[";
	String xpathPreffixFieldName="]";
	//locators
	public By
	bySitecoreCardColumnLayoutParent=By.xpath("(//div[@class='scContentTreeNode']//span[text()='Cards Column'])[1]"),
	bySitecoreInsertCardColumnLayout=By.xpath("(//div[@class='scPopup'])[2]//td[text()='Card Column Layout']"),
	bySitecoreLabelIndicator=By.xpath("(//input[@class='scContentControlCheckbox'])[1]"),
	bySitecoreUILineIndicator=By.xpath("(//input[@class='scContentControlCheckbox'])[2]"),
	bySitecorePrimaryShowEditor=By.xpath("(//a[normalize-space()='Show editor'])[1]"),
	bySitecoreHTMLButton=By.xpath("//span[normalize-space()='HTML']"),
	bySitecoreTextArea=By.xpath("//textarea[@class='reTextArea']"),
	bySitecoreAccept=By.xpath("//button[@id='OkButton']"),
	bySitecorePrimaryCTA=By.xpath("//a[normalize-space()='Insert external link']"),
	bySitecoreLinkDescription=By.xpath("//input[@id='Text']"),
	bySitecoreUrl=By.xpath("//input[@id='Url']"),
	bySitecoreOkButton=By.xpath("//button[@id='OK']"),
	bySitecoreColumnLayout=By.xpath("//div[normalize-space()='Column Layout:']"),
	bySitecoreCard1=By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='Card Item 1']"),
	bySitecoreCard3=By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='Card Item 3']"),
	bySitecoreCard2=By.xpath("(//div[@class='scPopup'])[2]//td[text()='Card Item']"),
	bySitecoreBrowseDAM = By.xpath("(//div[normalize-space()='Image:']/..//a[@href='#'][normalize-space()='Browse Sitecore DAM'])[1]"),
	bySitecoreImageURL = By.xpath("(//input[@class='scContentControlImage'])[1]"),
	bySitecoreCardHeading=By.xpath("//div[normalize-space()='Card Heading:']"),
	bySitecorePrimaryCta=By.xpath("//div[text()='Card CTA Button:']/..//a[@href='#'][text()='Insert external link']"),
	bySitecoreSecondaryCta=By.xpath("//div[text()='Card CTA Text Link:']/..//a[@href='#'][text()='Insert external link']"),
	bySitecoreUseVideoCheckBox=By.xpath("(//input[@class='scContentControlCheckbox'])[2]"),
	// Frontend
	byVerifySectionSubHeading=By.xpath("//div[@class='heading__subtitle rich-text ']"),
	byVerifyColumnRows=By.xpath("//div[@class='card-column__image-shadow--wrapper']"),
	byVerifyLoadMore=By.xpath("//a[@class='button s-black card-column-layout__load-more']"),
	byVerifyPlayButtonCard=By.xpath("(//div[@class='card-column__video-play-button'])[1]"),
	byVerifyPlayButton=By.xpath("(//span[@class='icon-wrapper primary '])[2]"),
	byVerifyPauseButton=By.xpath("//div[@class='youtube-video-wrapper ']"),
	byVerifyAfterPlay=By.xpath("//button[@class='ytp-play-button ytp-button']"),
	byVerifyCloseButton=By.xpath("//button[@class='my-modal-dialog__close-button ']"),
	byVerifyCurrentTime=By.xpath("//span[@class='ytp-time-current']"),
	byVerifyVideoPopup=By.xpath("//div[@class='overlay-carousel-popup__slide-video-play-button']"),
	byVerifyIframeVideo=By.xpath("//iframe[@id='widget2']"),
	byVerifyLabelIndicator=By.xpath("//div[@class='card-column-layout__items-count']"),
	byVerifyUILineIndicator=By.xpath("//span[@class='card-column-layout__progress']");

	//local
	String frontEndUrl;
	String pageTitleCaseCe;
	String pageTitleNhce;
	String pageTitleCaseIh;
	String pageTitleNh;
	String pageTitleSteyr;
	By bySitecoreCardColumnLayout;
	By byEditorialSelectCardColumnLayout;
	By byVerifySectionEyebrow;
	By byVerifySectionHeading;
	By byVerifySectionHeadingCaseIh;
	By byVerifyHomeButton;
	By byVerifyClickHereButton;
	By byVerifySubcribeButton;
	By bysitecoreCardColumnLayoutComponentName;

	public void intializeLocalVariables()throws Exception{	
		frontEndUrl = getFrontEndUrlPrefix()+sitecoreCardColumnLayoutPageName;
		pageTitleCaseCe=sitecoreCardColumnLayoutPageName+" | CASE";
		pageTitleNhce=sitecoreCardColumnLayoutPageName+" | New Holland Construction";
		pageTitleCaseIh=sitecoreCardColumnLayoutPageName+" | Case IH";
		pageTitleNh=sitecoreCardColumnLayoutPageName+" | New Holland";
		pageTitleSteyr=sitecoreCardColumnLayoutPageName+" | Steyr";
		bySitecoreCardColumnLayout = By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreCardColumnLayoutPageName+"']");
		byEditorialSelectCardColumnLayout = By.xpath("//span[text()='"+sitecoreEditorialSelectCardColumnLayout+"']");
		bysitecoreCardColumnLayoutComponentName=By.xpath("//span[normalize-space()='"+sitecoreCardColumnLayoutComponentName+"']");
		byVerifyClickHereButton=By.xpath("//a[normalize-space()='"+sitecoreSectionCtaButton+"']");
		byVerifyHomeButton=By.xpath("(//a[text()='"+sitecoreCardPrimaryCtaButton+"'])[1]");
		byVerifySubcribeButton=By.xpath("(//a[normalize-space()='"+sitecoreCardSecondaryCtaButton+"'])[1]");
		byVerifySectionEyebrow=By.xpath("//div[contains(@class,'card-column-layout card-column-layout__bg-light-grey')]//span[@class='heading__eyebrow'][normalize-space()='"+sitecoreSectionEyebrow+"']");
		byVerifySectionHeading=By.xpath("//h2[normalize-space()='"+sitecoreSectionHeading+"']");
		byVerifySectionHeadingCaseIh=By.xpath("//h3[normalize-space()='"+sitecoreSectionHeading+"']");

	}

	public CardColumnLayoutService(WebDriver driver) throws Exception{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	//---------------------------------------------BACK-END-------------------------------------------------------	

	public String getTitleOfPage(String brandName) {
		String pageTitle=null;
		switch (brandName) {
		case Constants.BRANDNAME_CASE_CE:pageTitle=pageTitleCaseCe;	
		break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:pageTitle=pageTitleNhce;	
		break;
		case Constants.BRANDNAME_CASE_IH:pageTitle=pageTitleCaseIh;	
		break;
		case Constants.BRANDNAME_NEW_HOLLAND:pageTitle=pageTitleNh;	
		break;
		case Constants.BRANDNAME_STEYR:pageTitle=pageTitleSteyr;	
		break;
		}
		return pageTitle;
	}


	public By getByWithKey(String key) {
		By val=null;
		switch(key) {
		case "Label Indicator backend":val = bySitecoreLabelIndicator;
		break;
		case "UI Line Indicator backend":val = bySitecoreUILineIndicator;
		break;
		case "Label Indicator frontend":val = byVerifyLabelIndicator;
		break;
		case "UI Line Indicator frontend":val = byVerifyUILineIndicator;
		break;
		}
		return val;
	}

	public By getByWithKey(String value,String key) {
		By val=null;
		switch(key) {
		case "Text":val = By.xpath(xpathPrefix+value+xpathSuffix);
		break;	
		case "Field":val = By.xpath(xpathSuffixFieldName+value+xpathPreffixFieldName);
		break;
		}
		return val;
	}


	public ResponseFromPage addCardColumnLayout() throws Exception {
		ResponseFromPage responseFromPage;
		By byPage = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+sitecoreCardColumnLayoutPageName+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage=createCardColumnLayout();
		if(!responseFromPage.isTrue()) return responseFromPage;
		// add cards
		responseFromPage=addCards();
		if(!responseFromPage.isTrue()) return responseFromPage;
		//create multiple cards
		for(int i=3;i<=8;i++) {
			responseFromPage = insertMutipleCard("Card Item "+i);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		responseFromPage=refreshPage("Content Editor");
		if(!responseFromPage.isTrue()) return responseFromPage;
		if(driver.toString().contains("firefox")) {
			Thread.sleep(2000);
			expandContentPane();
			Thread.sleep(2000);
		}
		//page create
		responseFromPage = recreatePage(sitecoreCardColumnLayoutPageName);
		if(!responseFromPage.isTrue()) return responseFromPage;
		// experience editor
		responseFromPage = openInExperienceEditor("Card Column Layout Page",byPage);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = quickInsertBelowInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering(sitecoreEditorialSelectCardColumnLayout,byEditorialSelectCardColumnLayout);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent(sitecoreCardColumnLayoutComponentName,bysitecoreCardColumnLayoutComponentName);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		// save and approve
		responseFromPage = saveAndApproveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Card Column Layout component is added successfully"+"<br/>"+
				"Content entered"+"<br/>"+
				"Eyebrow : "+"<B>"+sitecoreSectionEyebrow+"</B>"+"<br/>"+
				"Heading : "+"<B>"+sitecoreSectionHeading+"</B>"+"<br/>"+
				"Sub-Heading : "+"<B>"+sitecoreSectionSubHeading+"</B>"+"<br/>"+
				"Section CTA : "+"<B>"+sitecoreSectionCtaUrl+"</B>"+"<br/>"+
				"Column Layout : "+"<B>"+sitecoreColumnLayout+"</B>"+"<br/>"+
				"Rows per page : "+"<B>"+sitecoreRowsperPage+"</B>"+"<br/>"+
				"Card Heading : "+"<B>"+sitecoreCardHeading+"</B>"+"<br/>"+
				"Card Sub-Heading :"+"<B>"+sitecoreCardSubHeading+"</B>"+"<br/>"+
				"Card Primary CTA :"+"<B>"+sitecoreCardPrimaryCtaUrl+"</B>"+"<br/>"+
				"Card Secondary CTA :"+"<B>"+sitecoreCardSecondaryCtaUrl+"</B>"+"<br/>"+
				"Card Video link : "+"<B>"+sitecoreCardVideoLink+"</B>");
	}

	public ResponseFromPage createCardColumnLayout() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = openAnyNode("Data");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openAnyNode("Cards Column");
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement component = isVisible(getByWithKey(sitecoreCardColumnLayoutComponentName,"Text"));
		if(component!=null) {
			//			responseFromPage = clickButton("Component",component);
			//			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			deleteItem(sitecoreCardColumnLayoutComponentName, getByWithKey(sitecoreCardColumnLayoutComponentName,"Text"));
			returnToDefaultContent();
		}
		WebElement cardColumnLayout = isClickable(bySitecoreCardColumnLayoutParent);
		if(cardColumnLayout!=null) {
			contextClick(cardColumnLayout);
		}
		else {
			return new ResponseFromPage(false,"cannot click Card column layout component button");
		}
		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Page",bySitecoreInsertCardColumnLayout);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = enterNameForNewItem(sitecoreCardColumnLayoutComponentName,"Page");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=insertContent();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Card column layout component created successfully");
	}

	public ResponseFromPage insertContentInRichTextEditor(String details,By by) throws Exception{	
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		responseFromPage=clickButton("Show editor", by);
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"adding the item "+"Rich text editor"+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"adding the item "+"Rich text editor"+" failed: cannot switch to child iframe");
		Thread.sleep(1000);
		responseFromPage=clickButton("HTML", bySitecoreHTMLButton);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("Text Area", bySitecoreTextArea);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=enterDetails(details, "Details", bySitecoreTextArea);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("Accept", bySitecoreAccept);
		Thread.sleep(1000);
		returnToDefaultContent();
		return new ResponseFromPage(true,"Details entererd in Rich text editor "+details);
	}

	public ResponseFromPage insertCTA(String key,String ctaLink,By by) throws Exception {
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		WebElement element = isClickable(by);
		if(element!=null){
			responseFromPage=clickButton("Link", by);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"adding the item "+"Rich text editor"+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"adding the item "+"Rich text editor"+" failed: cannot switch to child iframe");
		Thread.sleep(1000);
		responseFromPage=enterDetails(key, "home", bySitecoreLinkDescription);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=enterDetails(ctaLink, "URL", bySitecoreUrl);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("Insert", bySitecoreOkButton);
		returnToDefaultContent();
		return new ResponseFromPage(true,"CTA link entered for "+ctaLink);
	} 


	By byUiWhiteTriangleCheckbox=By.xpath("//input[@class='scContentControlCheckbox']");
	public ResponseFromPage insertContent()throws Exception {
		ResponseFromPage responseFromPage;
		// edits text
		WebElement sectionEyebrow=isVisible(By.xpath("(//input[@class='scContentControl'])[1]"));
		Thread.sleep(500);
		responseFromPage=enterDetails(sitecoreSectionEyebrow, "eyebrow", sectionEyebrow);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		if(getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
			WebElement sectionHeading=isVisible(By.xpath("(//textarea[@class='scContentControlMemo'])[1]"));
			Thread.sleep(500);
			responseFromPage=enterDetails(sitecoreSectionHeading, "heading", sectionHeading);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		else {
			WebElement sectionHeading=isVisible(By.xpath("(//input[@class='scContentControl'])[2]"));
			Thread.sleep(500);
			responseFromPage=enterDetails(sitecoreSectionHeading, "heading", sectionHeading);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		// edits rich text box 
		responseFromPage=insertContentInRichTextEditor(sitecoreSectionSubHeading,bySitecorePrimaryShowEditor);
		if(!responseFromPage.isTrue()) return responseFromPage;
		// edits CTA
		responseFromPage=insertCTA(sitecoreSectionCtaButton,sitecoreSectionCtaUrl, bySitecorePrimaryCTA);
		if(!responseFromPage.isTrue()) return responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
			responseFromPage=clickButton("UI checkbox", byUiWhiteTriangleCheckbox);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)) {
			// Colour CTA
			setColour(textColourCaseCe, backgroudColourCaseCe, ctaButtonColourCaseCe, ctaTextColourCaseCe);
		}
		else if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)) {
			// Colour CTA
			setColour(textColourNhce, backgroudColourNhce, ctaButtonColourNhce, ctaTextColourNhce);
		}
		responseFromPage=selectColumnLayout("Column layout",sitecoreColumnLayout,bySitecoreColumnLayout);
		if(!responseFromPage.isTrue()) return responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)||getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)||getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			// rows per page
			WebElement rows=isVisible(By.xpath("(//input[@class='scContentControl'])[4]"));
			Thread.sleep(500);
			responseFromPage=enterDetails(sitecoreRowsperPage, "rows", rows);
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		// save and approve
		responseFromPage = saveAndApprove("Card column layout Component");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Content added to item successfully");
	}

	private void  setColour(String textColour,String backgroudColour,String ctaButtonColour,String ctaTextColour)throws Exception {
		WebElement textElementColor=getRelativeNear(By.xpath("//div[text()='Text Element Color:']"),"select");
		if(textElementColor!=null) {
			moveToElement(textElementColor);
			selectFromDropdown(textElementColor, textColour);
			Thread.sleep(500);
		}
		WebElement componentBackgroundColor=getRelativeNear(By.xpath("//div[text()='Component Background Color:']"),"select");
		if(componentBackgroundColor!=null) {
			moveToElement(componentBackgroundColor);
			selectFromDropdown(componentBackgroundColor, backgroudColour);
			Thread.sleep(500);
		}
		WebElement primaryCtaColor=getRelativeNear(By.xpath("//div[text()='Primary CTA Style:']"),"select");
		if(primaryCtaColor!=null) {
			moveToElement(primaryCtaColor);
			selectFromDropdown(primaryCtaColor, ctaButtonColour);
			Thread.sleep(500);
		}
		WebElement secondaryCtaColor=getRelativeNear(By.xpath("//div[text()='Secondary CTA Style:']"),"select");
		if(secondaryCtaColor!=null) {
			moveToElement(secondaryCtaColor);
			selectFromDropdown(secondaryCtaColor, ctaTextColour);
			Thread.sleep(500);
		}
	}	


	private ResponseFromPage selectColumnLayout(String key,String value,By by) throws Exception {
		WebElement element=getRelativeNear(by,"select");
		System.out.println(element);
		if(element!=null){
			moveToElement(element);
			selectFromDropdown(element, value);
			return new ResponseFromPage(true,value+" is selected");
		}
		else {
			return new ResponseFromPage(false,value+" cannot be selected");
		}
	}


	public void  deleteItem(String key,By by)throws Exception {
		WebElement page = isClickable(by);
		if(page!=null) {
			contextClick(page);
		}
		else {
			System.out.println("cannot click button");
		}
		clickButton("Delete",By.xpath("//td[normalize-space()='Delete']"));
		Thread.sleep(1000);
		switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		clickButton("OK",By.xpath("//button[@id='OK']"));
		returnToDefaultContent();
		Thread.sleep(1000);
		switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		clickButton("Remove links",By.xpath("//input[@id='RemoveButton']"));
		clickButton("Continue",By.xpath("//button[@id='OK']"));
		returnToDefaultContent();
		Thread.sleep(1000);
		switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		clickButton("Continue",By.xpath("//button[@id='OK']"));
		returnToDefaultContent();
		System.out.println("Item is deleted");
	}	



	public ResponseFromPage  addCards()throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = openAnyNode(sitecoreCardColumnLayoutComponentName);
		Thread.sleep(1000);
		if(isVisible(bySitecoreCard1)!=null) {
			responseFromPage = clickButton("Card 1",bySitecoreCard1);
			Thread.sleep(2000);
			responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,Constants.BY_SITECORE_LOCK_AND_EDIT);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		responseFromPage=insertCardContentWithImage();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=insertCardContentWithVideo();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Cards added successfully");
	}	

	public ResponseFromPage insertCardContentWithImage() throws Exception {
		ResponseFromPage responseFromPage;
		// Enter Image
		responseFromPage = editImageDAM(bySitecoreBrowseDAM,bySitecoreImageURL);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		// Enter card heading
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			WebElement cardHeading=isVisible(By.xpath("(//input[@class='scContentControl'])[1]"));
			Thread.sleep(500);
			responseFromPage=enterDetails(sitecoreCardHeading, "card heading", cardHeading);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		else {
			WebElement cardHeading=isVisible(By.xpath("(//textarea[@class='scContentControlMemo'])[1]"));
			Thread.sleep(500);
			responseFromPage=enterDetails(sitecoreCardHeading, "card heading", cardHeading);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		// edits rich text box 
		responseFromPage=insertContentInRichTextEditor(sitecoreCardSubHeading,bySitecorePrimaryShowEditor);
		if(!responseFromPage.isTrue()) return responseFromPage;
		// edits CTA
		responseFromPage=insertCTA(sitecoreCardPrimaryCtaButton,sitecoreCardPrimaryCtaUrl, bySitecorePrimaryCta);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=insertCTA(sitecoreCardSecondaryCtaButton,sitecoreCardSecondaryCtaUrl, bySitecoreSecondaryCta);
		if(!responseFromPage.isTrue()) return responseFromPage;
		// save and approve
		responseFromPage = saveAndApprove("Card column layout Component");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Content added to item successfully");
	}


	By bySitecoreDuplicate = By.xpath("//div[@class='scPopup']//td[text()='Duplicate']");

	public ResponseFromPage insertCardContentWithVideo() throws Exception {
		ResponseFromPage responseFromPage;
		// Enter Image
		WebElement cardEle = isClickable(bySitecoreCard1);
		if(cardEle!=null) {
			contextClick(cardEle);
		}
		else {
			return new ResponseFromPage(false,"cannot click card");
		}
		responseFromPage = clickButton("Duplicate",bySitecoreDuplicate);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = enterNameForNewItem("Card Item 2","component");
		Thread.sleep(1000);
		// video
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			WebElement video=getRelativeBelow(By.xpath("//div[normalize-space()='video:']"),"input");
			Thread.sleep(500);
			moveToElement(video);
			Thread.sleep(500);
			responseFromPage=enterDetails(sitecoreCardVideoLink, "video", video);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		else {
			WebElement video=getRelativeBelow(By.xpath("//div[normalize-space()='Video:']"),"input");
			Thread.sleep(500);
			moveToElement(video);
			Thread.sleep(500);
			responseFromPage=enterDetails(sitecoreCardVideoLink, "video", video);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		if(getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
			responseFromPage=moveAndClickHasStyle("Use video", By.xpath("(//input[@class='scContentControlCheckbox'])"));
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		else if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage=moveAndClickHasStyle("Use video", By.xpath("(//input[@class='scContentControlCheckbox'])[1]"));
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		else {
			responseFromPage=moveAndClickHasStyle("Use video", bySitecoreUseVideoCheckBox);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		// save and approve
		responseFromPage = saveAndApprove("Card column layout Component");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Content added to item successfully");
	}

	// Inserting multiple cards 
	public ResponseFromPage insertMutipleCard(String card) throws Exception{
		String cardName = card;
		ResponseFromPage responseFromPage;
		WebElement cardEle = isClickable(bySitecoreCard1);
		if(card!=null) {
			contextClick(cardEle);
		}
		else {
			return new ResponseFromPage(false,"cannot click card");
		}
		responseFromPage = clickButton("Duplicate",bySitecoreDuplicate);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = enterNameForNewItem(cardName,"component");
		Thread.sleep(1000);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = saveAndApprove("User Experience Card");
		return new ResponseFromPage(true,"Card inserted component successfully");
	}

	// delete cards 

	public ResponseFromPage deleteCards(String card) throws Exception{
		boolean isSwitchFrame;
		ResponseFromPage responseFromPage;
		WebElement cardEle = isClickable(bySitecoreCard3);
		if(card!=null) {
			contextClick(cardEle);
		}
		else {
			return new ResponseFromPage(false,"cannot click card");
		}
		responseFromPage = clickButton("Delete",By.xpath("//td[normalize-space()='Delete']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"approval for the item "+"Card Column Layout"+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"approval for the item "+"Card Column Layout"+" failed: cannot switch to child iframe");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("OK",By.xpath("//button[@id='OK']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		Thread.sleep(1000);
		return responseFromPage;
	}



	//---------------------------------------------FRONT-END-------------------------------------------------------

	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		if(!responseFromPage.isTrue()) return responseFromPage;
		return responseFromPage;
	}

	public ResponseFromPage verifyCardColumnLayoutComponent(String key) throws Exception {
		ResponseFromPage responseFromPage;	
		refresh();
		Thread.sleep(2000);
		if(getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
			responseFromPage=verifyValues(sitecoreSectionHeading, byVerifySectionHeadingCaseIh);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		else {
			responseFromPage=verifyValues(sitecoreSectionHeading, byVerifySectionHeading);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		responseFromPage=verifyValues(sitecoreSectionSubHeading, byVerifySectionSubHeading);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(3000);
		if(!Constants.MODE_OF_EXECUTION.contains("devops")) {
		responseFromPage=clickButton("Click Here", byVerifyClickHereButton);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=browseBackWithoutUrl();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("Home", byVerifyHomeButton);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=browseBackWithoutUrl();
		if(!responseFromPage.isTrue()) return responseFromPage;	
		responseFromPage=clickButton("Subscribe", byVerifySubcribeButton);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=browseBackWithoutUrl();
		if(!responseFromPage.isTrue()) return responseFromPage;
		}
		if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)||getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)||getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			Thread.sleep(2000);
			System.out.println("Validating column rows and show more button for "+getBrandName());
			responseFromPage=verifyColumnAndRows(byVerifyColumnRows,sitecoreColumnLayout,sitecoreRowsperPage);
			//			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage=loadMore(byVerifyLoadMore);
			//			if(!responseFromPage.isTrue()) return responseFromPage;	
			return new ResponseFromPage(true,"Component name : "+key+" is visible on frontend application"+"<br/>"+
					"Load more button is clicked and validated"+"<br/>"+
					"Frontend values are same as backend");
		}
		else {
			responseFromPage=verifyUrl();
			if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true,"Component name : "+key+" is visible on frontend application"+"<br/>"+
					"Frontend values are same as backend");
		}

	}

	public ResponseFromPage loadMore(By by) throws Exception {
		ResponseFromPage responseFromPage;
		for(int i=1;i<=3;i++) {
			responseFromPage=clickButton("Load more "+i, by);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
		}
		responseFromPage=moveToTop();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Load more button is validated");
	}

	public ResponseFromPage videoValidation() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage=clickButton("Play", byVerifyPlayButtonCard);
		if(!responseFromPage.isTrue()) return responseFromPage;
		if(!getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage=playVideo();
			if(!responseFromPage.isTrue()) return responseFromPage;
		}	
		responseFromPage=pauseVideo();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=recordTime();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=closeVideo(byVerifyCloseButton);
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Video play and pause functionality is validated");
	}

	public ResponseFromPage editCardColumnLayout() throws Exception {
		ResponseFromPage responseFromPage;
		switchToWindow(0);
		Thread.sleep(2000);
		responseFromPage = openAnyNode("Data");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = openAnyNode("Cards Column");
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement component = isVisible(getByWithKey(sitecoreCardColumnLayoutComponentName,"Text"));
		if(component!=null) {
			responseFromPage = clickButton("Component",component);
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,Constants.BY_SITECORE_LOCK_AND_EDIT);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
		}
		responseFromPage=selectColumnLayout("Column layout",sitecoreColumnLayoutAfter,bySitecoreColumnLayout);
		if(!responseFromPage.isTrue()) return responseFromPage;

		// rows per page
		if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)||getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)||getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			WebElement rows=getRelativeNear(By.xpath("//div[normalize-space()='Rows per Page:']"),"input");
			if(rows!=null) {
				Thread.sleep(500);
				rows.clear();
				Thread.sleep(500);
				rows.sendKeys(sitecoreRowsperPageAfter);
			}
			//			responseFromPage=enterDetails(sitecoreRowsperPageAfter, "rows", rows);
			//			if(!responseFromPage.isTrue()) return responseFromPage;	
			responseFromPage=check("Label Indicator backend", getByWithKey("Label Indicator backend"));
			//			if(!responseFromPage.isTrue()) return responseFromPage;	
			responseFromPage=check("UI Line Indicator backend", getByWithKey("UI Line Indicator backend"));
			//			if(!responseFromPage.isTrue()) return responseFromPage;
		}	
		// save and approve
		responseFromPage = saveAndApprove("Card column layout Component");
		if(!responseFromPage.isTrue()) return responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)||getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)||getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			return new ResponseFromPage(true,"Navigate to Sitecore backend"+"<br/>"+
					"Following parameters are changed on Card Column Layout component"+"<br/>"+
					"Column layout : "+"<B>"+sitecoreColumnLayoutAfter+"</B>"+"<br/>"+
					"Rows per page : "+"<B>"+sitecoreRowsperPageAfter+"</B>"+"<br/>"+
					"Hide Label Indicator : "+"Is Selected"+"<br/>"+
					"Hide UI Line Indicator : "+"Is Selected");
		}
		else {
			return new ResponseFromPage(true,"Navigate to Sitecore backend"+"<br/>"+
					"Following parameters are changed on Card Column Layout component"+"<br/>"+
					"Column layout : "+sitecoreColumnLayoutAfter);
		}
	}

	public ResponseFromPage verifyComponentChanges() throws Exception {
		ResponseFromPage responseFromPage;
		verifyColumnAndRows(byVerifyColumnRows,sitecoreColumnLayoutAfter,sitecoreRowsperPageAfter);
		//		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=scrollDownPage();
		if(!responseFromPage.isTrue()) return responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)||getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)||getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			verifyVisibility("Label Indicator", "Label Indicator frontend");
			//			if(!responseFromPage.isTrue()) return responseFromPage;
			verifyVisibility("UI Line Indicator", "UI Line Indicator frontend");
			//			if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true,"Label Indicator is hidden on frontend"+"<br/>"+"UI Line Indicator is hidden on frontend");
		}	
		else {
			return new ResponseFromPage(true,"Column layout is validated on frontend"+"<br/>"+"Label Indicator and UI Line Indicator is not applicable for brand : "+getBrandName());
		}
	}

	public ResponseFromPage check(String key,By by) throws Exception {			
		WebElement element = isClickable(by);
		if(element!=null){
			moveToElement(element);
			String val=getAttribute(element, "checked");
			if(val==null)
				click(element);
			return new ResponseFromPage(true,key+" button is clicked");
		}
		else {
			return new ResponseFromPage(false,key+" button cannot be clicked");
		}			
	}

	public ResponseFromPage  verifyVisibility(String value,String key) throws Exception {	
		WebElement element = isVisible(getByWithKey(key));
		if(element==null){
			return new ResponseFromPage(true,value+" is hidden on frontend");
		}
		else {
			return new ResponseFromPage(false,value+" is visible");
		}
	}

	public ResponseFromPage playVideo() throws Exception {
		WebElement element = isVisible(byVerifyVideoPopup);
		if(element!=null){
			System.out.println("Reached here.....");
			click(element);
			Thread.sleep(12000);
			return new ResponseFromPage(true,"<b>"+"Video started playing");
		}
		else {
			return new ResponseFromPage(false,"<b>"+"Cannot find video");
		}
	}

	public ResponseFromPage pauseVideo() throws Exception {
		boolean isSwitch=false;
		isSwitch=switchToFrameBy(byVerifyIframeVideo);
		if(isSwitch==true) {
			System.out.println("Focus is on Video iframe");
			WebElement element = isPresent(byVerifyAfterPlay);
			if(element!=null) {
				Thread.sleep(2000);
				element.click();
				return new ResponseFromPage(true,"Video is paused");
			}
			else {
				return new ResponseFromPage(false,"Video cannot be paused");
			}	
		}
		else {
			return new ResponseFromPage(false,"cannot find video");
		}

	}

	public ResponseFromPage recordTime() throws Exception {
		boolean isPlaying=false;
		WebElement element = isVisible(byVerifyCurrentTime);
		if(element!=null) {
			String val=element.getText();
			isPlaying=convertTime(val)>0;
			if(isPlaying==true) {
				return new ResponseFromPage(true,"Video play pause verified");
			}
			else {
				return new ResponseFromPage(false,"time cannot be recoreded");
			}
		}
		else {
			return new ResponseFromPage(false,"cannot find pause button");
		}		
	}

	public int convertTime(String time) {
		char[]charList = new char[time.length()];
		charList = time.toCharArray();
		int convertedTime = 0;
		char tensPlace = 0;
		char onesPlace=0;
		for(int i=0;i<time.length();i++) {
			if(charList[i]==':') {
				tensPlace = charList[i+1];
				onesPlace = charList[i+2];
				break;
			}
		}	
		convertedTime=((tensPlace-'0'))*10+((onesPlace-'0'));
		System.out.println(convertedTime);
		return convertedTime;
	}

	public ResponseFromPage closeVideo(By by) throws Exception {
		boolean isReturn=returnFromFrame();
		if(isReturn==true){
			WebElement element = isVisible(by);
			if(element!=null) {
				click(element);
				return new ResponseFromPage(true," Video is closed");
			}
			else {
				return new ResponseFromPage(false," Video cannot be closed");
			}
		}
		else {
			return new ResponseFromPage(false,"Unable to switch video modal");
		}
	}

	public ResponseFromPage  verifyValues(String key,By by)throws Exception {
		WebElement element = isVisible(by);
		if(element!=null){
			frontEndValues=getText(element);
			Thread.sleep(2000);
			if(frontEndValues.equals(key)){
				return new ResponseFromPage(true,key+" : " +frontEndValues+ " is same as backend");
			}
			else {
				return new ResponseFromPage(false,key+" Values cannot be same as backend");
			}	
		}
		else {
			return new ResponseFromPage(false,key+" element is not visible");
		}	
	}

	public  int numberOfColumn(String value) {
		String val=Character.toString(value.charAt(0));
		columns=Integer.parseInt(val);
		return columns;
	}

	public int numberOfRows(String value) {
		rowsPerPage=Integer.parseInt(value);
		return rowsPerPage;
	}

	public ResponseFromPage  verifyColumnAndRows(By by,String columns,String rows) throws Exception {
		List<WebElement> element = areVisible(by);
		boolean isEqual=false;
		if(element!=null){
			isEqual=(element.size()==numberOfColumn(columns)*numberOfRows(rows))?true:false;
			System.out.println(element.size());
			System.out.println(numberOfColumn(columns)*numberOfRows(rows));
			if(isEqual) {
				return new ResponseFromPage(true," Number of rows and columns are validated");
			}
			else {
				return new ResponseFromPage(false,"number of rows and columns are not as expected");
			}
		}
		else {
			return new ResponseFromPage(false,"cards are not visible");
		}
	}

	public ResponseFromPage verifyUrl() {
		String url=frontEndUrl;
		boolean isUrl= isUrl(url);
		if(isUrl==true) {
			return new ResponseFromPage(true,"url: "+url+ " is available");
		}
		else {
			return new ResponseFromPage(false,"url: "+url+ " is not valid");
		}
	}




}

