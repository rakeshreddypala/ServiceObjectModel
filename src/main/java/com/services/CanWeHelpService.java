package com.services;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class CanWeHelpService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	// Configuration common
	public String sitecoreCanWeHelpPageName = "CanWeHelp_Automation",
			sitecoreCanWeHelpComponent = "CanWeHelp_AutomationTest",
			// details
			sitecoreHeading = Constants.SITECORE_DEFAULT_HEADING,
			sitecoreBodyText = Constants.SITECORE_DEFAULT_BODYTEXT, sitecoreContactHotline = "tel://123-123 123 123",
			sitecoreContactHotlineUrl = "https://www.youtube.com/", sitecoreServiceHotline = "tel://00800 7839 7000",
			sitecoreServiceHotlineUrl = "https://www.google.com/",
			sitecoreServiceHotlineLabel = Constants.SITECORE_DEFAULT_SERVICEHOTLINE_LABEL,
			sitecoreContactHotlineIcon = "action-3D", sitecoreServiceHotlineIcon = "4-cylinder", sitecoreType = "type1",
			verifyContactHotlineTitle, verifyServiceHotlineTitle;
	// Configuration common By
	public By bySitecoreBreadcrumbTitle = By.xpath("//div[text()='Breadcrumb Title:'] "),
			bySitecoreCanWeHelpComponentName = By.xpath("//span[text()='CanWeHelp_AutomationTest']"),
			bySitecoreCanWeHelp = By.xpath("//div[@class='scContentTreeNode']//span[text()='Can We Help']"),
			bySitecoreCanWeHelpSelect = By.xpath("//div[@class='scPopup'][2]//td[text()='Can We Help']"),
			bySitecoreInsertComponent = By.xpath("//div[@class='scPopup']//td[text()='Insert']"),
			bySitecoreHeading = By.xpath("//table[@class='scEditorFieldMarker'][1]/tbody/tr/td[2]//div[2]/input"),
			bySitecoreBodyText = By
					.xpath("//td[@class='scEditorFieldMarkerInputCell']//textarea[@class='scContentControlMemo']"),
			bySitecoreContactHotlineIcon = By.xpath("//div[normalize-space()='Contact Hotline Icon:']"),
			bySitecoreSteyrAgriNode = By.xpath("//ul[@title='Steyr Agriculture']/li/div/img"),
			bySitecoreContactHotlineIconSelect = By.xpath("//div[text()='" + sitecoreContactHotlineIcon + "']"),
			bySitecoreServiceHotlineIconSelect = By.xpath("//div[text()='" + sitecoreServiceHotlineIcon + "']"),
			bySitecoreServiceHotlineIcon = By.xpath("//div[normalize-space()='Service Hotline Icon:']"),
			bySitecoreContactHotlineInsertExternalLink = By
					.xpath("//table[@class='scEditorFieldMarker'][1]//a[text()='Insert external link']"),
			bySitecoreDescription = By.xpath("//*[@id='Text']"), bySitecoreSitecoreUrl = By.xpath("//*[@id='Url']"),
			bySitecoreInsert = By.xpath("//button[text()='Insert']"),
			bySitecoreServiceHotlineInsertExternalLink = By
					.xpath("//table[@class='scEditorFieldMarker'][2]//a[text()='Insert external link']"),
			bySitecoreServiceHotlineLabel = By
					.xpath("//table[@class='scEditorSectionPanel'][4]//table[@class='scEditorFieldMarker'][3]//input"),
			bySitecoreSaveContentEditor = By.xpath("//a[@class='scRibbonToolbarLargeButton']//span[text()='Save']"),
			bySitecoreSelectDataSource = By.xpath("//span[text()='CanWeHelp_AutomationTest']"),
			bySitecoreLockAndEdit = By.xpath("//a[text()='Lock and Edit']"),
			bySitecoreImageBrowseDAM = By
					.xpath("//table[@class='scEditorFieldMarker'][1]//a[text()='Browse Sitecore DAM']"),
			byDamImageLink = By.xpath("(//input[@class='scContentControlImage'])[1]"),
			byverifyCanWeHelp = By.xpath("//div[@class='can-we-help']"),
			byverifyHeading = By.xpath("//h2[text()='" + sitecoreHeading + "']"),
			byverifyBodyText = By.xpath("//p[@class='can-we-help__section-body-text']"),
			byverifyContactHotlineNumber = By.xpath("//p[text()='" + sitecoreContactHotline + "']"),
			byverifyServiceHotlineNumber = By.xpath("//p[text()='" + sitecoreServiceHotline + "']"),
			byverifyServiceHotlineLabel = By.xpath("//p[text()='" + sitecoreServiceHotlineLabel + "']"),
			byVerifyContactIcon = By.xpath("//span[@aria-label='" + sitecoreContactHotlineIcon + "']"),
			byVerifyServiceIcon = By.xpath("//span[@aria-label='" + sitecoreServiceHotlineIcon + "']");
	// Local
	String byVerifyUrl = "https://qa103.steyr-traktoren.com/en/trainingsite/agriculture/" + sitecoreCanWeHelpPageName;
	By bySitecoreCanWeHelpPage, verifyHeading, verifyBodyText, verifyContactHotlineNumber, verifyServiceHotlineNumber,
			verifyServiceHotlineLabel;
	String frontEndValues, verifyContactHotline, verifyServiceHotline;

	private void intializeLocalVariables() throws Exception {
		bySitecoreCanWeHelpPage = By
				.xpath("//div[@class='scContentTreeNode']//span[text()='" + sitecoreCanWeHelpPageName + "']");
		byverifyHeading = By.xpath("//h2[text()='" + sitecoreHeading + "']");
		byverifyContactHotlineNumber = By.xpath("//p[text()='" + sitecoreContactHotline + "']");
		byverifyServiceHotlineNumber = By.xpath("//p[text()='" + sitecoreServiceHotline + "']");
		byverifyServiceHotlineLabel = By.xpath("//p[text()='" + sitecoreServiceHotlineLabel + "']");
		bySitecoreContactHotlineIconSelect = By.xpath("//div[text()='" + sitecoreContactHotlineIcon + "']");
		bySitecoreServiceHotlineIconSelect = By.xpath("//div[text()='" + sitecoreServiceHotlineIcon + "']");
		byVerifyContactIcon = By.xpath("//span[@aria-label='" + sitecoreContactHotlineIcon + "']");
		byVerifyServiceIcon = By.xpath("//span[@aria-label='" + sitecoreServiceHotlineIcon + "']");
		byVerifyUrl = getFrontEndUrlPrefix() + sitecoreCanWeHelpPageName;
	}

	public CanWeHelpService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public ResponseFromPage createDataSourceCanWeHelp() throws Throwable {
		intializeLocalVariables();
		ResponseFromPage responseFromPage;
		if (sitecoreType.equals("type1")) {
			return new ResponseFromPage(true, "Can We Help component not applicable.");
		}
		responseFromPage = reachAutomationSite();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = openAnyNode("Data");
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = openAnyNode("Can We Help");
		if (!responseFromPage.isTrue())
			return responseFromPage;
		WebElement canWeHelpComponent = isVisible(bySitecoreCanWeHelpComponentName);
		if (canWeHelpComponent != null) {
			click(canWeHelpComponent);
			responseFromPage = approveIfNotApproved("Can We Help", bySitecoreCanWeHelpComponentName);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = clickButton("Lock and Edit", bySitecoreLockAndEdit);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			Thread.sleep(2000);
			responseFromPage = insertContent();
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = saveAndApprove("Can We Help");
			if (!responseFromPage.isTrue())
				return responseFromPage;
			switchToOriginalWindow();
			responseFromPage = new ResponseFromPage(true,
					"Can We Help Component already exists And Below Content are Edited." + "<br/>" + "Heading: "
							+ "<b>"+sitecoreHeading+"</b>" + "<br/>" + "Body Text: " + "<b>"+sitecoreBodyText+"</b>" + "<br/>"
							+ "Contact Hotline Number: " + "<b>"+sitecoreContactHotline+"</b>" + "<br/>" + "Contact Hotline Url: "
							+ "<b>"+sitecoreContactHotlineUrl+"</b>" + "<br/>" + "Service Hotline Number: " + "<b>"+sitecoreServiceHotline+"</b>"
							+ "<br/>" + "Service Hotline Url: " + "<b>"+sitecoreServiceHotlineUrl+"</b>" + "<br/>"
							+ "Service Hotline Label: " + "<b>"+sitecoreServiceHotlineLabel+"</b>");
			return responseFromPage;
		}
		WebElement elementCanWeHelp = isClickable(bySitecoreCanWeHelp);
		if (elementCanWeHelp != null) {
			contextClick(elementCanWeHelp);
		} else {
			return new ResponseFromPage(false, "cannot click can we help button");
		}
		responseFromPage = clickButton("insert", bySitecoreInsertComponent);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Can We Help Select", bySitecoreCanWeHelpSelect);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = enterNameForNewItem(sitecoreCanWeHelpComponent, "Can We Help Component");
		if (!responseFromPage.isTrue())
			return responseFromPage;
		returnToDefaultContent();
		responseFromPage = insertContent();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = saveAndApprove("Can We Help");
		if (!responseFromPage.isTrue())
			return responseFromPage;
		return new ResponseFromPage(true,
				"Can We Help Component created successfully And Below Content are added." + "<br/>" + "Heading: "
						+ "<b>"+sitecoreHeading+"</b>" + "<br/>" + "Body Text: " + "<b>"+sitecoreBodyText+"</b>" + "<br/>"
						+ "Contact Hotline Number: " + "<b>"+sitecoreContactHotline+"</b>" + "<br/>" + "Contact Hotline Url: "
						+ "<b>"+sitecoreContactHotlineUrl+"</b>" + "<br/>" + "Service Hotline Number: " + "<b>"+sitecoreServiceHotline+"</b>"
						+ "<br/>" + "Service Hotline Url: " + "<b>"+sitecoreServiceHotlineUrl+"</b>" + "<br/>"
						+ "Service Hotline Label: " + "<b>"+sitecoreServiceHotlineLabel+"</b>");
	}

	public Integer getRandomNo(Integer range) {
		int random;
		random = new Random().nextInt(1, range + 1);
		return random;
	}

	public ResponseFromPage insertContent() throws Throwable {
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		// editDam
		responseFromPage = editImageDAM(bySitecoreImageBrowseDAM, byDamImageLink);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		// Add Heading
		responseFromPage = enterDetails(sitecoreHeading, "Heading", bySitecoreHeading);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		// Add Body Text
		responseFromPage = enterDetails(sitecoreBodyText, "Body Text", bySitecoreBodyText);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = insertSeviceContactIcon();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		// Add Contact Hotline
		responseFromPage = clickButton("Contact Hotline Number Insert External Link",
				bySitecoreContactHotlineInsertExternalLink);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if (!isSwitchFrame)
			return new ResponseFromPage(false,
					"adding the item " + "Contact Hotline Number" + " failed: cannot switch to parent iframe");
		isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if (!isSwitchFrame)
			return new ResponseFromPage(false,
					"adding the item " + "Contact Hotline Number" + " failed: cannot switch to child iframe");
		responseFromPage = enterDetails(sitecoreContactHotline, "Contact Hotline Number", bySitecoreDescription);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = enterDetails(sitecoreContactHotlineUrl, "Url", bySitecoreSitecoreUrl);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = clickButton("Insert", bySitecoreInsert);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		returnToDefaultContent();
		// Add Service Hotline
		responseFromPage = clickButton("Service Hotline Number Insert External Link",
				bySitecoreServiceHotlineInsertExternalLink);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if (!isSwitchFrame)
			return new ResponseFromPage(false,
					"adding the item " + "Contact Hotline Number" + " failed: cannot switch to parent iframe");
		isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if (!isSwitchFrame)
			return new ResponseFromPage(false,
					"adding the item " + "Contact Hotline Number" + " failed: cannot switch to child iframe");
		responseFromPage = enterDetails(sitecoreServiceHotline, "Service Hotline Number", bySitecoreDescription);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = enterDetails(sitecoreServiceHotlineUrl, "Url", bySitecoreSitecoreUrl);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = clickButton("Insert", bySitecoreInsert);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		returnToDefaultContent();
		// Add Service Hotline Label
		responseFromPage = enterDetails(sitecoreServiceHotlineLabel, "Service Hotline Label",
				bySitecoreServiceHotlineLabel);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		return new ResponseFromPage(true, "Content added to item successfully");

	}

	private ResponseFromPage insertSeviceContactIcon() throws Throwable {
		ResponseFromPage responseFromPage;
		Thread.sleep(1000);
		WebElement contactHotlineIcon = getRelativeNear(bySitecoreContactHotlineIcon, "input");
		responseFromPage = clickButton("Contact Hotline", contactHotlineIcon);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = openAnyIconNode("Steyr Agriculture");
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Item Select", bySitecoreContactHotlineIconSelect);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		// Service Hotline Icon
		Thread.sleep(1000);
		WebElement serviceHotlineIcon = getRelativeNear(bySitecoreServiceHotlineIcon, "input");
		responseFromPage = clickButton("Service Hotline", serviceHotlineIcon);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = openAnyIconNode("Steyr Agriculture");
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Item Select", bySitecoreServiceHotlineIconSelect);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		return new ResponseFromPage(true, "Contact and Service Icon added to item successfully");

	}

	public ResponseFromPage addComponentInExperienceEditor() throws Throwable {
		ResponseFromPage responseFromPage;
		responseFromPage = reachAutomationSite();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		if (sitecoreType.equals("type2")) {
			responseFromPage = openAnyNode("agriculture");
			if (!responseFromPage.isTrue())
				return responseFromPage;
		}
		responseFromPage = recreatePage(sitecoreCanWeHelpPageName); // to do site core
		if (!responseFromPage.isTrue())
			return responseFromPage;
//		responseFromPage = LockAndEdit("Lock and edit", Constants.BY_SITECORE_LOCK_AND_EDIT);
//		if(!responseFromPage.isTrue()) return responseFromPage;
//		responseFromPage=editBreadcrumbTitle("Can We Help", bySitecoreBreadcrumbTitle);
//		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = openInExperienceEditor("Next Step Page", bySitecoreCanWeHelpPage);
		if (!responseFromPage.isTrue())
			return responseFromPage;
//		responseFromPage = LockAndEditInExperienceEditor("Next Step Page");
//		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = quickInsertBelowInExperienceEditor();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering("User Experience",
				By.xpath("//span[normalize-space()='Can We Help']")); // to check
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent("User Experience", bySitecoreCanWeHelpComponentName);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = saveAndApproveInExperienceEditor();
		if (!responseFromPage.isTrue())
			return responseFromPage;

		return new ResponseFromPage(true, "Page Created and Can We Help Component added Successfully.");
	}

