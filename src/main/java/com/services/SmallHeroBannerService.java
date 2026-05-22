package com.services;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class SmallHeroBannerService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	String frontEndValues;

	public SmallHeroBannerService(WebDriver driver) throws Exception{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	} 
	public String sitecoreContainerTitle="Test Title : Small Hero Banner";
	public String sitecoreDescription="Test Description : Small Hero Banner";
	public String sitecoreEyebrow="Test Eyebrow : Small Hero Banner";
	public String sitecoreBreadcrumbBar="Breadcrumb bar : Small Hero Banner";
	public String sitecorePrimaryCTAButtonName="SUBSCRIBE NOW";
	public String sitecorePrimaryCTAUrl="http://www.google.com";
	public String verifyPrimaryCTATitle="Google";
	public String sitecoreSecoundaryCTAButtonName="YouTube";
	public String sitecoreSecoundaryCTAUrl="https://www.youtube.com/";
	public String verifySecoundaryCTATitle="YouTube";
	public String verifyPageTitle="testAutomation_smallHeroBanner | CASE";
	public String sitecoreBreadcrumbTitle="Breadcrumb Title:Small Hero Banner";

	// x path prefix suffix
	String xpathPrefix="//div[@class='scContentTreeNode']//span[text()='";
	String xpathSuffix="']";
	String xpathSuffixFieldName="(//div[normalize-space()='Title:'])[";
	String xpathPreffixFieldName="]";
	//locators
	public By
	bySitecoreSmallHeroBannereParent=By.xpath("//div[@class='scContentTreeNode']//span[text()='Banners']"),
	bySitecoreInsertSmallHeroBanner=By.xpath("(//div[@class='scPopup'])[2]//td[text()='Small Hero Banner']"),
	//Rich text editor
	bySitecorePrimaryShowEditor=By.xpath("(//a[normalize-space()='Show editor'])"),
	bySitecoreHTMLButton=By.xpath("//span[normalize-space()='HTML']"),
	bySitecoreTextArea=By.xpath("//textarea[@class='reTextArea']"),
	bySitecoreAccept=By.xpath("//button[@id='OkButton']"),
	//CTA links
	bySitecorePrimaryCTA=By.xpath("(//div[normalize-space()='Link 1:']/..//a[@href='#'][normalize-space()='Insert external link'])[1]"),
	bySitecoreSecoundaryCTA=By.xpath("(//div[normalize-space()='Link 2:']/..//a[@href='#'][normalize-space()='Insert external link'])[1]"),
	bySitecoreDownloadButtonLink=By.xpath("(//div[normalize-space()='Download Button Link:']/..//a[@href='#'][normalize-space()='Insert external link'])[1]"),	
	bySitecoreDAM=By.xpath("(//div[normalize-space()='Image:']/..//a[@href='#'][normalize-space()='Browse Sitecore DAM'])[1]"),
	bySitecoreImageURL=By.xpath("(//input[@class='scContentControlImage'])[1]"),
	bySitecoreLinkDescription=By.xpath("//input[@id='Text']"),
	bySitecoreUrl=By.xpath("//input[@id='Url']"),
	bySitecoreOkButton=By.xpath("//button[@id='OK']"),
	bySitecoreBreadcrumbTitle=By.xpath("//div[text()='Breadcrumb Title:']"),
	// Frontend
	byVerifySmallHeroBanner=By.xpath("//div[@id='root']//main"), 
	byVerifyPrimaryTitle=By.xpath("//h1[text()='Test Title : Small Hero Banner']"),
	byVerifyEyebrow=By.xpath("//p[text()='Test Eyebrow : Small Hero Banner']"),
	byVerifySubscribeNow=By.xpath("//a[text()='SUBSCRIBE NOW']"),
	byVerifyDescription=By.xpath("//div[text()='Test Description : Small Hero Banner']"),
	byverifyYouTube=By.xpath("//a[text()='YouTube']");	
	//Local
	By bySitecorePageSmallHeroBanner;
	By bySitecoreEditorialSelectSmallHero;
	By bySitecoreSmallHero;
	public  String sitecorePageSmallHeroBanner="TestAutomation_smallHeroBanner";
	public  String sitecoreSmallHeroBannerComponent="Small Hero Banner_AutomationTest";
	public String frontEndUrl;
    public String sitecoreEditorialSelectSmallHero="Small Hero";

	public void initializeLocalVariables() {
		bySitecorePageSmallHeroBanner =By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecorePageSmallHeroBanner+"']");
		bySitecoreEditorialSelectSmallHero=By.xpath("//span[normalize-space()='"+sitecoreEditorialSelectSmallHero+"']");
		bySitecoreSmallHero=By.xpath("//span[normalize-space()='"+sitecoreSmallHeroBannerComponent+"']");
	}
	//---------------------------------------------BACK-END-------------------------------------------------------	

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
	public String getCta(String brandName) {
		String url=null;
		switch (brandName) {
		case Constants.BRANDNAME_CASE_IH:
			break;
		case Constants.BRANDNAME_CASE_CE:	
			break;
		case Constants.BRANDNAME_NEW_HOLLAND:	
			break;
		case Constants.BRANDNAME_STEYR:	
			break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:	
			break;
		}
		return url;		
	}
	public ResponseFromPage clickOnAddNewComponent(String key, By by) throws Exception {
		boolean isSwitch=false;
		isSwitch=switchToFrameBy(By.id("scWebEditRibbon"));
		System.out.println("Focus is on Parent iframe");
		Thread.sleep(2000);
		if(isSwitch==true){
			WebElement element = isVisible(by);
			if(element!=null) {
				click(element);
				Thread.sleep(2000);
				return new ResponseFromPage(true,key+" button is clicked");
			}
			else {
				return new ResponseFromPage(false,key+" button cannot be clicked");
			}
		}
		else {
			return new ResponseFromPage(false,"Unable to switch to iframe");
		}
	}

	public ResponseFromPage addNewHeroBanner() throws Exception {
		ResponseFromPage responseFromPage;
	//	boolean isSwitchFrame;
		responseFromPage=createSmallHeroBanner();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = recreatePage(sitecorePageSmallHeroBanner);
		if(!responseFromPage.isTrue()) return responseFromPage;
		//editbreadcrum
		Thread.sleep(1000);
		WebElement breadcrumTitle = getRelativeNear(bySitecoreBreadcrumbTitle,"input");
		responseFromPage = enterDetails(sitecoreBreadcrumbTitle,"Breadcrumb Title", breadcrumTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = save(sitecorePageSmallHeroBanner);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		//ExperienceEditor
		By byPage = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+sitecorePageSmallHeroBanner+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = openInExperienceEditor("SmallHeroBanner",byPage);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = quickInsertBelowInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering(sitecoreEditorialSelectSmallHero,bySitecoreEditorialSelectSmallHero);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent(sitecoreSmallHeroBannerComponent,bySitecoreSmallHero);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		// save and approve
		responseFromPage = saveAndApproveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true,"Small Hero Banner component is added successfully"+"<br/>"+"Content entered:"+"<br/>"+
		        "Breadcrumb Page Title = "+"<B>"+sitecoreBreadcrumbTitle+"</B>"+"<br/>"+
				"Eyebrows = "+"<B>"+sitecoreEyebrow+"</B>"+"<br/>"+
				"Title = "+"<B>"+sitecoreContainerTitle+"</B>"+"<br/>"+
				"Description = "+"<B>"+sitecoreDescription+"</B>"+"<br/>"+
				"Primary Link = "+"<a href=\""+sitecorePrimaryCTAUrl+"\">"+sitecorePrimaryCTAUrl+"</a>"+"<br/>"+
				"Secondary Link = "+"<a href=\""+sitecoreSecoundaryCTAUrl+"\">"+sitecoreSecoundaryCTAUrl+"</a>"+"<br/>");

	}
	public ResponseFromPage createSmallHeroBanner() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = openAnyNode("Data");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = openAnyNode("Banners");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		WebElement component = isVisible(getByWithKey(sitecoreSmallHeroBannerComponent,"Text"));
		if(component!=null) {
			responseFromPage = clickButton("Component",component);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,Constants.BY_SITECORE_LOCK_AND_EDIT);
		//	if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
			responseFromPage=insertContent();
			if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true,"Component is already exists");
		}
		WebElement newBlogParent = isClickable(bySitecoreSmallHeroBannereParent);
		if(newBlogParent!=null) {
			contextClick(newBlogParent);
		}
		else {
			return new ResponseFromPage(false,"cannot click Small Hero Banner component button");
		}
		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Page",bySitecoreInsertSmallHeroBanner);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = enterNameForNewItem(sitecoreSmallHeroBannerComponent,"Page"); 
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=insertContent();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Small Hero Banner component created successfully");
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

	public ResponseFromPage clickOnSave() throws Exception {
		moveToTop();
		boolean isSwitch=false;
		isSwitch=switchToFrameBy(By.xpath("//iframe[@id='scWebEditRibbon']"));
		System.out.println("Focus is on Parent iframe");
		Thread.sleep(2000);
		if(isSwitch==true){
			WebElement save = isClickable(By.xpath("//div[@title='Save changes.']"));
			if(save!=null) {
				click(save);
				Thread.sleep(2000);	
				return new ResponseFromPage(true," Save button is clicked");
			}
			else {
				return new ResponseFromPage(false," Save button cannot be clicked");
			}
		}
		else {
			return new ResponseFromPage(false,"Unable to switch to iframe");
		}
	}
	public ResponseFromPage clickOnApprove() throws Exception {
		moveToTop();
		boolean isSwitch=false;
		isSwitch=switchToFrameBy(By.xpath("//iframe[@id='scWebEditRibbon']"));
		System.out.println("Focus is on Parent iframe");
		Thread.sleep(2000);
		if(isSwitch==true){
			WebElement approve = isClickable(By.xpath("//span[@class='sc-messageBar-messageText']//a[text()='Approve']"));
			if(approve!=null) {
				click(approve);
				Thread.sleep(2000);	
				return new ResponseFromPage(true," Approve button is clicked");
			}
			else {
				return new ResponseFromPage(false," Approve button cannot be clicked");
			}
		}
		else {
			return new ResponseFromPage(false,"Unable to switch to iframe");
		}
	}
	public ResponseFromPage insertContent()throws Exception {
		ResponseFromPage responseFromPage;
		//eyebrow
		WebElement eyeBrow=getRelativeNear(By.xpath("(//div[normalize-space()='Eyebrow:'])[1]"),"input");
		responseFromPage=enterDetails(sitecoreEyebrow, "Small Hero Banner", eyeBrow);
		if(!responseFromPage.isTrue()) return responseFromPage;
		// edits title
		Thread.sleep(1000);
		WebElement Title=getRelativeNear(By.xpath("(//div[normalize-space()='Title:'])[1]"),"textarea");
		responseFromPage=enterDetails(sitecoreContainerTitle, "Small Hero Banner", Title);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		//Subtitle
		responseFromPage=insertContentInRichTextEditor(sitecoreDescription,bySitecorePrimaryShowEditor);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		// edits CTA
		responseFromPage=insertCTA(sitecorePrimaryCTAButtonName,sitecorePrimaryCTAUrl, bySitecorePrimaryCTA);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		//edits CTA2
		responseFromPage=insertCTA(sitecoreSecoundaryCTAButtonName,sitecoreSecoundaryCTAUrl, bySitecoreSecoundaryCTA);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		//Image
		Thread.sleep(1000);
		responseFromPage =editImageDAM(bySitecoreDAM,bySitecoreImageURL);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = saveAndApprove("Small Hero Banner Component");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Content added to item successfully");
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

	//---------------------------------------------FRONT-END-------------------------------------------------------

	public ResponseFromPage verifySmallHeroBannerComponent(String key) throws Exception {
		ResponseFromPage responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {	
			WebElement element = isVisible(byVerifySmallHeroBanner);
			Thread.sleep(3000);
			if(element!=null){
				System.out.println("********Comopnent is present on webpage********");
			}

		}
		else if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)) {
			WebElement element = isVisible(byVerifySmallHeroBanner);
			Thread.sleep(3000);
			if(element!=null){
				System.out.println("********Comopnent is present on webpage********");
			}
		}
		else if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			WebElement element = isVisible(byVerifySmallHeroBanner);
			Thread.sleep(3000);

			if(element!=null){
				System.out.println("********Comopnent is present on webpage********");
			}
		}
		else if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			WebElement element = isVisible(byVerifySmallHeroBanner);
			Thread.sleep(3000);

			if(element!=null){
				System.out.println("********Comopnent is present on webpage********");
			}
		}
		else if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)) {
			WebElement element = isVisible(byVerifySmallHeroBanner);
			Thread.sleep(3000);
			if(element!=null){
				System.out.println("********Comopnent is present on webpage********");
			}
		}
		responseFromPage=verifyValues(sitecoreEyebrow, byVerifyEyebrow);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifyValues(sitecoreContainerTitle, byVerifyPrimaryTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifyValues(sitecoreDescription, byVerifyDescription);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(10000);
		responseFromPage=clickButton("Subscribe Now", byVerifySubscribeNow);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=verifyUrl();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = verifyTitleOfActiveWindow(verifyPrimaryCTATitle);        
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=browseBackWithoutUrl();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(10000);
		responseFromPage=clickButton("DownloadBrochure", byverifyYouTube);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=verifyUrl();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = verifyTitleOfActiveWindow(verifySecoundaryCTATitle);        
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=browseBackWithoutUrl();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		switchToOriginalWindow();
		Thread.sleep(1000);
		Thread.sleep(1000);
		responseFromPage=logOutSitecoreBackend();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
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
	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		frontEndUrl=getFrontEndUrlPrefix()+sitecorePageSmallHeroBanner;
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		if (!responseFromPage.isTrue())return responseFromPage;
		return responseFromPage;
	}
   public ResponseFromPage verifyTitlePage(String title) {
	if(verifyPageTitle(title)==true) {
		return new ResponseFromPage(true,"Title verified: "+"<B>"+title+"</B>");
	}
	else {
		return new ResponseFromPage(false,"Wrong title: "+title);
	}
}
}
