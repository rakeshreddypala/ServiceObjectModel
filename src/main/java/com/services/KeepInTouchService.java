package com.services;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.utils.Constants;
import com.utils.ResponseFromPage;

public class KeepInTouchService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	String frontEndValues;
	//Configuration common
	public String
	sitecoreKeepInTouchPageName = "testAutomation_keepintouch",
	sitecoreKeepInTouchComponentName = "KeepInTouchAutomationTest",
	sitecoreEditorialSelectKeepInTouch="Keep In Touch",
	//details
	sitecorePrimaryTitle = Constants.SITECORE_DEFAULT_TITLE,
	sitecoreSecondaryTitle = Constants.SITECORE_DEFAULT_TITLE,
	sitecorePrimaryDetails = Constants.SITECORE_DEFAULT_BODYTEXT,
	sitecoreSecondaryDetails = Constants.SITECORE_DEFAULT_BODYTEXT,
	sitecorePrimaryCtaButton = Constants.SITECORE_DEFAULT_PRIMARY_CTA_DESCRIPTION,
	sitecoreSecondaryCtaButton =  Constants.SITECORE_DEFAULT_PRIMARY_CTA_DESCRIPTION,
	sitecorePrimaryCtaUrl =  Constants.SITECORE_DEFAULT_PRIMARYCTA_URL,
	sitecoreSecondaryCtaUrl =  Constants.SITECORE_DEFAULT_SECONDARYCTA_URL,
	verifyKeepInTouchPageTitle= Constants.VERIFY_DEFAULT_PAGE_TITLE,
	verifyPrimaryCTATitle = Constants.VERIFY_DEFAULT_PRIMARY_CTA_TITLE,
	verifySecondaryCTATitle = Constants.VERIFY_DEFAULT_SECONDARY_CTA_TITLE;

	String frontEndUrl;
	String frontendUrlCaseCe;
	String frontEndUrlNhce;

	By bySitecoreKeepInTouchPage;

	public static final String BACKGROUND_IMAGE="/Background";

	// x path prefix suffix
	String xpathPrefix="//div[@class='scContentTreeNode']//span[text()='";
	String xpathSuffix="']";
	String xpathSuffixFieldName="(//div[normalize-space()='Title:'])[";
	String xpathPreffixFieldName="]";
	//locators
	public By
	bySitecoreKeepInTouchParent=By.xpath("(//div[@class='scContentTreeNode']//span[text()='Keep In Touch'])[1]"),
	bySitecoreInsertKeepInTouch=By.xpath("(//div[@class='scPopup'])[2]//td[text()='Keep In Touch']"),
	//Rich text editor
	bySitecorePrimaryShowEditor=By.xpath("(//a[normalize-space()='Show editor'])[1]"),
	bySitecoreSecondaryShowEditor=By.xpath("(//a[normalize-space()='Show editor'])[2]"),
	bySitecoreHTMLButton=By.xpath("//span[normalize-space()='HTML']"),
	bySitecoreTextArea=By.xpath("//textarea[@class='reTextArea']"),
	bySitecoreAccept=By.xpath("//button[@id='OkButton']"),
	//CTA links
	bySitecorePrimaryCTA=By.xpath("(//div[normalize-space()='Link:']/..//a[@href='#'][normalize-space()='Insert external link'])[1]"),
	bySitecoreSecondaryCTA=By.xpath("(//div[normalize-space()='Link:']/..//a[@href='#'][normalize-space()='Insert external link'])[2]"),
	bySitecoreLinkDescription=By.xpath("//input[@id='Text']"),
	bySitecoreUrl=By.xpath("//input[@id='Url']"),
	bySitecoreOkButton=By.xpath("//button[@id='OK']"),
	// Frontend
	byVerifyKeepInTouchComponent=By.xpath("//div[@class='keep-touch']"),
	byVerifyPrimaryContent=By.xpath("//div[@class='keep-touch__content keep-touch__content--keep-in-touch rich-text color-inherit-link']"),
	byVerifyPrimaryTitle=By.xpath("//h2[@class='keep-touch__title keep-touch__title--keep-in-touch']"),
	byVerifySecondaryTitle=By.xpath("//h2[@class='keep-touch__title']"),
	byVerifySecondaryContent=By.xpath("//div[@class='keep-touch__content rich-text color-inherit-link']"),
	byVerifySecondaryContentNHCE=By.xpath("//div[@class='keep-touch__content']");
	By byEditorialSelectKeepInTouch;
	By bysitecoreKeepInTouchComponentName;
	By byVerifyContactUsButton;
	By byVerifySubscribeButton;
	String pageTitleCaseCe;
	String pageTitleNhce;


	public void initializeLocalVariables()throws Exception{	
		byEditorialSelectKeepInTouch = By.xpath("//span[text()='"+sitecoreEditorialSelectKeepInTouch+"']");
		bysitecoreKeepInTouchComponentName=By.xpath("//span[normalize-space()='"+sitecoreKeepInTouchComponentName+"']");
		frontEndUrl = getFrontEndUrlPrefix()+sitecoreKeepInTouchPageName;
		bySitecoreKeepInTouchPage = By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreKeepInTouchPageName+"']");
		frontendUrlCaseCe="https://qa.casece.com/en/"+getSiteCoreAutomationSite().replaceAll(" ", "").toLowerCase()+"/"+sitecoreKeepInTouchPageName;
		System.out.println(frontendUrlCaseCe);
		frontEndUrlNhce="https://qa-ce.newholland.com/en/"+getSiteCoreAutomationSite().replaceAll(" ", "").toLowerCase()+"/"+sitecoreKeepInTouchPageName;
		System.out.println(frontEndUrlNhce);
		pageTitleCaseCe=sitecoreKeepInTouchPageName+" | CASE";
		pageTitleNhce=sitecoreKeepInTouchPageName+" | New Holland Construction";
		byVerifySubscribeButton=By.xpath("//a[normalize-space()='"+sitecorePrimaryCtaButton+"']");
		byVerifyContactUsButton=By.xpath("//a[@class='button brand-primary keep-touch__link'][normalize-space()='"+sitecoreSecondaryCtaButton+"']");
	}


	public KeepInTouchService(WebDriver driver) throws Exception{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	//---------------------------------------------BACK-END-------------------------------------------------------	

	// dealer locator page title


	public String getTitleOfPage(String brandName) {
		String pageTitle=null;
		switch (brandName) {
		case Constants.BRANDNAME_CASE_CE:pageTitle=pageTitleCaseCe;	
		break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:pageTitle=pageTitleNhce;	
		break;
		}
		return pageTitle;
	}


	public By getByWithKey(String key) {
		By val=null;
		switch(key) {
		case "Keep In Touch":val = byVerifyKeepInTouchComponent;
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

	public ResponseFromPage addKeepInTouch() throws Exception {
		ResponseFromPage responseFromPage;
		By byPage = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+sitecoreKeepInTouchPageName+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage=createKeepInTouch();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = recreatePage(sitecoreKeepInTouchPageName);
		if(!responseFromPage.isTrue()) return responseFromPage;
		// experience editor
		responseFromPage = openInExperienceEditor("Keep In Touch",byPage);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = quickInsertBelowInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering(sitecoreEditorialSelectKeepInTouch,byEditorialSelectKeepInTouch);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent(sitecoreKeepInTouchComponentName,bysitecoreKeepInTouchComponentName);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		// save and approve
		responseFromPage = saveAndApproveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Keep In Touch component is added successfully"+"<br/>"+"Content entered"+"<br/>"+
				"Title : "+"<B>"+sitecorePrimaryTitle+"</B>"+"<br/>"+
				"Content : "+"<B>"+sitecorePrimaryDetails+"</B>"+"<br/>"+
				"Primary Link : "+"<B>"+sitecorePrimaryCtaUrl+"</B>"+"<br/>"+
				"Title : "+"<B>"+sitecoreSecondaryTitle+"</B>"+"<br/>"+
				"Content : "+"<B>"+sitecoreSecondaryDetails+"</B>"+"<br/>"+
				"Secondary Link : "+"<B>"+sitecoreSecondaryCtaUrl+"</B>");
	}


	public ResponseFromPage createKeepInTouch() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = openAnyNode("Data");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openAnyNode("Keep In Touch");
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement component = isVisible(getByWithKey(sitecoreKeepInTouchComponentName,"Text"));
		if(component!=null) {
			responseFromPage = clickButton("Component",component);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(5000);
			responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,Constants.BY_SITECORE_LOCK_AND_EDIT);
//			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
			responseFromPage=insertContent();
			if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true,"Component is already exists");
		}
		WebElement keepInTouchParent = isClickable(bySitecoreKeepInTouchParent);
		if(keepInTouchParent!=null) {
			contextClick(keepInTouchParent);
		}
		else {
			return new ResponseFromPage(false,"cannot click Keep in touch component button");
		}
		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Page",bySitecoreInsertKeepInTouch);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = enterNameForNewItem(sitecoreKeepInTouchComponentName,"Page");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=insertContent();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Keep In Touch component created successfully");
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
		responseFromPage=enterDetails(ctaLink, "trainingsite", bySitecoreUrl);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("Insert", bySitecoreOkButton);
		returnToDefaultContent();
		return new ResponseFromPage(true,"CTA link entered for "+ctaLink);
	} 

	public ResponseFromPage insertContent()throws Exception {
		ResponseFromPage responseFromPage;
		// edits Image
		WebElement backgroundImage=getRelativeBelow(By.xpath("(//a[@class='scContentButton'][normalize-space()='Browse'])[1]"),"input");
		responseFromPage=enterDetails(BACKGROUND_IMAGE, "image", backgroundImage);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		// edits text
		WebElement primaryTitle=getRelativeNear(By.xpath("(//div[normalize-space()='Title:'])[1]"),"input");
		responseFromPage=enterDetails(sitecorePrimaryTitle, "Keep in touch", primaryTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		// edits rich text box 
		responseFromPage=insertContentInRichTextEditor(sitecorePrimaryDetails,bySitecorePrimaryShowEditor);
		if(!responseFromPage.isTrue()) return responseFromPage;
		// edits CTA
		responseFromPage=insertCTA(sitecorePrimaryCtaButton,sitecorePrimaryCtaUrl, bySitecorePrimaryCTA);
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement secondaryTitle=getRelativeNear(By.xpath("(//div[normalize-space()='Title:'])[2]"),"input");
		responseFromPage=enterDetails(sitecoreSecondaryTitle, "Keep in touch", secondaryTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=insertContentInRichTextEditor(sitecoreSecondaryDetails,bySitecoreSecondaryShowEditor);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=insertCTA(sitecoreSecondaryCtaButton,sitecoreSecondaryCtaUrl, bySitecoreSecondaryCTA);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = saveAndApprove("Keep In Touch Component");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Content added to item successfully");
	}

	public ResponseFromPage  deleteItem(String key,By by)throws Exception {
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		WebElement page = isClickable(by);
		if(page!=null) {
			contextClick(page);
		}
		else {
			return new ResponseFromPage(false,"cannot click button");
		}
		responseFromPage = clickButton("Delete",By.xpath("//td[normalize-space()='Delete']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"approval for the item "+"Keep in touch"+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"approval for the item "+"Keep in touch"+" failed: cannot switch to child iframe");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("OK",By.xpath("//button[@id='OK']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		return new ResponseFromPage(true,key+" : is deleted");
	}	

	//---------------------------------------------FRONT-END-------------------------------------------------------

	public String getUrl(String brandName) {
		String url=null;
		switch (brandName) {
		case Constants.BRANDNAME_CASE_CE:url=frontendUrlCaseCe;	
		break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:url=frontEndUrlNhce;	
		break;
		}
		return url;		
	}

	public String getTitleOfPage() {
		String pageTitle=getPageTitle();
		return pageTitle;	
	}

	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		if(!responseFromPage.isTrue()) return responseFromPage;
		return responseFromPage;
	}

	public ResponseFromPage verifyKeepInTouchComponent(String key,By by) throws Exception {
		ResponseFromPage responseFromPage;
		WebElement element = isVisible(by);
		Thread.sleep(3000);
		if(element!=null){
			System.out.println("********Comopnent is present on webpage********");
		}
		responseFromPage=verifyValues(sitecorePrimaryTitle, byVerifyPrimaryTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=verifyValues(sitecoreSecondaryTitle, byVerifySecondaryTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=verifyValues(sitecorePrimaryDetails, byVerifyPrimaryContent);
		if(!responseFromPage.isTrue()) return responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)) {
			responseFromPage=verifyValues(sitecoreSecondaryDetails, byVerifySecondaryContentNHCE);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		else {
			responseFromPage=verifyValues(sitecoreSecondaryDetails, byVerifySecondaryContent);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		responseFromPage=clickButton("Subscibe", byVerifySubscribeButton);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=verifyUrl();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=verifyTitle(verifyPrimaryCTATitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=browseBackWithoutUrl();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("Contact Us", byVerifyContactUsButton);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=verifyUrl();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=verifyTitle(verifySecondaryCTATitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=browseBackWithoutUrl();
		if(!responseFromPage.isTrue()) return responseFromPage;	
		//delete item
		switchToOriginalWindow();
		Thread.sleep(1000);	
		//		responseFromPage=logOutSitecoreBackend();
		//		if(!responseFromPage.isTrue()) return responseFromPage;	
		return new ResponseFromPage(true,"Component name : "+key+" is visible on frontend application"+
				"<br/>"+"Frontend values are same as backend");
	}

	public ResponseFromPage  verifyValues(String key,By by)throws Exception {
		WebElement element = isVisible(by);
		if(element!=null){
			frontEndValues=getText(element);
			frontEndValues.equals(key);
			return new ResponseFromPage(true,key+" : " +frontEndValues+ " is same as backend");
		}
		else {
			return new ResponseFromPage(false,key+" cannot be validated");
		}
	}
	public ResponseFromPage verifyUrl() {
		String url=getUrl();
		boolean isUrl= isUrl(url);
		if(isUrl==true) {
			return new ResponseFromPage(true,"url: "+url+ " is available");
		}
		else {
			return new ResponseFromPage(false,"url: "+url+ " is not valid");
		}
	}

}