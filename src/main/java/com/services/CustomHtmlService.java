package com.services;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class CustomHtmlService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	//Configuration common
	public  String
	sitecorePageName="CustomComponentsAutomationPage",
	sitecoreEditorialSelectCustomHtml="Custom HTML",
	sitecoreCustomHtmlName="CustomHtmlTestAutomation",
	sitecoreCustomHtmlRegister="Custom Components",
	//details
	sitecoreCustomHtmlHeading= Constants.SITECORE_DEFAULT_TITLE,
	sitecoreCustomHtmlSubHeading=Constants.SITECORE_DEFAULT_SUBTITLE,
	sitecoreCustomDescription=Constants.SITECORE_DEFAULT_BODYTEXT,
	sitecoreCustomHtmlText = "<h1> "+sitecoreCustomHtmlHeading+" </h1>\r\n"
			+ "<h2>"+sitecoreCustomHtmlSubHeading+"</h2>\r\n"
			+ "<p>"+sitecoreCustomDescription+"</p>\r\n";
	//Configuration common By
	public  By
	bySitecoreDataSection=By.xpath("//div[text()='Data']"),
	bySitecoreOptionCustomComponent = By.xpath("//div[@class='scPopup'][2]//td[text()='Custom Component']"),
	bySitecoreCustomHtmlTextBox=By.xpath("//div[text()='Custom HTML:']"),
	byVerifyHeading=By.xpath("//h1[normalize-space()='"+sitecoreCustomHtmlHeading+"']"),
	byVerifySubHeading=By.xpath("//h2[normalize-space()='"+sitecoreCustomHtmlSubHeading+"']"),
	byVerifyDescription=By.xpath("//p[contains(text(),'"+sitecoreCustomDescription+"')]");
	//Local
	String frontEndUrl;
	By bySitecoreCustomComponent;
	By byEditorialSelectCustomComponent;
	By bySitecoreCustomComponentName;

	public CustomHtmlService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public void initializeLocalVariables()throws Exception{
		bySitecoreCustomComponent = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+
				sitecoreCustomHtmlRegister+
				Constants.SITECORE_TREE_NODE_SUFFIX);
		byEditorialSelectCustomComponent = By.xpath("//span[text()='"+sitecoreEditorialSelectCustomHtml+"']");
		bySitecoreCustomComponentName = By.xpath("//span[text()='" + sitecoreCustomHtmlName + "']");
		sitecoreCustomHtmlText = "<h1> "+sitecoreCustomHtmlHeading+" </h1>\r\n"
				+ "<h2>"+sitecoreCustomHtmlSubHeading+"</h2>\r\n"
				+ "<p>"+sitecoreCustomDescription+"</p>\r\n";
		frontEndUrl = getFrontEndUrlPrefix()+sitecorePageName;
		byVerifyHeading=By.xpath("//h1[normalize-space()='"+sitecoreCustomHtmlHeading+"']");
		byVerifySubHeading=By.xpath("//h2[normalize-space()='"+sitecoreCustomHtmlSubHeading+"']");
		byVerifyDescription=By.xpath("//p[contains(text(),'"+sitecoreCustomDescription+"')]");
	}		

	public ResponseFromPage createCustomComponent() throws Exception {
		ResponseFromPage responseFromPage = new ResponseFromPage(false, "cannot create Custom Component");
		responseFromPage = createCustomHtmlComponent();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = insertDataInCustomComponent();
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true, "Custom Component is created successfully"+"<br/>"+
				"Content entererd as follows"+"<br/>"+
				"Heading : "+sitecoreCustomHtmlHeading+"<br/>"+
				"Sub Heading  : "+sitecoreCustomHtmlSubHeading+"<br/>"+
				"Description  : "+sitecoreCustomDescription);
	}

	public ResponseFromPage insertCustomComponentIntoPage() throws Exception {
		ResponseFromPage responseFromPage;
		By byPage = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+sitecorePageName+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = recreatePage(sitecorePageName);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openInExperienceEditor("Custom Component",byPage);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = addCustomComponent();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Custom Component is successfully inserted into the page");		
	}	
	private ResponseFromPage addCustomComponent() throws Exception {
		ResponseFromPage responseFromPage;	
		responseFromPage = quickInsertBelowInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering(sitecoreEditorialSelectCustomHtml,byEditorialSelectCustomComponent);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent(sitecoreCustomHtmlName,bySitecoreCustomComponentName);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = saveAndApproveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true,"Custom Component is added successfully ");
	}

	private ResponseFromPage createCustomHtmlComponent() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage =  reachAutomationSite();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openAnyNode("Data");
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = isRelativeNode(sitecoreCustomHtmlRegister);
		if (!responseFromPage.isTrue()) {
			responseFromPage = insertCustomComponent();
		}
		else {
			responseFromPage = openAnyNode(sitecoreCustomHtmlRegister);
			if(!responseFromPage.isTrue()) return responseFromPage;
			WebElement textModule = isVisible(bySitecoreCustomComponentName);
			if (textModule != null) {
				responseFromPage = 	approveIfNotApproved(sitecoreCustomHtmlName,bySitecoreCustomComponentName);
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage =new ResponseFromPage(true, "Custom Component already exists");
			}
			else {
				responseFromPage = insertCustomComponent();
			}
		}
		return responseFromPage;
	}
	private ResponseFromPage insertCustomComponent() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement elementCustomComponent = isClickable(bySitecoreCustomComponent);	
		if (elementCustomComponent == null) return new ResponseFromPage(false, "cannot click text folder button");
		contextClick(elementCustomComponent);
		responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Custom Component", bySitecoreOptionCustomComponent);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = enterNameForNewItem(sitecoreCustomHtmlName, "Custom Component Test");
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = saveAndApprove("Custom Component");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true, sitecoreCustomHtmlName+" is created successfully");
	}
	private ResponseFromPage insertDataInCustomComponent() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = LockAndEdit(sitecoreCustomHtmlName,bySitecoreCustomComponentName);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = insertHtml();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = saveAndApprove("Custom Component");
		return new ResponseFromPage(true,"Insert details for "+getBrandName()+" is successful");
	}
	private ResponseFromPage insertHtml() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement element=isVisible(bySitecoreDataSection);
		if(element.getAttribute("class").contains("scEditorSectionCaptionCollapsed")) {
			click(element);
			Thread.sleep(500);
		}
		WebElement customHtml=getRelativeNear(bySitecoreCustomHtmlTextBox,"textarea");
		responseFromPage=enterDetails(sitecoreCustomHtmlText, "HTML", customHtml);
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Under Custom HTML details are entered successfully");
	}

	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		return responseFromPage;
	}
	
	public ResponseFromPage verifyDetails() throws Exception {
		ResponseFromPage responseFromPage;
		Thread.sleep(8000);
		responseFromPage = verifyDetail(sitecoreCustomHtmlHeading,"heading",byVerifyHeading);
		if (!responseFromPage.isTrue())return responseFromPage;	
		Thread.sleep(500);
		responseFromPage = verifyDetail(sitecoreCustomHtmlSubHeading, "Sub heading", byVerifySubHeading);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(500);
		responseFromPage = verifyDetail(sitecoreCustomDescription,"Description",byVerifyDescription);
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true,"Frontend values are same as backend"+"<br/>"+
				"Values verified for below elements"+"<br/>"+
				"Heading : "+"<B>"+sitecoreCustomHtmlHeading+"</B>"+"<br/>"+
				"Sub Heading : "+"<B>"+sitecoreCustomHtmlSubHeading+"</B>"+"<br/>"+
				"Description : "+"<B>"+sitecoreCustomDescription+"</B>");
	}
}
