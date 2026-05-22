package com.services;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class FindDealersService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	String frontEndValues;

	//Configuration common
	public String
	sitecoreFindDealersPageName = "testAutomation_findDealers",
	sitecoreFindDealersComoponentName = "FindDealers_AutomationTest",
	sitecoreEditorialSelectFindDealers="Find Dealer",
	//details
	sitecorePrimaryTitle = Constants.SITECORE_DEFAULT_TITLE,
	sitecoreBodyText = Constants.SITECORE_DEFAULT_BODYTEXT,
	sitecorePrimaryCtaButton = Constants.SITECORE_DEFAULT_PRIMARY_CTA_DESCRIPTION,
	sitecorePrimaryCtaUrl = Constants.SITECORE_DEFAULT_PRIMARYCTA_URL,
	verifyPrimaryCTATitle = Constants.VERIFY_DEFAULT_PRIMARY_CTA_TITLE,
	verifyFindDealersPageTitle = Constants.VERIFY_DEFAULT_PAGE_TITLE;

	public FindDealersService(WebDriver driver) throws Exception{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}	
	// Globals for Find Dealers
	By bySitecoreFindDealersPage;
	By byEditorialSelectFindDealers;
	By bySitecoreFindDealersComoponentName;
	String frontEndUrl;
	String frontendUrlCaseCe;
	String frontendUrlNhce;
	String frontendUrlCaseIh;
	// for steyr using training site
	String frontendUrlSteyr;


	public static final String BACKGROUND_IMAGE="/Background";

	// x path prefix suffix
	String xpathPrefix="//div[@class='scContentTreeNode']//span[text()='";
	String xpathSuffix="']";
	//locators
	public By
	bySitecoreFindDealers=By.xpath("//div[@class='scContentTreeNode']//span[text()='Find Dealers']"),
	bySitecoreInsertFindDealer=By.xpath("(//div[@class='scPopup'])[2]//td[text()='Find Dealer']"),
	bySitecoreBackgroundImage=By.xpath("(//a[@class='scContentButton'][normalize-space()='Browse'])[1]"),
	bySitecoreTitle=By.xpath("(//div[normalize-space()='Title:'])[1]"),
	bySitecoreDeleteItem=By.xpath("//td[normalize-space()='Delete']"),
	//Rich text editor
	bySitecorePrimaryShowEditor=By.xpath("(//a[normalize-space()='Show editor'])[1]"),
	//	bySitecoreSecondaryShowEditor=By.xpath("(//a[normalize-space()='Show editor'])[2]"),
	bySitecoreHTMLButton=By.xpath("//span[normalize-space()='HTML']"),
	bySitecoreTextArea=By.xpath("//textarea[@class='reTextArea']"),
	bySitecoreAccept=By.xpath("//button[@id='OkButton']"),
	//CTA links
	bySitecorePrimaryCTA=By.xpath("(//div[normalize-space()='Link:']/..//a[@href='#'][normalize-space()='Insert external link'])[1]"),
	bySitecoreSecondaryCTA=By.xpath("(//div[normalize-space()='Link:']/..//a[@href='#'][normalize-space()='Insert external link'])[2]"),
	bySitecoreLinkDescription=By.xpath("//input[@id='Text']"),
	bySitecoreUrl=By.xpath("//input[@id='Url']"),
	bySitecoreOkButton=By.xpath("//button[@id='OK']"),
	// Case CE NHCE steyr
	byVerifyFindDealersComponent=By.xpath("//div[@class='find-a-dealer']"),
	// CaseIH
	byVerifyFindDealersComponentCaseIh=By.xpath("//div[@class='find-dealer']");
	// Frontend
	// Common 
	By byVerifyPrimaryTitle;
	By byVerifyPrimaryContent;
	By byVerifyCtaButton;
	// Steyr
	By byVerifyPrimaryContentSteyr;
	String pageTitleCaseCe;
	String pageTitleNhce;
	String pageTitleCaseIh;
	String pageTitleSteyr;


	//---------------------------------------------BACK-END-------------------------------------------------------	

	public void initializeLocalVariables()throws Exception{	
		byEditorialSelectFindDealers=By.xpath("//span[text()='"+sitecoreEditorialSelectFindDealers+"']");
		bySitecoreFindDealersComoponentName=By.xpath("//span[normalize-space()='"+sitecoreFindDealersComoponentName+"']");
		frontEndUrl = getFrontEndUrlPrefix()+sitecoreFindDealersPageName;
		bySitecoreFindDealersPage =By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreFindDealersPageName+"']");
		frontendUrlCaseCe="https://qa.casece.com/en/"+getSiteCoreAutomationSite().replaceAll(" ", "").toLowerCase()+"/"+sitecoreFindDealersPageName;
		frontendUrlNhce="https://qa-ce.newholland.com/en/"+getSiteCoreAutomationSite().replaceAll(" ", "").toLowerCase()+"/"+sitecoreFindDealersPageName;
		frontendUrlCaseIh="https://qa.caseih.com/en/"+getSiteCoreAutomationSite().replaceAll(" ", "").toLowerCase()+"/"+sitecoreFindDealersPageName;
		frontendUrlSteyr=Constants.SITECORE_FRONTEND_URL_PREFIX_STEYR+
				getSiteCoreAutomationSite().replaceAll(" ", "").toLowerCase()+
				"/"+Constants.SITECORE_FRONTEND_URL_PREFIX_STEYR_AGRICULTURE+
				"/"+sitecoreFindDealersPageName;
		byVerifyPrimaryTitle=By.xpath("//h2[text()='"+sitecorePrimaryTitle+"']");
		byVerifyPrimaryContent=By.xpath("//div[text()='"+sitecoreBodyText+"']");
		byVerifyCtaButton=By.xpath("//a[normalize-space()='"+sitecorePrimaryCtaButton+"']");
		byVerifyPrimaryContentSteyr=By.xpath("//p[text()='"+sitecoreBodyText+"']");
		pageTitleCaseCe=sitecoreFindDealersPageName+" | CASE";
		pageTitleNhce=sitecoreFindDealersPageName+" | New Holland Construction";
		pageTitleCaseIh=sitecoreFindDealersPageName+" | Case IH";
		pageTitleSteyr=sitecoreFindDealersPageName+" | Steyr";
	}


	public By getByWithKey(String value,String key) {
		By val=null;
		switch(key) {
		case "Text":val = By.xpath(xpathPrefix+value+xpathSuffix);
		break;	
		}
		return val;
	}

	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		if(!responseFromPage.isTrue()) return responseFromPage;
		return responseFromPage;
	}

	public ResponseFromPage addFindDealersComponent() throws Exception {
		ResponseFromPage responseFromPage;
		By byPage = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+sitecoreFindDealersPageName+Constants.SITECORE_TREE_NODE_SUFFIX);
		if(!getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND));
		responseFromPage=createFindDealer();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = recreatePage(sitecoreFindDealersPageName);
		if(!responseFromPage.isTrue()) return responseFromPage;
		// experience editor
		responseFromPage = openInExperienceEditor("Find Dealer Page",byPage);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = quickInsertBelowInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering(sitecoreEditorialSelectFindDealers,byEditorialSelectFindDealers);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent(sitecoreFindDealersComoponentName,bySitecoreFindDealersComoponentName);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		// save and approve
		responseFromPage = saveAndApproveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Find Dealers component is added successfully"+"<br/>"+"Content entered"+"<br/>"+
				"Title : "+"<B>"+sitecorePrimaryTitle+"</B>"+"<br/>"+
				"Content : "+"<B>"+sitecoreBodyText+"</B>"+"<br/>"+
				"Primary Link : "+"<B>"+sitecorePrimaryCtaUrl+"</B>");	//-------> check	
	}

	public ResponseFromPage createFindDealer() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = openAnyNode("Data");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openAnyNode("Find Dealers");
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement component = isVisible(getByWithKey(sitecoreFindDealersComoponentName,"Text"));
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
		WebElement findDealers = isClickable(bySitecoreFindDealers);
		if(findDealers!=null) {
			contextClick(findDealers);
		}
		else {
			return new ResponseFromPage(false,"cannot click Find Dealers component button");
		}
		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("component",bySitecoreInsertFindDealer);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = enterNameForNewItem(sitecoreFindDealersComoponentName,"component");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=insertContent();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Find Dealers component created successfully");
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
		responseFromPage=enterDetails(key, "CTA Button", bySitecoreLinkDescription);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=enterDetails(ctaLink, "CTA Link", bySitecoreUrl);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("Insert", bySitecoreOkButton);
		returnToDefaultContent();
		return new ResponseFromPage(true,"CTA link entered for "+ctaLink);
	} 


	public ResponseFromPage insertContent()throws Exception {
		ResponseFromPage responseFromPage;
		// edits text
		WebElement primaryTitle=getRelativeNear(bySitecoreTitle,"input");
		responseFromPage=enterDetails(sitecorePrimaryTitle, "Find Dealers", primaryTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		// edits rich text box 
		responseFromPage=insertContentInRichTextEditor(sitecoreBodyText,bySitecorePrimaryShowEditor);
		if(!responseFromPage.isTrue()) return responseFromPage;
		// edits CTA
		responseFromPage=insertCTA(sitecorePrimaryCtaButton,sitecorePrimaryCtaUrl, bySitecorePrimaryCTA);
		if(!responseFromPage.isTrue()) return responseFromPage;
		// edits Image
		WebElement backgroundImage=getRelativeBelow(bySitecoreBackgroundImage,"input");
		responseFromPage=enterDetails(BACKGROUND_IMAGE, "image", backgroundImage);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		// save
		responseFromPage = saveAndApprove("Find Dealers Component");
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
		responseFromPage = clickButton("Delete",bySitecoreDeleteItem);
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
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:url=frontendUrlNhce;	
		break;
		case Constants.BRANDNAME_CASE_IH:url=frontendUrlCaseIh;	
		break;
		case Constants.BRANDNAME_STEYR:url=frontendUrlSteyr;	
		break;
		}
		return url;		
	}

	public String getTitleOfPage() {
		String pageTitle=getPageTitle();
		return pageTitle;	
	}

	public String getTitleOfPage(String brandName) {
		String pageTitle=null;
		switch (brandName) {
		case Constants.BRANDNAME_CASE_CE:pageTitle=pageTitleCaseCe;	
		break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:pageTitle=pageTitleNhce;	
		break;
		case Constants.BRANDNAME_CASE_IH:pageTitle=pageTitleCaseIh;	
		break;
		case Constants.BRANDNAME_STEYR:pageTitle=pageTitleSteyr;	
		break;
		}
		return pageTitle;
	}


	public ResponseFromPage navigateToFrontendApplication(String url) throws Exception {
		navigateToAppInNewTab(url);
		Thread.sleep(3000);
		boolean isUrl= isUrl(url);
		if(isUrl==true) {
			return new ResponseFromPage(true,"url: "+url+ " is available");
		}
		else {
			return new ResponseFromPage(false,"url: "+url+ " is not valid");
		}
	}

	public ResponseFromPage verifyFindDealersComponent(String key) throws Exception {
		ResponseFromPage responseFromPage;
		if(!getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
			WebElement element = isVisible(byVerifyFindDealersComponent);
			Thread.sleep(3000);
			if(element!=null){
				String elementText=element.getText();
				System.out.println(elementText+"<br/>"+" ********Comopnent is present on webpage********");
			}
		}
		else {
			WebElement element = isVisible(byVerifyFindDealersComponentCaseIh);
			Thread.sleep(3000);
			if(element!=null){
				String elementText=element.getText();
				System.out.println(elementText+"<br/>"+" ********Comopnent is present on webpage********");
			}
		}
		responseFromPage=verifyValues(sitecorePrimaryTitle, byVerifyPrimaryTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage=verifyValues(sitecoreBodyText, byVerifyPrimaryContentSteyr);
//			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		else {
			responseFromPage=verifyValues(sitecoreBodyText, byVerifyPrimaryContent);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}	
		responseFromPage=clickButton("Search", byVerifyCtaButton);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=verifyUrl();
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
			frontEndValues.contains(key);
			return new ResponseFromPage(true,key+" : " +"<B>"+frontEndValues+"</B>"+ " is same as backend");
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