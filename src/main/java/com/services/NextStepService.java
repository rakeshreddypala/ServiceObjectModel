package com.services;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class NextStepService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;

	// Configurations
	public String sitecoreNextStepsComponentName = "NextStep_AutomationTest", sitecoreContainerTitle = "Next Step",
			sitecoreContainerName = "NextStepContainer_AutomationTest",
			sitecorePrimaryCtaUrl = "https://www.google.com", sitecorePrimaryCta = "Link",
			sitecoreCard = "NextStepCard", sitecoreAutomationPageNextStep = "NextStep_AutomationPage",
			sitecoreTitleBackgroundColor = "CaseCE Grey_rgb(155;155;155)",
			sitecoreCTAColor = "CaseCE White_rgb(255;255;255)", sitecoreIconValue = "action-3D",
			// details
			verifyCTATitle = Constants.VERIFY_DEFAULT_PRIMARY_CTA_TITLE, name, color, sitecoreNextStepType = "type1",
			icon,frontEndUrl="";

	// Sitecore Backend
	By bySitecoreTitle = By.xpath("(//div[normalize-space()='Title:'])[1]"),
			bySitecoreBackgroundColor = By.xpath("(//select[@class='scContentControl scCombobox'])[1]"),
					bySitecoreNextStepsContainer = By.xpath("(//div[@class='scPopup'])[2]//td[text()='Next Steps Container']"),
			bySitecoreCTABackColor = By.xpath("(//select[@class='scContentControl scCombobox'])[2]"),
			bySitecoreNextSteps = By.xpath("//div[@class='scContentTreeNode']//span[text()='Next Steps']"),
			bySitecoreIcon = By.xpath("(//div[normalize-space()='Icon:'])"),
			bySitecoreIconSelect = By.xpath("//div[text()='" + sitecoreIconValue + "']"),
			bySitecoreInsertCTA = By.xpath("//div[text()='Url:']/..//a[@href='#'][text()='Insert external link']"),
			bySitecoreInsertCard = By.xpath("(//div[@class='scPopup'])[2]//td[text()='Next Step Card']"),
			bySitecoreBreadcrumbTitle = By.xpath("//div[text()='Breadcrumb Title:'] "),
			// Frontend verify
			byVerifyTitle = By.xpath(
					"//div[@class='next-steps-list__item--title next-steps-list__item--title__bg-grey rich-text']"),
			byVerifyPrimaryCTA = By.xpath("//div[text()='Primary CTA description']"),
			byVerifyBackgroundColor = By
					.xpath("(//div[contains(@class,'next-steps-list__item--title__bg-grey rich-text')])[1]"),
			byVerifyIcon = By.xpath("//span[@aria-label='" + sitecoreIconValue + "']"),
			byVerifyCTAColor = By.xpath("(//div[contains(@class,'next-steps-list')])[2]");

	// Local
	By bySitecoreNextStepsComponent = By
			.xpath("//div[@class='scContentTreeNode']//span[text()='" + sitecoreNextStepsComponentName + "']"),
			bySitecoreNextStepCard1 = By
					.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='" + sitecoreCard + "']"),
			bySitecorePageNextStep = By
					.xpath("//div[@class='scContentTreeNode']//span[text()='" + sitecoreAutomationPageNextStep + "']");

	String  pageTitleCaseCe, pageTitleNhce, pageTitleCaseIh,
			bgColor, CTAColor;

	public NextStepService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void initializeLocalVariables() throws Exception {
		bySitecoreNextStepsComponent = By
				.xpath("//div[@class='scContentTreeNode']//span[text()='" + sitecoreNextStepsComponentName + "']");
		bySitecoreNextStepCard1 = By
				.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='" + sitecoreCard + "']");
		bySitecorePageNextStep = By
				.xpath("//div[@class='scContentTreeNode']//span[text()='" + sitecoreAutomationPageNextStep + "']");
		bySitecoreIconSelect = By.xpath("//div[text()='" + sitecoreIconValue + "']");
		byVerifyIcon = By.xpath("//span[@aria-label='" + sitecoreIconValue + "']");
		frontEndUrl = getFrontEndUrlPrefix() + sitecoreAutomationPageNextStep;
		pageTitleCaseCe = sitecoreAutomationPageNextStep + " | CASE";
		pageTitleNhce = sitecoreAutomationPageNextStep + " | New Holland Construction";
		pageTitleCaseIh = sitecoreAutomationPageNextStep + " | Case IH";
	}

	// create NextStep Data Source
	public ResponseFromPage createNextStep() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = reachAutomationSite();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = openAnyNode("Data");
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = openAnyNode("Next Steps"); // siteCore constant
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(2000);
		WebElement component = isVisible(bySitecoreNextStepsComponent);
		if (component != null) {
			responseFromPage = clickButton("Component", component);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = approveIfNotApproved("component", bySitecoreNextStepsComponent);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT, Constants.BY_SITECORE_LOCK_AND_EDIT);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			Thread.sleep(1000);
			responseFromPage = insertContentInContainer();
			if (!responseFromPage.isTrue())
				return responseFromPage;
			return new ResponseFromPage(true, "Next Step Container is present and Data edited successfully " + "<br/>"
					+ "Title: " +"<b>"+ sitecoreContainerTitle +"</b>"+ "<br/>" + "Next Step Title BackGround Color: "
					+"<b>"+ sitecoreTitleBackgroundColor +"</b>"+ "<br/>" + "Next Step CTA Background Color: " +"<b>"+ sitecoreCTAColor+"</b>");
		}
		WebElement nextSteps = isClickable(bySitecoreNextSteps);
		if (nextSteps != null) {
			contextClick(nextSteps);
		} else {
			return new ResponseFromPage(false, "cannot click testimonial component button");
		}
		responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("component", bySitecoreNextStepsContainer);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = enterNameForNewItem(sitecoreNextStepsComponentName, "component");
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = insertContentInContainer();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		return new ResponseFromPage(true, "Next Step container created and data added to container successfully"
				+ "<br/>" + "Title: " +"<b>"+ sitecoreContainerTitle +"</b>"+ "<br/>" + "Next Step Title BackGround Color: "
				+"<b>"+ sitecoreTitleBackgroundColor +"</b>"+ "<br/>" + "Next Step CTA Background Color: " +"<b>"+ sitecoreCTAColor+"</b>");
	}

	// insert content in Next Step Container
	public ResponseFromPage insertContentInContainer() throws Exception {
		ResponseFromPage responseFromPage;
		// Enter Title
		if (sitecoreNextStepType.equals("type1")) {
			WebElement title = getRelativeNear(bySitecoreTitle, "input");
			responseFromPage = enterDetails(sitecoreContainerTitle, "Next Step", title);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			// BackGround Color select
			name = getNameOrColor(sitecoreTitleBackgroundColor, "name");
			responseFromPage = selectFromDropdownList("background color", bySitecoreBackgroundColor, name);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			// CTA BackGround Color select
			name = getNameOrColor(sitecoreCTAColor, "name");
			responseFromPage = selectFromDropdownList("CTA color", bySitecoreCTABackColor, name);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		}
		if (sitecoreNextStepType.equals("type2")) {
			WebElement titleIH = getRelativeNear(bySitecoreTitle, "input");
			responseFromPage = enterDetails(sitecoreContainerTitle, "Next Step", titleIH);
			if (!responseFromPage.isTrue())
				return responseFromPage;

		}
		// Save and approve container
		responseFromPage = saveAndApprove("Next Step Component");
		if (!responseFromPage.isTrue())
			return responseFromPage;
		return new ResponseFromPage(true, "Content added to Next Step Container successfully");

	}

	// create card in Next step container
	public ResponseFromPage createCard() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = openAnyNode(sitecoreNextStepsComponentName);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		WebElement card = isVisible(bySitecoreNextStepCard1);
		if (card != null) {
			responseFromPage = clickButton("card", card);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = approveIfNotApproved("card", bySitecoreNextStepCard1);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT, Constants.BY_SITECORE_LOCK_AND_EDIT);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			Thread.sleep(1000);
			responseFromPage = insertContentIntoCard();
			if (!responseFromPage.isTrue())
				return responseFromPage;
			return new ResponseFromPage(true, "Next Step Card is present and below data edited successfully" + "<br/>"
					+ "Next Step Card Icon: " +"<b>"+ sitecoreIconValue +"</b>"+ "</br>" + "CTA Link: " +"<b>"+ sitecorePrimaryCtaUrl+"</b>");
		}
		WebElement nextStepContainer = isVisible(bySitecoreNextStepsComponent);
		if (nextStepContainer != null) {
			contextClick(nextStepContainer);
		} else {
			return new ResponseFromPage(false, "cannot click Next Step component button");
		}
		responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("component", bySitecoreInsertCard);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = enterNameForNewItem(sitecoreCard, "component");
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = insertContentIntoCard();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		return new ResponseFromPage(true, "Next Step Card created successfully" + "<br/>" + "Next Step Card Icon: "
				+"<b>"+ sitecoreIconValue +"</b>"+ "</br>" + "CTA Link: " +"<b>"+ sitecorePrimaryCtaUrl+"</b>");

	}

	// insert content into card
	public ResponseFromPage insertContentIntoCard() throws Exception {
		ResponseFromPage responseFromPage;
		Thread.sleep(2000);
		// Icon
		WebElement sitecoreIcon = getRelativeNear(bySitecoreIcon, "table");
		responseFromPage = clickButton("sitecore Icon", sitecoreIcon);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(5000);
		responseFromPage = clickButton("Icon Select", bySitecoreIconSelect);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		// CTA
		responseFromPage = editCTA(sitecorePrimaryCtaUrl, "Next Step", "Link", bySitecoreInsertCTA);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		// Save and Approve
		responseFromPage = saveAndApprove("Card");
		if (!responseFromPage.isTrue())
			return responseFromPage;
		return new ResponseFromPage(true, "Content added to item successfully");

	}

	// Experience editor
	public ResponseFromPage addNextStepsComponent() throws Throwable {
		ResponseFromPage responseFromPage;
		// Creating a new page
		responseFromPage = recreatePage(sitecoreAutomationPageNextStep); // to do site core
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = openInExperienceEditor("Next Step Page", bySitecorePageNextStep);
		if (!responseFromPage.isTrue())
			return responseFromPage;
//		responseFromPage = LockAndEditInExperienceEditor("Next Step Page");
//		if (!responseFromPage.isTrue())
//			return responseFromPage;
		responseFromPage = quickInsertBelowInExperienceEditor();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering("Next Steps", By.xpath("//span[normalize-space()='Next Steps']")); // to
																														// check
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent("Next Steps", bySitecoreNextStepsComponent);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = saveAndApproveInExperienceEditor();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true, "Next Steps component is added into the Page successfully");
	}
	// ---------------------------------------------FRONT-END-------------------------------------------------------

	
	public String getTitleOfPage(String brandName) {
		String pageTitle = null;
		switch (brandName) {
		case Constants.BRANDNAME_CASE_CE:
			pageTitle = pageTitleCaseCe;
			break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:
			pageTitle = pageTitleNhce;
			break;
		case Constants.BRANDNAME_CASE_IH:
			pageTitle = pageTitleCaseIh;
			break;
		}
		return pageTitle;
	}

	public ResponseFromPage navigateToFrontendApplication() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		return responseFromPage;
	}

	public ResponseFromPage verifyValuesInFrontEnd() throws Exception {
		ResponseFromPage responseFromPage;
		// Next Step Title
		if (sitecoreNextStepType.equals("type1")) {
			responseFromPage = verifyDetail(sitecoreContainerTitle, "Title", byVerifyTitle);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			// Background color
			Thread.sleep(500);
			color = getNameOrColor(sitecoreTitleBackgroundColor, "color");
			responseFromPage = verifyBackgroundColor(color, "background color", byVerifyBackgroundColor);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			// CTA color
			color = getNameOrColor(sitecoreCTAColor, "color");
			responseFromPage = verifyBackgroundColor(color, "CTA color", byVerifyCTAColor);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			// CTA Title
			responseFromPage = verifyCTA(verifyCTATitle, "Next Step", "Link CTA description", byVerifyPrimaryCTA);
			if (!responseFromPage.isTrue())
				return responseFromPage;

		}
		if (sitecoreNextStepType.equals("type2")) {
			responseFromPage = verifyDetail(sitecoreContainerTitle, "Title", byVerifyTitle);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			// CTA Title
			responseFromPage = verifyCTA(verifyCTATitle, "Next Step", "Link CTA description", byVerifyPrimaryCTA);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		}
		responseFromPage = browseBackWithoutUrl();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		returnToDefaultContent();
		// Icon
		WebElement icon = isVisible(byVerifyIcon);
		if (icon != null) {
			switchToOriginalWindow();
			return new ResponseFromPage(true, "All Details are verified successfully and Icon is same as backend"
					+ "</br>"+"CTA Redirection Successful and Title verified as: " +"<b>"+ verifyCTATitle+"</b>");
		} else {
			return new ResponseFromPage(false, "Icon is not same as backend");
		}
	}

	
}
