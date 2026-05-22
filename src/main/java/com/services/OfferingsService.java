package com.services;

import java.util.ArrayList;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class OfferingsService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;

	//Configuration Values
	public String 
	siteCoreOfferingsNode="Offers",
	siteCorePageName="OfferingsModuleAutomationPage",
	sitecoreOfferingsContainerTitle="Offering Container Title Automation",
	siteCoreOfferingsContainerNodeName = "OfferingModuleTestAutomation",
	sitecoreOfferingsCardName="OfferingsCardName",
	verifySteyrcardBordercolor="rgb(226, 0, 38)",
	verifyAutomationPageTitle="OfferingsModuleAutomationPage|steyr",
	//Offerings Card1
	sitecoreOfferingsCardTitle1="Offering Card Title Automation",
	sitecoreOfferingsCardSubTitle1="Offering Card Subtitle Automation",
	sitecorePrimaryCtaUrl1="https://www.google.com/",
	sitecoreSecondaryCtaUrl1="https://www.youtube.com/",
	verifyPrimaryCTATitle1="Google",
	verifySecondaryCTATitle1="YouTube",
	//Offerings Card2
	sitecoreOfferingsCardTitle2="Offering Card Title Automation",
	sitecoreOfferingsCardSubTitle2="Offering Card Subtitle Automation",
	sitecorePrimaryCtaUrl2="https://www.google.com/",
	sitecoreSecondaryCtaUrl2="https://www.youtube.com/",
	verifyPrimaryCTATitle2="Google",
	verifySecondaryCTATitle2="YouTube",
	//Offerings Cards3
	sitecoreOfferingsCardTitle3="Offering Card Title Automation",
	sitecoreOfferingsCardSubTitle3="Offering Card Subtitle Automation",
	sitecorePrimaryCtaUrl3="https://www.google.com/",
	sitecoreSecondaryCtaUrl3="https://www.youtube.com/",
	verifyPrimaryCTATitle3="Google",
	verifySecondaryCTATitle3="YouTube";

	//By locators
	public By
	bySiteCoreOfferingsContainerTitle=By.xpath("//td[@class='scEditorFieldMarkerInputCell']//textarea[@class='scContentControlMemo']"),
	bySitecoreOfferingsContainerSubTitle=By.xpath("//*[@class='scContentButton' and text()='Show editor']"),
	bySitecoreOfferingsCardTitle=By.xpath("(//td[@class='scEditorFieldMarkerInputCell']//textarea[@class='scContentControlMemo'])[1]"),
	bySitecoreOfferingCardSubTitle=By.xpath("(//td[@class='scEditorFieldMarkerInputCell']//textarea[@class='scContentControlMemo'])[2]"),
	bySitecoreSavePopUP=By.xpath("(//*[@class='scButton scButtonPrimary'])[2]"),
	
	bySitecoreOfferingsContainerInsert = By.xpath("//div[@class='scPopup'][2]//td[text()='Offerings Container']"),
	bySiteCoreOfferingsCardInsert = By.xpath("(//*[@class='scMenuItemCaption' and text()='Offerings Card'])[2]"),
	bysitecoreEditorialSelectOfferingsModule=By.xpath("//span[text()='Offerings']"),
	byImageBrowseDAM = By.xpath("//table[@class='scEditorFieldMarker'][1]//a[text()='Browse Sitecore DAM']"),
	byDamImageLink = By.xpath("(//input[@class='scContentControlImage'])[1]"),
	bySitecorePrimaryCTA = By.xpath("//table[@class='scEditorSectionPanel'][4]//table[@class='scEditorFieldMarker'][1]//a[4]"),
	bySitecoreSecondaryCTA = By.xpath("//table[@class='scEditorSectionPanel'][4]//table[@class='scEditorFieldMarker'][2]//a[4]"),
	//First card By locators in front end
	byVerifyOfferingsContainerTitle=By.xpath("//h2[@class='offerings__title']"),
	byVerifyOfferingsCardTitle1=By.xpath("(//h3[@class='offerings__card-title'])[1]"),
	byVerifyOfferingsCardSubTitle1=By.xpath("(//p[@class='offerings__card-subtitle'])[1]"),
	byVerifyPrimaryCTA1 = By.xpath("(//a[text()='Primary CTA description'])[1]"),
	byVerifySecondaryCTA1 = By.xpath("(//a[text()='Secondary CTA description'])[1]"),
	byVerifyOfferingTextContainer1=By.xpath("(//div[@class='offerings-card__text-container'])[1]"),
	//Second Card By locators in front end
	byVerifyOfferingsCardTitle2=By.xpath("(//h3[@class='offerings__card-title'])[2]"),
	byVerifyOfferingsCardSubTitle2=By.xpath("(//p[@class='offerings__card-subtitle'])[2]"),
	byVerifyPrimaryCTA2 = By.xpath("(//a[text()='Primary CTA description'])[2]"),
	byVerifySecondaryCTA2 = By.xpath("(//a[text()='Secondary CTA description'])[2]"),
	byVerifyOfferingTextContainer2=By.xpath("(//div[@class='offerings-card__text-container'])[2]"),
	//Third Card By Locators in front end
	byVerifyOfferingsCardTitle3=By.xpath("(//h3[@class='offerings__card-title'])[3]"),
	byVerifyOfferingsCardSubTitle3=By.xpath("(//p[@class='offerings__card-subtitle'])[3]"),
	byVerifyPrimaryCTA3 = By.xpath("(//a[text()='Primary CTA description'])[3]"),
	byVerifySecondaryCTA3 = By.xpath("(//a[text()='Secondary CTA description'])[3]"),
	byVerifyOfferingTextContainer3=By.xpath("(//div[@class='offerings-card__text-container'])[3]");	
	//Local
	String frontEndUrl;
	String damVerifyImagePrefix = "//img[contains(@src,'";
	String damVerifyImageSuffix = "')]";
	By bySitecoreOfferingsContainerLocator;
	By bySitecoreOfferingsCardLocator;
	By bySiteCoreOfferingsModuleTitleExperienceEditor;
	By bySitecoreOfferingsNodeLocator;
	ArrayList<String> sitecoreOfferingsCardTitle;
	ArrayList<String> sitecoreOfferingsCardSubTitle;
	ArrayList<String> sitecorePrimaryCtaUrl;
	ArrayList<String> sitecoreSecondaryCtaUrl;
	ArrayList<String> verifyPrimaryCTATitle;
	ArrayList<String> verifySecondaryCTATitle;
	ArrayList<String> images;
	public OfferingsService(WebDriver driver) throws Exception{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void initializeLocalVariables()throws Exception{
		bySitecoreOfferingsNodeLocator = By.xpath("//div[@class='scContentTreeNode']//span[text()='"+siteCoreOfferingsNode+"']");
		bySitecoreOfferingsContainerLocator = By.xpath("//span[text()='" + siteCoreOfferingsContainerNodeName + "']");
		bySiteCoreOfferingsModuleTitleExperienceEditor = By.xpath("//span[text()='"+sitecoreOfferingsContainerTitle +"']");
		sitecoreOfferingsCardTitle = new ArrayList<>(Arrays.asList(sitecoreOfferingsCardTitle1,sitecoreOfferingsCardTitle2,sitecoreOfferingsCardTitle3));
		sitecoreOfferingsCardSubTitle = new ArrayList<>(Arrays.asList(sitecoreOfferingsCardSubTitle1,sitecoreOfferingsCardSubTitle2,sitecoreOfferingsCardSubTitle3));
		sitecorePrimaryCtaUrl = new ArrayList<>(Arrays.asList(sitecorePrimaryCtaUrl1,sitecorePrimaryCtaUrl2,sitecorePrimaryCtaUrl3));
		sitecoreSecondaryCtaUrl = new ArrayList<>(Arrays.asList(sitecoreSecondaryCtaUrl1,sitecoreSecondaryCtaUrl2,sitecoreSecondaryCtaUrl3));
		verifyPrimaryCTATitle = new ArrayList<>(Arrays.asList(verifyPrimaryCTATitle1,verifyPrimaryCTATitle2,verifyPrimaryCTATitle3));
		verifySecondaryCTATitle = new ArrayList<>(Arrays.asList(verifySecondaryCTATitle1,verifySecondaryCTATitle2,verifySecondaryCTATitle3));
		images = new ArrayList<>();
	}


	public ResponseFromPage CreateOfferingsContainer() throws Exception{
		ResponseFromPage responseFromPage;
		if (getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage=CreateOfferingContainerForSteyr();
		}
		else {
			responseFromPage=CreateOfferingContainerForNewHolland();
		}
		return responseFromPage;
	}

	public ResponseFromPage CreateOfferingContainerForSteyr() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage =  reachAutomationSite();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openAnyNode("Data");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openAnyNode(siteCoreOfferingsNode);
		if (!responseFromPage.isTrue())return responseFromPage;
		WebElement OfferingContainer = isVisible(bySitecoreOfferingsContainerLocator);
		if (OfferingContainer != null) {
			click(OfferingContainer);
			Thread.sleep(5000);
			responseFromPage = clickButton("Lock and Edit", Constants.BY_SITECORE_LOCK_AND_EDIT);
			if (!responseFromPage.isTrue()) {
				Thread.sleep(5000);
				responseFromPage = 	approveIfNotApproved(siteCoreOfferingsContainerNodeName,bySitecoreOfferingsContainerLocator);
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(5000);
				responseFromPage=clickButton("Lock and edit",Constants.BY_SITECORE_LOCK_AND_EDIT);
			}
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage=enterOfferingsContainerDetails();
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage =new ResponseFromPage(true, "Offering Module container already available and title is updated");

		}

		else {
			WebElement elementOfferingsModule = isClickable(bySitecoreOfferingsNodeLocator);	
			if (elementOfferingsModule == null) return new ResponseFromPage(false, "cannot click Offerings folder button");
			contextClick(elementOfferingsModule);
			responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(2000);
			responseFromPage = clickButton("Offerings Container",bySitecoreOfferingsContainerInsert);
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = enterNameForNewItem(siteCoreOfferingsContainerNodeName, "Offrerings Module Test");
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage=enterOfferingsContainerDetails();
			if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true, "Offering Module container created successfully");
		}

		return responseFromPage;
	}


	public ResponseFromPage CreateOfferingContainerForNewHolland() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage =  reachAutomationSite();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openAnyNode("Data");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openAnyNode(siteCoreOfferingsNode);
		if (!responseFromPage.isTrue())return responseFromPage;
		WebElement OfferingContainer = isVisible(bySitecoreOfferingsContainerLocator);
		if (OfferingContainer != null) {
			click(OfferingContainer);
			Thread.sleep(5000);
			responseFromPage = clickButton("Lock and Edit", Constants.BY_SITECORE_LOCK_AND_EDIT);
			if (!responseFromPage.isTrue()) {
				Thread.sleep(5000);
				responseFromPage = 	approveIfNotApproved(siteCoreOfferingsContainerNodeName,bySitecoreOfferingsContainerLocator);
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(5000);
				responseFromPage=clickButton("Lock and edit",Constants.BY_SITECORE_LOCK_AND_EDIT);
			}
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage=enterOfferingsContainerDetails();
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage =new ResponseFromPage(true, "Offering Module container already available and details updated");

		}

		else {
			WebElement elementOfferingsModule = isClickable(bySitecoreOfferingsNodeLocator);	
			if (elementOfferingsModule == null) return new ResponseFromPage(false, "cannot click Offerings folder button");
			contextClick(elementOfferingsModule);
			responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(1000);
			responseFromPage = clickButton("Offerings Container", bySitecoreOfferingsContainerInsert);
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = enterNameForNewItem(siteCoreOfferingsContainerNodeName, "Offrerings Module Test");
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage=enterOfferingsContainerDetails();
			if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true, " Offering Module container created successfully");
		}

		return responseFromPage;
	}


	public ResponseFromPage enterOfferingsContainerDetails() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = enterDetails(sitecoreOfferingsContainerTitle,"Offering Container title",bySiteCoreOfferingsContainerTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			responseFromPage =editBodyText("Offering Container sub title Automation","Subtitle", bySitecoreOfferingsContainerSubTitle);
			if(!responseFromPage.isTrue()) return responseFromPage;}
		responseFromPage = 	saveAndApprove("Offering container details edited and saved successfully");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Offering container details updated successfully");
	}
	public ResponseFromPage CreateOfferingsCard() throws Exception{
		ResponseFromPage responseFromPage;
		if (getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage=CreateOfferingCardForSteyr();
		}
		else {
			responseFromPage=CreateOfferingCardForNewHolland();
		}
		return responseFromPage;
	}


	public ResponseFromPage CreateOfferingCardForSteyr() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = openAnyNode(siteCoreOfferingsNode);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = openAnyNode(siteCoreOfferingsContainerNodeName);
		if (!responseFromPage.isTrue())return responseFromPage;
		//Thread.sleep(5000);
		for(int i=1;i<=3;i++){
			bySitecoreOfferingsCardLocator = By.xpath("//span[text()='"+sitecoreOfferingsCardName+i+"']");
			WebElement offeringModule = isVisible(bySitecoreOfferingsCardLocator);	
			if (offeringModule!= null) {
				click(offeringModule);
				Thread.sleep(5000);
				responseFromPage = clickButton("Lock and Edit", Constants.BY_SITECORE_LOCK_AND_EDIT);
				if (!responseFromPage.isTrue()) {
					Thread.sleep(5000);
					responseFromPage = 	approveIfNotApproved(sitecoreOfferingsCardName+i,bySitecoreOfferingsCardLocator);
					if(!responseFromPage.isTrue()) return responseFromPage;
					Thread.sleep(5000);
					responseFromPage=clickButton("Lock and edit",Constants.BY_SITECORE_LOCK_AND_EDIT);
				}
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage = enterDetails(sitecoreOfferingsCardTitle.get(i-1),"Offering Card title",bySitecoreOfferingsCardTitle);
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage = enterDetails(sitecoreOfferingsCardSubTitle.get(i-1),"Offering Card Subtitle",bySitecoreOfferingCardSubTitle);
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(2000);
				responseFromPage = editImageDAM( byImageBrowseDAM, byDamImageLink,i);
				if (!responseFromPage.isTrue())return responseFromPage;
				images.add(i-1, responseFromPage.getExtentMessage());
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(2000);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = editCTA(sitecorePrimaryCtaUrl.get(i-1),"Offerings Module","Primary",bySitecorePrimaryCTA);
				if (!responseFromPage.isTrue())return responseFromPage;
				// SecondaryCTA		
				responseFromPage = editCTA(sitecoreSecondaryCtaUrl.get(i-1),"Offerings Module","Secondary",bySitecoreSecondaryCTA);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = saveAndApprove("Offerings Module");
				if(!responseFromPage.isTrue()) return responseFromPage;

			}
			else {
				WebElement elementOfferingsModule = isClickable(bySitecoreOfferingsContainerLocator);	
				if (elementOfferingsModule == null) return new ResponseFromPage(false, "cannot click Offerings container folder button");
				contextClick(elementOfferingsModule);
				responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(1000);
				responseFromPage = clickButton("Offerings Container", bySiteCoreOfferingsCardInsert);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = enterNameForNewItem(sitecoreOfferingsCardName+i, "Offrerings Card Test");
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage = enterDetails(sitecoreOfferingsCardTitle.get(i-1),"Offering Card title",bySitecoreOfferingsCardTitle);
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage = enterDetails(sitecoreOfferingsCardSubTitle.get(i-1),"Offering Card Subtitle",bySitecoreOfferingCardSubTitle);
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(2000);
				responseFromPage = editImageDAM( byImageBrowseDAM, byDamImageLink,i);
				if (!responseFromPage.isTrue())return responseFromPage;
				images.add(i-1, responseFromPage.getExtentMessage());
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(1000);
				responseFromPage = editCTA(sitecorePrimaryCtaUrl.get(i-1),"Offerings Module","Primary",bySitecorePrimaryCTA);
				if (!responseFromPage.isTrue())return responseFromPage;
				// SecondaryCTA		
				responseFromPage = editCTA(sitecoreSecondaryCtaUrl.get(i-1),"Offerings Module","Secondary",bySitecoreSecondaryCTA);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = saveAndApprove("Offerings Module");

			}
		}
		return new ResponseFromPage(true,"Offerings Cards inserted successfully");
	}

	public ResponseFromPage CreateOfferingCardForNewHolland() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = openAnyNode(siteCoreOfferingsNode);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = openAnyNode(siteCoreOfferingsContainerNodeName);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		for(int i=1;i<=3;i++){
			bySitecoreOfferingsCardLocator = By.xpath("//span[text()='"+sitecoreOfferingsCardName+i+"']");
			WebElement offeringModule = isVisible(bySitecoreOfferingsCardLocator);	
			if (offeringModule!= null) {
				click(offeringModule);
				Thread.sleep(5000);
				responseFromPage = clickButton("Lock and Edit", Constants.BY_SITECORE_LOCK_AND_EDIT);
				if (!responseFromPage.isTrue()) {
					Thread.sleep(5000);
					responseFromPage = 	approveIfNotApproved(sitecoreOfferingsCardName+i,bySitecoreOfferingsCardLocator);
					if(!responseFromPage.isTrue()) return responseFromPage;
					Thread.sleep(5000);
					responseFromPage=clickButton("Lock and edit",Constants.BY_SITECORE_LOCK_AND_EDIT);
				}
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage = enterDetails(sitecoreOfferingsCardTitle.get(i-1),"Offering Card title",bySitecoreOfferingsCardTitle);
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage = enterDetails(sitecoreOfferingsCardSubTitle.get(i-1),"Offering Card Subtitle",bySitecoreOfferingCardSubTitle);
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(2000);
				responseFromPage = editImageDAM( byImageBrowseDAM, byDamImageLink,i);
				if (!responseFromPage.isTrue())return responseFromPage;
				images.add(i-1, responseFromPage.getExtentMessage());
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(1000);
				responseFromPage = editCTA(sitecorePrimaryCtaUrl.get(i-1),"Offerings Module","Primary",bySitecorePrimaryCTA);
				if (!responseFromPage.isTrue())return responseFromPage;
				// SecondaryCTA		
				responseFromPage = editCTA(sitecoreSecondaryCtaUrl.get(i-1),"Offerings Module","Secondary",bySitecoreSecondaryCTA);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = saveAndApprove("Offerings Module");
				if (!responseFromPage.isTrue())return responseFromPage;

			}
			else {
				WebElement elementOfferingsModule = isClickable(bySitecoreOfferingsContainerLocator);	
				if (elementOfferingsModule == null) return new ResponseFromPage(false, "cannot click Offerings container folder button");
				contextClick(elementOfferingsModule);
				responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(1000);
				responseFromPage = clickButton("Offerings Container", bySiteCoreOfferingsCardInsert);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = enterNameForNewItem(sitecoreOfferingsCardName+i, "Offrerings Card Test");
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage = enterDetails(sitecoreOfferingsCardTitle.get(i-1),"Offering Card title",bySitecoreOfferingsCardTitle);
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage = enterDetails(sitecoreOfferingsCardSubTitle.get(i-1),"Offering Card Subtitle",bySitecoreOfferingCardSubTitle);
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(2000);
				responseFromPage = editImageDAM( byImageBrowseDAM, byDamImageLink,i);
				if (!responseFromPage.isTrue())return responseFromPage;
				images.add(i-1, responseFromPage.getExtentMessage());
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(1000);
				responseFromPage = editCTA(sitecorePrimaryCtaUrl.get(i-1),"Offerings Module","Primary",bySitecorePrimaryCTA);
				if (!responseFromPage.isTrue())return responseFromPage;
				// SecondaryCTA		
				responseFromPage = editCTA(sitecoreSecondaryCtaUrl.get(i-1),"Offerings Module","Secondary",bySitecoreSecondaryCTA);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = saveAndApprove("Offerings Module");
				if(!responseFromPage.isTrue()) return responseFromPage;
			}
		}
		return new ResponseFromPage(true,"offerings cards details updated succcessfully");
	}


	//Creating page 
	public ResponseFromPage CreatePageForOfferings() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = recreatePage(siteCorePageName);
		if(!responseFromPage.isTrue()) return responseFromPage;
		//responseFromPage=clickButton("Lock and edit",Constants.BY_SITECORE_LOCK_AND_EDIT);
		//if(!responseFromPage.isTrue()) return responseFromPage;
		//responseFromPage=editBreadcrumbTitle("Bread crumb title",Constants.BY_SITECORE_BREADCRUMB_TITLE);
		//if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =  clickButton("Save",By.xpath("//span[text()='Save']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true,"Offering automation page created successfully");
	}
	public ResponseFromPage insertOfferingsModuleIntoPage() throws Exception {
		ResponseFromPage responseFromPage;
		By byPage = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+siteCorePageName+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = openInExperienceEditor("Offerings module page",byPage);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = LockAndEditInExperienceEditor("Offerings Module");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = addOfferingsModule();
		return responseFromPage;		
	}

	private ResponseFromPage addOfferingsModule() throws Exception {
		ResponseFromPage responseFromPage;	
		responseFromPage = quickInsertBelowInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering("Offerings module",bysitecoreEditorialSelectOfferingsModule);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent("Offerings component",bySitecoreOfferingsContainerLocator);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage=saveInExperienceEditor();
		WebElement isSplitModuleVisible = isVisible(bySiteCoreOfferingsModuleTitleExperienceEditor);
		if(isSplitModuleVisible==null) return new ResponseFromPage(false,"Offerings module is not appeared on exp editor");
		responseFromPage = approveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true,"Offerings Module is added successfully into the page");
	}


	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		frontEndUrl=getFrontEndUrlPrefix()+siteCorePageName;
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		if (!responseFromPage.isTrue())return responseFromPage;
		return responseFromPage;
	}

	public ResponseFromPage verifyDetails() throws Exception {
		ResponseFromPage responseFromPage;
		//Verify page title
		responseFromPage=verifyTitle(verifyAutomationPageTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Offering Container Title
		responseFromPage = verifyDetail(sitecoreOfferingsContainerTitle, "Offering Container Title", byVerifyOfferingsContainerTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		//First Card details verification
		// Offering Card Title
		Thread.sleep(2000);
		if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			clickButton(sitecoreOfferingsCardTitle1,byVerifyOfferingsCardTitle1);}
		responseFromPage = verifyDetail(sitecoreOfferingsCardTitle1, "Offering first card Title ", byVerifyOfferingsCardTitle1);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Offering Card Subtitle
		Thread.sleep(2000);
		moveToElement(isVisible(byVerifyOfferingsCardSubTitle1));
		responseFromPage = verifyDetail(sitecoreOfferingsCardSubTitle1, "Offering first Card  SubTitle", byVerifyOfferingsCardSubTitle1);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Primary CTA 
		Thread.sleep(2000);
		moveToElement(isVisible(byVerifyPrimaryCTA1));
		responseFromPage = verifyCTA(verifyPrimaryCTATitle1,"Offerings First card Primary CTA","Primary",byVerifyPrimaryCTA1);
		if (!responseFromPage.isTrue())return responseFromPage;
		browseBack();
		// SecondaryCTA	
		Thread.sleep(2000);	
		if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			moveToElement(isVisible(byVerifySecondaryCTA1));	
			responseFromPage = verifyCTA(verifySecondaryCTATitle1,"Offerings First Card secondary CTA","Secondary",byVerifySecondaryCTA1);
			if (!responseFromPage.isTrue())return responseFromPage;
			browseBack();
		}
		if (getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			moveToElement(isVisible(byVerifyOfferingTextContainer1));	
			responseFromPage=verifyBorder(byVerifyOfferingTextContainer1);
			if (!responseFromPage.isTrue())return responseFromPage;
		}
		Thread.sleep(2000);

		//Second card details verification
		if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			Thread.sleep(2000);	
			scrollUp();
			clickButton(sitecoreOfferingsCardTitle2,byVerifyOfferingsCardTitle2);}
		responseFromPage = verifyDetail(sitecoreOfferingsCardTitle2, "Offering second card Title ", byVerifyOfferingsCardTitle2);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Offering Card Subtitle
		Thread.sleep(2000);
		if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			scrollUp();
			clickButton(sitecoreOfferingsCardTitle2,byVerifyOfferingsCardTitle2);}
		Thread.sleep(2000);
		responseFromPage = verifyDetail(sitecoreOfferingsCardSubTitle2, "Offering second Card  SubTitle", byVerifyOfferingsCardSubTitle2);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Primary CTA 
		Thread.sleep(2000);
		if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			scrollUp();
			clickButton(sitecoreOfferingsCardTitle2,byVerifyOfferingsCardTitle2);}
		responseFromPage = verifyCTA(verifyPrimaryCTATitle2,"Offerings second card Primary CTA","Primary",byVerifyPrimaryCTA2);
		if (!responseFromPage.isTrue())return responseFromPage;
		browseBack();
		// SecondaryCTA	
		Thread.sleep(2000);

		if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			scrollUp();
			clickButton(sitecoreOfferingsCardTitle2,byVerifyOfferingsCardTitle2);	
			Thread.sleep(2000);
			moveToElement(isVisible(byVerifySecondaryCTA2));
			responseFromPage = verifyCTA(verifySecondaryCTATitle2,"Offerings second Card secondary CTA","Secondary",byVerifySecondaryCTA2);
			if (!responseFromPage.isTrue())return responseFromPage;
			browseBack();
		}

		if (getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			moveToElement(isVisible(byVerifyOfferingTextContainer2));
			responseFromPage=verifyBorder(byVerifyOfferingTextContainer2);
			if (!responseFromPage.isTrue())return responseFromPage;
		}
		//Third card details verification
		if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {	
			scrollUp();	
			Thread.sleep(2000);
			clickButton(sitecoreOfferingsCardTitle3,byVerifyOfferingsCardTitle3);}
		responseFromPage = verifyDetail(sitecoreOfferingsCardTitle3, "Offering Third card Title ", byVerifyOfferingsCardTitle3);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Offering Card Subtitle
		Thread.sleep(2000);
		if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			scrollUp();
			clickButton(sitecoreOfferingsCardTitle3,byVerifyOfferingsCardTitle3);
			Thread.sleep(2000);
			moveToElement(isVisible(byVerifyOfferingsCardSubTitle3));}
			responseFromPage = verifyDetail(sitecoreOfferingsCardSubTitle3, "Offering third Card  SubTitle", byVerifyOfferingsCardSubTitle3);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Primary CTA 
		Thread.sleep(2000);
		if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			scrollUp();
			clickButton(sitecoreOfferingsCardTitle3,byVerifyOfferingsCardTitle3);
			moveToElement(isVisible(byVerifyPrimaryCTA3));}
		responseFromPage = verifyCTA(verifyPrimaryCTATitle3,"Offerings third card Primary CTA","Primary",byVerifyPrimaryCTA3);
		if (!responseFromPage.isTrue())return responseFromPage;
		browseBack();

		// SecondaryCTA	
		Thread.sleep(2000);	
		if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			scrollUp();
			clickButton(sitecoreOfferingsCardTitle3,byVerifyOfferingsCardTitle3);
			Thread.sleep(1000);
			moveToElement(isVisible(byVerifySecondaryCTA3));
			responseFromPage = verifyCTA(verifySecondaryCTATitle3,"Offerings third Card secondary CTA","Secondary",byVerifySecondaryCTA3);
			if (!responseFromPage.isTrue())return responseFromPage;
			browseBack();
		}
		if (getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			moveToElement(isVisible(byVerifyOfferingTextContainer3));
			responseFromPage=verifyBorder(byVerifyOfferingTextContainer3);
			if (!responseFromPage.isTrue())return responseFromPage;
		}
		
		if (getBrandName().equals(Constants.BRANDNAME_STEYR)) {
		return new ResponseFromPage(true,"verified below details successfully in front end: <br/>"+ "Page Title:"+"<b>"+verifyAutomationPageTitle+"</b>"+"<br/>"+ "Offering container title: "+"<b>"+sitecoreOfferingsContainerTitle+"</b>"+"<br/>"+"Offering card titles :"+"<b>"+sitecoreOfferingsCardTitle1+","+sitecoreOfferingsCardTitle2+","
		+sitecoreOfferingsCardTitle3+"</b>"+"<br/>"+"Offering Card subtitles:"+"<b>"+sitecoreOfferingsCardSubTitle1+","+sitecoreOfferingsCardSubTitle2+","+sitecoreOfferingsCardSubTitle3+"</b>"+"<br/>"+"Primary CTA titles:"+"<b>"+verifyPrimaryCTATitle1+","+verifyPrimaryCTATitle2+","+verifyPrimaryCTATitle3+"</b>"+"<br/>");
		}
		else {
			return new ResponseFromPage(true,"verified below details successfully in front end: <br/>"+ "Page Title:"+"<b>"+verifyAutomationPageTitle+"</b>"+"<br/>"+ "Offering container title: "+"<b>"+sitecoreOfferingsContainerTitle+"</b>"+"<br/>"+"Offering card titles :"+"<b>"+sitecoreOfferingsCardTitle1+","+sitecoreOfferingsCardTitle2+","
					+sitecoreOfferingsCardTitle3+"</b>"+"<br/>"+"Offering Card subtitles:"+"<b>"+sitecoreOfferingsCardSubTitle1+","+sitecoreOfferingsCardSubTitle2+","+sitecoreOfferingsCardSubTitle3+"</b>"+"<br/>"+"Primary CTA titles:"+"<b>"+verifyPrimaryCTATitle1+","+verifyPrimaryCTATitle2+","+verifyPrimaryCTATitle3+"</b>"+"<br/>"+
					"secondary Cta Titles: "+"<b>"+verifySecondaryCTATitle1+","+verifySecondaryCTATitle2+","+verifySecondaryCTATitle3+"</b>"+"<br/>");}
		}

	public ResponseFromPage verifyImages()throws Exception {
		//ResponseFromPage responseFromPage = new ResponseFromPage(true,"image is verified successfully in frontend");
		WebElement imageFrontend1 = isPresent(By.xpath(damVerifyImagePrefix+images.get(0)+damVerifyImageSuffix));
		WebElement imageFrontend2 = isPresent(By.xpath(damVerifyImagePrefix+images.get(1)+damVerifyImageSuffix));
		WebElement imageFrontend3 = isPresent(By.xpath(damVerifyImagePrefix+images.get(2)+damVerifyImageSuffix));

		if (imageFrontend1 == null) {
			return new ResponseFromPage(false,"image1 is not matching backend");	}	
		if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			Thread.sleep(2000);	
			scrollUp();
			clickButton(sitecoreOfferingsCardTitle2,byVerifyOfferingsCardTitle2);}
		if (imageFrontend2 == null) {
			return new ResponseFromPage(false,"image2 is not matching backend");	}
		if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			scrollUp();
			clickButton(sitecoreOfferingsCardTitle3,byVerifyOfferingsCardTitle3);
			Thread.sleep(1000);}
		if (imageFrontend3 == null) {
			return new ResponseFromPage(false,"image3 is not matching backend");	}
		return new ResponseFromPage(true,"images in frontend are matching with sitecore uploaded images");		
	}
	public ResponseFromPage verifyBorder(By ByLocator)throws Exception {
		//ResponseFromPage responseFromPage;
		WebElement element=isVisible(ByLocator);
		moveToElement(element);
		String pseudo = ((JavascriptExecutor)driver)
				.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('background-color');",element).toString();
		System.out.println(pseudo);
		if(pseudo.equalsIgnoreCase(verifySteyrcardBordercolor)) {
			return new ResponseFromPage(true,pseudo +"Red color border appeared on image upon mouse hover");
		}
		else {
			return new ResponseFromPage(false,pseudo +"Red color border not appeared on image upon mouse hover");	
		}
	}



}