//////////////////Front End

	public String getUrl(String brandName) {
		String url = byVerifyUrl;	
		return url;
	}

	public ResponseFromPage navigateToFrontendApplication(String Url) throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToAppsInNewTab(Url);
		return responseFromPage;
	}

	public ResponseFromPage verifyCanWeHelpComponent(String Key) throws Throwable {
		ResponseFromPage responseFromPage;
		if (getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			WebElement element = isVisible(byverifyCanWeHelp);
			Thread.sleep(3000);
			if (element != null) {
				String elementText = element.getText();
				System.out.println(elementText + "<br/>" + " ********Comopnent is present on webpage********");
			}
		}
		responseFromPage = verifyDetail(sitecoreHeading, "Heading", byverifyHeading);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = verifyDetail(sitecoreBodyText, "Body Text", byverifyBodyText);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = verifyDetail(sitecoreContactHotline, "Contact Hotline", byverifyContactHotlineNumber);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = clickButton("Contact Hotline Url Redirection", byverifyContactHotlineNumber);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		switchToActiveWindow();
		verifyContactHotlineTitle = getPageTitle();
		responseFromPage = verifyTitle(verifyContactHotlineTitle);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		browseBackWithoutUrl();
		returnToDefaultContent();
		responseFromPage = verifyDetail(sitecoreServiceHotline, "Service Hotline", byverifyServiceHotlineNumber);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = clickButton("Service Hotline Url Redirection", byverifyServiceHotlineNumber);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		switchToActiveWindow();
		verifyServiceHotlineTitle = getPageTitle();
		responseFromPage = verifyTitle(verifyServiceHotlineTitle);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		browseBackWithoutUrl();
		returnToDefaultContent();
		responseFromPage = verifyDetail(sitecoreServiceHotlineLabel, "Service Hotline Label",
				byverifyServiceHotlineLabel);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		WebElement contactIcon = isVisible(byVerifyContactIcon);
		if (contactIcon != null) {

			if (!responseFromPage.isTrue())
				return responseFromPage;
		} else {
			return new ResponseFromPage(false, "Icon is not same as backend");
		}
		WebElement serviceIcon = isVisible(byVerifyServiceIcon);
		if (serviceIcon != null) {
			switchToOriginalWindow();
			if (!responseFromPage.isTrue())
				return responseFromPage;
		} else {
			return new ResponseFromPage(false, "Icon is not same as backend");
		}
		return new ResponseFromPage(true,
				"Component name : " + "</br>" + Key + " is visible on frontend application and Details are verified"
						+ "</br>" + "Contact Hotline Title is verified as: " + "<b>"+verifyContactHotlineTitle+"</b>" + "</br>"
						+ "Service Hotline Title verified as: " +"<b>"+verifyServiceHotlineTitle+"</b>");
	}

	public String getTitleOfPage() {
		String pageTitle = getPageTitle();
		return pageTitle;
	}

	public ResponseFromPage openAnyIconNode(String nodeName) throws Exception {
		// img[@alt='Steyr Agriculture']
		WebElement relativeElement = getRelativeLeft(By.xpath("//img[@alt='" + nodeName + "']"), "img");
		if (relativeElement == null)
			return new ResponseFromPage(false, nodeName + " icon node is not found");
		WebElement element = isElementClickable(relativeElement);
		if (element != null) {
			if (getAttribute(element, "src").contains("collapsed"))
				click(element);
			Thread.sleep(1000);
			return new ResponseFromPage(true, nodeName + " icon node button is clicked");
		} else {
			return new ResponseFromPage(false, nodeName + " icon node button cannot be clicked");
		}
	}
}
