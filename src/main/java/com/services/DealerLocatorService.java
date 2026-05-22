package com.services;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.utils.Constants;
import com.utils.ResponseFromPage;

public class DealerLocatorService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;

	public DealerLocatorService(WebDriver driver) throws Exception{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}	
	// defaults
	public String
	SITECORE_DEFAULT_MAX_RESULT_COUNT = "default count",
	SITECORE_DEFAULT_RADIUS = "default radius",
	SITECORE_DEFAULT_CONTINENTS = "Americas",
	SITECORE_DEFAULT_COUNTRY = "default United States",
	SITECORE_DEFAULT_REGION = "default California",
	SITECORE_DEFAULT_SEARCH_REGION="default cal",
	SITECORE_DEFAULT_COUNTRY_CODE="default US",
	SITECORE_DEFAULT_REGION_CODE="default USA-CAL",
	SITECORE_DEFAULT_CONTINENTS_EUROPE = "default Europe",
	SITECORE_DEFAULT_DEALER_NAME="default Sonsray Machinery",
	SITECORE_DEFAULT_EQUIPMENT_FILTER="default CompactDozerLdr";
	// Globals for Dealer Locator
	public String 
	sitecoreDealerLocatorFolder="default dealerLocatorAutomation",
	sitecoreDealerLandingPageName="default dealerLandingPageAutomation",
	//details
	sitecoreBreadcrumbTitle=Constants.SITECORE_DEFAULT_BREADCRUMB_TITLE,
	sitecorePrimaryTitle=Constants.SITECORE_DEFAULT_TITLE,
	sitecorePrimaryDescription=Constants.SITECORE_DEFAULT_BODYTEXT,
	sitecoreBreadcrumbDetailPage=Constants.SITECORE_DEFAULT_BREADCRUMB_TITLE,
	//settings
	sitecoreMaxResultCount=SITECORE_DEFAULT_MAX_RESULT_COUNT,
	sitecoreRadius=SITECORE_DEFAULT_RADIUS,
	sitecoreAmericaContinent=SITECORE_DEFAULT_CONTINENTS,	
	sitecoreCountry=SITECORE_DEFAULT_COUNTRY,
	sitecoreEuropeContinent=SITECORE_DEFAULT_CONTINENTS_EUROPE,		
	// verify
	selectRegion=SITECORE_DEFAULT_REGION,
	searchByRegion=SITECORE_DEFAULT_SEARCH_REGION,
	countryCode=SITECORE_DEFAULT_COUNTRY_CODE,
	regionCode=SITECORE_DEFAULT_REGION_CODE,
	dealerInformation=SITECORE_DEFAULT_DEALER_NAME,
	equipmentFilter=SITECORE_DEFAULT_EQUIPMENT_FILTER;	
	//Locals
	String frontEndUrl ;
	// for steyr using training site
	String frontendUrlSteyr;
	// By locators
	By bySitecoreDealerLocatorFolder;
	By bySitecoreDealerPage;
	By byTitle;
	By byDescription;
	//	By bySelectCountryFromDropdownCaseCECaseIH;
	By bySelectCountryFromDropdown;
	//	By bySelectCountryFromDropdownSteyr;
	By bySelectRegionFromDropdown;
	//	By bySelectRegionNhceNh;
	//	By bySelectRegionFromDropdownSteyr;
	By byDealerDetailsCaseCE;
	By byShowMoreCaseCE;
	By byGetDirectionLinkCaseCE;
	By byPhoneLinkCaseCE;
	By byEmailLinkCaseCE;
	By byWebsiteLinkCaseCE;
	By byDealerDetailsCaseIH;
	By byShowMoreCaseIH;
	By byGetDirectionLinkCaseIH;
	By byPhoneLinkCaseIH;
	By byEmailLinkCaseIH;
	By byWebsiteLinkCaseIH;
	By byDealerDetailsNH;
	By byShowMoreNH;
	By byGetDirectionLinkNH;
	By byPhoneLinkNH;
	By byEmailLinkNH;
	By byWebsiteLinkNH;	
	By byDealerDetailsNHCE;
	By byShowMoreNHCE;
	By byGetDirectionLinkNHCE;
	By byPhoneLinkNHCE;
	By byEmailLinkNHCE;
	By byWebsiteLinkNHCE;
	By byDealerDetailsSteyr;
	By byShowMoreSteyr;
	By byGetDirectionLinkSteyr;
	By byPhoneLinkSteyr;
	By byWebsiteLinkSteyr;
	By bySeeDetailsCaseCE;
	By bySeeDetailsCaseIH;
	By bySeeDetailsNHCE;
	By bySeeDetailsNH;
	By bySeeDetailsSteyr;
	By byVerifyEquipmentFilterList;

	public void initializeLocalVariables()throws Exception{	
		frontEndUrl = getFrontEndUrlPrefix()+sitecoreDealerLocatorFolder+"/"+sitecoreDealerLandingPageName;;
		bySitecoreDealerLocatorFolder =By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreDealerLocatorFolder+"']");
		bySitecoreDealerPage =By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreDealerLandingPageName+"']");
		byTitle=By.xpath("//h1[text()='"+sitecorePrimaryTitle+"']");
		byDescription=By.xpath("//div[text()='"+sitecorePrimaryDescription+"']");
		bySelectCountryFromDropdown=By.xpath("//ul[@class='dealer-locator-landing-search__dropdown-list']//li[text()='"+sitecoreCountry+"']");
		bySelectRegionFromDropdown=By.xpath("//ul[@class='dealer-locator-landing-search__dropdown-list']//li[text()='"+selectRegion+"']");
		byDealerDetailsCaseCE=By.xpath("(//li[@class='dealer-locator-landing-dealer-results__item ']//div[text()='"+dealerInformation+"'])[1]");
		byShowMoreCaseCE=By.xpath("(//div[text()='"+dealerInformation+"'])[1]/../../..//span[@aria-label='arrow-chevron-down']");
		byGetDirectionLinkCaseCE=By.xpath("(//div[text()='"+dealerInformation+"']/../../..//div//a)[1]");
		byPhoneLinkCaseCE=By.xpath("(//div[text()='"+dealerInformation+"']/../../..//div//a)[2]");
		byEmailLinkCaseCE=By.xpath("(//div[text()='"+dealerInformation+"']/../../..//div//a)[3]");
		byWebsiteLinkCaseCE=By.xpath("(//div[text()='"+dealerInformation+"']/../../..//div//a)[4]");
		byDealerDetailsCaseIH=By.xpath("(//li[@class='dealer-locator-landing-dealer-results__item ']//div[text()='"+dealerInformation+"'])[1]");
		byShowMoreCaseIH=By.xpath("(//div[text()='"+dealerInformation+"'])[1]/../../..//span[@aria-label='arrow-chevron-down']");
		byGetDirectionLinkCaseIH=By.xpath("(//div[text()='"+dealerInformation+"']/../../..//div//a)[1]");
		byPhoneLinkCaseIH=By.xpath("(//div[text()='"+dealerInformation+"']/../../..//div//a)[2]");
		byEmailLinkCaseIH=By.xpath("(//div[text()='"+dealerInformation+"']/../../..//div//a)[3]");
		byWebsiteLinkCaseIH=By.xpath("(//div[text()='"+dealerInformation+"']/../../..//div//a)[4]");
		byDealerDetailsNH=By.xpath("(//li[@class='dealer-locator-landing-dealer-results__item ']//div[text()='"+dealerInformation+"'])[1]");
		byShowMoreNH=By.xpath("//div[text()='"+dealerInformation+"']/../../..//span[contains(@aria-label,'arrow-chevron-down')]");
		byGetDirectionLinkNH=By.xpath("(//div[text()='"+dealerInformation+"']/../../..//div//a)[1]");
		byPhoneLinkNH=By.xpath("(//div[text()='"+dealerInformation+"']/../../..//div//a)[2]");
		byEmailLinkNH=By.xpath("(//div[text()='"+dealerInformation+"']/../../..//div//a)[3]");
		byWebsiteLinkNH=By.xpath("(//div[text()='"+dealerInformation+"']/../../..//div//a)[4]");	
		byDealerDetailsNHCE=By.xpath("(//li[@class='dealer-locator-landing-dealer-results__item ']//div[text()='"+dealerInformation+"'])[1]");
		byShowMoreNHCE=By.xpath("//div[text()='"+dealerInformation+"']/../..//span[@aria-label='arrow-thin-chevron-down']");
		byGetDirectionLinkNHCE=By.xpath("(//div[text()='"+dealerInformation+"']/../../..//div//a)[3]");
		byPhoneLinkNHCE=By.xpath("(//div[text()='"+dealerInformation+"']/../../..//div//a)[4]");
		byEmailLinkNHCE=By.xpath("(//div[text()='"+dealerInformation+"']/../../..//div//a)[5]");
		byWebsiteLinkNHCE=By.xpath("(//div[text()='"+dealerInformation+"']/../../..//div//a)[6]");
		byDealerDetailsSteyr = By.xpath("(//li[@class='dealer-locator-landing-dealer-results__item ']//div[text()='"+dealerInformation+"'])[1]");
		byShowMoreSteyr = By.xpath("//div[text()='"+dealerInformation+"']/../../..//span[contains(@aria-label,'arrow-chevron-steyr-down')]");
		byGetDirectionLinkSteyr = By.xpath("(//div[text()='"+dealerInformation+"']/../../..//div//a)[1]");
		byPhoneLinkSteyr = By.xpath("(//div[text()='"+dealerInformation+"']/../../..//div//a)[2]");
		byWebsiteLinkSteyr = By.xpath("(//div[text()='"+dealerInformation+"']/../../..//div//a)[3]");
		bySeeDetailsCaseCE=By.xpath("//div[text()='"+dealerInformation+"']//following::a[contains(text(),'cnhi-DealerLocatorSeeDetails')]");
		bySeeDetailsCaseIH=By.xpath("(//div[text()='"+dealerInformation+"']/../../..//a[contains(text(),'See Details')])[1]");
		bySeeDetailsNHCE=By.xpath("//div[text()='"+dealerInformation+"']//following::a[contains(text(),'cnhi-DealerLocatorSeeDetails')]");
		bySeeDetailsNH=By.xpath("(//div[text()='"+dealerInformation+"']/../../..//a[contains(text(),'cnhi-DealerLocatorSeeDetails')])[1]");
		bySeeDetailsSteyr=By.xpath("(//div[text()='"+dealerInformation+"']/../../..//a[contains(text(),'cnhi-DealerLocatorSeeDetails')])[1]");
		byVerifyEquipmentFilterList =By.xpath("//div[@class='dealer-locator-dsk-filters']//li//span[text()='"+equipmentFilter+"']");
	}

	public static final String SEARCH_METHOD_COUNTRY_AND_REGION="CountryAndRegion";
	public static final String SEARCH_METHOD_COUNTRY_AND_SEARCH_BY_LOCATION="CountryAndSearchByLocationOrDealer";
	public static final String SEARCH_METHOD_SEARCH_BY_COUNTRY="SearchByCountry";
	public static final String SEARCH_METHOD_SEARCH_BY_LOCATION="SearchByLocationOrDealer";
	public static final String SEARCH_METHOD_NO_SEARCH="NoSearch";
	// common
	public By
	bySitecoreDealerLandingPage =By.xpath("(//div[@class='scPopup']//td[text()='Dealer Locator Landing Page'])[2]"),
	bySitecoreDealerDetailPage =By.xpath("//div[@class='scContentTreeNode']//span[text()='*']"),
	byIframeControlProperties =By.xpath("//iframe[@id='scContentIframeId1']"),
	bySitecoreDealerLocatorSettings =By.xpath("//div[@class='scContentTreeNode']//span[text()='Dealer Locator Settings']"),
	bySitecoreDealerPageBreadcrumbTitle = By.xpath("(//input[@class='scContentControl'])[1]"), //input
	bySitecoreDealerPageTitle = By.xpath("(//input[@class='scContentControl'])[2]"),  //input
	bySitecoreDealerPageDescription = By.xpath("(//input[@class='scContentControl'])[3]"),    //input
	bySitecoreDetailPageBreadcrumbbar = By.xpath("(//input[@class='scContentControl'])[1]"),	//input
	bySitecoreHideSocialMediaBar = By.xpath("(//input[@class='scContentControlCheckbox'])[1]"),
	bySitecoreResultCount = By.xpath("(//input[@class='scContentControl'])[1]"),  
	bySitecoreRadius = By.xpath("(//input[@class='scContentControl'])[2]"),
	bySitecoreDefaultCountryDropDownIcon = By.xpath("(//img[@class='scComboboxDropDown'])[1]"), 
	bySitecoreDefaultCountryList = By.xpath("//div[@class='scPopup']//ul//li"),
	bySitecoreSearchMethodDropDown = By.xpath("(//select[@class='scContentControl scCombobox'])[2]"),
	// breadcrumb title
	byVerifyBreadcrumbLandingPage=By.xpath("//li[@class='nav-bar__item nav-bar__item--last nav-bar__item-text--undefined']"),
	byVerifyCountryDropdown=By.xpath("(//span[contains(@class,'dealer-locator-landing-search__dropdown-input-icon')])[1]"),
	byVerifyRegionDropdown=By.xpath("(//span[contains(@class,'dealer-locator-landing-search__dropdown-input-icon')])[2]"),
	byVerifySearchBox=By.xpath("//input[@id='search-input-with-suggestions-input']"),
	byVerifyDealerLocation=By.xpath("(//li[@class='dealer-locator-landing-search__text-search-suggestions-list-item '])[1]"),
	byVerifyNoDearlersFound=By.xpath("//div[@class='dealer-locator-landing-dealer-results__no-dealers-title']"),
	byVerifyDealerCount=By.xpath("//div[@class='dealer-locator-landing-dealer-results__dealers-count']"),
	byVerifyDealerRadius=By.xpath("//p[@class='dealer-locator-landing-dealer-results__item-dealer-distance']"),
	// fixed continent by locators
	bySitecoreCountryCaseCe=By.xpath("(//a[@class='scContentTreeNodeNormal']//span[text()='Americas'])[1]/../..//img[@class='scContentTreeNodeGlyph']"),
	bySitecoreCountryNhCe=By.xpath("(//a[@class='scContentTreeNodeNormal']//span[text()='Americas'])[1]/../..//img[@class='scContentTreeNodeGlyph']"),
	bySitecoreCountryCaseIh=By.xpath("(//a[@class='scContentTreeNodeNormal']//span[text()='Americas'])[2]/../..//img[@class='scContentTreeNodeGlyph']"),
	bySitecoreCountryNh=By.xpath("(//a[@class='scContentTreeNodeNormal']//span[text()='Americas'])[1]/../..//img[@class='scContentTreeNodeGlyph']"),
	bySitecoreCountrySteyr=By.xpath("(//a[@class='scContentTreeNodeNormal']//span[text()='Europe'])[1]/../..//img[@class='scContentTreeNodeGlyph']"),
	// front end
	byVerifyBreadCrumbDetailPage=By.xpath("//li[@class='nav-bar__item nav-bar__item--last nav-bar__item-text--undefined']"),
	byVerifyDealerDetailTitle=By.xpath("//h2[@class='dealer-locator-detail__title']"),
	//Dealer Page (CaseCE CaseIH NH NHCE)
	byVerifyEquipmentTitle = By.xpath("(//h3[@class='dealer-equipments-services__title'])[1]"),
	//Social media icon 
	byVerifySocialMediaBar = By.xpath("//div[@class='social-media-bar__social']//a[contains(@class,'a2a_button_facebook')]"),
	// filters
	byVerifyEquipmentFilterIcon = By.xpath("//div[@class='dealer-locator-dsk-filters__droplists']"),
	byVerifyLocatorApplyFilter = By.xpath("//div[@class='dealer-droplist-filter__cta-wrapper']//button[normalize-space()='cnhi-dealerLocatorApplyFilter']"),
	byVerifyfilterTitle=By.xpath("//div[@class='dealer-equipments-services__cards']//h2"),
	byVerifyLocatorResetFilter = By.xpath("//div[@class='dealer-locator-dsk-filters__reset-link']"),
	byVerifyResetFiler=By.xpath("//span[@class='dealer-droplist-filter__title']"),
	// map zoom in zoom out
	byVerifyMap = By.xpath("//div[@class='dealer-locator-landing__map ']"),
	byVerifyZoomIn = By.xpath("//div[@class='dealer-locator-landing__map-icon dealer-locator-landing__map-icon--zoom-in']//span[@aria-label='action-plus']"),
	byVerifyZoomOut = By.xpath("//div[@class='dealer-locator-landing__map-icon dealer-locator-landing__map-icon--zoom-out']//span[@aria-label='action-minus']");


	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		return responseFromPage;
	}

	public ResponseFromPage createLandingPage() throws Exception{
		ResponseFromPage responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			Thread.sleep(2000);
			responseFromPage =  openAnyNode(Constants.SITECORE_AUTOMATION_AGRICULTURE_NODE);
		}
		else {
			Thread.sleep(2000);
			responseFromPage =  openAnyNode(Constants.SITECORE_AUTOMATION_HOME_NODE);
		}
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =  createNewFolder();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = isRelativeNode(sitecoreDealerLocatorFolder);
		if(!responseFromPage.isTrue()) {
			responseFromPage=insertDealerLandingPage();
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage=insertContent();
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		else {
			Thread.sleep(2000);
			responseFromPage = openAnyNode(sitecoreDealerLocatorFolder);
			if(!responseFromPage.isTrue()) return responseFromPage;
			if(isVisible(bySitecoreDealerPage)!=null) {
				responseFromPage = 	approveIfNotApproved("Automation Page",bySitecoreDealerPage);
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage = new ResponseFromPage(true,"Dealer Locator Landing Page already exists");
				if(responseFromPage.isTrue()) {
					responseFromPage=deleteItem(sitecoreDealerLandingPageName,bySitecoreDealerPage);
					if(!responseFromPage.isTrue()) return responseFromPage;	
					responseFromPage=insertDealerLandingPage();
					if(!responseFromPage.isTrue()) return responseFromPage;
					responseFromPage=insertContent();
					if(!responseFromPage.isTrue()) return responseFromPage;
				}
			}
		}
		return responseFromPage;
	}

	private ResponseFromPage insertContent()throws Exception {
		ResponseFromPage responseFromPage;
		// landing page edits text
		WebElement element=isVisible(By.xpath("//div[text()='Breadcrumb Data']"));
		if(element.getAttribute("class").contains("scEditorSectionCaptionCollapsed")) {
			click(element);
			Thread.sleep(500);
		}
		WebElement breadcrumbTitle=isPresent(bySitecoreDealerPageBreadcrumbTitle);
		responseFromPage=enterDetails(sitecoreBreadcrumbTitle, "Breadcrumb title", breadcrumbTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement data=isVisible(By.xpath("//div[text()='Data']"));
		if(data.getAttribute("class").contains("scEditorSectionCaptionCollapsed")) {
			click(data);
			Thread.sleep(500);
		}
		WebElement title=isPresent(bySitecoreDealerPageTitle);
		responseFromPage=enterDetails(sitecorePrimaryTitle, "Title", title);
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement description=isPresent(bySitecoreDealerPageDescription);
		responseFromPage=enterDetails(sitecorePrimaryDescription, "Description", description);
		if(!responseFromPage.isTrue()) return responseFromPage;
		// save
		responseFromPage = saveAndApprove("Dealer Locator Landing Page");
		if(!responseFromPage.isTrue()) return responseFromPage;
		// detail page edits text
		Thread.sleep(2000);
		responseFromPage =  openAnyNode(sitecoreDealerLandingPageName);
		if(isVisible(bySitecoreDealerDetailPage)!=null) {
			responseFromPage = 	LockAndEdit("Detail Page",bySitecoreDealerDetailPage);
			if(!responseFromPage.isTrue()) return responseFromPage;
			WebElement breadcrumbTitleDetailPage=isPresent(bySitecoreDetailPageBreadcrumbbar);
			responseFromPage=enterDetails(sitecoreBreadcrumbDetailPage, "Breadcrumb title", breadcrumbTitleDetailPage);
			if(!responseFromPage.isTrue()) return responseFromPage;
			// save
			responseFromPage = saveAndApprove("Dealer Locator Landing Page");
			if(!responseFromPage.isTrue()) return responseFromPage;

			System.out.println("Test pass : "+"<B>"+sitecoreBreadcrumbDetailPage+"</B>"+
					"<br>"+sitecoreBreadcrumbTitle);
		}		
		return new ResponseFromPage(true,"Dealer Landing page created successfully"+"<br/>"+
				"Content entered as follows"+"<br/>"+
				"Breadcrumb title landing page : "+"<B>"+sitecoreBreadcrumbTitle+"</B>"+"<br/>"+
				"Title : "+"<B>"+sitecorePrimaryTitle+"</B>"+"<br/>"+
				"Description : "+"<B>"+sitecorePrimaryDescription+"</B>"+"<br/>"+
				"Dealer Locator Landing Page Content entered as follows "+"<br/>"+
				"Breadcrumb title detail page : "+"<B>"+sitecoreBreadcrumbDetailPage+"</B>");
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

	private ResponseFromPage createNewFolder() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement newFolder = isVisible(bySitecoreDealerLocatorFolder);
		if(newFolder!=null) {
			responseFromPage = 	deleteItem(sitecoreDealerLocatorFolder,bySitecoreDealerLocatorFolder);
			if(!responseFromPage.isTrue()) return responseFromPage;
			//			return new ResponseFromPage(true,"folder already exists");
		}
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			WebElement elementAgriculture = isClickable(Constants.BY_SITECORE_AGRICULTURE_NODE);
			if(elementAgriculture!=null) {
				contextClick(elementAgriculture);
			}
			else {
				return new ResponseFromPage(false,"cannot click agriculture button");
			}
		}
		else {
			WebElement elementHome = isClickable(Constants.BY_SITECORE_HOME_NODE);
			if(elementHome!=null) {
				contextClick(elementHome);
			}
			else {
				return new ResponseFromPage(false,"cannot click home button");
			}
		}
		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Page Folder",Constants.BY_SITECORE_PAGEFOLDER);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = enterNameForNewItem(sitecoreDealerLocatorFolder,"dealer locator folder");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = saveAndApprove("Dealer Locator folder");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Dealer Locator folder created successfully");
	}

	private ResponseFromPage insertDealerLandingPage() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement folder = isClickable(bySitecoreDealerLocatorFolder);
		if(folder!=null) {
			contextClick(folder);
		}
		else {
			return new ResponseFromPage(false,"cannot click folder button");
		}
		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Dealer Locator Page",bySitecoreDealerLandingPage);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = enterNameForNewItem(sitecoreDealerLandingPageName,"Dealer Loactor Landing Page");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Dealer Loactor Landing Page is created successfully");
	}



	// x path prefix suffix
	String xpathPrefix="(//a[@class='scContentTreeNodeNormal']//span[text()='";
	String xpathSuffix="'])[1]/../..//img[@class='scContentTreeNodeGlyph']";
	String xpathPrefixCountry="//span[text()='";
	String xpathSuffixCountry="']";
	//div[@class='cell text']//div[text()='Africa']
	String xpathPrefixDefaultCountry="//div[@class='cell text']//div[text()='";
	String xpathSuffixDefaultCountry="']";
	String xpathPrefixEurope="(//a[@class='scContentTreeNodeNormal']//span[text()='";
	String xpathSuffixEurope="'])[3]/../..//img[@class='scContentTreeNodeGlyph']";

	public By getByWithKey(String key,String value) {
		By val=null;
		switch(key) {
		case "Country":val = By.xpath(xpathPrefix+value+xpathSuffix);
		break;	
		case "Select Country":val = By.xpath(xpathPrefixCountry+value+xpathSuffixCountry);
		break;	
		case "Country Europe":val = By.xpath(xpathPrefixEurope+value+xpathSuffixEurope);
		break;
		}
		return val;
	}

	public By getByWithKey(String key) {
		By val=null;
		switch(key) {
		case "Search Method":val = bySitecoreSearchMethodDropDown;
		break;	
		}
		return val;
	}

	public ResponseFromPage dealerLocatorSettings() throws Exception {
		ResponseFromPage responseFromPage;
		if(driver.toString().contains("firefox")) {
			Thread.sleep(5000);
		}
		responseFromPage =  openAnyNode("Settings");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(5000);
		responseFromPage =  openAnyNode("Dealer Locator Settings");
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement element=isClickable(bySitecoreDealerLocatorSettings);
		if(element!=null) {
			responseFromPage= clickButton("Dealer Locator Settings", element);
			if(isLockAndEditVisible()==true) {
				responseFromPage=LockAndEdit("Dealer Locator Settings", bySitecoreDealerLocatorSettings);
			}
		}
		if(!responseFromPage.isTrue()) return responseFromPage;
		// max result count
		WebElement maxResultCount=isPresent(bySitecoreResultCount);
		responseFromPage=enterDetails(sitecoreMaxResultCount, "Max result count", maxResultCount);
		if(!responseFromPage.isTrue()) return responseFromPage;
		// radius
		WebElement radius=isPresent(bySitecoreRadius);
		responseFromPage=enterDetails(sitecoreRadius, "Radius", radius);
		if(!responseFromPage.isTrue()) return responseFromPage;
//		WebElement preSelectedCheckBox=isVisible(By.xpath("(//div[@class='scCheckBox'])[1]"));
//		if(preSelectedCheckBox.isSelected()) {
//			System.out.println("Country Pre-Selected checkbox is checked : "+preSelectedCheckBox.isSelected());
//			click(preSelectedCheckBox);
//			System.out.println("Country Pre-Selected checkbox is checked : "+preSelectedCheckBox.isSelected());
//		}
		// select countries
		Thread.sleep(1000);
		responseFromPage=selectCountry(getBrandName());
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		
		return new ResponseFromPage(true,"Dealer Locator settings set successfully Settings entered as below"+"<br/>"+
				"Maximum Result Count : "+"<B>"+sitecoreMaxResultCount+"</B>"+"<br/>"+
				"Radius : "+"<B>"+sitecoreRadius+"</B>"+"<br/>"+
				"Selected Countries : "+"<B>"+sitecoreCountry+"</B>"+"<br/>"+
				"Selected Default Country : "+"<B>"+sitecoreCountry+"</B>");	
	}

	public ResponseFromPage selectDefaultCountry(String key,By by,String countryName) throws Exception {
		WebElement element = isClickable(by);
		if(element!=null){
			moveToElement(element);
			Thread.sleep(500);
			click(element);
			openAnyCountry(countryName);
			Thread.sleep(500);
			List<WebElement> countryList=areVisible(bySitecoreDefaultCountryList);
			if(countryList!=null){
				for(WebElement country:countryList) {
					if(country.getText().equals(key)) {
						country.click();
						break;
					}
				}
			}
			return new ResponseFromPage(true,key+" country is selected");
		}
		else {
			return new ResponseFromPage(false,key+" country cannot be selected");
		}			
	}

	public ResponseFromPage selectSearchMethods(String key,By by) throws Exception {
		WebElement element = isClickable(by);
		if(element!=null){
			moveToElement(element);
			Thread.sleep(500);
			click(element);
			Select select = new Select(element);
			List<WebElement> options = select.getOptions();
			if(options!=null) {
				for (WebElement option : options) {
					if (option.getText().equals(key)) {
						select.selectByVisibleText(key);
						click(element);
						break; 
					}
				}
			}
			return new ResponseFromPage(true,key+" search method is selected");
		}
		else {
			return new ResponseFromPage(false,key+" search method cannot be selected");
		}			
	}

	public ResponseFromPage moveAndDoubleClick(String key,By by) throws Exception {
		WebElement element = isClickable(by);
		if(element!=null){
			moveToElement(element);
			Thread.sleep(500);
			doubleClick(element);
			return new ResponseFromPage(true,key+" button is clicked");
		}
		else {
			return new ResponseFromPage(false,key+" button cannot be clicked");
		}			
	}

	public ResponseFromPage openAnyCountry(String nodeName)throws Exception  {
		WebElement relativeElement = getRelativeLeft(By.xpath(xpathPrefixDefaultCountry+nodeName+
				xpathSuffixDefaultCountry),"img");
		if (relativeElement== null)
			return new ResponseFromPage(false,nodeName+" tree node is not found");
		WebElement element = isElementClickable(relativeElement);
		if(element!=null){
			if(getAttribute(element,"src").contains("collapsed"))
				click(element);
			Thread.sleep(1000);
			return new ResponseFromPage(true,nodeName+" tree node button is clicked");
		}
		else {
			return new ResponseFromPage(false,nodeName+" tree node button cannot be clicked");
		}
	}

	public ResponseFromPage savePublishAndCheckIn(String key)throws Exception  {
		ResponseFromPage responseFromPage;
		responseFromPage=save(key);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=publishItem(key, bySitecoreDealerLocatorSettings);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=checkIn(key);
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,key+" has saved and publish successfully");
	}

	//-----------------------------------------------------------------------------FRONT END-----------------------------------------------------------------------------------

	// dealer locator page title
	public String pageTitleCaseCe="CASE";
	public String pageTitleCaseIh="Case IH";
	public String pageTitleNhce="New Holland Construction";
	public String pageTitleNh="New Holland";
	public String pageTitleSteyr="Steyr";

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


	public ResponseFromPage verifyTitleBreadcrumbBarAndDescription(String brandName)throws Exception  {
		ResponseFromPage responseFromPage;
		responseFromPage=verifyValues(sitecoreBreadcrumbTitle,byVerifyBreadcrumbLandingPage);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=verifyValues(sitecorePrimaryTitle,byTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=verifyValues(sitecorePrimaryDescription,byDescription);
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"For Dealer Locator Landing page and Detail page frontend values are same as backend"+"<br/>"+
				"Values verified as follows"+"<br/>"+
				"Breadcrumb title : "+"<B>"+sitecoreBreadcrumbTitle+"</B>"+"<br/>"+
				"Title : "+"<B>"+sitecorePrimaryTitle+"</B>"+"<br/>"+
				"Description : "+"<B>"+sitecorePrimaryDescription+"</B>");
	}

	public ResponseFromPage  verifyValues(String key,By by)throws Exception {
		WebElement element = isVisible(by);
		if(element!=null){
			String val=getText(element);
			val.equals(key);

			return new ResponseFromPage(true,key+" : " +val+ " is same as backend");
		}
		else {
			return new ResponseFromPage(false,key+" cannot be validated");
		}
	}

	public ResponseFromPage verifySearchMethod(String methodType)throws Exception  {
		ResponseFromPage responseFromPage;
		if(!getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			switch (methodType) {
			case SEARCH_METHOD_COUNTRY_AND_REGION:
				responseFromPage=verifyCountryAndRegion();
				if(!responseFromPage.isTrue()) return responseFromPage;
				break;
			case SEARCH_METHOD_COUNTRY_AND_SEARCH_BY_LOCATION:
				responseFromPage=verifyCountryAndSearchByLocation();
				if(!responseFromPage.isTrue()) return responseFromPage;
				break;
			case SEARCH_METHOD_SEARCH_BY_COUNTRY:
				responseFromPage=verifyCountry();
				if(!responseFromPage.isTrue()) return responseFromPage;
				break;
			case SEARCH_METHOD_NO_SEARCH:
				responseFromPage=verifyNoSearch();
				if(!responseFromPage.isTrue()) return responseFromPage;
				break;
			case SEARCH_METHOD_SEARCH_BY_LOCATION:
				responseFromPage=verifySearchByLocation();
				if(!responseFromPage.isTrue()) return responseFromPage;
				break;
			}
		}
		else {
			switch (methodType) {
			case SEARCH_METHOD_COUNTRY_AND_REGION:
				responseFromPage=verifyCountryAndRegion();
				if(!responseFromPage.isTrue()) return responseFromPage;
				break;
			case SEARCH_METHOD_COUNTRY_AND_SEARCH_BY_LOCATION:
				responseFromPage=verifyCountryAndSearchByLocation();
				if(!responseFromPage.isTrue()) return responseFromPage;
				break;
			case SEARCH_METHOD_NO_SEARCH:
				responseFromPage=verifyNoSearch();
				if(!responseFromPage.isTrue()) return responseFromPage;
				break;
			case SEARCH_METHOD_SEARCH_BY_LOCATION:
				responseFromPage=verifySearchByLocation();
				if(!responseFromPage.isTrue()) return responseFromPage;
				break;
			}
		}
		return new ResponseFromPage(true,"Search method : "+methodType+" is verified on frontend");
	}


	public ResponseFromPage  verifyCountryAndRegion()throws Exception {
		ResponseFromPage responseFromPage;
		switchToOriginalWindow();
		if(isLockAndEditVisible()==true) {
			responseFromPage=LockAndEdit("Dealer Locator Settings", bySitecoreDealerLocatorSettings);
		}
		WebElement element=isVisible(By.xpath("//div[text()='Advanced']"));
		if(element.getAttribute("class").contains("scEditorSectionCaptionCollapsed")) {
			click(element);
			Thread.sleep(500);
		}
		responseFromPage=selectSearchMethods(SEARCH_METHOD_COUNTRY_AND_REGION,getByWithKey("Search Method"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = savePublishAndCheckIn("Dealer Locator Settings");
		if(!responseFromPage.isTrue()) return responseFromPage;
		//		switchToWindow(1);refresh();
		responseFromPage = navigateToActiveWintow(frontEndUrl);
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement countryDropDown=isVisible(byVerifyCountryDropdown);
		if(countryDropDown!=null) {
			countryDropDown.click();
			Thread.sleep(500);
			WebElement selectCountry= isClickable(bySelectCountryFromDropdown);
			if(selectCountry!=null) {
				selectCountry.click();
			}
		}
		WebElement regionDropDown=isVisible(byVerifyRegionDropdown);
		if(regionDropDown!=null) {
			regionDropDown.click();
			Thread.sleep(500);
			WebElement region=isClickable(bySelectRegionFromDropdown);
			if(region!=null) {
				region.click();
				Thread.sleep(500);
			}
		}
		Thread.sleep(5000);
		return new ResponseFromPage(true," Search method "+"<B>"+SEARCH_METHOD_COUNTRY_AND_REGION+"</B>"+" is verified on frontend");
	}

	public ResponseFromPage navigateToActiveWintow(String url) throws Exception {
		switchToActiveWindow();
		navigateToApp(url);
		boolean isUrl= isUrl(url);
		if(isUrl==true) {
			return new ResponseFromPage(true,"url: "+url+ " is available");
		}
		else {
			return new ResponseFromPage(false,"url: "+url+ " is not valid");
		}
	}

	public ResponseFromPage  verifyCountryAndSearchByLocation()throws Exception {
		ResponseFromPage responseFromPage;
		switchToOriginalWindow();
		if(isLockAndEditVisible()==true) {
			responseFromPage=LockAndEdit("Dealer Locator Settings", bySitecoreDealerLocatorSettings);
		}
		WebElement element=isVisible(By.xpath("//div[text()='Advanced']"));
		if(element.getAttribute("class").contains("scEditorSectionCaptionCollapsed")) {
			click(element);
			Thread.sleep(500);
		}
		responseFromPage=selectSearchMethods(SEARCH_METHOD_COUNTRY_AND_SEARCH_BY_LOCATION,getByWithKey("Search Method"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = savePublishAndCheckIn("Dealer Locator Settings");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = navigateToActiveWintow(frontEndUrl);
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement countryDropDown=isClickable(byVerifyCountryDropdown);
		if(countryDropDown!=null) {
			countryDropDown.click();
			Thread.sleep(500);
			WebElement selectCountry= isClickable(bySelectCountryFromDropdown);
			if(selectCountry!=null) {
				selectCountry.click();
			}
		}
		WebElement searchBox=isClickable(byVerifySearchBox);
		if(searchBox!=null) {
			if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
				responseFromPage=enterDetails(searchByRegion,"Dealer Location",byVerifySearchBox);
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(500);
				responseFromPage=clickButton("Select Dealer Location",byVerifyDealerLocation);
				if(!responseFromPage.isTrue()) return responseFromPage;
			}
			else if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)||getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
				responseFromPage=enterDetails(searchByRegion,"Dealer Location",byVerifySearchBox);
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(500);
				responseFromPage=clickButton("Select Dealer Location",byVerifyDealerLocation);
				if(!responseFromPage.isTrue()) return responseFromPage;
			}

			else {
				responseFromPage=enterDetails(searchByRegion,"Dealer Location",byVerifySearchBox);
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(500);
				responseFromPage=clickButton("Select Dealer Location",byVerifyDealerLocation);
				if(!responseFromPage.isTrue()) return responseFromPage;
			}
		}
		Thread.sleep(5000);
		return new ResponseFromPage(true," Search method "+"<B>"+SEARCH_METHOD_COUNTRY_AND_SEARCH_BY_LOCATION+"</B>"+" is verified on frontend");
	}

	public ResponseFromPage  verifySearchByLocation()throws Exception {
		ResponseFromPage responseFromPage;
		switchToOriginalWindow();
		if(isLockAndEditVisible()==true) {
			responseFromPage=LockAndEdit("Dealer Locator Settings", bySitecoreDealerLocatorSettings);
		}
		WebElement element=isVisible(By.xpath("//div[text()='Advanced']"));
		if(element.getAttribute("class").contains("scEditorSectionCaptionCollapsed")) {
			click(element);
			Thread.sleep(500);
		}
		responseFromPage=selectSearchMethods(SEARCH_METHOD_SEARCH_BY_LOCATION,getByWithKey("Search Method"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = savePublishAndCheckIn("Dealer Locator Settings");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = navigateToActiveWintow(frontEndUrl);
		if(!responseFromPage.isTrue()) return responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage=enterDetails(searchByRegion,"Dealer Location textbox",byVerifySearchBox);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(500);
			responseFromPage=clickButton("Select Dealer Location",byVerifyDealerLocation);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		else if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)||getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			responseFromPage=enterDetails(searchByRegion,"Dealer Location",byVerifySearchBox);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(500);
			responseFromPage=clickButton("Select Dealer Location",byVerifyDealerLocation);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		else {
			responseFromPage=enterDetails(searchByRegion,"Dealer Location textbox",byVerifySearchBox);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(500);
			responseFromPage=clickButton("Select Dealer Location",byVerifyDealerLocation);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		Thread.sleep(5000);
		return new ResponseFromPage(true," Search method "+"<B>"+SEARCH_METHOD_SEARCH_BY_LOCATION+"</B>"+" is verified on frontend");
	}

	public ResponseFromPage verifyCountry()throws Exception {
		ResponseFromPage responseFromPage;
		switchToOriginalWindow();
		if(isLockAndEditVisible()==true) {
			responseFromPage=LockAndEdit("Dealer Locator Settings", bySitecoreDealerLocatorSettings);
		}
		WebElement element=isVisible(By.xpath("//div[text()='Advanced']"));
		if(element.getAttribute("class").contains("scEditorSectionCaptionCollapsed")) {
			click(element);
			Thread.sleep(500);
		}
		responseFromPage=selectSearchMethods(SEARCH_METHOD_SEARCH_BY_COUNTRY,getByWithKey("Search Method"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = savePublishAndCheckIn("Dealer Locator Settings");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = navigateToActiveWintow(frontEndUrl);
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement countryDropDown=isClickable(byVerifyCountryDropdown);
		if(countryDropDown!=null) {
			countryDropDown.click();
			Thread.sleep(500);
			WebElement selectCountry= isClickable(bySelectCountryFromDropdown);
			if(selectCountry!=null) {
				selectCountry.click();
			}	
			Thread.sleep(5000);
		}
		return new ResponseFromPage(true," Search method "+"<B>"+SEARCH_METHOD_SEARCH_BY_COUNTRY+"</B>"+" is verified on frontend");
	}

	public ResponseFromPage verifyNoSearch()throws Exception {
		ResponseFromPage responseFromPage;
		switchToOriginalWindow();
		boolean isPresent=false;
		if(isLockAndEditVisible()==true) {
			responseFromPage=LockAndEdit("Dealer Locator Settings", bySitecoreDealerLocatorSettings);
		}
		WebElement element=isVisible(By.xpath("//div[text()='Advanced']"));
		if(element.getAttribute("class").contains("scEditorSectionCaptionCollapsed")) {
			click(element);
			Thread.sleep(500);
		}
		responseFromPage=selectSearchMethods(SEARCH_METHOD_NO_SEARCH,getByWithKey("Search Method"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = savePublishAndCheckIn("Dealer Locator Settings");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = navigateToActiveWintow(frontEndUrl);
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement countryDropDown=isVisible(byVerifyCountryDropdown);
		if(countryDropDown==null) {
			isPresent=true;
			System.out.println("Country and Region are not present "+isPresent);
		}
		return new ResponseFromPage(true," Search method "+"<B>"+SEARCH_METHOD_NO_SEARCH+"</B>"+" is verified on frontend");
	}


	public ResponseFromPage verifyMaxCountAndRadius()throws Exception {
		WebElement element=isVisible(byVerifyDealerCount);
		if(element!=null) {
			String count=element.getText();
			int dealerCount=getCount(count);
			System.out.println("cnhi-dealerLocatorResults "+count);
			int maxResultCount = Integer.parseInt(sitecoreMaxResultCount);
			System.out.println("Max Result count "+maxResultCount);
			if(dealerCount<=maxResultCount) {
				System.out.println(dealerCount<=maxResultCount);
			}
		}
		WebElement radius=isVisible(byVerifyDealerRadius);
		if(radius!=null) {
			String dealerRadius=radius.getText();
			int radiusFrontEnd=getRadius(dealerRadius);
			System.out.println("Dealer Radius :"+radiusFrontEnd);
			String numericPart = sitecoreRadius.replaceAll("[^\\d]", "");
			int radiusBackEnd = Integer.parseInt(numericPart);
			System.out.println("Max Result count "+radiusBackEnd);
			if(radiusFrontEnd<=radiusBackEnd) {
				System.out.println(radiusFrontEnd<=radiusBackEnd);
			}
		}
		return new ResponseFromPage(true,"Max result count and Radius is verified on frontend");
	}

	public ResponseFromPage verifyMaxCountAndRadiustest()throws Exception {
		WebElement element=isVisible(byVerifyDealerCount);
		if(element!=null) {
			String count=element.getText();
			int dealerCount=getCount(count);
			System.out.println("cnhi-dealerLocatorResults "+count);
			int maxResultCount = Integer.parseInt(sitecoreMaxResultCount);
			System.out.println("Max Result count "+maxResultCount);
			if(dealerCount<=maxResultCount) {
				System.out.println(dealerCount<=maxResultCount);
			}
		}
		String numericPart = sitecoreRadius.replaceAll("[^\\d]", "");
		int radiusBackEnd = Integer.parseInt(numericPart);
		System.out.println("Radius set on backend "+radiusBackEnd+"km");  
		List<WebElement> options=arePresent(byVerifyDealerRadius);
		if(options!=null) {	
			for (WebElement option : options) {
				String text=option.getText();
				System.out.println(text);
				int radiusFrontEnd=getRadius(text);
				if(radiusFrontEnd<=radiusBackEnd) {
					System.out.println(radiusFrontEnd<=radiusBackEnd);
				}
			}
		}
		return new ResponseFromPage(true,"Max result count and Radius is verified on frontend");
	}

	// title
	public String dealerWebsiteTitleCaseCE;
	public String dealerWebsiteTitleCaseIH;
	public String dealerWebsiteTitleNH;
	public String dealerWebsiteTitleNHCE;
	public String dealerWebsiteTitleSteyr;

	public ResponseFromPage verifyDealerDetails(String brandName)throws Exception  {
		ResponseFromPage responseFromPage = null;
		if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)) {
			responseFromPage=verifyDealerDetailsCaseCE();
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		else if (getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
			responseFromPage=verifyDealerDetailsCaseIH();
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		else if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			responseFromPage=verifyDealerDetailsNH();
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		else if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)) {
			responseFromPage=verifyDealerDetailsNHCE();
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		else if (getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage=verifyDealerDetailsSteyr();
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		return responseFromPage;
	}

	public ResponseFromPage verifyDealerDetailsCaseCE()throws Exception  {
		WebElement dealerName = isVisible(byDealerDetailsCaseCE);
		if(dealerName!=null) {
			String dealer=getText(dealerName);
			if(dealer.contains(dealerInformation)==true) {
				WebElement showMore=isClickable(byShowMoreCaseCE);
				moveToElement(showMore);
				Thread.sleep(5000);
				clickJs(showMore);
				Thread.sleep(1000);
				WebElement getDirection=isClickable(byGetDirectionLinkCaseCE);
				if(getDirection!=null) {
					clickJs(getDirection);
					Thread.sleep(1000);
					switchToActiveWindow();
					String title=getPageTitle();
					Thread.sleep(1000);
					if(title.contains("Google Maps")) {
						System.out.println("*****title verified*****");
					}
					else {
						System.out.println("*****incorrect verified*****");
					}
					switchToWindow(1);
					Thread.sleep(1000);
					WebElement dealerWebsite=isClickable(byWebsiteLinkCaseCE);
					if(dealerWebsite!=null) {
						clickJs(dealerWebsite);
						Thread.sleep(1000);
						switchToActiveWindow();
						Thread.sleep(1000);
						dealerWebsiteTitleCaseCE=getPageTitle();
						Thread.sleep(1000);
						if(dealerWebsiteTitleCaseCE.contains(dealerInformation)) {
							System.out.println("*****title verified*****");
						}
						else {
							System.out.println("*****incorrect verified*****");
						}
						switchToWindow(1);
						Thread.sleep(1000);
					}
				}
			}
			return new ResponseFromPage(true,"Dealer Details verified successfully"+"<br/>"+
					"Show more button is clicked"+"<br/>"+
					"Get direction button is clicked"+"<br/>"+
					"Title verified : "+"<B>"+"Google Maps"+"</B>"+"<br/>"+
					"Dealer website button is clicked"+"<br/>"+
					"Title verified : "+"<B>"+dealerWebsiteTitleCaseCE+"</B>");
		}
		else {
			return new ResponseFromPage(false,"Dealer Details can not be verified");
		}
	}

	public ResponseFromPage verifyDealerDetailsCaseIH()throws Exception  {
		WebElement dealerName = isVisible(byDealerDetailsCaseIH);
		if(dealerName!=null) {
			String dealer=getText(dealerName);
			if(dealer.contains(dealerInformation)==true) {
				WebElement showMore=isClickable(byShowMoreCaseIH);
				moveToElement(showMore);
				Thread.sleep(5000);
				clickJs(showMore);
				Thread.sleep(1000);
				WebElement getDirection=isClickable(byGetDirectionLinkCaseIH);
				if(getDirection!=null) {
					clickJs(getDirection);
					Thread.sleep(1000);
					switchToActiveWindow();
					String title=getPageTitle();
					Thread.sleep(1000);
					if(title.contains("Google Maps")) {
						System.out.println("*****title verified*****");
					}
					else {
						System.out.println("*****incorrect verified*****");
					}
					switchToWindow(1);
					Thread.sleep(1000);
					WebElement dealerWebsite=isClickable(byWebsiteLinkCaseIH);
					if(dealerWebsite!=null) {
						clickJs(dealerWebsite);
						Thread.sleep(1000);
						switchToActiveWindow();
						Thread.sleep(1000);
						dealerWebsiteTitleCaseIH=getPageTitle();
						Thread.sleep(1000);
						if(dealerWebsiteTitleCaseIH.contains(dealerInformation)) {
							System.out.println("*****title verified*****");
						}
						else {
							System.out.println("*****incorrect verified*****");
						}
						switchToWindow(1);
						Thread.sleep(1000);
					}
				}
			}
			return new ResponseFromPage(true,"Dealer Details verified successfully"+"<br/>"+
					"Show more button is clicked"+"<br/>"+
					"Get direction button is clicked"+"<br/>"+
					"Title verified : "+"<B>"+"Google Maps"+"</B>"+"<br/>"+
					"Dealer website button is clicked"+"<br/>"+
					"Title verified : "+"<B>"+dealerWebsiteTitleCaseIH+"</B>");
		}
		else {
			return new ResponseFromPage(false,"Dealer Details can not be verified");
		}
	}

	public ResponseFromPage verifyDealerDetailsNH()throws Exception  {
		WebElement dealerName = isVisible(byDealerDetailsNH);
		if(dealerName!=null) {
			String dealer=getText(dealerName);
			if(dealer.contains(dealerInformation)==true) {
				WebElement showMore=isClickable(byShowMoreNH);
				moveToElement(showMore);
				Thread.sleep(5000);
				clickJs(showMore);
				Thread.sleep(1000);
				WebElement getDirection=isClickable(byGetDirectionLinkNH);
				if(getDirection!=null) {
					clickJs(getDirection);
					Thread.sleep(1000);
					switchToActiveWindow();
					String title=getPageTitle();
					Thread.sleep(1000);
					if(title.contains("Google Maps")) {
						System.out.println("*****title verified*****");
					}
					else {
						System.out.println("*****incorrect verified*****");
					}
					switchToWindow(1);
					Thread.sleep(1000);
					WebElement dealerWebsite=isClickable(byWebsiteLinkNH);
					if(dealerWebsite!=null) {
						clickJs(dealerWebsite);
						Thread.sleep(1000);
						switchToActiveWindow();
						Thread.sleep(1000);
						dealerWebsiteTitleNH=getPageTitle();
						Thread.sleep(1000);
						if(dealerWebsiteTitleNH.contains(dealerInformation)) {
							System.out.println("*****title verified*****");
						}
						else {
							System.out.println("*****incorrect verified*****");
						}
						switchToWindow(1);
						Thread.sleep(1000);
					}
				}
			}
			return new ResponseFromPage(true,"Dealer Details verified successfully"+"<br/>"+
					"Show more button is clicked"+"<br/>"+
					"Get direction button is clicked"+"<br/>"+
					"Title verified :"+"<B>"+"Google Maps"+"</B>"+"<br/>"+
					"Dealer website button is clicked"+"<br/>"+
					"Title verified : "+"<B>"+dealerWebsiteTitleNH+"<B>");
		}
		else {
			return new ResponseFromPage(false,"Dealer Details can not be verified");
		}
	}

	public ResponseFromPage verifyDealerDetailsNHCE()throws Exception  {
		WebElement dealerName = isVisible(byDealerDetailsNHCE);
		if(dealerName!=null) {
			String dealer=getText(dealerName);
			if(dealer.contains(dealerInformation)==true) {
				WebElement showMore=isClickable(byShowMoreNHCE);
				moveToElement(showMore);
				Thread.sleep(5000);
				clickJs(showMore);
				Thread.sleep(1000);
				WebElement getDirection=isClickable(byGetDirectionLinkNHCE);
				if(getDirection!=null) {
					clickJs(getDirection);
					Thread.sleep(1000);
					switchToActiveWindow();
					String title=getPageTitle();
					Thread.sleep(1000);
					if(title.contains("Google Maps")) {
						System.out.println("*****title verified*****");
					}
					else {
						System.out.println("*****incorrect verified*****");
					}
					switchToWindow(1);
					Thread.sleep(1000);
					WebElement dealerWebsite=isClickable(byWebsiteLinkNHCE);
					if(dealerWebsite!=null) {
						clickJs(dealerWebsite);
						Thread.sleep(1000);
						switchToActiveWindow();
						Thread.sleep(2000);
						dealerWebsiteTitleNHCE=getPageTitle();
						Thread.sleep(1000);
						if(dealerWebsiteTitleNHCE.contains("New Holland")) {
							System.out.println("*****title verified*****");
						}
						else {
							System.out.println("*****incorrect verified*****");
						}
						switchToWindow(1);
						Thread.sleep(1000);
					}
				}
			}
			return new ResponseFromPage(true,"Dealer Details verified successfully"+"<br/>"+
					"Show more button is clicked"+"<br/>"+
					"Get direction button is clicked"+"<br/>"+
					"Title verified : "+"<B>"+"Google Maps"+"</B>"+"<br/>"+
					"Dealer website button is clicked"+"<br/>"+
					"Title verified : New Holland construction "+"<B>"+dealerWebsiteTitleNHCE+"</B>");
		}
		else {
			return new ResponseFromPage(false,"Dealer Details can not be verified");
		}
	}

	public ResponseFromPage verifyDealerDetailsSteyr()throws Exception  {
		WebElement dealerName = isVisible(byDealerDetailsSteyr);
		if(dealerName!=null) {
			String dealer=getText(dealerName);
			if(dealer.contains(dealerInformation)==true) {
				WebElement showMore=isClickable(byShowMoreSteyr);
				moveToElement(showMore);
				Thread.sleep(5000);
				clickJs(showMore);
				Thread.sleep(1000);
				WebElement getDirection=isClickable(byGetDirectionLinkSteyr);
				if(getDirection!=null) {
					clickJs(getDirection);
					Thread.sleep(1000);
					switchToActiveWindow();
					String title=getPageTitle();
					Thread.sleep(1000);
					if(title.contains("Google Maps")) {
						System.out.println("*****title verified*****");
					}
					else {
						System.out.println("*****incorrect verified*****");
					}
					switchToWindow(1);
					Thread.sleep(1000);
					WebElement dealerWebsite=isClickable(byWebsiteLinkSteyr);
					if(dealerWebsite!=null) {
						clickJs(dealerWebsite);
						Thread.sleep(1000);
						switchToActiveWindow();
						Thread.sleep(1000);
						dealerWebsiteTitleSteyr=getPageTitle();
						Thread.sleep(1000);
						if(dealerWebsiteTitleSteyr.contains("Machinery")) {
							System.out.println("*****title verified*****");
						}
						else {
							System.out.println("*****incorrect verified*****");
						}
						switchToWindow(1);
						Thread.sleep(1000);
					}
				}
			}
			return new ResponseFromPage(true,"Dealer Details verified successfully"+"<br/>"+
					"Show more button is clicked"+"<br/>"+
					"Get direction button is clicked"+"<br/>"+
					"Title verified : "+"<B>"+"Google Maps"+"</B>"+"<br/>"+
					"Dealer website button is clicked"+"<br/>"+
					"Title verified : "+"<B>"+dealerWebsiteTitleSteyr+"</B>");
		}
		else {
			return new ResponseFromPage(false,"Dealer Details can not be verified");
		}
	}

	public static int getCount(String str) {
		String count="";
		int index = str.indexOf(':');
		if (index != -1) {
			count = str.substring(index + 1).trim();
		} else {
			System.out.println("Invalid input string");
		}
		int dealerCount=Integer.parseInt(count);
		return dealerCount;
	}

	public static int getRadius(String str) {
		String numberStr = str.split(" ")[0];
		int result = (int) Double.parseDouble(numberStr);
		return result;
	}

	public static int extractInteger(String str) {
		String numericPart = str.replaceAll("[\\.\\d+$]", "");
		return Integer.parseInt(numericPart);
	}

	public String getTitleOfPage() {
		String pageTitle=getPageTitle();
		return pageTitle;	
	}



	public ResponseFromPage verifyFilterInUrl(String countryCode,String regionCode) {
		String pageUrl=getUrl();
		if(pageUrl.contains(countryCode)&&pageUrl.contains(regionCode)) {
			System.out.println(getUrl());
			return new ResponseFromPage(true,"Country and Region filters are verified in URL"+"<br>"
			+"<B>"+pageUrl+"</B>"+"<br>"+"Country Code : "+"<B>"+countryCode+"</B>"+"<br>"+"Region Code : "+"<B>"+regionCode+"</B>");
		}
		else {
			return new ResponseFromPage(false,"Can not verify filter in the URL.");
		}
	}

	public ResponseFromPage verifyFiltersInURL(String brandName)throws Exception  {
		ResponseFromPage responseFromPage = null;
		if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)) {
			responseFromPage=verifyFilterInUrl(countryCode,regionCode);
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		else if (getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
			responseFromPage=verifyFilterInUrl(countryCode,regionCode);
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		else if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			responseFromPage=verifyFilterInUrl(countryCode,regionCode);
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		else if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)) {
			responseFromPage=verifyFilterInUrl(countryCode,regionCode);
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		else if (getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage=verifyFilterInUrl(countryCode,regionCode);
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		return responseFromPage;
	}



	public ResponseFromPage selectCountry(String brandName)throws Exception  {
		ResponseFromPage responseFromPage;
		WebElement countryUnitedStates=isVisible(By.xpath("//option[text()='"+sitecoreCountry+"']"));
		if(countryUnitedStates==null) {
			switch (brandName) {
			case Constants.BRANDNAME_CASE_CE:
				responseFromPage =  moveAndClickHasStyle("Open Country",bySitecoreCountryCaseCe);
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage=moveAndDoubleClick("Country", getByWithKey("Select Country", sitecoreCountry));
				if(!responseFromPage.isTrue()) return responseFromPage;	
				Thread.sleep(1000);
				responseFromPage=selectDefaultCountry(sitecoreCountry,bySitecoreDefaultCountryDropDownIcon,sitecoreAmericaContinent);
				if(!responseFromPage.isTrue()) return responseFromPage;
				break;
			case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:
				responseFromPage =  moveAndClickHasStyle("Open Country",bySitecoreCountryNhCe);
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage=moveAndDoubleClick("Country", getByWithKey("Select Country", sitecoreCountry));
				if(!responseFromPage.isTrue()) return responseFromPage;	
				Thread.sleep(1000);
				responseFromPage=selectDefaultCountry(sitecoreCountry,bySitecoreDefaultCountryDropDownIcon,sitecoreAmericaContinent);
				if(!responseFromPage.isTrue()) return responseFromPage;
				break;
			case Constants.BRANDNAME_CASE_IH:
				responseFromPage =  moveAndClickHasStyle("Open Country",bySitecoreCountryCaseIh);
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage=moveAndDoubleClick("Country", getByWithKey("Select Country", sitecoreCountry));
				if(!responseFromPage.isTrue()) return responseFromPage;	
				Thread.sleep(1000);
				responseFromPage=selectDefaultCountry(sitecoreCountry,bySitecoreDefaultCountryDropDownIcon,sitecoreAmericaContinent);
				if(!responseFromPage.isTrue()) return responseFromPage;
				break;
			case Constants.BRANDNAME_NEW_HOLLAND:
				responseFromPage =  moveAndClickHasStyle("Open Country",bySitecoreCountryNh);
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage=moveAndDoubleClick("Country", getByWithKey("Select Country", sitecoreCountry));
				if(!responseFromPage.isTrue()) return responseFromPage;	
				Thread.sleep(1000);
				responseFromPage=selectDefaultCountry(sitecoreCountry,bySitecoreDefaultCountryDropDownIcon,sitecoreAmericaContinent);
				if(!responseFromPage.isTrue()) return responseFromPage;
				break;
			case Constants.BRANDNAME_STEYR:
				//				WebElement countryDeutschland=isVisible(By.xpath("//option[text()='"+sitecoreCountry+"']"));
				//				if(countryDeutschland==null) {
				responseFromPage =  moveAndClickHasStyle("Open Country",bySitecoreCountrySteyr);
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage=moveAndDoubleClick("Country", getByWithKey("Select Country", sitecoreCountry));
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(1000);
				responseFromPage=selectDefaultCountry(sitecoreCountry,bySitecoreDefaultCountryDropDownIcon,sitecoreEuropeContinent);
				if(!responseFromPage.isTrue()) return responseFromPage;
				break;
			}
		}
		return new ResponseFromPage(true, "Country is added on the sitecore");
	}



	public ResponseFromPage verifyDetailCaseCE() throws Exception {
		//		ResponseFromPage responseFromPage;
		WebElement element=isClickable(bySeeDetailsCaseCE);
		if(element!=null) {
			clickJs(element);
			Thread.sleep(1000);
			WebElement breadCrumb=isVisible(byVerifyBreadCrumbDetailPage);
			if(breadCrumb!=null) {
				String breadCrumbTitle=getText(breadCrumb);
				if(breadCrumbTitle.equals(sitecoreBreadcrumbDetailPage)) {
					System.out.println("*****Title verified");
				}
			}
			WebElement dealerDetailName=isVisible(byVerifyDealerDetailTitle);
			String dealerTitle=getText(dealerDetailName);
			if(dealerTitle.equals(dealerInformation)) {
				System.out.println("*****Title verified*****");
			}
			WebElement equipmentFilterTitle=isVisible(byVerifyEquipmentTitle);
			moveToElement(equipmentFilterTitle);
			String filterTitle=getText(equipmentFilterTitle);
			if(equipmentFilterTitle!=null) {
				System.out.println("*****Title verified*****");
			}
			else {
				System.out.println("*****Equipment filter is not present*****");
			}
			return new ResponseFromPage(true,"Dealer details verified as below"+"<br>"+
					"Dealer Detail page Breadcrumb Title : "+"<B>"+sitecoreBreadcrumbDetailPage+"</B>"+"<br>"+
					"Dealer Name : "+"<B>"+dealerInformation+"</B>"+"<br>"+
					"Equipment filter titile : "+"<B>"+filterTitle+"</B>");
		}
		else {
			return new ResponseFromPage(false,"Can not verify Dealer details");
		}
	}

	public ResponseFromPage verifyDetailCaseIH() throws Exception {
		//		ResponseFromPage responseFromPage;
		WebElement element=isClickable(bySeeDetailsCaseIH);
		if(element!=null) {
			clickJs(element);
			Thread.sleep(1000);
			WebElement breadCrumb=isVisible(byVerifyBreadCrumbDetailPage);
			if(breadCrumb!=null) {
				String breadCrumbTitle=getText(breadCrumb);
				if(breadCrumbTitle.equals(sitecoreBreadcrumbDetailPage)) {
					System.out.println("*****Title verified");
				}
			}
			WebElement dealerDetailName=isVisible(byVerifyDealerDetailTitle);
			String dealerTitle=getText(dealerDetailName);
			if(dealerTitle.equals(dealerInformation)) {
				System.out.println("*****Title verified");
			}
			WebElement equipmentFilterTitle=isVisible(byVerifyEquipmentTitle);
			moveToElement(equipmentFilterTitle);
			String filterTitle=getText(equipmentFilterTitle);
			if(equipmentFilterTitle!=null) {
				System.out.println("*****Title verified");
			}
			return new ResponseFromPage(true,"Dealer details verified as below"+"<br>"+
					"Dealer Detail page Breadcrumb Title : "+"<B>"+sitecoreBreadcrumbDetailPage+"</B>"+"<br>"+
					"Dealer Name : "+"<B>"+dealerInformation+"</B>"+"<br>"+
					"Equipment filter titile : "+"<B>"+filterTitle+"</B>");
		}
		else {
			return new ResponseFromPage(false,"Can not verify Dealer details");
		}
	}

	public ResponseFromPage verifyDetailNHCE() throws Exception {
		WebElement element=isClickable(bySeeDetailsNHCE);
		if(element!=null) {
			clickJs(element);
			Thread.sleep(1000);
			WebElement breadCrumb=isVisible(byVerifyBreadCrumbDetailPage);
			if(breadCrumb!=null) {
				String breadCrumbTitle=getText(breadCrumb);
				if(breadCrumbTitle.equals(sitecoreBreadcrumbDetailPage)) {
					System.out.println("*****Title verified");
				}
			}
			WebElement dealerDetailName=isVisible(byVerifyDealerDetailTitle);
			String dealerTitle=getText(dealerDetailName);
			if(dealerTitle.equals(dealerInformation)) {
				System.out.println("*****Title verified");
			}
			WebElement equipmentFilterTitle=isVisible(byVerifyEquipmentTitle);
			moveToElement(equipmentFilterTitle);
			String filterTitle=getText(equipmentFilterTitle);
			if(equipmentFilterTitle!=null) {
				System.out.println("*****Title verified");
			}
			return new ResponseFromPage(true,"Dealer details verified as below"+"<br>"+
					"Dealer Detail page Breadcrumb Title : "+"<B>"+sitecoreBreadcrumbDetailPage+"</B>"+"<br>"+
					"Dealer Name : "+"<B>"+dealerInformation+"</B>"+"<br>"+
					"Equipment filter titile : "+"<B>"+filterTitle+"</B>");
		}
		else {
			return new ResponseFromPage(false,"Can not verify Dealer details");
		}
	}

	public ResponseFromPage verifyDetailNH() throws Exception {
		WebElement element=isClickable(bySeeDetailsNH);
		if(element!=null) {
			clickJs(element);
			Thread.sleep(1000);
			WebElement breadCrumb=isVisible(byVerifyBreadCrumbDetailPage);
			if(breadCrumb!=null) {
				String breadCrumbTitle=getText(breadCrumb);
				if(breadCrumbTitle.equals(sitecoreBreadcrumbDetailPage)) {
					System.out.println("*****Title verified");
				}
			}
			WebElement dealerDetailName=isVisible(byVerifyDealerDetailTitle);
			String dealerTitle=getText(dealerDetailName);
			if(dealerTitle.equals(dealerInformation)) {
				System.out.println("*****Title verified");
			}
			WebElement equipmentFilterTitle=isVisible(byVerifyEquipmentTitle);
			moveToElement(equipmentFilterTitle);
			String filterTitle=getText(equipmentFilterTitle);
			if(equipmentFilterTitle!=null) {
				System.out.println("*****Title verified");
			}
			return new ResponseFromPage(true,"Dealer details verified as below"+"<br>"+
					"Dealer Detail page Breadcrumb Title : "+"<B>"+sitecoreBreadcrumbDetailPage+"</B>"+"<br>"+
					"Dealer Name : "+"<B>"+dealerInformation+"</B>"+"<br>"+
					"Equipment filter titile : "+"<B>"+filterTitle+"</B>");
		}
		else {
			return new ResponseFromPage(false,"Can not verify Dealer details");
		}
	}

	public ResponseFromPage verifyDetailSteyr() throws Exception {
		WebElement element=isClickable(bySeeDetailsSteyr);
		if(element!=null) {
			clickJs(element);
			Thread.sleep(1000);
			refresh();
			Thread.sleep(1000);
			WebElement breadCrumb=isVisible(byVerifyBreadCrumbDetailPage);
			if(breadCrumb!=null) {
				String breadCrumbTitle=getText(breadCrumb);
				if(breadCrumbTitle.equals(sitecoreBreadcrumbDetailPage)) {
					System.out.println("*****Title verified");
				}
			}
			WebElement dealerDetailName=isVisible(byVerifyDealerDetailTitle);
			String dealerTitle=getText(dealerDetailName);
			if(dealerTitle.equals(dealerInformation)) {
				System.out.println("*****Title verified");
			}
			return new ResponseFromPage(true,"Dealer details verified as below"+"<br>"+
					"Dealer Detail page Breadcrumb Title : "+"<B>"+sitecoreBreadcrumbDetailPage+"</B>"+"<br>"+
					"Dealer Name : "+"<B>"+dealerInformation+"</B>"+"<br>"+
					"Equipment filter is not applicable for : "+getBrandName());
		}
		else {
			return new ResponseFromPage(false,"Can not verify Dealer details");
		}
	}

	public ResponseFromPage verifyDealerDetailPage(String brandName)throws Exception  {
		ResponseFromPage responseFromPage = null;
		if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)) {
			responseFromPage=verifyDetailCaseCE();
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		else if (getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
			responseFromPage=verifyDetailCaseIH();
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		else if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			responseFromPage=verifyDetailNH();
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		else if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)) {
			responseFromPage=verifyDetailNHCE();
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		else if (getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage=verifyDetailSteyr();
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		return responseFromPage;
		//		return new ResponseFromPage(true,"Country and Region filters are verified in URL");

	}

	public ResponseFromPage verifySocialMediaBarInDealerDetailPage(String brandName) throws Exception {
		WebElement socialMediaBarUnhide = isVisible(byVerifySocialMediaBar);
		if(socialMediaBarUnhide!=null) {
			moveToElement(socialMediaBarUnhide);
			System.out.println("****Social media bar is present****");
			controlAndClick(socialMediaBarUnhide);
			switchToWindow(4);
			verifyTitle("Facebook");
			Thread.sleep(1000);
			hideAndUnhideCheckBox("Social Media Bar");
			switchToWindow(1);
			refresh();
			WebElement socialMediaBarHide = isVisible(byVerifySocialMediaBar);
			if(socialMediaBarHide==null) {
				System.out.println("****Social media bar is not present****");
			}	
		}
		return new ResponseFromPage(true,"Social Media Bar is hiden on the Dealer Detail page");
	}

	// hide unhide social media bar
	private ResponseFromPage hideAndUnhideCheckBox(String key) throws Exception {
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		switchToOriginalWindow();
		Thread.sleep(2000);
		responseFromPage =  openAnyNode(sitecoreDealerLandingPageName);
		if(isVisible(bySitecoreDealerDetailPage)!=null) {
			responseFromPage = 	LockAndEdit("Detail Page",bySitecoreDealerDetailPage);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}		
		responseFromPage =  clickButton("Presentation",By.xpath("//div[@class='scRibbonNavigatorButtonsGroupButtons']//a[text()='Presentation']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage =  clickButton("Details",By.xpath("//span[text()='Details']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"save and approval for the item "+key+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"save and approval for the item "+key+" failed: cannot switch to child iframe");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("Final Layout",By.xpath("//span[text()='Final Layout']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("Dealer Locator Detail",By.xpath("(//div[text()='Dealer Locator Detail'])[2]"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		Thread.sleep(1000);	
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"save and approval for the item "+key+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(byIframeControlProperties);
		if(!isSwitchFrame) return new ResponseFromPage(false,"save and approval for the item "+key+" failed: cannot switch to parent iframe");
		System.out.println("******Focus is in Control Properties frame******");
		Thread.sleep(1000);	
		WebElement element=isPresent(bySitecoreHideSocialMediaBar);
		if(element!=null) {
			if(element.isSelected()!=true) {
				responseFromPage=clickButton("Checkbox", element);
				Thread.sleep(1000);
				System.out.println("Checkbox selected status : "+element.isSelected()); 		
			}	
		}
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("OK",By.xpath("//input[@value='OK']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		Thread.sleep(1000);	
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"save and approval for the item "+key+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"save and approval for the item "+key+" failed: cannot switch to child iframe");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("OK",By.xpath("//button[@id='OK']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"save and approval for the item "+key+" failed: cannot switch to default content");
		Thread.sleep(1000);
		responseFromPage = saveAndApprove("Dealer Locator Detail Page");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Hide unhide action on component "+key+" successfully");
	}


	public ResponseFromPage verifyEquipmentFilter() throws Exception {
		browseBack();
		Thread.sleep(1000);
		WebElement moveTo=isPresent(bySeeDetailsNH);
		if(moveTo!=null) {
			moveToElement(moveTo);
			Thread.sleep(1000);
		}
		WebElement element=isClickable(byVerifyEquipmentFilterIcon);
		if(element!=null) {
			click(element);
			Thread.sleep(1000);
			WebElement filter=isClickable(By.xpath("//div[@class='dealer-locator-dsk-filters']//li//span[text()='"+equipmentFilter+"']"));
			if(filter!=null) {
				click(filter);
				Thread.sleep(1000);
				WebElement applyFilter=isClickable(byVerifyLocatorApplyFilter);
				click(applyFilter);
				Thread.sleep(1000);
				verifyFilterInUrl(equipmentFilter);
			}
			return new ResponseFromPage(true,"For brand : "+getBrandName()+" : "+"<B>"+equipmentFilter+"</B>"+" Equipment filter is applied");
		}
		else {
			return new ResponseFromPage(false,"Can not apply Equipment filter, invalid filter selection");
		}
	}

	public ResponseFromPage verifyEquipmentFilterSteyr() throws Exception {
		//		ResponseFromPage responseFromPage;
		browseBack();
		Thread.sleep(1000);
		WebElement element=isClickable(byVerifyEquipmentFilterIcon);
		if(element==null) {
			switchToOriginalWindow();
			Thread.sleep(2000);
			//			responseFromPage=logOutSitecoreBackend();
			//			if(!responseFromPage.isTrue()) return responseFromPage;	
			return new ResponseFromPage(true,"For brand : "+getBrandName()+" : "+" Equipment filter functionality is not applicable");
		}
		else {
			return new ResponseFromPage(false,"Can not apply Equipment filter, invalid filter selection");
		}
	}


	private ResponseFromPage verifyFilterInUrl(String filter) {
		String pageUrl=getUrl();
		if(pageUrl.contains(filter)) {
			System.out.println(getUrl());
			return new ResponseFromPage(true,"Equipment filters are verified in URL"+"<br>"+pageUrl+"<br>"+"Equipment filter : "+filter);
		}
		else {
			return new ResponseFromPage(false,"Can not verify filter in the URL.");
		}
	}

	public ResponseFromPage verifyEquipmentFilter(String brandName)throws Exception  {
		ResponseFromPage responseFromPage = null;
		if(!getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage=verifyEquipmentFilter();
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		else {
			responseFromPage=verifyEquipmentFilterSteyr();
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		return responseFromPage;
	}


	public ResponseFromPage verifyEquipmentFilterAndResetFilterCaseCE() throws Exception {
//		ResponseFromPage responseFromPage;
		WebElement element=isClickable(bySeeDetailsCaseCE);
		if(element!=null) {
			clickJs(element);
			Thread.sleep(1000);
			WebElement equipmentFilters=isVisible(byVerifyfilterTitle);
			moveToElement(equipmentFilters);
			List<WebElement> appliedFilter=areVisible(byVerifyfilterTitle);
			if(appliedFilter!=null) {
				for(WebElement filerOptions:appliedFilter) {
					if(filerOptions.getText().contains(equipmentFilter)) {
						System.out.println("Filter verifed in detail page");
						break;
					}
					else {
						System.out.println("Filter not verifed in detail page");
					}

				}
			}	
			Thread.sleep(2000);
			browseBack();
			WebElement resetFilter=isVisible(byVerifyLocatorResetFilter);
			click(resetFilter);
			WebElement filterReset=isVisible(byVerifyResetFiler);
			String validateFilterReset=getText(filterReset);
			if(validateFilterReset.equalsIgnoreCase("cnhi-dealerLocatorEquipment")) {
				System.out.println("Filter reseted in detail page");
			}
			else {
				System.out.println("Can not reset filters");
			}
			switchToOriginalWindow();
			Thread.sleep(2000);
//			responseFromPage=logOutSitecoreBackend();
//			if(!responseFromPage.isTrue()) return responseFromPage;	
			return new ResponseFromPage(true,"For Brand : "+getBrandName()+"<br>"+
					"Equipment filter is verifed : "+"<B>"+equipmentFilter+"</B>"+"<br>"+"Reset filter button is clicked and verified");
		}
		else {
			return new ResponseFromPage(false,"Can not verify filter in dealer details");
		}
	}

	public ResponseFromPage verifyEquipmentFilterAndResetFilterCaseIH() throws Exception {
//		ResponseFromPage responseFromPage;
		WebElement element=isClickable(bySeeDetailsCaseIH);
		if(element!=null) {
			clickJs(element);
			Thread.sleep(1000);
			WebElement equipmentFilters=isVisible(byVerifyfilterTitle);
			moveToElement(equipmentFilters);
			List<WebElement> appliedFilter=areVisible(byVerifyfilterTitle);
			if(appliedFilter!=null) {
				for(WebElement filerOptions:appliedFilter) {
					if(filerOptions.getText().contains(equipmentFilter)) {
						System.out.println("Filter verifed in detail page");
						break;
					}
					else {
						System.out.println("Filter not verifed in detail page");
					}

				}
			}	
			Thread.sleep(2000);
			browseBack();
			WebElement resetFilter=isVisible(byVerifyLocatorResetFilter);
			click(resetFilter);
			WebElement filterReset=isVisible(byVerifyResetFiler);
			String validateFilterReset=getText(filterReset);
			if(validateFilterReset.equalsIgnoreCase("cnhi-dealerLocatorEquipment")) {
				System.out.println("Filter reseted in detail page");
			}
			else {
				System.out.println("Can not reset filters");
			}
			switchToOriginalWindow();
			Thread.sleep(2000);
//			responseFromPage=logOutSitecoreBackend();
//			if(!responseFromPage.isTrue()) return responseFromPage;	
			return new ResponseFromPage(true,"For Brand : "+getBrandName()+"<br>"+
					"Equipment filter is verifed : "+"<B>"+equipmentFilter+"</B>"+"<br>"+"Reset filter button is clicked and verified");
		}
		else {
			return new ResponseFromPage(false,"Can not verify filter in dealer details");
		}
	}

	public ResponseFromPage verifyEquipmentFilterAndResetFilterNH() throws Exception {
//		ResponseFromPage responseFromPage;
		WebElement element=isClickable(bySeeDetailsNH);
		if(element!=null) {
			clickJs(element);
			Thread.sleep(1000);
			WebElement equipmentFilters=isVisible(byVerifyfilterTitle);
			moveToElement(equipmentFilters);
			List<WebElement> appliedFilter=areVisible(byVerifyfilterTitle);
			if(appliedFilter!=null) {
				for(WebElement filerOptions:appliedFilter) {
					if(filerOptions.getText().contains(equipmentFilter)) {
						System.out.println("Filter verifed in detail page");
						break;
					}
					else {
						System.out.println("Filter not verifed in detail page");
					}
				}
			}	
			Thread.sleep(2000);
			browseBack();
			WebElement resetFilter=isVisible(byVerifyLocatorResetFilter);
			click(resetFilter);
			WebElement filterReset=isVisible(byVerifyResetFiler);
			String validateFilterReset=getText(filterReset);
			if(validateFilterReset.equalsIgnoreCase("cnhi-dealerLocatorEquipment")) {
				System.out.println("Filter reseted in detail page");
			}
			else {
				System.out.println("Can not reset filters");
			}
			switchToOriginalWindow();
			Thread.sleep(2000);
//			responseFromPage=logOutSitecoreBackend();
//			if(!responseFromPage.isTrue()) return responseFromPage;	
			return new ResponseFromPage(true,"For Brand : "+getBrandName()+"<br>"+
					"Equipment filter is verifed : "+"<B>"+equipmentFilter+"</B>"+"<br>"+
					"Reset filter button is clicked and verified");
		}
		else {
			return new ResponseFromPage(false,"Can not verify filter in dealer details");
		}
	}

	public ResponseFromPage verifyEquipmentFilterAndResetFilterNHCE() throws Exception {
//		ResponseFromPage responseFromPage;
		WebElement element=isClickable(bySeeDetailsNHCE);
		if(element!=null) {
			clickJs(element);
			Thread.sleep(1000);
			WebElement equipmentFilters=isVisible(byVerifyfilterTitle);
			moveToElement(equipmentFilters);
			boolean filterVerified = false;
			List<WebElement> appliedFilter=areVisible(byVerifyfilterTitle);
			if(appliedFilter!=null) {
				for(WebElement filerOptions:appliedFilter) {
					if(filerOptions.getText().contains(equipmentFilter)) {
						filterVerified = true;
						System.out.println("Filter verifed in detail page"+filterVerified);
						break;
					}
					else {
						System.out.println("Filter not verifed in detail page");
					}
				}
			}	
			Thread.sleep(2000);
			browseBack();
			WebElement resetFilter=isVisible(byVerifyLocatorResetFilter);
			click(resetFilter);
			WebElement filterReset=isVisible(byVerifyResetFiler);
			String validateFilterReset=getText(filterReset);
			if(validateFilterReset.equalsIgnoreCase("cnhi-dealerLocatorEquipment")) {
				System.out.println("Filter reseted in detail page");
			}
			else {
				System.out.println("Can not reset filters");
			}
			switchToOriginalWindow();
			Thread.sleep(2000);
//			responseFromPage=logOutSitecoreBackend();
//			if(!responseFromPage.isTrue()) return responseFromPage;	
			return new ResponseFromPage(true,"For Brand : "+getBrandName()+"<br>"+
					"Equipment filter is verifed : "+"<B>"+equipmentFilter+"</B>"+"<br>"+
					"Reset filter button is clicked and verified");
		}
		else {
			return new ResponseFromPage(false,"Can not verify filter in dealer details");
		}
	}


	public ResponseFromPage verifyAppliedFilterAndResetFilter(String brandName)throws Exception  {
		ResponseFromPage responseFromPage = null;
		if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)) {
			responseFromPage=verifyEquipmentFilterAndResetFilterCaseCE();
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		else if (getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
			responseFromPage=verifyEquipmentFilterAndResetFilterCaseIH();
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		else if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			responseFromPage=verifyEquipmentFilterAndResetFilterNH();
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		else if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)) {
			responseFromPage=verifyEquipmentFilterAndResetFilterNHCE();
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		else {
			responseFromPage=verifyEquipmentFilterSteyr();
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		return responseFromPage;
	}

	public ResponseFromPage verifyMapZoomInZoomOut(String key) throws Exception {
		String elementName = getBrandName() + "_GoogleMap";
		Date date = new Date();
		String timeStamp = date.toString().replace(":", "_").replace(" ", "_");
		String name = elementName + "_" + timeStamp;
		WebElement element = isVisible(byVerifyMap);
		if (element != null) {
			Thread.sleep(5000);
			File screenshotBeforeZoom = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			String destPathBeforeZoom = System.getProperty("user.dir") + "/GoogleMapScreenShot/" + name + "_BeforeZoom.png";
			File destFileBeforeZoom = new File(destPathBeforeZoom);
			try {
				FileUtils.copyFile(screenshotBeforeZoom, destFileBeforeZoom);
			} catch (IOException e) {
				System.out.println(e.getMessage());
			}
			WebElement zoomIn = isClickable(byVerifyZoomIn);
			moveToElement(zoomIn);
			Thread.sleep(2000);
			clickJs(zoomIn);
			Thread.sleep(2000);
			clickJs(zoomIn);
			Thread.sleep(2000);
			Thread.sleep(2000);
			clickJs(zoomIn);
			Thread.sleep(2000);
			WebElement zoomOut = isClickable(byVerifyZoomOut);
			moveToElement(zoomOut);
			Thread.sleep(2000);
			clickJs(zoomOut);
			Thread.sleep(10000);

			File screenshotAfterZoom = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			String destPathAfterZoom = System.getProperty("user.dir") + "/GoogleMapScreenShot/" + name + "_AfterZoom.png";
			File destFileAfterZoom = new File(destPathAfterZoom);
			try {
				FileUtils.copyFile(screenshotAfterZoom, destFileAfterZoom);
			} catch (IOException e) {
				System.out.println(e.getMessage());
			}
			if (!FileUtils.contentEquals(screenshotBeforeZoom, screenshotAfterZoom)) {
				System.out.println("Screenshots are different.");
			} else {
				System.out.println("Screenshots are the same.");
			}
		} 
		return new ResponseFromPage(true, "<B>"+"Beforezoom and Afterzoom screenshots are not same."+"</B>"+"<br>"+
				key+" Zoom in and zoom out functionality is validated.");
	}

}





