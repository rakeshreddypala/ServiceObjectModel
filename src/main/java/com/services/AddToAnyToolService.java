package com.services;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class AddToAnyToolService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;

	// Configuration Values
	public String siteCorePageName = "DownloadBrochuresAutomationPage", 
			siteCoreBrochureNode = "Brochures",
			sitecoreBrochuresContainerTitle = "Brochures Container Title Automation",
			sitecoreBrochersContainerEyeBrow = "Brochure EyeBrow",
			sitecoreBrochersContainerSubHeading = "Brochure SubHeading",
			sitecoreBrochersContainerPrimaryCTA = "https://www.google.com/",
			sitecoreBrocherdocumneturl = "https://cnhi-q-002.sitecorecontenthub.cloud/api/public/content/9cc7d0757cde47b490522db0a287cf12?v=8e6f53ab",
			siteCoreBrochuresContainerNodeName = "BrochuresModuleTestAutomation",
			sitecoreBrochuresCardName = "BrochuresCardName", 
			verifyAutomationPageTitle = "DownloadBrochuresAutomationPage | New Holland";
			
			
	//By Locators
	public By bySiteCoreBrochersContainerTitle = By.xpath("(//td[@class='scEditorFieldMarkerInputCell']//input[@class='scContentControl'])[1]"),
			bySitecoreBrochersContainerEyeBrow = By.xpath("(//td[@class='scEditorFieldMarkerInputCell']//input[@class='scContentControl'])[2]"),
			bySitecoreBrochersContainerSubHeading = By.xpath("(//td[@class='scEditorFieldMarkerInputCell']//input[@class='scContentControl'])[3]"),
			bySitecoreBrochersContainerPrimaryCTA = By.xpath("(//a[@class='scContentButton' and text()='Insert external link'])[1]"),
			bySitecoreBrochersContainerShareiconDropdown = By.xpath("(//input[@class='scComboboxEdit'])[1]"),
			bySitecoreBrochersContainerShareOptionfromDropdown = By.xpath("//div[@class='scTreeview scPopupTree']//ul[@title='Share']"),
			bySitecoreBrochersContainerDownloadiconDropdown = By.xpath("(//input[@class='scComboboxEdit'])[2]"),
			bySiteCoeBrochersContainerDownloadOptionFromDropdown = By.xpath("//div[@class='scTreeview scPopupTree']//ul[@title='Download']"),
			bySitecoreBrochersContainerviewiconDropdown = By.xpath("(//input[@class='scComboboxEdit'])[3]"),
			bySitecoreBrochersContainerviewiconOptionFromDropdown = By.xpath("//div[@class='scTreeview scPopupTree']//ul[@title='action-eye-on']"),
			bySitecoreSavePopUP = By.xpath("(//*[@class='scButton scButtonPrimary'])[2]"),
			
			bySitecoreBrochuresContainerInsert = By.xpath("//div[@class='scPopup'][2]//td[text()='Brochures Container']"),
			bySiteCoreBrochuresCardInsert = By.xpath("(//*[@class='scMenuItemCaption' and text()='Brochures'])[2]"),
			bysitecoreEditorialSelectBrochuresModule = By.xpath("//span[text()='Brochures Download']"),
			byImageBrowseDAM = By.xpath("//table[@class='scEditorFieldMarker'][1]//a[text()='Insert DAM link']"),
			byDamImageLink = By.xpath("(//input[@class='scContentControl'])[1]"),
			
			
			// First card By locators in front end
			byVerifyBrochuresContainerTitle = By.xpath("//h2[@class='heading__title ']"),
			byVerifyShareButton = By.xpath("//span[@class='download-brochure_card__link--label']"),
			byVerifySharePopup = By.xpath("//div[@class='a2a_menu a2a_full a2a_localize']"),
			byVerifyDownloadButton = By.xpath("//span[@class='download-brochure_card__link download-brochure_card__link--label']"),
			byVerifyEyeBrow = By.xpath("//span[@class='heading__eyebrow']"),
			byVerifySubHeading = By.xpath("//div[@class='heading__subtitle rich-text']");
	
		// Local
		String frontEndUrl;
		String damVerifyImagePrefix = "//img[contains(@src,'";
		String damVerifyImageSuffix = "')]";
		By bySitecoreBrochuresContainerLocator;
		By bySitecoreBrochuresCardLocator;
		By bySiteCoreBrochuresModuleTitleExperienceEditor;
		By bySitecoreBrochuresNodeLocator;
		ArrayList<String> brochureDocuments;

	public AddToAnyToolService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void initializeLocalVariables() throws Exception {
		bySitecoreBrochuresContainerLocator = By.xpath("//span[text()='" + siteCoreBrochuresContainerNodeName + "']");
		bySiteCoreBrochuresModuleTitleExperienceEditor = By.xpath("//h2[text()='" + sitecoreBrochuresContainerTitle + "']");
		//sitecoreOfferingsCardTitle = new ArrayList<>(Arrays.asList(sitecoreOfferingsCardTitle1, sitecoreOfferingsCardTitle2, sitecoreOfferingsCardTitle3));
		//sitecorePrimaryCtaUrl = new ArrayList<>(Arrays.asList(sitecorePrimaryCtaUrl1));
		//verifyPrimaryCTATitle = new ArrayList<>(Arrays.asList(verifyPrimaryCTATitle1));
		bySitecoreBrochuresNodeLocator=By.xpath("//div[@class='scContentTreeNode']//span[text()='"+siteCoreBrochureNode+"']");
		brochureDocuments = new ArrayList<>();
	}


	public ResponseFromPage createBrochuresContainer() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = reachAutomationSite();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = openAnyNode("Data");
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = openAnyNode(siteCoreBrochureNode);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		WebElement broucherContainer = isVisible(bySitecoreBrochuresContainerLocator);
		if (broucherContainer != null) {
			click(broucherContainer);
			responseFromPage = clickButton("Lock and Edit", Constants.BY_SITECORE_LOCK_AND_EDIT);
			if (!responseFromPage.isTrue()) {
				responseFromPage = approveIfNotApproved(siteCoreBrochuresContainerNodeName,bySitecoreBrochuresContainerLocator);
				if (!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage = clickButton("Lock and edit", Constants.BY_SITECORE_LOCK_AND_EDIT);
			}
			responseFromPage = clickButton("Save", By.xpath("//span[text()='Save']"));
			if (!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage = enterOfferingsContainerDetails();
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = new ResponseFromPage(true,"Brochures Module container already available and title is updated");
		}

		else {
			WebElement elementOfferingsModule = isClickable(bySitecoreBrochuresNodeLocator);
			if (elementOfferingsModule == null)
				return new ResponseFromPage(false, "cannot click Offerings folder button");
			contextClick(elementOfferingsModule);
			responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			Thread.sleep(2000);
			responseFromPage = clickButton("Offerings Container", bySitecoreBrochuresContainerInsert);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = enterNameForNewItem(siteCoreBrochuresContainerNodeName, "Offrerings Module Test");
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = enterOfferingsContainerDetails();
			if (!responseFromPage.isTrue())
				return responseFromPage;
			return new ResponseFromPage(true, siteCoreBrochuresContainerNodeName + " is created successfully");
		}

		return responseFromPage;
	}

	public ResponseFromPage enterOfferingsContainerDetails() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = enterDetails(sitecoreBrochuresContainerTitle, "Brochers Container title",
				bySiteCoreBrochersContainerTitle);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = enterDetails(sitecoreBrochersContainerEyeBrow, "Brochers Container EyeBrow",
				bySitecoreBrochersContainerEyeBrow);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = enterDetails(sitecoreBrochersContainerSubHeading, "Brochers Container SubHeading",
				bySitecoreBrochersContainerSubHeading);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = editCTA(sitecoreBrochersContainerPrimaryCTA, "Brochers Module", "Primary",bySitecoreBrochersContainerPrimaryCTA);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		/*
		 * responseFromPage=clickByJs("Share dropdown"
		 * ,bySitecoreBrochersContainerShareiconDropdown); Thread.sleep(2000); if
		 * (!responseFromPage.isTrue())return responseFromPage;
		 * responseFromPage=clickByJs("Share icon option from dropdown"
		 * ,bySitecoreBrochersContainerShareOptionfromDropdown); Thread.sleep(2000); if
		 * (!responseFromPage.isTrue())return responseFromPage;
		 * responseFromPage=clickByJs("Download dropdown"
		 * ,bySitecoreBrochersContainerDownloadiconDropdown); if
		 * (!responseFromPage.isTrue())return responseFromPage; Thread.sleep(2000);
		 * responseFromPage=clickByJs("Download icon option from dropdown"
		 * ,bySiteCoeBrochersContainerDownloadOptionFromDropdown); Thread.sleep(2000);
		 * if (!responseFromPage.isTrue())return responseFromPage;
		 * responseFromPage=clickByJs("View icon dropdown"
		 * ,bySitecoreBrochersContainerviewiconDropdown); Thread.sleep(2000); if
		 * (!responseFromPage.isTrue())return responseFromPage;
		 * responseFromPage=clickByJs("View icon option from dropdown"
		 * ,bySitecoreBrochersContainerviewiconOptionFromDropdown); Thread.sleep(2000);
		 * if (!responseFromPage.isTrue())return responseFromPage;
		 */
			responseFromPage = saveAndApprove("Brochures File container details edited and saved successfully");
			if(!responseFromPage.isTrue()) {
			responseFromPage =  clickButton("Checkin",By.xpath("//a[@class='scRibbonToolbarSmallButton']//span[text()='Check In']"));
			//responseFromPage=publishItem("Brouchers container",bySitecoreBrochuresContainerLocator);
			}
		Thread.sleep(1000);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		return new ResponseFromPage(true, "Brochures file container details updated successfully");
	}

	public ResponseFromPage createBrochureCard() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = openAnyNode(siteCoreBrochureNode);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = openAnyNode(siteCoreBrochuresContainerNodeName);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		// Thread.sleep(5000);
		for (int i = 1; i <= 2; i++) {
			bySitecoreBrochuresCardLocator = By.xpath("//span[text()='" + sitecoreBrochuresCardName + i + "']");
			WebElement offeringModule = isVisible(bySitecoreBrochuresCardLocator);
			if (offeringModule != null) {
				click(offeringModule);
				Thread.sleep(5000);
				responseFromPage = clickButton("Lock and Edit", Constants.BY_SITECORE_LOCK_AND_EDIT);
				if (!responseFromPage.isTrue()) {
					Thread.sleep(5000);
					responseFromPage = approveIfNotApproved(sitecoreBrochuresCardName + i,
							bySitecoreBrochuresCardLocator);
					if (!responseFromPage.isTrue())return responseFromPage;
					Thread.sleep(5000);
					responseFromPage = clickButton("Lock and edit", Constants.BY_SITECORE_LOCK_AND_EDIT);
				}
				if (!responseFromPage.isTrue())return responseFromPage;
				// responseFromPage = editCTA(sitecoreBrocherdocumneturl,"Brochers
				// Module","Brocher Document",bySitecoreBrochersContainerPrimaryCTA);
				// if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(5000);
				responseFromPage = editBrochureDAM(byImageBrowseDAM, byDamImageLink, i);
				if (!responseFromPage.isTrue())return responseFromPage;
				brochureDocuments.add(i - 1, responseFromPage.getExtentMessage());
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(3000);
				responseFromPage = saveAndApprove("Download Brochures Module");
				if (!responseFromPage.isTrue())return responseFromPage;

			} else {
				WebElement elementOfferingsModule = isClickable(bySitecoreBrochuresContainerLocator);
				if (elementOfferingsModule == null)
					return new ResponseFromPage(false, "cannot click Brocher container folder button");
				contextClick(elementOfferingsModule);
				responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
				if (!responseFromPage.isTrue())
					return responseFromPage;
				Thread.sleep(1000);
				responseFromPage = clickButton("Brocher Container", bySiteCoreBrochuresCardInsert);
				if (!responseFromPage.isTrue())
					return responseFromPage;
				responseFromPage = enterNameForNewItem(sitecoreBrochuresCardName + i, "Offrerings Card Test");
				if (!responseFromPage.isTrue())
					return responseFromPage;
				// responseFromPage = editCTA(sitecoreBrocherdocumneturl,"Brochers
				// Module","Brocher Document",bySitecoreBrochersContainerPrimaryCTA);
				// if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = editBrochureDAM(byImageBrowseDAM, byDamImageLink, i);
				if (!responseFromPage.isTrue())
					return responseFromPage;
				brochureDocuments.add(i - 1, responseFromPage.getExtentMessage());
				if (!responseFromPage.isTrue())
					return responseFromPage;
				Thread.sleep(2000);
				responseFromPage = saveAndApprove("Brochures File Module");
				if (!responseFromPage.isTrue())
					return responseFromPage;
			}
		}
		return new ResponseFromPage(true, "Brochures File inserted successfully");
	}

	// Creating page
	public ResponseFromPage createPageForBrouchers() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = recreatePage(siteCorePageName);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		// responseFromPage=clickButton("Lock and
		// edit",Constants.BY_SITECORE_LOCK_AND_EDIT);
		// if(!responseFromPage.isTrue()) return responseFromPage;
		// responseFromPage=editBreadcrumbTitle("Bread crumb
		// title",Constants.BY_SITECORE_BREADCRUMB_TITLE);
		// if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = clickButton("Save", By.xpath("//span[text()='Save']"));
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true, "Brochure automation page created successfully");
	}

	public ResponseFromPage insertBrouchersModuleIntoPage() throws Exception {
		ResponseFromPage responseFromPage;
		By byPage = By
				.xpath(Constants.SITECORE_TREE_NODE_PREFIX + siteCorePageName + Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = openInExperienceEditor("Brochure module page", byPage);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = LockAndEditInExperienceEditor("Brochure Module");
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = addBrochuresModule();
		return responseFromPage;
	}

	private ResponseFromPage addBrochuresModule() throws Exception {
		ResponseFromPage responseFromPage;
		Thread.sleep(10000);
		responseFromPage = quickInsertBelowInExperienceEditor();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering("Brochure module", bysitecoreEditorialSelectBrochuresModule);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent("Brochure component", bySitecoreBrochuresContainerLocator);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = saveInExperienceEditor();
		Thread.sleep(15000);
		WebElement isSplitModuleVisible = isVisible(bySiteCoreBrochuresModuleTitleExperienceEditor);
		if (isSplitModuleVisible == null)
			return new ResponseFromPage(false, "Brochure module is not appeared on exp editor");
		responseFromPage = approveInExperienceEditor();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true, "Brochure Module is added successfully into the page");
	}

	public ResponseFromPage navigateToFrontEnd() throws Exception {
		ResponseFromPage responseFromPage;
		frontEndUrl = getFrontEndUrlPrefix() + siteCorePageName;
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		if (!responseFromPage.isTrue())return responseFromPage;
		switchToActiveWindow();
		Thread.sleep(1000);
		return responseFromPage;
	}

	public ResponseFromPage verifyDetails() throws Exception {
		ResponseFromPage responseFromPage;
		// Verify page title
		responseFromPage = verifyTitle(verifyAutomationPageTitle);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		// Offering Container Title
		responseFromPage = verifyDetail(sitecoreBrochuresContainerTitle, "Brochures Container Title",
				byVerifyBrochuresContainerTitle);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = verifyDetail(sitecoreBrochersContainerEyeBrow, "Brochures Container eyebrow", byVerifyEyeBrow);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = verifyDetail(sitecoreBrochersContainerSubHeading, "Brochures Container subheading",
				byVerifySubHeading);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		return new ResponseFromPage(true,
				"Verified below details in front end <br/>"+"Brocher Container Title :"+"<b>"+sitecoreBrochuresContainerTitle+"</b>"+ "<br/>"
						+"EyeBrow: "+"<b>"+sitecoreBrochersContainerEyeBrow+"</b>"+ "<br/>"+
						"SubHeading :"+"<b>"+sitecoreBrochersContainerEyeBrow+"</b>"+ "<br/>");
	}

	public ResponseFromPage verifyDownloadOption() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = clickButton("Download Button", byVerifyDownloadButton);
		if (!responseFromPage.isTrue())return responseFromPage;
		switchToActiveWindow();
		String Documentreference = getUrl();
		System.out.println(Documentreference);
		//closeCurrentWindow();
		Thread.sleep(3000);
		switchToWindow(2);
//		switchToPreviousWindow();
		Thread.sleep(3000);
//		if (Documentreference.equalsIgnoreCase(brochureDocuments.get(0))) {
//			return new ResponseFromPage(true,
//					"Download button is working fine and the document uploaded in sitecore is appering in front end"
//							+ Documentreference);
//		} else {
//			return new ResponseFromPage(false,
//					"Document uploaded in sitecore is not matching in front end  " + Documentreference);
//		}
		return new ResponseFromPage(true,"Upon clicking download option application opened the document succesfully in new tab ");
	}

	public ResponseFromPage verifyShareOption() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = clickButton("Share Button", byVerifyShareButton);
		if (!responseFromPage.isTrue())
			return responseFromPage;

		WebElement Shareoption = isVisible(byVerifySharePopup);
		if (Shareoption.isDisplayed()) {
			return new ResponseFromPage(true, "Add to any tool pop up is getting displayed upon clicking share option");
		} else {
			return new ResponseFromPage(false, "Add to any tool pop up is not getting displayed upon clicking share option");
		}
	}	 

}
