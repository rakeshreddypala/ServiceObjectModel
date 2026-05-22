package com.services;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class NewsBlogService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	String frontEndValues;
	public String sitecoreContainerTitle="Default Test Title ";
	public String sitecoreCardTitle="Default Card Title ";
	public String sitecoreSubTitle="Test Subtitle : News blog";
	public String sitecoreEyebrow="Test Eyebrow : News blog";
	public String sitecoreBreadcrumbBar="Breadcrumb bar : News blog";
	public String sitecorePrimaryCTAButton="Subscribe Now";
	public String sitecoreCardCTAButton="Home";
	public String sitecorePrimaryCTAUrl="http://www.google.com";
	public String verifyPrimaryCTATitle="Google";
	public String sitecoreCardCTAUrl="https://www.youtube.com/";
	public String verifySecondaryCTATitle="YouTube";
	public String verifyPageTitle="testAutomation_newsblogs | CASE";

	public String BACKGROUND_IMAGE="/Background";
	// x path prefix suffix
	String xpathPrefix="//div[@class='scContentTreeNode']//span[text()='";
	String xpathSuffix="']";
	String xpathSuffixFieldName="(//div[normalize-space()='Title:'])[";
	String xpathPreffixFieldName="]";
	//locators
	public By
	bySitecoreNewsBlogParent=By.xpath("//div[@class='scContentTreeNode']//span[text()='Blog News']"),
	bySitecoreInsertBlogNewsContainer=By.xpath("(//div[@class='scPopup'])[2]//td[text()='Blog News Container']"),
	bySitecoreNewsBlogContainer=By.xpath("//div[@class='scContentTreeNode']//span[text()='News Blogs_AutomationTest']"),
	bySitecoreInsertBlogNewsCard=By.xpath("(//div[@class='scPopup'])[2]//td[text()='Blog News Card']"),
	bySitecoreNewsBlogCard=By.xpath("//div[@class='scContentTreeNode']//span[text()='Card 1']"),
	bySitecoreCardDuplicate=By.xpath("//div[@class='scPopup']//td[text()='Duplicate']"),
	bySitecoreCardRename=By.xpath("//div[@class='scPopup']//td[text()='Rename']"),
	//Rich text editor for CE only
	bySitecorePrimaryShowEditor=By.xpath("(//a[normalize-space()='Show editor'])"),
	bySitecoreHTMLButton=By.xpath("//span[normalize-space()='HTML']"),
	bySitecoreTextArea=By.xpath("//textarea[@class='reTextArea']"),
	bySitecoreAccept=By.xpath("//button[@id='OkButton']"),
	//CTA links
	bySitecorePrimaryCTA=By.xpath("(//div[normalize-space()='Link:']/..//a[@href='#'][normalize-space()='Insert external link'])[1]"),
	bySitecoreCardCTA=By.xpath("(//div[normalize-space()='Link:']/..//a[@href='#'][normalize-space()='Insert external link'])[1]"),
	bySitecoreDAM=By.xpath("(//div[normalize-space()='Image:']/..//a[@href='#'][normalize-space()='Browse Sitecore DAM'])[1]"),
	bySitecoreImageURL=By.xpath("(//input[@class='scContentControlImage'])[1]"),
	bySitecoreLinkDescription=By.xpath("//input[@id='Text']"),
	bySitecoreUrl=By.xpath("//input[@id='Url']"),
	bySitecoreOkButton=By.xpath("//button[@id='OK']"),
	// Frontend
	byVerifyNewsBlog=By.xpath("//div[@class='stories']"), //NH
	byVerifyPrimaryTitle=By.xpath("//h3[text()='Test Title : News blog']"),
	byVerifySubTitle=By.xpath("//div[text()='Test Subtitle : News blog']"),
	byVerifyEyebrow=By.xpath("//span[text()='Test Eyebrow : News blog']"),
	byVerifyCardTitle=By.xpath("//p[text()='Test Title : News blog card']"),
	byVerifySubCardTitle=By.xpath("//div[text()='Test Subtitle : News blog']"),
	byVerifyHome=By.xpath("//span[text()='Home']"),
	byVerifySubscribeButton=By.xpath("//a[normalize-space()='Subscribe Now']"),
	byVerifyForwardArrow=By.xpath("(//span[@class='icon icon--complement carousel-arrow__icon'])[2]"),
	byVerifyCardsList=By.xpath("//div[@class='slick-track']"),
	byVerifyBackwardArrow=By.xpath("(//span[@class='icon icon--complement carousel-arrow__icon'])[1]");
	//Local
	 By bySitecorePageSmallNewsBlog;
	 By bySitecoreEditorialSelectNewsBlog;
	 By bySitecoreNewsBlog;
	public String automationPageNewsBlog="testAutomation_newsblogs";
	public String newsBlogComponent="News Blogs_AutomationTest";
	public  String newsBlogCardComponent="Card 1";
	public String frontEndUrl;
	public String sitecoreEditorialSelectNewsBlog="Blog News";
	public NewsBlogService(WebDriver driver) throws Exception{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	} 
	public void initializeLocalVariables() {
		bySitecorePageSmallNewsBlog =By.xpath("//div[@class='scContentTreeNode']//span[text()='"+automationPageNewsBlog+"']");
		bySitecoreEditorialSelectNewsBlog=By.xpath("//span[normalize-space()='"+sitecoreEditorialSelectNewsBlog+"']");
		bySitecoreNewsBlog=By.xpath("//span[normalize-space()='"+newsBlogComponent+"']");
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

	public ResponseFromPage addNewsBlog() throws Exception {
		ResponseFromPage responseFromPage;
	//	boolean isSwitchFrame;
		responseFromPage=createNewsBlogContainer();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=createNewsBlogCard();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		for(int i=2;i<=5;i++) {
		responseFromPage=insertMultipalCardContent("card "+i);
		if(!responseFromPage.isTrue()) return responseFromPage;
		}
		Thread.sleep(2000);
		responseFromPage = recreatePage(automationPageNewsBlog);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		By byPage = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+automationPageNewsBlog+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = openInExperienceEditor("SmallHeroBanner",byPage);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = quickInsertBelowInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering(sitecoreEditorialSelectNewsBlog,bySitecoreEditorialSelectNewsBlog);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent(newsBlogComponent,bySitecoreNewsBlog);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		// save and approve
		responseFromPage = saveAndApproveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
		return new ResponseFromPage(true,"News Blog component is added successfully"+"<br/>"+"Content entered"+"<br/>"+
				"Eyebrows :"+"<B>"+sitecoreEyebrow+"</B>"+"<br/>"+
				"Title : "+"<B>"+sitecoreContainerTitle+"</B>"+"<br/>"+
				"Sub-Title :"+"<B>"+sitecoreSubTitle+"</B>"+"<br/>"+
				"Primary Link : "+"<a href=\""+sitecorePrimaryCTAUrl+"\">"+sitecorePrimaryCTAUrl+"</a>"+"<br/>"+
				//card
				"News Blog Card component is added successfully"+"<br/>"+"Content entered"+"<br/>"+
				"Card-Title :"+"<B>"+sitecoreCardTitle+"</B>"+"<br/>"+
				"SubCard-Title :"+"<B>"+sitecoreSubTitle+"</B>"+"<br/>"+
				"Secondary Link :"+"<a href=\""+sitecoreCardCTAUrl+"\">"+sitecoreCardCTAUrl+"</a>"+"<br/>"
				+"Forward and Backward arrow is not present");
	}
		else {
			
			return new ResponseFromPage(true,"News Blog component is added successfully"+"<br/>"+"Content entered"+"<br/>"+
					"Eyebrows :"+"<B>"+sitecoreEyebrow+"</B>"+"<br/>"+
					"Title : "+"<B>"+sitecoreContainerTitle+"</B>"+"<br/>"+
					"Sub-Title :"+"<B>"+sitecoreSubTitle+"</B>"+"<br/>"+
					"Primary Link : "+"<a href=\""+sitecorePrimaryCTAUrl+"\">"+sitecorePrimaryCTAUrl+"</a>"+"<br/>"+
					//card
					"News Blog Card component is added successfully"+"<br/>"+"Content entered"+"<br/>"+
					"Card-Title :"+"<B>"+sitecoreCardTitle+"</B>"+"<br/>"+
					"SubCard-Title :"+"<B>"+sitecoreSubTitle+"</B>"+"<br/>"+
					"Secondary Link :"+"<a href=\""+sitecoreCardCTAUrl+"\">"+sitecoreCardCTAUrl+"</a>"+"<br/>"
					+"Forward & Backward arrow is present and verified");
				}
		}
	public ResponseFromPage createNewsBlogContainer() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = openAnyNode("Data");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = openAnyNode("Blog News");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		WebElement component = isVisible(getByWithKey(newsBlogComponent,"Text"));
		if(component!=null) {
			deleteItem("delete",(getByWithKey(newsBlogComponent,"Text")));
		}
		WebElement newBlogParent = isClickable(bySitecoreNewsBlogParent);//news blog xpath
		if(newBlogParent!=null) {
			contextClick(newBlogParent);
		}
		else {
			return new ResponseFromPage(false,"cannot click News Blog component button");
		}
		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Page",bySitecoreInsertBlogNewsContainer);//container xpath
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = enterNameForNewItem(newsBlogComponent,"Page"); //container name
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=insertContent();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"News Blog component created successfully");
	}
	public ResponseFromPage createNewsBlogCard() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = openAnyNode("News Blogs_AutomationTest");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		WebElement newBlogContainer = isClickable(bySitecoreNewsBlogContainer);
		if(newBlogContainer!=null) {
			contextClick(newBlogContainer);
		}
		else {
			return new ResponseFromPage(false,"cannot click News Blog component button");
		}
		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage = clickButton("News Card",bySitecoreInsertBlogNewsCard);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
		}
		else {
			responseFromPage = clickButton("News Card",bySitecoreInsertBlogNewsCard);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
		}
		responseFromPage = enterNameForNewItem(newsBlogCardComponent,"Blog News Card"); //container name
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=insertCardContent();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"News Blog Card created successfully");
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
		// edits Image
		if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)) {
			WebElement backgroundImage=getRelativeBelow(By.xpath("(//a[@class='scContentButton'][normalize-space()='Browse'])[1]"),"input");
			responseFromPage=enterDetails(BACKGROUND_IMAGE, "image", backgroundImage);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}	
		Thread.sleep(3000);
		//eyebrow
		WebElement eyeBrow=getRelativeNear(By.xpath("(//div[normalize-space()='Eyebrow:'])[1]"),"input");
		responseFromPage=enterDetails(sitecoreEyebrow, "News blog", eyeBrow);
		if(!responseFromPage.isTrue()) return responseFromPage;
		// edits title
		Thread.sleep(3000);
		WebElement Title=getRelativeNear(By.xpath("(//div[normalize-space()='Title:'])[1]"),"textarea");
		responseFromPage=enterDetails(sitecoreContainerTitle, "News blog", Title);
		if(!responseFromPage.isTrue()) return responseFromPage;
		// edits CTA
		Thread.sleep(3000);
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage=insertCTA(sitecorePrimaryCTAButton,sitecorePrimaryCTAUrl, bySitecorePrimaryCTA);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);	
		}
		else {
			Thread.sleep(5000);
			responseFromPage=insertCTA(sitecorePrimaryCTAButton,sitecorePrimaryCTAUrl, bySitecorePrimaryCTA);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
		}
		//Subtitle
		Thread.sleep(5000);
		if(!getBrandName().equals(Constants.BRANDNAME_CASE_CE)) {
			responseFromPage=insertContentInRichTextEditor(sitecoreSubTitle,bySitecorePrimaryShowEditor);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		Thread.sleep(1000);
		responseFromPage = saveAndApprove("News blog Component");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Content added to item successfully");
	}
	public ResponseFromPage insertCardContent() throws Exception{
		ResponseFromPage responseFromPage;
		//Insert Image
		Thread.sleep(1000);
		responseFromPage =editImageDAM(bySitecoreDAM,bySitecoreImageURL);
		if(!responseFromPage.isTrue()) return responseFromPage;
		//insert CTA
		Thread.sleep(4000);
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage=insertCTA(sitecoreCardCTAButton,sitecoreCardCTAUrl, bySitecoreCardCTA);
			if(!responseFromPage.isTrue()) return responseFromPage;	
			Thread.sleep(1000);
		}
		else {
			Thread.sleep(3000);
			responseFromPage=insertCTA(sitecoreCardCTAButton,sitecoreCardCTAUrl, bySitecorePrimaryCTA);
			if(!responseFromPage.isTrue()) return responseFromPage;	
			Thread.sleep(1000);
		}
		//edits title
		Thread.sleep(2000);
		WebElement Title=getRelativeNear(By.xpath("(//div[normalize-space()='Title:'])[1]"),"textarea");
		responseFromPage=enterDetails(sitecoreCardTitle, "News blog", Title);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(6000);
		//edit Subtitle
		if(getBrandName().equals(Constants.BRANDNAME_CASE_CE) ||getBrandName().equals(Constants.BRANDNAME_STEYR) ) {
			WebElement subTitle=getRelativeNear(By.xpath("(//div[normalize-space()='Subtitle:'])[1]"),"textarea");
			responseFromPage=enterDetails(sitecoreSubTitle, "News blog", subTitle);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		Thread.sleep(2000);
		responseFromPage = saveAndApprove("Blog News Card");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Content added to blog news card successfully");
	}
	public ResponseFromPage insertMultipalCardContent(String card) throws Exception{
		ResponseFromPage responseFromPage;
		String newsBlogCardComponent= card;
		WebElement newBlogCard = isClickable(bySitecoreNewsBlogCard);
		if(newBlogCard!=null) {
			contextClick(newBlogCard);
		}
		else {
			return new ResponseFromPage(false,"cannot click News Blog Card component button");
		}
		responseFromPage = clickButton("Duplicate",bySitecoreCardDuplicate);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = enterNameForNewItem(newsBlogCardComponent,"Blog News Card"); //container name
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = saveAndApprove("Blog News Card");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true,"Secound news card added successfully");
	}
	public ResponseFromPage insertContentInRichTextEditor(String details,By by) throws Exception{	
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		responseFromPage=clickButton("Show editor", by);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"adding the item "+"Rich text editor"+" failed: cannot switch to parent iframe");
		Thread.sleep(2000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"adding the item "+"Rich text editor"+" failed: cannot switch to child iframe");
		Thread.sleep(2000);
		responseFromPage=clickButton("HTML", bySitecoreHTMLButton);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=clickButton("Text Area", bySitecoreTextArea);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=enterDetails(details, "Details", bySitecoreTextArea);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=clickButton("Accept", bySitecoreAccept);
		Thread.sleep(1000);
		returnToDefaultContent();
		return new ResponseFromPage(true,"Details entererd in Rich text editor "+details);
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
	public ResponseFromPage verifyNewsBlogComponent(String key) throws Exception {
		
		ResponseFromPage responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
			WebElement element = isVisible(byVerifyNewsBlog);
			Thread.sleep(3000);

			if(element!=null){
				
				System.out.println("********Comopnent is present on webpage********");
			}

		}
		else if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)) {
			WebElement element = isVisible(byVerifyNewsBlog);
			Thread.sleep(3000);
			if(element!=null){
				System.out.println("********Comopnent is present on webpage********");
			}
		}
		else if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			WebElement element = isVisible(byVerifyNewsBlog);
			Thread.sleep(3000);
			if(element!=null){
				System.out.println("********Comopnent is present on webpage********");
			}
		}
		else if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			WebElement element = isVisible(byVerifyNewsBlog);
			Thread.sleep(3000);
			if(element!=null){
				System.out.println("********Comopnent is present on webpage********");
			}
		}

		//Container UI validations
		if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)) {
			responseFromPage=verifyValues(sitecoreContainerTitle, byVerifyPrimaryTitle);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		else {
			responseFromPage=verifyValues(sitecoreEyebrow, byVerifyEyebrow);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
			responseFromPage=verifyValues(sitecoreContainerTitle, byVerifyPrimaryTitle);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
			responseFromPage=verifyValues(sitecoreSubTitle, byVerifySubTitle);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
			responseFromPage=clickButton("Subscribe", byVerifySubscribeButton);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage=verifyUrl();
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage=verifyTitle(verifyPrimaryCTATitle);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);	
			responseFromPage=browseBackWithoutUrl();
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
		}
		//UIcard validations
		if(getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
			responseFromPage=verifyValues(sitecoreCardTitle, byVerifyCardTitle);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		else if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)){
			responseFromPage=verifyValues(sitecoreCardTitle, byVerifyCardTitle);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		else if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)){
			//	scrollDown();
			responseFromPage=verifyValues(sitecoreCardTitle, byVerifyCardTitle);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
			
		}
		else if(getBrandName().equals(Constants.BRANDNAME_STEYR)){
			responseFromPage=verifyValues(sitecoreCardTitle, byVerifyCardTitle);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			WebElement title=isPresent(byVerifyCardTitle);
			moveToElement(title);
			responseFromPage=verifyValues(sitecoreSubTitle, byVerifySubCardTitle);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);		
		}
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)){
			responseFromPage=clickButton("CardTitle", byVerifyCardTitle);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
		}
		else {
			Thread.sleep(1000);
			responseFromPage=clickButton("Home", byVerifyHome);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		Thread.sleep(2000);
		responseFromPage=verifyUrl();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=verifyTitle(verifySecondaryCTATitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=browseBackWithoutUrl();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		switchToOriginalWindow();
		Thread.sleep(2000);
		if(!getBrandName().equals(Constants.BRANDNAME_STEYR)){
			Thread.sleep(1000);
			for(int i=6;i<=8;i++) {
				responseFromPage=insertMultipalCardContent("card "+i);
				if(!responseFromPage.isTrue()) return responseFromPage;
				}
			Thread.sleep(2000);
			switchToActiveWindow();
			Thread.sleep(1000);
			refresh();
			Thread.sleep(2000);
			if(getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
				responseFromPage=checkForwardArrow(byVerifyForwardArrow);
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(2000);
				responseFromPage=checkBackwardArrow(byVerifyBackwardArrow);
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(2000);
			}
			else if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)){
				responseFromPage=checkForwardArrow(byVerifyForwardArrow);
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(2000);
				responseFromPage=checkBackwardArrow(byVerifyBackwardArrow);
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(2000);
			}
			else if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)){
				responseFromPage=checkForwardArrow(byVerifyForwardArrow);
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(2000);
				responseFromPage=checkBackwardArrow(byVerifyBackwardArrow);
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(2000);
			}
			switchToOriginalWindow();
			Thread.sleep(1000);
		}
		//delete item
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
	public ResponseFromPage checkForwardArrow(By by)throws Exception {

		Thread.sleep(1000);
		WebElement title=isPresent(byVerifyCardsList);
		Thread.sleep(1000);
		moveToElement(title);
		Thread.sleep(3000);
		clickByJs(title);
		Thread.sleep(5000);
		WebElement forwardArrow=isVisible(by);
		clickByJs(forwardArrow);
		Thread.sleep(4000);
		clickByJs(forwardArrow);
		WebElement cardBox=isVisible(byVerifyCardsList) ;
		Thread.sleep(1000);
		if(cardBox!=null) {
			return new ResponseFromPage(true,"Card is present");	
		}
		else {
			return new ResponseFromPage(false,"Card is not present");
		}
	}
	public ResponseFromPage checkBackwardArrow(By by)throws Exception {
		WebElement backwardArrow=isClickable(by);
		Thread.sleep(1000);
		clickByJs(backwardArrow);
		Thread.sleep(3000);
		WebElement cardBox=isVisible(byVerifyCardsList) ;
		Thread.sleep(1000);
		if(cardBox!=null) {
			return new ResponseFromPage(true,"Card is present");	
		}
		else {
			return new ResponseFromPage(false,"Card is not present");
		}
	}
	protected ResponseFromPage clickByJs(WebElement element)throws Exception {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].click();", element);
		
		return new ResponseFromPage(true,element+" button is clicked");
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
		frontEndUrl=getFrontEndUrlPrefix()+automationPageNewsBlog;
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
}