package com.services;

import java.lang.reflect.Field;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.data.ExcelAccess;
import com.utils.Constants;
import com.utils.ResponseFromPage;

public class NewsService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	ResponseFromPage responseFromPage;
	String logServiceMsg;
	

	//Configurations
	public String 
	sitecoreNewsFilters = "3",
	sitecoreTagsPerFilter = "2",
	sitecoreNewsFolder="NewsAutomation",
	sitecoreNewsMainPage="NewsMainPageAutomationv1",
	sitecoreNewsDetailPage="NewsDetailPageAutomationv1",
	sitecoreNewsFilterLine ="Line",
	sitecoreNewsFilterType ="Type",
	sitecoreNewsFilterIndustry ="Industry",
	sitecoreExternalLinkVideoUrl = Constants.SITECORE_DEFAULT_VIDEO_URL,
	//main page edit details
	sitecoreBreadcrumbTitleMainPg = Constants.SITECORE_DEFAULT_BREADCRUMB_TITLE,
	sitecorePageTitleMainPg = Constants.SITECORE_DEFAULT_TITLE,
	//detail page edit details
	//detail Pg1
	sitecoreEyeBrowDetailPg1 = Constants.SITECORE_DEFAULT_EYEBROW,
	sitecoreTitleDetailPg1 = Constants.SITECORE_DEFAULT_TITLE,
	sitecoreShortDescriptionDetailPg1 = Constants.SITECORE_DEFAULT_SHORTDESCRIPTION,
	sitecoreDetailDescriptionDetailPg1 = Constants.SITECORE_DEFAULT_DETAILDESCRIPTION,
	sitecorePrimaryCtaUrlDetailPg1 = Constants.SITECORE_DEFAULT_PRIMARYCTA_URL,
	sitecoreSecondaryCtaUrlDetailPg1 = Constants.SITECORE_DEFAULT_SECONDARYCTA_URL,
	sitecoreNewsDateDetailPg1 = Constants.SITECORE_DEFAULT_DATE,
	sitecorePublicationDateDetailPg1 = Constants.SITECORE_DEFAULT_DATE,
	sitecoreBreadcrumbTitleDetailPg1 = Constants.SITECORE_DEFAULT_BREADCRUMB_TITLE,
	sitecorePageTitleDetailPg1 = Constants.SITECORE_DEFAULT_PAGE_TITLE,
	sitecoreMediaTypeDetailPg1 = Constants.SITECORE_DEFAULT_MEDIA,
	verifyPrimaryCTATitleDetailPg1 = Constants.VERIFY_DEFAULT_PRIMARY_CTA_TITLE,
	verifySecondaryCTATitleDetailPg1 = Constants.VERIFY_DEFAULT_SECONDARY_CTA_TITLE,
	//detail Pg2
	sitecoreEyeBrowDetailPg2 = Constants.SITECORE_DEFAULT_EYEBROW,
	sitecoreTitleDetailPg2 = Constants.SITECORE_DEFAULT_TITLE,
	sitecoreShortDescriptionDetailPg2 = Constants.SITECORE_DEFAULT_SHORTDESCRIPTION,
	sitecoreDetailDescriptionDetailPg2 = Constants.SITECORE_DEFAULT_DETAILDESCRIPTION,
	sitecorePrimaryCtaUrlDetailPg2 = Constants.SITECORE_DEFAULT_PRIMARYCTA_URL,
	sitecoreSecondaryCtaUrlDetailPg2 = Constants.SITECORE_DEFAULT_SECONDARYCTA_URL,
	sitecoreNewsDateDetailPg2 = Constants.SITECORE_DEFAULT_DATE,
	sitecorePublicationDateDetailPg2 = Constants.SITECORE_DEFAULT_DATE,
	sitecoreBreadcrumbTitleDetailPg2 = Constants.SITECORE_DEFAULT_BREADCRUMB_TITLE,
	sitecorePageTitleDetailPg2 = Constants.SITECORE_DEFAULT_PAGE_TITLE,
	sitecoreMediaTypeDetailPg2 = Constants.SITECORE_DEFAULT_MEDIA,
	verifyPrimaryCTATitleDetailPg2 = Constants.VERIFY_DEFAULT_PRIMARY_CTA_TITLE,
	verifySecondaryCTATitleDetailPg2 = Constants.VERIFY_DEFAULT_SECONDARY_CTA_TITLE,	
	//detail Pg3
	sitecoreEyeBrowDetailPg3 = Constants.SITECORE_DEFAULT_EYEBROW,
	sitecoreTitleDetailPg3 = Constants.SITECORE_DEFAULT_TITLE,
	sitecoreShortDescriptionDetailPg3 = Constants.SITECORE_DEFAULT_SHORTDESCRIPTION,
	sitecoreDetailDescriptionDetailPg3 = Constants.SITECORE_DEFAULT_DETAILDESCRIPTION,
	sitecorePrimaryCtaUrlDetailPg3 = Constants.SITECORE_DEFAULT_PRIMARYCTA_URL,
	sitecoreSecondaryCtaUrlDetailPg3 = Constants.SITECORE_DEFAULT_SECONDARYCTA_URL,
	sitecoreNewsDateDetailPg3 = Constants.SITECORE_DEFAULT_DATE,
	sitecorePublicationDateDetailPg3 = Constants.SITECORE_DEFAULT_DATE,
	sitecoreBreadcrumbTitleDetailPg3 = Constants.SITECORE_DEFAULT_BREADCRUMB_TITLE,
	sitecorePageTitleDetailPg3 = Constants.SITECORE_DEFAULT_PAGE_TITLE,
	sitecoreMediaTypeDetailPg3 = Constants.SITECORE_DEFAULT_MEDIA,
	verifyPrimaryCTATitleDetailPg3 = Constants.VERIFY_DEFAULT_PRIMARY_CTA_TITLE,
	verifySecondaryCTATitleDetailPg3 = Constants.VERIFY_DEFAULT_SECONDARY_CTA_TITLE,
	
	//detail Pg4
	sitecoreEyeBrowDetailPg4 = Constants.SITECORE_DEFAULT_EYEBROW,
	sitecoreTitleDetailPg4 = Constants.SITECORE_DEFAULT_TITLE,
	sitecoreShortDescriptionDetailPg4 = Constants.SITECORE_DEFAULT_SHORTDESCRIPTION,
	sitecoreDetailDescriptionDetailPg4 = Constants.SITECORE_DEFAULT_DETAILDESCRIPTION,
	sitecorePrimaryCtaUrlDetailPg4 = Constants.SITECORE_DEFAULT_PRIMARYCTA_URL,
	sitecoreSecondaryCtaUrlDetailPg4 = Constants.SITECORE_DEFAULT_SECONDARYCTA_URL,
	sitecoreNewsDateDetailPg4 = Constants.SITECORE_DEFAULT_DATE,
	sitecorePublicationDateDetailPg4 = Constants.SITECORE_DEFAULT_DATE,
	sitecoreBreadcrumbTitleDetailPg4 = Constants.SITECORE_DEFAULT_BREADCRUMB_TITLE,
	sitecorePageTitleDetailPg4 = Constants.SITECORE_DEFAULT_PAGE_TITLE,
	sitecoreMediaTypeDetailPg4 = Constants.SITECORE_DEFAULT_MEDIA,
	verifyPrimaryCTATitleDetailPg4 = Constants.VERIFY_DEFAULT_PRIMARY_CTA_TITLE,
	verifySecondaryCTATitleDetailPg4 = Constants.VERIFY_DEFAULT_SECONDARY_CTA_TITLE,	
	//detail Pg5
	sitecoreEyeBrowDetailPg5 = Constants.SITECORE_DEFAULT_EYEBROW,
	sitecoreTitleDetailPg5 = Constants.SITECORE_DEFAULT_TITLE,
	sitecoreShortDescriptionDetailPg5 = Constants.SITECORE_DEFAULT_SHORTDESCRIPTION,
	sitecoreDetailDescriptionDetailPg5 = Constants.SITECORE_DEFAULT_DETAILDESCRIPTION,
	sitecorePrimaryCtaUrlDetailPg5 = Constants.SITECORE_DEFAULT_PRIMARYCTA_URL,
	sitecoreSecondaryCtaUrlDetailPg5 = Constants.SITECORE_DEFAULT_SECONDARYCTA_URL,
	sitecoreNewsDateDetailPg5 = Constants.SITECORE_DEFAULT_DATE,
	sitecorePublicationDateDetailPg5 = Constants.SITECORE_DEFAULT_DATE,
	sitecoreBreadcrumbTitleDetailPg5 = Constants.SITECORE_DEFAULT_BREADCRUMB_TITLE,
	sitecorePageTitleDetailPg5 = Constants.SITECORE_DEFAULT_PAGE_TITLE,
	sitecoreMediaTypeDetailPg5 = Constants.SITECORE_DEFAULT_MEDIA,
	verifyPrimaryCTATitleDetailPg5 = Constants.VERIFY_DEFAULT_PRIMARY_CTA_TITLE,
	verifySecondaryCTATitleDetailPg5 = Constants.VERIFY_DEFAULT_SECONDARY_CTA_TITLE,
	//detail Pg6
	sitecoreEyeBrowDetailPg6 = Constants.SITECORE_DEFAULT_EYEBROW,
	sitecoreTitleDetailPg6 = Constants.SITECORE_DEFAULT_TITLE,
	sitecoreShortDescriptionDetailPg6 = Constants.SITECORE_DEFAULT_SHORTDESCRIPTION,
	sitecoreDetailDescriptionDetailPg6 = Constants.SITECORE_DEFAULT_DETAILDESCRIPTION,
	sitecorePrimaryCtaUrlDetailPg6 = Constants.SITECORE_DEFAULT_PRIMARYCTA_URL,
	sitecoreSecondaryCtaUrlDetailPg6 = Constants.SITECORE_DEFAULT_SECONDARYCTA_URL,
	sitecoreNewsDateDetailPg6 = Constants.SITECORE_DEFAULT_DATE,
	sitecorePublicationDateDetailPg6 = Constants.SITECORE_DEFAULT_DATE,
	sitecoreBreadcrumbTitleDetailPg6 = Constants.SITECORE_DEFAULT_BREADCRUMB_TITLE,
	sitecorePageTitleDetailPg6 = Constants.SITECORE_DEFAULT_PAGE_TITLE,
	sitecoreMediaTypeDetailPg6 = Constants.SITECORE_DEFAULT_MEDIA,
	verifyPrimaryCTATitleDetailPg6 = Constants.VERIFY_DEFAULT_PRIMARY_CTA_TITLE,
	verifySecondaryCTATitleDetailPg6 = Constants.VERIFY_DEFAULT_SECONDARY_CTA_TITLE,
	//detail Pg7
	sitecoreEyeBrowDetailPg7 = Constants.SITECORE_DEFAULT_EYEBROW,
	sitecoreTitleDetailPg7 = Constants.SITECORE_DEFAULT_TITLE,
	sitecoreShortDescriptionDetailPg7 = Constants.SITECORE_DEFAULT_SHORTDESCRIPTION,
	sitecoreDetailDescriptionDetailPg7 = Constants.SITECORE_DEFAULT_DETAILDESCRIPTION,
	sitecorePrimaryCtaUrlDetailPg7 = Constants.SITECORE_DEFAULT_PRIMARYCTA_URL,
	sitecoreSecondaryCtaUrlDetailPg7 = Constants.SITECORE_DEFAULT_SECONDARYCTA_URL,
	sitecoreNewsDateDetailPg7 = Constants.SITECORE_DEFAULT_DATE,
	sitecorePublicationDateDetailPg7 = Constants.SITECORE_DEFAULT_DATE,
	sitecoreBreadcrumbTitleDetailPg7 = Constants.SITECORE_DEFAULT_BREADCRUMB_TITLE,
	sitecorePageTitleDetailPg7 = Constants.SITECORE_DEFAULT_PAGE_TITLE,
	sitecoreMediaTypeDetailPg7 = Constants.SITECORE_DEFAULT_MEDIA,
	verifyPrimaryCTATitleDetailPg7 = Constants.VERIFY_DEFAULT_PRIMARY_CTA_TITLE,
	verifySecondaryCTATitleDetailPg7 = Constants.VERIFY_DEFAULT_SECONDARY_CTA_TITLE,
	//verify 
	verifyNewsFilterLine ="cnhi-news-all-lines",
	verifyNewsFilterType ="cnhi-news-all-types",
	verifyNewsFilterIndustry ="cnhi-news-all-industries";
	public  By
	bySitecoreNewsMainPageFilters = By.xpath("//div[@class='scContentTreeNode']//span//img[@src='/-/temp//iconcache/office/16x16/tags.png.aspx']"),
	bySitecoreHideCategory = By.xpath("(//div[@class='scCheckBox'])[1]"),
	bySitecoreHideCategoryChecked= By.xpath("(//td[@class='scEditorFieldMarkerInputCell'])[1]//input[@checked='Checked']"),
	bySitecoreNewsFilterLine = By.xpath("//span[text()='Line']"),
	bySitecoreNewsFilterType =By.xpath("//span[text()='Type']"),
	bySitecoreNewsFilterIndustry =By.xpath("//span[text()='Industry']"),
	byVerifyNewsFilterLine =By.xpath("//span[text()='cnhi-news-all-lines']"),
	byVerifyNewsFilterType =By.xpath("//span[text()='cnhi-news-all-types']"),
	byVerifyNewsFilterIndustry =By.xpath("//span[text()='cnhi-news-all-industries']"),
	byVerifyNewsFilterLineDropdown =By.xpath("//div[@data-is-filter-dropdown-switch='line-dropdown']"),
	byVerifyNewsFilterTypeDropdown =By.xpath("//div[@data-is-filter-dropdown-switch='type-dropdown']"),
	byVerifyNewsFilterIndustryDropdown =By.xpath("//div[@data-is-filter-dropdown-switch='industry-dropdown']"),
	bySitecoreNewsMainPage=By.xpath("(//div[@class='scPopup']//td[text()='News Main Page'])[2]"),
	bySitecoreNewsDetailPage=By.xpath("(//div[@class='scPopup']//td[text()='News Detail Page'])[2]"),
	//main
	bySitecorePageTitleMainPg = By.xpath("(//input[@class='scContentControl'])[6]"),
	bySitecoreBreadcrumbTitleMainPg = By.xpath("(//input[@class='scContentControl'])[1]"),
	byVerifyBreadcrumbTitleMainPg = By.xpath("//ul[@class='nav-bar__breadcrumb']//li"),	
	//detail
	bySitecoreEyebrowDetailPg = By.xpath("(//input[@class='scContentControl'])[1]"),
	bySitecoreTitleDetailPg =  By.xpath("(//input[@class='scContentControl'])[2]"),
	bySitecoreShortDescriptionDetailPg = By.xpath("(//input[@class='scContentControl'])[3]"),
	bySitecoreDetailDescriptionDetailPg = By.xpath("//a[text()='Show editor']"), 
	bySitecorePrimaryCtaDetailPg = By.xpath("(//a[text()='Insert external link'])[1]"),
	bySitecoreSecondaryCtaDetailPg = By.xpath("(//a[text()='Insert external link'])[2]"),
	bySitecoreNewsDateDetailPg = By.xpath("(//input[@class='scComboboxEdit'])[1]"),
	bySitecorePublicationDateDetailPg = By.xpath("(//input[@class='scComboboxEdit'])[3]"),
	bySitecoreBreadcrumbTitleDetailPg = By.xpath("(//input[@class='scContentControl'])[7]"),
	bySitecorePageTitleDetailPg =  By.xpath("(//input[@class='scContentControl'])[12]"),
	bySitecoreImageBrowseDAM = By.xpath("(//a[text()='Browse Sitecore DAM'])[1]"),
	bySitecoreDamImageLink = By.xpath("(//input[@class='scContentControlImage'])[1]"),
	bySitecoreInsertExternalLink = By.xpath("(//a[text()='Insert external link'])[3]"),
	bySitecoreVideoCheckBox = By.xpath("(//input[@class='scContentControlCheckbox'])[2]"),
	bySitecoreAlreadySelectedFilterTag = By.xpath("//select[contains(@class,'scContentControlMultilistBox scFlexContentWithoutFlexie')]//option"),
	bySitecoreInsertTagFilter = By.xpath("(//div[@class='scContentControlNavigation']//img[contains(@src,'right')])[1]"),
	bySitecoreDeleteTagFilter = By.xpath("(//div[@class='scContentControlNavigation']//img[contains(@src,'left')])[1]"),
	bySitecoreShowInNewsListing = By.xpath("(//div[@class='scCheckBox'])[1]"),
	bySitecoreShowInNewsListingChecked= By.xpath("(//td[@class='scEditorFieldMarkerInputCell'])[9]//input[@checked='Checked']"),
	//verify
	byVerifyTitleDetailCard =  By.xpath("//div[@class='news-listing-card__text news-listing-card__text--title']"),
	byVerifyShortDescriptionDetailCard = By.xpath("(//input[@class='scContentControl'])[3]"),
	byVerifyNewsDateDetailCard = By.xpath("//div[@class='news-listing-card__text news-listing-card__date']"),
	byVerifyPlay = By.xpath("(//div[@class='play-icon'])[1]"),
	byVerifyVideoPlay = By.xpath("(//button[@title='Play (k)'])[1]"),
	byVerifyVideoPause = By.xpath("(//button[@title='Pause (k)'])[1]"),
	byVerifyCurrentTime = By.xpath("(//span[@class='ytp-time-current'])[1]"),
	byVerifyIframeVideo=By.xpath("(//iframe[contains(@id,'widget')])[1]"),
//	byVerifySelectedFilterDropdown=By.xpath("//div[@data-is-filter-dropdown-switch='line-dropdown']"),
	byVerifyChooseFilter=By.xpath("(//div[@class='filter-dropdown__option'])[2]"),
	byVerifyChooseFilter2=By.xpath("(//div[@class='filter-dropdown__option'])[3]"),
	byVerifyResetNewsFilter = By.xpath("//span[text()='cnhi-news-reset-filters']"),
	byVerifyEyebrowDetailPage = By.xpath("//div[@class='news-detail__eyebrow']"),
	byVerifyDetailDescriptionDetailPage = By.xpath("//div[@class='news-detail__description rich-text']"),
	byVerifyPrimaryCTADetailPage = By.xpath("//a[text()='Primary CTA description']"),
	byVerifySecondaryCTADetailPage = By.xpath("//a[text()='Secondary CTA description']"),
	byVerifyNewsDateDetailPage = By.xpath("//div[@class='news-detail__date']"),
	byVerifyBreadcrumbTitleDetailPage = By.xpath("//li[@class='nav-bar__item nav-bar__item--last nav-bar__item-text--undefined']"),
	byVerifyLatestNewsDateDetailPage = By.xpath("//div[@class='latest-news-card__content--date']"),
	byVerifyCategoryNewsDetailPage = By.xpath("//span[@class='news-detail__categories-tag--name']");
		
	//Local
	//detail pg
	List<String> images = new ArrayList<String>(List.of("no image1","no image2","no image3","no image4","no image5","no image6","no image7"));
	List<String> videos = new ArrayList<String>(List.of("no video1","no video2","no video3","no video4","no video5","no video6","no video7"));
	ArrayList<Date> datesListSitecore;
	List<String>sitecoreFilterOptionTexts = new ArrayList<String>(List.of("no filter1","no filter2","no filter3","no filter4","no filter5","no filter6"));
	String
	sitecoreEyeBrowDetailPg = Constants.SITECORE_DEFAULT_EYEBROW,
	sitecoreTitleDetailPg = Constants.SITECORE_DEFAULT_TITLE,
	sitecoreShortDescriptionDetailPg = Constants.SITECORE_DEFAULT_SHORTDESCRIPTION,
	sitecoreDetailDescriptionDetailPg = Constants.SITECORE_DEFAULT_DETAILDESCRIPTION,
	sitecorePrimaryCtaUrlDetailPg = Constants.SITECORE_DEFAULT_PRIMARYCTA_URL,
	sitecoreSecondaryCtaUrlDetailPg = Constants.SITECORE_DEFAULT_SECONDARYCTA_URL,
	sitecoreNewsDateDetailPg = Constants.SITECORE_DEFAULT_DATE,
	sitecorePublicationDateDetailPg = Constants.SITECORE_DEFAULT_DATE,
	sitecoreBreadcrumbTitleDetailPg = Constants.SITECORE_DEFAULT_BREADCRUMB_TITLE,
	sitecorePageTitleDetailPg = Constants.SITECORE_DEFAULT_PAGE_TITLE,
	sitecoreMediaType="image",
	image="",
	video="",
	sitecoreFilterOptionText = " ",
	selectedFilter="sitecoreNewsFilterIndustry",
	frontEndUrl = "https://qa.casece.com/en/trainingsite/"+sitecoreNewsMainPage,
	verifyTitlePrefix = "//div[text()='",
	verifyTitleSuffix = "']",
	verifyShortDescriptionPrefix = "//div[text()='",
	verifyShortDescriptionSuffix = "']",
	damVerifyImagePrefix = "//img[contains(@src,'",
	damVerifyImageSuffix = "')]",
	sitecoreFilterTagSample="((//div[@class='scScrollbox scContentControlTree'])[1]//span[@class='scContentTreeNodeTitle'])",
	verifyReadMoreButtonMainPagePrefix = "//a[text()='cnhi-readMore' and contains(@href,'",
	verifyReadMoreButtonMainPageSuffix = "')]",
	verifyPrimaryCTATitleDetailPg = "",
	verifySecondaryCTATitleDetailPg = "";
	int 
	detailPageNo=1,
	randomFilterNo=1,
	frontEndTabNo=-1,
	totalPageNos=6,
	intSitecoreNewsFilters= Integer.parseInt(sitecoreNewsFilters);
	By 
	byVerifySelectedFilter = byVerifyNewsFilterIndustry,
	byVerifySelectedFilterDropdown = byVerifyNewsFilterIndustryDropdown,
	bySitecoreSelectedFilter = bySitecoreNewsFilterIndustry,
	bySitecoreOpenFilterTagNode,
	bySitecoreSelectFilterTag,
	bySitecoreNewsFolder =By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreNewsFolder+"']"),
	bySitecoreNewsMainPageAutomation,
	bySitecoreNewsDetailPageAutomation,
	bySitecoreNewsDetailPageAutomation1,
	bySitecoreNewsDetailPageAutomation2,
	bySitecoreNewsDetailPageAutomation3,
	bySitecoreNewsDetailPageAutomation4,
	bySitecoreNewsDetailPageAutomation5,
	bySitecoreNewsDetailPageAutomation6,
	bySitecoreNewsDetailPageAutomation7;

	public NewsService(WebDriver driver) throws Exception{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void initializeLocalVariables()throws Exception{	
		intSitecoreNewsFilters= Integer.parseInt(sitecoreNewsFilters);
		System.out.println("sitecoreNewsFiltersAt initial level "+intSitecoreNewsFilters);
		frontEndTabNo=-1;
		frontEndUrl = getFrontEndUrlPrefix()+sitecoreNewsMainPage;
		fillVariablesByBrand();
		datesListSitecore = new ArrayList<Date>();
		totalPageNos =6;
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			totalPageNos= 4;
		}
		bySitecoreNewsFolder =By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreNewsFolder+"']");
		bySitecoreNewsMainPageAutomation =By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreNewsMainPage+"']");
		bySitecoreNewsDetailPageAutomation = By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreNewsDetailPage+"1']");
		bySitecoreNewsDetailPageAutomation1 =By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreNewsDetailPage+"1']");
		bySitecoreNewsDetailPageAutomation2 =By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreNewsDetailPage+"2']");
		bySitecoreNewsDetailPageAutomation3 =By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreNewsDetailPage+"3']");
		bySitecoreNewsDetailPageAutomation4 =By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreNewsDetailPage+"4']");
		bySitecoreNewsDetailPageAutomation5 =By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreNewsDetailPage+"5']");
		bySitecoreNewsDetailPageAutomation6 =By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreNewsDetailPage+"6']");
		bySitecoreNewsDetailPageAutomation7 =By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreNewsDetailPage+"7']");
	}
	public ResponseFromPage createNewsMainPage() throws Exception{
		refreshLog();
		responseFromPage =  reachAutomationSite();
		log();
		if(!responseFromPage.isTrue()) return responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage =  openAnyNode(Constants.SITECORE_AUTOMATION_AGRICULTURE_NODE);
		}
		else {
			responseFromPage =  openAnyNode(Constants.SITECORE_AUTOMATION_HOME_NODE);
		}
		log();
		if(!responseFromPage.isTrue()) return responseFromPage;
//		responseFromPage =  createNewsFolder();
//		if(!responseFromPage.isTrue()) return responseFromPage;
//		responseFromPage = isRelativeNode(sitecoreNewsFolder);
//		if(!responseFromPage.isTrue()) {
//			responseFromPage=insertNewsMainPage();
//		}
//		else {
//			responseFromPage = openAnyNode(sitecoreNewsFolder);
//			if(!responseFromPage.isTrue()) return responseFromPage;
			if(isVisible(bySitecoreNewsMainPageAutomation)!=null) {
				responseFromPage = 	approveIfNotApproved(sitecoreNewsMainPage,bySitecoreNewsMainPageAutomation);
				log();
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage = new ResponseFromPage(true,"News Main Page already exists");
			}
			else {
				responseFromPage=insertNewsMainPage();
			}
//		}
		log();
		responseFromPage = insertDataInMainPage();
		return responseFromPage;
	}
	private ResponseFromPage insertDataInMainPage() throws Exception {
		//refreshLog();
		responseFromPage = LockAndEdit(sitecoreNewsMainPage,bySitecoreNewsMainPageAutomation);
		log();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage =  editDetailsNewsMainPage();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = saveAndApprove("News Main Page");
		log();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage =  new ResponseFromPage(true,"data is succesfully edited in the main page");
		log();
		return responseFromPage ;
	}
	private ResponseFromPage editDetailsNewsMainPage() throws Exception{
		//refreshLog();
		// Breadcrumb title
		responseFromPage = enterDetails(sitecoreBreadcrumbTitleMainPg, "Breadcrumb title", bySitecoreBreadcrumbTitleMainPg);
		log();
		if (!responseFromPage.isTrue())return responseFromPage;
		// Title
		responseFromPage = enterDetails(sitecorePageTitleMainPg, "Title", bySitecorePageTitleMainPg);
		log();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = new ResponseFromPage(true,"details are entered successfully for news main page");
		log();
		return responseFromPage;
	}	
	public ResponseFromPage hideFilter() throws Exception{
		refreshLog();
		responseFromPage =  navigateToBackEnd();
		log();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =  reachTagSettings();
		log();
		if(!responseFromPage.isTrue()) return responseFromPage;
		randomFilterNo=getRandomNo(intSitecoreNewsFilters);
		System.out.println("selected random filter no is "+randomFilterNo);
		getRandomFilter(randomFilterNo);
		responseFromPage = clickButton(selectedFilter,bySitecoreSelectedFilter);
		log();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		if(isLockAndEditVisible()) {
			System.out.println("lock and edit is visible");
			responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,Constants.BY_SITECORE_LOCK_AND_EDIT);
			log();
			if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		if(isVisible(bySitecoreHideCategoryChecked)!=null) {
			responseFromPage = publishItem(selectedFilter,bySitecoreSelectedFilter);
			log();
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage = checkInIfNotCheckedIn(selectedFilter,bySitecoreSelectedFilter);
			log();
			if(!responseFromPage.isTrue()) return responseFromPage;	
			responseFromPage = new ResponseFromPage(true,selectedFilter+" filter is hidden already");
			log();
			return responseFromPage;
		}
		else {
			responseFromPage = clickButton(selectedFilter+" filter hide category",bySitecoreHideCategory);
			log();
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage = save(selectedFilter);
			log();
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage = publishItem(selectedFilter,bySitecoreSelectedFilter);
			log();
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage = checkInIfNotCheckedIn(selectedFilter,bySitecoreSelectedFilter);
			log();
			if(!responseFromPage.isTrue()) return responseFromPage;	
			responseFromPage = new ResponseFromPage(true,selectedFilter+" filter is hidden successfully");
			log();
			return responseFromPage;
		}
	}
	
	public ResponseFromPage unhideAllFilters() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage =  navigateToBackEnd();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =  reachTagSettings();
		if(!responseFromPage.isTrue()) return responseFromPage;
		String message="";
		System.out.println("sitecore news filters are "+intSitecoreNewsFilters);
		for(int i=1;i<=intSitecoreNewsFilters;i++) {	
		getRandomFilter(i);
		responseFromPage = LockAndEdit(selectedFilter,bySitecoreSelectedFilter);
		if(!responseFromPage.isTrue()) break;
		Thread.sleep(1000);
		if(isVisible(bySitecoreHideCategoryChecked)!=null) {
			responseFromPage = clickButton(selectedFilter+" filter hide category",bySitecoreHideCategory);
			if(!responseFromPage.isTrue()) break;
			Thread.sleep(2000);
			responseFromPage = save(selectedFilter);
			if(!responseFromPage.isTrue()) break;
		}
		responseFromPage = publishItem(selectedFilter,bySitecoreSelectedFilter);
		if(!responseFromPage.isTrue()) break;
		responseFromPage = checkIn(selectedFilter);
		if(!responseFromPage.isTrue()) break;
		message = message+"<br />"+selectedFilter+" filter is unhidden successfully"+"<br />";
		responseFromPage = new ResponseFromPage(true,message);
		}
		return responseFromPage;
	}
	public ResponseFromPage createNewsDetailPages() throws Exception{
		ResponseFromPage responseFromPage= new ResponseFromPage(false,"cannot create any detail page");
		responseFromPage =  navigateToBackEnd();
		if(!responseFromPage.isTrue()) return responseFromPage;
		totalPageNos =6;
		String message="";
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			totalPageNos=4;
		}
		for(int i=1;i<=totalPageNos;i++) {
			detailPageNo = i;
			System.out.println("detailPageNo is "+i);
			responseFromPage=createNewsDetailPage(i==1);
			if(!responseFromPage.isTrue()) break;
			message = message+"<br />"+responseFromPage.getMessage()+"<br />";
			responseFromPage = new ResponseFromPage(true,message);
			getDetailsofDetailPage();
			responseFromPage=insertDataInDetailPage();			
			if(!responseFromPage.isTrue()) break;
			if(sitecoreMediaType.equals("image")) {
				images.set(i-1, image);
			}
			if(sitecoreMediaType.equals("video")) {
				videos.set(i-1, video);
			}
			sitecoreFilterOptionTexts.set(i-1,sitecoreFilterOptionText);
			message = message+"<br />"+responseFromPage.getMessage()+"<br />";
			responseFromPage = new ResponseFromPage(true,message);
			Thread.sleep(3000);
//			responseFromPage = saveAndApprove("News Detail Page "+detailPageNo);
//			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		return responseFromPage;
	}
	public ResponseFromPage insertDataInDetailPage() throws Exception {
		ResponseFromPage responseFromPage;
		image = "no image";
		video = "no video";
		responseFromPage = LockAndEdit(sitecoreNewsDetailPage+detailPageNo,bySitecoreNewsDetailPageAutomation);
		if (!responseFromPage.isTrue())return responseFromPage;
		if(sitecoreMediaType.equals("image")) {
			responseFromPage = editImageDAM( bySitecoreImageBrowseDAM, bySitecoreDamImageLink,detailPageNo-1);
			if (!responseFromPage.isTrue())return responseFromPage;
			image = responseFromPage.getExtentMessage();
			Thread.sleep(1000);
			WebElement checkVideo = isClickable(bySitecoreVideoCheckBox);
			if(checkVideo==null) return new ResponseFromPage(false,"check video is not clickable");
			if(getAttribute(checkVideo,"checked")!=null) {
				System.out.println("i am here");
				click(checkVideo);
			}			
		}		
		if(sitecoreMediaType.equals("video")) {
			responseFromPage = editVideo(bySitecoreInsertExternalLink,sitecoreExternalLinkVideoUrl,bySitecoreVideoCheckBox);	
		if (!responseFromPage.isTrue())return responseFromPage;
		video = responseFromPage.getExtentMessage();
		}
		responseFromPage =  editDetailsNewsDetailPage();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = editfilterTagsDetailPage();
		if (!responseFromPage.isTrue())return responseFromPage;
		if(isVisible(bySitecoreShowInNewsListingChecked)==null) {
			responseFromPage = clickButton("Check Show in News Listing", bySitecoreShowInNewsListing);
			if (!responseFromPage.isTrue())return responseFromPage;
		}
		responseFromPage = saveAndApprove(sitecoreNewsDetailPage+detailPageNo);
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true,"data is succesfully edited in the detail page "+detailPageNo);
	}
	public ResponseFromPage editDetailsNewsDetailPage() throws Exception{
		ResponseFromPage responseFromPage;
		// Eyebrow
		responseFromPage = enterDetails(sitecoreEyeBrowDetailPg, "Eyebrow", bySitecoreEyebrowDetailPg);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Title
		responseFromPage = enterDetails(sitecoreTitleDetailPg, "Title", bySitecoreTitleDetailPg);
		if (!responseFromPage.isTrue())return responseFromPage;
		// ShortDescription
		responseFromPage = enterDetails(sitecoreShortDescriptionDetailPg, "Title", bySitecoreShortDescriptionDetailPg);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Detailed Description
		responseFromPage = editBodyText(sitecoreDetailDescriptionDetailPg,"body text for text module",bySitecoreDetailDescriptionDetailPg);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Primary CTA
		responseFromPage = editCTA(sitecorePrimaryCtaUrlDetailPg,"News Detail page "+detailPageNo,"Primary",bySitecorePrimaryCtaDetailPg);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Secondary CTA
		responseFromPage = editCTA(sitecoreSecondaryCtaUrlDetailPg,"News Detail page "+detailPageNo,"Secondary",bySitecoreSecondaryCtaDetailPg);
		if (!responseFromPage.isTrue())return responseFromPage;
		//News Date
		responseFromPage = enterDetails(sitecoreNewsDateDetailPg, "News Date", bySitecoreNewsDateDetailPg);
		if (!responseFromPage.isTrue())return responseFromPage;
		//add to list
		datesListSitecore.add(new SimpleDateFormat("MMMM dd, yyyy").parse(changeDateFormat(sitecoreNewsDateDetailPg)));
		//Publication Date
		responseFromPage = enterDetails(sitecorePublicationDateDetailPg, "Publication Date", bySitecorePublicationDateDetailPg);
		if (!responseFromPage.isTrue())return responseFromPage;		
		// Breadcrumb title
		responseFromPage = enterDetails(sitecoreBreadcrumbTitleDetailPg, " Breadcrumb Title", bySitecoreBreadcrumbTitleDetailPg);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Title
		responseFromPage = enterDetails(sitecorePageTitleDetailPg, "Title", bySitecorePageTitleDetailPg);
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true,"details are entered successfully for news main page");
	}
	public ResponseFromPage editfilterTagsDetailPage() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = deleteExistingfilterTagsDetailPage();
		if (!responseFromPage.isTrue())return responseFromPage;
		if(!getByLocatorsOfFilterTags()) {
			return new ResponseFromPage(true,"tag is not applied ");	
		}	
		responseFromPage = closeAnyNestedNode(By.xpath(sitecoreFilterTagSample+"[1]"),"filterTagSettingsNode");
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(500);
		responseFromPage = openAnyNestedNode(By.xpath(sitecoreFilterTagSample+"[1]"),"filterTagSettingsNode");
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(500);
		responseFromPage = openAnyNestedNode(bySitecoreOpenFilterTagNode,"filterTagNode");
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(500);
		WebElement selectTagFilterElement = isVisible(bySitecoreSelectFilterTag);
		sitecoreFilterOptionText = getText(selectTagFilterElement);
		responseFromPage = clickButton("selectFilterTag",selectTagFilterElement);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(500);
		responseFromPage = clickButton("insert filterTag",bySitecoreInsertTagFilter);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(500);
		return new ResponseFromPage(true,"tag is selected successfully");
	}
	public ResponseFromPage deleteExistingfilterTagsDetailPage() throws Exception{
		ResponseFromPage responseFromPage;
		while(true) {
			WebElement element = isVisible(bySitecoreAlreadySelectedFilterTag);
			if(element==null) {
			break;
			}
			responseFromPage = clickButton("delete tagFilter", bySitecoreDeleteTagFilter);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(500);
		}
		return new ResponseFromPage(true,"all the existing tag filters are deleted");
	}
	private boolean getByLocatorsOfFilterTags() {
		boolean isTrue= false;
		switch(detailPageNo) {
		case 1:
			bySitecoreOpenFilterTagNode = By.xpath(sitecoreFilterTagSample+"[2]");
			bySitecoreSelectFilterTag = By.xpath(sitecoreFilterTagSample+"[3]");
			isTrue= true;
			break;
		case 2:
			bySitecoreOpenFilterTagNode = By.xpath(sitecoreFilterTagSample+"[2]");
			bySitecoreSelectFilterTag = By.xpath(sitecoreFilterTagSample+"[4]");
			isTrue= true;
			break;
		case 3:
			if(sitecoreTagsPerFilter.equals("3")) {
				bySitecoreOpenFilterTagNode = By.xpath(sitecoreFilterTagSample+"[2]");
				bySitecoreSelectFilterTag = By.xpath(sitecoreFilterTagSample+"[5]");
				isTrue= true;
				break;
			}
			bySitecoreOpenFilterTagNode = By.xpath(sitecoreFilterTagSample+"[3]");
			bySitecoreSelectFilterTag = By.xpath(sitecoreFilterTagSample+"[4]");
			isTrue= true;
			break;
		case 4:
			if(sitecoreTagsPerFilter.equals("3")) {
				bySitecoreOpenFilterTagNode = By.xpath(sitecoreFilterTagSample+"[3]");
				bySitecoreSelectFilterTag = By.xpath(sitecoreFilterTagSample+"[4]");
				isTrue= true;
				break;
			}
			bySitecoreOpenFilterTagNode = By.xpath(sitecoreFilterTagSample+"[3]");
			bySitecoreSelectFilterTag = By.xpath(sitecoreFilterTagSample+"[5]");
			isTrue= true;
			break;
		case 5:
			if(sitecoreTagsPerFilter.equals("3")) {
				bySitecoreOpenFilterTagNode = By.xpath(sitecoreFilterTagSample+"[3]");
				bySitecoreSelectFilterTag = By.xpath(sitecoreFilterTagSample+"[5]");
				isTrue= true;
				break;
			}
			bySitecoreOpenFilterTagNode = By.xpath(sitecoreFilterTagSample+"[4]");
			bySitecoreSelectFilterTag = By.xpath(sitecoreFilterTagSample+"[5]");
			isTrue= true;
			break;
		case 6:
			if(sitecoreTagsPerFilter.equals("3")) {
				bySitecoreOpenFilterTagNode = By.xpath(sitecoreFilterTagSample+"[3]");
				bySitecoreSelectFilterTag = By.xpath(sitecoreFilterTagSample+"[6]");
				isTrue= true;
				break;
			}
			bySitecoreOpenFilterTagNode = By.xpath(sitecoreFilterTagSample+"[4]");
			bySitecoreSelectFilterTag = By.xpath(sitecoreFilterTagSample+"[6]");
			isTrue= true;
			break;
		}
		return isTrue;
	}
//	private ResponseFromPage createNewsFolder() throws Exception {
//		ResponseFromPage responseFromPage;
//		WebElement newsFolder = isVisible(bySitecoreNewsFolder);
//		if(newsFolder!=null) {
//			responseFromPage = 	approveIfNotApproved(sitecoreNewsFolder,bySitecoreNewsFolder);
//			if(!responseFromPage.isTrue()) return responseFromPage;
//			return new ResponseFromPage(true,"News folder already exists");
//			}		
//		WebElement elementHome = isClickable(Constants.BY_SITECORE_HOME_NODE);
//		if(elementHome!=null) {
//			contextClick(elementHome);
//		}
//		else {
//			return new ResponseFromPage(false,"cannot click home button");
//		}
//		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
//		if(!responseFromPage.isTrue()) return responseFromPage;
//		Thread.sleep(1000);
//		responseFromPage = clickButton("Page Folder",Constants.BY_SITECORE_PAGEFOLDER);
//		if(!responseFromPage.isTrue()) return responseFromPage;
//		responseFromPage = enterNameForNewItem(sitecoreNewsFolder,"news folder");
//		if(!responseFromPage.isTrue()) return responseFromPage;
//		responseFromPage = saveAndApprove("News folder");
//		if(!responseFromPage.isTrue()) return responseFromPage;
//		return new ResponseFromPage(true,"News folder created successfully");
//	}
	private ResponseFromPage insertNewsMainPage() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement elementNews=null;
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)){
			elementNews = isClickable(Constants.BY_SITECORE_AGRICULTURE_NODE);
		}
		else {
			elementNews = isClickable(Constants.BY_SITECORE_HOME_NODE);
		}	
		if(elementNews!=null) {
			contextClick(elementNews);
		}
		else {
			return new ResponseFromPage(false,"cannot click home/agriculture button");
		}
		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("News Main Page",bySitecoreNewsMainPage);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = enterNameForNewItem(sitecoreNewsMainPage,"News Main Page");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = save("News Main Page");
		if(!responseFromPage.isTrue()) return responseFromPage;
//		responseFromPage = openAnyNode(sitecoreNewsFolder);
//		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"News Main Page is created successfully");
		
	}
	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		if(frontEndTabNo==-1) {
			responseFromPage = navigateToAppsInNewTab(frontEndUrl);
			if(!responseFromPage.isTrue()) return responseFromPage;
			frontEndTabNo = getNoOfWindows()-1;
		}
		else {
			try {
				switchToWindow(frontEndTabNo);
				responseFromPage = navigateToApps(frontEndUrl);
				if(!responseFromPage.isTrue()) return responseFromPage;
			} catch (Exception e) {
				responseFromPage= new ResponseFromPage(false,"cannot switch to content editor frontend" + e.getMessage());
			}
		}		
		return responseFromPage;
	}
	public ResponseFromPage navigateToBackEnd() throws Exception{
		ResponseFromPage responseFromPage = new ResponseFromPage(true,"successfully switched to content editor backend");
		try {
			switchToWindow(Constants.SITECORE_WINDOW_FOR_BACKEND);
		} catch (Exception e) {
			responseFromPage= new ResponseFromPage(false,"cannot switch to content editor backend" + e.getMessage());
		}
		return responseFromPage;
	}
	public ResponseFromPage verifyHideFilter() throws Exception {
		ResponseFromPage responseFromPage ;
		responseFromPage = navigateToFrontEnd();
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement element = isVisible(byVerifySelectedFilter);
		if(element==null) {
			responseFromPage = new ResponseFromPage(true,selectedFilter+" is hidden in the frontend");
		}
		else {
			responseFromPage = new ResponseFromPage(false,selectedFilter+" is not hidden in the frontend");
		}
		return responseFromPage;	
	}
	public ResponseFromPage verifyUnhideAllFilters() throws Exception {
		ResponseFromPage responseFromPage ;
		responseFromPage = navigateToFrontEnd();
		if(!responseFromPage.isTrue()) return responseFromPage;
		String message =" ";
		for(int i=1;i<=intSitecoreNewsFilters;i++) {	
			getRandomFilter(i);
			responseFromPage = isElementVisible(selectedFilter, byVerifySelectedFilter);
			if(!responseFromPage.isTrue()) break;
			Thread.sleep(1000);
			message = message+"<br />"+selectedFilter+" filter is visible"+"<br />";
			responseFromPage = new ResponseFromPage(true,message);
		}
		return responseFromPage;	
	}
	public ResponseFromPage verifyDetailsOfNewsMainPage() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToFrontEnd();
		if (!responseFromPage.isTrue())return responseFromPage;	
		Thread.sleep(5000);
		// Breadcrumb 
		responseFromPage = verifyDetail(sitecoreBreadcrumbTitleMainPg,"breadcrumb",byVerifyBreadcrumbTitleMainPg);
		if (!responseFromPage.isTrue())return responseFromPage;	
		Thread.sleep(2000);
		//page title
		//waits until the page loads
		verifyPageTitle(sitecorePageTitleMainPg);
		responseFromPage = verifyPartOfTitle(sitecorePageTitleMainPg);
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true,"details are verified successfully in frontend for news Main page");	
	}
	public ResponseFromPage verifyDateOrderOfNewsDetailCards() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToFrontEnd();
		if (!responseFromPage.isTrue())return responseFromPage;	
		Thread.sleep(5000);
		refresh();
		Thread.sleep(5000);
		scrollDown();
		Date date = null;
		Collections.sort(datesListSitecore, Collections.reverseOrder());
		List<WebElement> dateListVerify = arePresent(byVerifyNewsDateDetailCard);
		for(int i=0;i<dateListVerify.size();i++) {
			System.out.println(getText(dateListVerify.get(i)));
		}
		for(int i=0;i<dateListVerify.size();i++) {
			date = new SimpleDateFormat("MMMM dd, yyyy").parse(getText(dateListVerify.get(i)));
			System.err.println(date);
			System.err.println(datesListSitecore.get(i));
			if(date.equals(datesListSitecore.get(i))) {
				System.out.println("passed"+i);
			}
			else {
				return new ResponseFromPage(false,"dates are not in order "+date+" is out of order");
			}
		}
		return new ResponseFromPage(true," dates are arranged in descending order according to the content editor inputs");
	}
	
	public ResponseFromPage verifyDetailsOfNewsDetailCard() throws Exception {
		ResponseFromPage responseFromPage;
		//By byReadMoreButtonRandom;
		responseFromPage = navigateToFrontEnd();
		if (!responseFromPage.isTrue())return responseFromPage;	
		Thread.sleep(2000);
		// Click random detail card
		detailPageNo = getRandomNo(totalPageNos);
		getDetailsofDetailPage();
		
		// Title
		responseFromPage = verifyDetail(sitecoreTitleDetailPg, "Detail News cardTitle", By.xpath(verifyTitlePrefix+sitecoreTitleDetailPg+verifyTitleSuffix));
		if (!responseFromPage.isTrue())return responseFromPage;
		// Short description 
		Thread.sleep(2000);
		responseFromPage = verifyDetail(sitecoreShortDescriptionDetailPg,"Detail News card Short description", By.xpath(verifyShortDescriptionPrefix+sitecoreShortDescriptionDetailPg+verifyShortDescriptionSuffix));
		if (!responseFromPage.isTrue())return responseFromPage;	
		return new ResponseFromPage(true,"details: Title and ShortDescription are verified successfully for randomly selected detail card "+detailPageNo +"in main news main page");
	}
	public ResponseFromPage verifyImageOfNewsDetailCardInNewsMainPage() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToFrontEnd();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		for(int i=1;i<=totalPageNos;i++) {
			detailPageNo = i;
			getDetailsofDetailPage();
			if(sitecoreMediaType.equals("image")) {
				return  verifyImage();
			}			
		}
		return new ResponseFromPage(true,"none of the news detail pages has selected image as their media"
										+ " so, image validation for news detail card in news main page "
										+ "is not applicble");

	}
	private ResponseFromPage verifyImage() throws Exception{
		ResponseFromPage responseFromPage;
		By byImage = By.xpath(damVerifyImagePrefix+images.get(detailPageNo-1)+damVerifyImageSuffix);
		Thread.sleep(5000);
		WebElement imageFrontend = isPresent(byImage);
		if (imageFrontend != null) {
			moveToElement(imageFrontend);
			responseFromPage = verifyImageIsBroken(byImage);
			if (!responseFromPage.isTrue())return new ResponseFromPage(false,"image of random news detail card/image "+ detailPageNo+" in front end matches backend but image is broken");	
			responseFromPage = new ResponseFromPage(true,"image of random news detail card/page "+ detailPageNo+" in frontend matches backend and the image is not broken");
		}
		else {
			return new ResponseFromPage(false,"image of random News detail card/page "+ detailPageNo+" in frontend is not matching backend");	
		}			
		return responseFromPage;
	}
	public ResponseFromPage verifyVideoOfNewsDetailCardInNewsMainPage() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToFrontEnd();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		for(int i=1;i<=totalPageNos;i++) {
			detailPageNo = i;
			getDetailsofDetailPage();
			if(sitecoreMediaType.equals("video")) {
				return  verifyVideo(byVerifyPlay,byVerifyIframeVideo,byVerifyCurrentTime);
			}			
		}
		return new ResponseFromPage(true,"none of the news detail pages has selected video as their media"
										+ " so, video validation for news detail card in news main page "
										+ "is not applicble");
	}

	public ResponseFromPage verifyVideo(By byPlay, By byIframe,By byVerifyCurrentTime)throws Exception {
//		if(sitecoreImageVideoConfiguration.equals("image"))
//			return new ResponseFromPage(true,"video verification is not applicable ");
//		driver.get("https://qa103.casece.com/en/trainingsite/newsmainpageautomationv1");
		refresh();
		ResponseFromPage responseFromPage;
		String currentTimeBefore="0:00";
		String currentTimeAfter;
		double difference;
		Thread.sleep(3000);
		WebElement iFrame;
		WebElement elementPlay = isPresent(byPlay);
		if(elementPlay==null) {
			return new ResponseFromPage(false,"play button is not found");
		}
		scrollToElement(elementPlay);
		Thread.sleep(1000);
		responseFromPage = clickButton("Video Play",byPlay);
		if (!responseFromPage.isTrue())return responseFromPage;
		int action;
		action= 0;
		while(true) {
			 iFrame = isPresent(byIframe,5);		
			if(iFrame==null&&action==0) {
				scrollDown();
			}
			if(iFrame==null&&action==1) {
				scrollUp();
				scrollUp();
			}
			if(iFrame!=null) {
				moveToElement(iFrame);
				break;
			}
			if(action>1) {
				responseFromPage = new ResponseFromPage(false,"cannot see the video is playing");
				break;
			}		
			action++;
		}
		if (!responseFromPage.isTrue())return responseFromPage;
		System.out.println("video is getting played");
		responseFromPage = getCurrentTime(byVerifyCurrentTime,byIframe);
		if (!responseFromPage.isTrue())return responseFromPage;
		currentTimeBefore = responseFromPage.getMessage();
//		Thread.sleep(300);
		scrollBottom();
		Thread.sleep(5000);
		System.out.println("current time before "+currentTimeBefore);	
		action= 0;
		while(true) {
			 iFrame = isPresent(byIframe,5);		
			if(iFrame==null&&action==0) {
				scrollUp();
			}
			if(iFrame==null&&action==1) {
				scrollUp();
			}
			if(iFrame!=null) {
				moveToElement(iFrame);
				break;
			}
			if(action>1) {
				responseFromPage = new ResponseFromPage(false,"cannot see the video is playing");
				break;
			}		
			action++;
		}
		if (!responseFromPage.isTrue())return responseFromPage;
		System.out.println("video is getting played");
//		responseFromPage = clickButton("Video Player",iFrame);
//		if (!responseFromPage.isTrue())return responseFromPage;	
		responseFromPage = getCurrentTime(byVerifyCurrentTime,byIframe);
		if (!responseFromPage.isTrue())return responseFromPage;
		currentTimeAfter = responseFromPage.getMessage();
		System.out.println("current time after: "+currentTimeAfter);
		difference = getTimeDifference(currentTimeBefore, currentTimeAfter);
		System.out.println("difference is "+difference);
		if(difference>4) return new ResponseFromPage(false,"video dint pause when navigated down");
		Thread.sleep(1000);
		return new ResponseFromPage(true,"video is verified successfully in frontend");
	}
	private ResponseFromPage getCurrentTime(By byCurrentTime,By byIframe) throws Exception{
		WebElement element;
		String currentTime;
		boolean isSwitchFrame;
		isSwitchFrame=switchToFrameBy(byIframe);
		if(!isSwitchFrame) return new ResponseFromPage(false,"verifying the video in news module of "+getBrandName()+" failed: cannot switch to parent iframe");
		element = isPresent(byCurrentTime);
		if(element!=null) {
			currentTime=getText(element);
			System.out.println("current time is  "+currentTime);
			isSwitchFrame=returnToDefaultContent();
			if(!isSwitchFrame) return new ResponseFromPage(false,"verifying the video in news module of "+getBrandName()+" failed: cannot switch to default content");
			return new ResponseFromPage(true,currentTime);
		}
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"verifying the video in news module of "+getBrandName()+" failed: cannot switch to default content");
		return new ResponseFromPage(false,"current time cannot be extracted");
	}
	private double getTimeDifference(String beforeTime, String afterTime) throws Exception{
		 DateFormat formatter = new SimpleDateFormat("mm:ss");
		 Date dateBefore = (Date)formatter.parse(beforeTime);
		 Date dateAfter = (Date)formatter.parse(afterTime);
		 double difference = (double)(dateAfter.getTime()-dateBefore.getTime())/1000.0;
		 return difference;
		  
	}
	// verify random filter in front end
	public ResponseFromPage verifyRandomFilterInFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		randomFilterNo=getRandomNo(intSitecoreNewsFilters);
		getRandomFilter(randomFilterNo);
		responseFromPage = navigateToFrontEnd();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = clickByJs("filter dropdown",byVerifySelectedFilterDropdown);
		int randomFilterOption = getRandomNo(2);
		By byRandomFilterOption = byVerifyChooseFilter;
		if(randomFilterOption==2)
			byRandomFilterOption = byVerifyChooseFilter2;
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement filterOptionElement = isVisible(byRandomFilterOption);
		String filterOptionText = getText(filterOptionElement);
		System.out.println(filterOptionText);
		responseFromPage = clickByJs("Choose filter",filterOptionElement);
		if(!responseFromPage.isTrue()) return responseFromPage;
		for(int i=0;i<sitecoreFilterOptionTexts.size();i++) {
			if(sitecoreFilterOptionTexts.get(i).equals(filterOptionText)) {
				 responseFromPage = verifyDetailsOfFilteredNewsDetailCard(i+1);
				 if(!responseFromPage.isTrue()) return responseFromPage;
				 break;
			}
		}
//		switch (randomFilterNo) {
//		case 1:	
//			if(sitecoreFilterOptionTexts.get(0).equals(filterOptionText)) {
//				 responseFromPage = verifyDetailsOfFilteredNewsDetailCard(1);
//				 if(!responseFromPage.isTrue()) return responseFromPage;
//			}
//			else {
//				 responseFromPage = verifyDetailsOfFilteredNewsDetailCard(2);
//				 if(!responseFromPage.isTrue()) return responseFromPage;				
//			}
//			 break;
//		case 2:	
//			if(sitecoreFilterOptionTexts.get(2).equals(filterOptionText)) {
//				 responseFromPage = verifyDetailsOfFilteredNewsDetailCard(3);
//				 if(!responseFromPage.isTrue()) return responseFromPage;
//			}
//			else {
//				 responseFromPage = verifyDetailsOfFilteredNewsDetailCard(4);
//				 if(!responseFromPage.isTrue()) return responseFromPage;				
//			}
//			 break;
//		case 3:	
//			if(sitecoreFilterOptionTexts.get(4).equals(filterOptionText)) {
//				 responseFromPage = verifyDetailsOfFilteredNewsDetailCard(5);
//				 if(!responseFromPage.isTrue()) return responseFromPage;
//			}
//			else {
//				 responseFromPage = verifyDetailsOfFilteredNewsDetailCard(6);
//				 if(!responseFromPage.isTrue()) return responseFromPage;				
//			}
//			 break;
//		}		
		return responseFromPage;
	}
	private ResponseFromPage verifyDetailsOfFilteredNewsDetailCard(int detail) throws Exception {
		ResponseFromPage responseFromPage;
//		responseFromPage = navigateToFrontEnd();
//		if (!responseFromPage.isTrue())return responseFromPage;	
		Thread.sleep(2000);
		detailPageNo = detail;
		getDetailsofDetailPage();
		// Title
		responseFromPage = verifyDetail(sitecoreTitleDetailPg, "Detail News cardTitle", By.xpath(verifyTitlePrefix+sitecoreTitleDetailPg+verifyTitleSuffix));
		if (!responseFromPage.isTrue())return responseFromPage;
			
		return new ResponseFromPage(true,"detail cards are verified successfully for randomly selected filter "+selectedFilter+" in main news main page");
	}
	public ResponseFromPage verifyResetFilters() throws Exception{
		refreshLog();
		Thread.sleep(5000);
		scrollTop();
		Thread.sleep(5000);
		responseFromPage = clickButton("Reset News fiters", byVerifyResetNewsFilter);
		log();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = verifyDetailsOfNewsDetailCard();
		log();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage =  new ResponseFromPage(true, "Reset News filters button is clicked and re verified the detail cards successfully");
		return responseFromPage;
	}
	public ResponseFromPage verifyDetailsInNewsDetailPage() throws Exception{
		refreshLog();
		responseFromPage = navigateToFrontEnd();
		log();
		if (!responseFromPage.isTrue())return responseFromPage;	
		Thread.sleep(2000);
		detailPageNo = getRandomNo(totalPageNos);
		getDetailsofDetailPage();
		By byRandomReadMoreButtton = By.xpath("//a[contains(@href,'"+sitecoreNewsDetailPage.toLowerCase()+detailPageNo+"')]");
		responseFromPage = clickButton("Random Read more detail card "+detailPageNo, byRandomReadMoreButtton);
		log();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		// Eyebrow 
		responseFromPage = verifyDetail(sitecoreEyeBrowDetailPg,"eyebrow",byVerifyEyebrowDetailPage);
		log();
		if (!responseFromPage.isTrue())return responseFromPage;	
		Thread.sleep(2000);
		//Detailed description
		responseFromPage = verifyDetail(sitecoreDetailDescriptionDetailPg, "Detail description", byVerifyDetailDescriptionDetailPage);
		log();
		if (!responseFromPage.isTrue())return responseFromPage;		
		// Primary CTA 
		Thread.sleep(2000);
		responseFromPage = verifyCTA(verifyPrimaryCTATitleDetailPg,"News Detail Page","Primary",byVerifyPrimaryCTADetailPage);
		log();
		if (!responseFromPage.isTrue())return responseFromPage;
		browseBack();
		// SecondaryCTA	
		Thread.sleep(2000);		
		responseFromPage = verifyCTA(verifySecondaryCTATitleDetailPg,"News Detail Page","Secondary",byVerifySecondaryCTADetailPage);
		log();
		if (!responseFromPage.isTrue())return responseFromPage;
		browseBack();
		// News Date 
		Thread.sleep(2000);
		responseFromPage = verifyDetail(changeDateFormat(sitecoreNewsDateDetailPg) ,"date",byVerifyNewsDateDetailPage);
		log();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		// Breadcrumb title
		responseFromPage = verifyDetail(sitecoreBreadcrumbTitleDetailPg,"breadcrumb title",byVerifyBreadcrumbTitleDetailPage);
		log();
		if (!responseFromPage.isTrue())return responseFromPage;
		//page title
		responseFromPage = verifyPartOfTitle(sitecorePageTitleDetailPg);
		log();
		if (!responseFromPage.isTrue())return responseFromPage;		
		responseFromPage =  new ResponseFromPage(true,"all the details are verified for selected "+detailPageNo+" page");
		return responseFromPage;
	}
	public ResponseFromPage verifyImageInNewsDetailPage() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToFrontEnd();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		for(int i=1;i<=totalPageNos;i++) {
			detailPageNo = i;
			getDetailsofDetailPage();
			if(sitecoreMediaType.equals("image")) {
				By byRandomReadMoreButtton = By.xpath("//a[contains(@href,'"+sitecoreNewsDetailPage.toLowerCase()+detailPageNo+"')]");
				responseFromPage = clickButton("Random Read more image detail card  "+detailPageNo, byRandomReadMoreButtton);
				if (!responseFromPage.isTrue())return responseFromPage;
				return  verifyImage();
			}			
		}
		return new ResponseFromPage(true,"none of the news detail pages has selected image as their media"
										+ " so, image validation for news detail card in news main page "
										+ "is not applicble");
	}
	public ResponseFromPage verifyVideoInNewsDetailPage() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToFrontEnd();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		for(int i=1;i<=totalPageNos;i++) {
			detailPageNo = i;
			getDetailsofDetailPage();
			if(sitecoreMediaType.equals("video")) {
				By byRandomReadMoreButtton = By.xpath("//a[contains(@href,'"+sitecoreNewsDetailPage.toLowerCase()+detailPageNo+"')]");
				responseFromPage = clickButton("Random Read more video detail card  "+detailPageNo, byRandomReadMoreButtton);
				if (!responseFromPage.isTrue())return responseFromPage;
				return  verifyVideo(byVerifyPlay,byVerifyIframeVideo,byVerifyCurrentTime);
			}			
		}
		return new ResponseFromPage(true,"none of the news detail pages has selected video as their media"
										+ " so, video validation for news detail card in news main page "
										+ "is not applicble");
	}
	public ResponseFromPage verifyBreadcrumbTitleInNewsDetailPage() throws Exception{
		refreshLog();
		responseFromPage = navigateToFrontEnd();
		log();
		if (!responseFromPage.isTrue())return responseFromPage;	
		Thread.sleep(2000);
		detailPageNo = getRandomNo(totalPageNos);
		getDetailsofDetailPage();
		By byRandomReadMoreButtton = By.xpath("//a[contains(@href,'"+sitecoreNewsDetailPage.toLowerCase()+detailPageNo+"')]");
		responseFromPage = clickButton("Random Read more detail card "+detailPageNo, byRandomReadMoreButtton);
		log();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		By byVerifyBreadcrumbButtonNewsDetaiPage = By.xpath("//a[text()='"+sitecoreBreadcrumbTitleMainPg+"']");
		responseFromPage = clickButton("breadcrumb title News detail page"+detailPageNo,byVerifyBreadcrumbButtonNewsDetaiPage);
		log();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		//page title
		responseFromPage = verifyPartOfTitle(sitecorePageTitleMainPg);
		log();
		if (!responseFromPage.isTrue())return responseFromPage;
		return responseFromPage;
	}
	public ResponseFromPage verifyLatestNewsListInNewsDetailPage() throws Exception{
		refreshLog();
		Date date;
		responseFromPage = navigateToFrontEnd();
		log();
		if (!responseFromPage.isTrue())return responseFromPage;	
		Thread.sleep(2000);
		detailPageNo = getRandomNo(totalPageNos);
		getDetailsofDetailPage();
		By byRandomReadMoreButtton = By.xpath("//a[contains(@href,'"+sitecoreNewsDetailPage.toLowerCase()+detailPageNo+"')]");
		responseFromPage = clickButton("Random Read more detail card "+detailPageNo, byRandomReadMoreButtton);
		log();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		List<Date>varDateList = new ArrayList<Date>();
		varDateList.addAll(datesListSitecore);
		varDateList.remove(new SimpleDateFormat("MMMM dd, yyyy").parse(changeDateFormat(sitecoreNewsDateDetailPg)));
		Collections.sort(varDateList, Collections.reverseOrder());
		List<WebElement> dateListVerify = areVisible(byVerifyLatestNewsDateDetailPage);
		for(int i=0;i<dateListVerify.size();i++) {
			date = new SimpleDateFormat("MMMM dd, yyyy").parse(getText(dateListVerify.get(i)));
			System.err.println(date);
			System.err.println(varDateList.get(i));
			if(date.equals(varDateList.get(i))) {
				System.out.println("passed"+i);
				
			}
			else {
				responseFromPage =  new ResponseFromPage(false,"latest news dates are not displayed "+date+" is out of order");
				log();
				return responseFromPage;
			}
		}
		responseFromPage =  new ResponseFromPage(true, "latest news dates are verified successfully");
		WebElement readMoreLatestNews = isVisible(byRandomReadMoreButtton);
		if(readMoreLatestNews==null) {
			responseFromPage =  new ResponseFromPage(true, "verified: whether the current detail page is not listed in latest news list");
		}
		else {
			responseFromPage =  new ResponseFromPage(false, "current detail page is  listed in latest news list");
		}
		return responseFromPage;
	}
	public ResponseFromPage  verifyCategoryFilter() throws Exception{
		refreshLog();
		String filterOptionText="no filter";
		responseFromPage = navigateToFrontEnd();
		log();
		if (!responseFromPage.isTrue())return responseFromPage;	
		Thread.sleep(2000);
		detailPageNo = getRandomNo(totalPageNos);
		getDetailsofDetailPage();
		By byRandomReadMoreButtton = By.xpath("//a[contains(@href,'"+sitecoreNewsDetailPage.toLowerCase()+detailPageNo+"')]");
		responseFromPage = clickButton("Random Read more detail card "+detailPageNo, byRandomReadMoreButtton);
		log();
		Thread.sleep(2000);
		if (!responseFromPage.isTrue())return responseFromPage;
		WebElement verifyCategoryNewsDetailPage = isVisible(byVerifyCategoryNewsDetailPage);
		if(verifyCategoryNewsDetailPage!=null) {
			filterOptionText = getText(verifyCategoryNewsDetailPage);
		}
		responseFromPage = clickButton("category button news detail page",verifyCategoryNewsDetailPage);
		log();
		if (!responseFromPage.isTrue())return responseFromPage;
		By byFilterApplied = By.xpath("//span[contains(text(),'"+filterOptionText+"')]");
		responseFromPage = isElementVisible(detailPageNo+" filter", byFilterApplied);
		log();
		if (!responseFromPage.isTrue())return responseFromPage;
		return responseFromPage;
	}
	//private methods
	private void getRandomFilter(Integer random) {
		switch(random) {
		case 3:
			selectedFilter = sitecoreNewsFilterIndustry;
			byVerifySelectedFilter = byVerifyNewsFilterIndustry;
			byVerifySelectedFilterDropdown = byVerifyNewsFilterIndustryDropdown; 
			bySitecoreSelectedFilter = bySitecoreNewsFilterIndustry;
			break;
		case 2:
			selectedFilter = sitecoreNewsFilterLine;
			byVerifySelectedFilter = byVerifyNewsFilterLine;
			byVerifySelectedFilterDropdown = byVerifyNewsFilterLineDropdown;
			bySitecoreSelectedFilter = bySitecoreNewsFilterLine;
			break;
		case 1:
			selectedFilter = sitecoreNewsFilterType;
			byVerifySelectedFilter = byVerifyNewsFilterType;
			byVerifySelectedFilterDropdown = byVerifyNewsFilterTypeDropdown;
			bySitecoreSelectedFilter = bySitecoreNewsFilterType;
			break;
		}	
	}
	private ResponseFromPage reachTagSettings() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage =  reachAutomationSite();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =  openAnyNode("Settings");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =  openAnyNode("Tag Settings");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Tag settings folder is opened successfully");
	}
	private ResponseFromPage createNewsDetailPage(boolean isNewsMainPageCreated)throws Exception{
		ResponseFromPage responseFromPage;
		By byNewsDetailPageNo = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX + 
										 sitecoreNewsDetailPage +
										 detailPageNo+
										 Constants.SITECORE_TREE_NODE_SUFFIX);
		if(isNewsMainPageCreated) {
			responseFromPage = createNewsMainPage();
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		responseFromPage = isRelativeNode(sitecoreNewsMainPage);
		if(!responseFromPage.isTrue()) {
			responseFromPage=insertNewsDetailPage();
		}
		else {
			responseFromPage = openAnyNode(sitecoreNewsMainPage);
			if(!responseFromPage.isTrue()) return responseFromPage;
			if(isVisible(byNewsDetailPageNo)!=null) {
				responseFromPage = 	approveIfNotApproved(sitecoreNewsDetailPage,byNewsDetailPageNo);
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage = new ResponseFromPage(true,"News Detail Page"+detailPageNo+" already exists");
			}
			else {
				responseFromPage=insertNewsDetailPage();
			}	
		}
		return responseFromPage;
	}
	private ResponseFromPage insertNewsDetailPage() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement elementNewsMainPage = isClickable(bySitecoreNewsMainPageAutomation);
		if(elementNewsMainPage!=null) {
			contextClick(elementNewsMainPage);
		}
		else {
			return new ResponseFromPage(false,"cannot click "+ sitecoreNewsMainPage+" button");
		}
		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("News Detail Page",bySitecoreNewsDetailPage);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = enterNameForNewItem(sitecoreNewsDetailPage+detailPageNo,"News Detail Page");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = saveAndApprove("News Detail Page");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openAnyNode(sitecoreNewsMainPage);
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"News Detail Page "+detailPageNo+" is created successfully");
	}
	private void getDetailsofDetailPage() {
		switch(detailPageNo) {
		case 1:
			bySitecoreNewsDetailPageAutomation = bySitecoreNewsDetailPageAutomation1;
			sitecoreEyeBrowDetailPg = sitecoreEyeBrowDetailPg1;
			sitecoreTitleDetailPg = sitecoreTitleDetailPg1;
			sitecoreShortDescriptionDetailPg = sitecoreShortDescriptionDetailPg1;
			sitecoreDetailDescriptionDetailPg = sitecoreDetailDescriptionDetailPg1;
			sitecorePrimaryCtaUrlDetailPg = sitecorePrimaryCtaUrlDetailPg1;
			sitecoreSecondaryCtaUrlDetailPg = sitecoreSecondaryCtaUrlDetailPg1;
			sitecoreNewsDateDetailPg = sitecoreNewsDateDetailPg1;
			sitecorePublicationDateDetailPg = sitecorePublicationDateDetailPg1;
			sitecoreBreadcrumbTitleDetailPg = sitecoreBreadcrumbTitleDetailPg1;
			sitecorePageTitleDetailPg = sitecorePageTitleDetailPg1;
			sitecoreMediaType = sitecoreMediaTypeDetailPg1;
			verifyPrimaryCTATitleDetailPg = verifyPrimaryCTATitleDetailPg1;
			verifySecondaryCTATitleDetailPg = verifySecondaryCTATitleDetailPg1;
			break;

		case 2:
			bySitecoreNewsDetailPageAutomation = bySitecoreNewsDetailPageAutomation2;
			sitecoreEyeBrowDetailPg = sitecoreEyeBrowDetailPg2;
			sitecoreTitleDetailPg = sitecoreTitleDetailPg2;
			sitecoreShortDescriptionDetailPg = sitecoreShortDescriptionDetailPg2;
			sitecoreDetailDescriptionDetailPg = sitecoreDetailDescriptionDetailPg2;
			sitecorePrimaryCtaUrlDetailPg = sitecorePrimaryCtaUrlDetailPg2;
			sitecoreSecondaryCtaUrlDetailPg = sitecoreSecondaryCtaUrlDetailPg2;
			sitecoreNewsDateDetailPg = sitecoreNewsDateDetailPg2;
			sitecorePublicationDateDetailPg = sitecorePublicationDateDetailPg2;
			sitecoreBreadcrumbTitleDetailPg = sitecoreBreadcrumbTitleDetailPg2;
			sitecorePageTitleDetailPg = sitecorePageTitleDetailPg2;
			sitecoreMediaType = sitecoreMediaTypeDetailPg2;
			verifyPrimaryCTATitleDetailPg = verifyPrimaryCTATitleDetailPg2;
			verifySecondaryCTATitleDetailPg = verifySecondaryCTATitleDetailPg2;
			break;

		case 3:
			bySitecoreNewsDetailPageAutomation = bySitecoreNewsDetailPageAutomation3;
			sitecoreEyeBrowDetailPg = sitecoreEyeBrowDetailPg3;
			sitecoreTitleDetailPg = sitecoreTitleDetailPg3;
			sitecoreShortDescriptionDetailPg = sitecoreShortDescriptionDetailPg3;
			sitecoreDetailDescriptionDetailPg = sitecoreDetailDescriptionDetailPg3;
			sitecorePrimaryCtaUrlDetailPg = sitecorePrimaryCtaUrlDetailPg3;
			sitecoreSecondaryCtaUrlDetailPg = sitecoreSecondaryCtaUrlDetailPg3;
			sitecoreNewsDateDetailPg = sitecoreNewsDateDetailPg3;
			sitecorePublicationDateDetailPg = sitecorePublicationDateDetailPg3;
			sitecoreBreadcrumbTitleDetailPg = sitecoreBreadcrumbTitleDetailPg3;
			sitecorePageTitleDetailPg = sitecorePageTitleDetailPg3;
			sitecoreMediaType = sitecoreMediaTypeDetailPg3;
			verifyPrimaryCTATitleDetailPg = verifyPrimaryCTATitleDetailPg3;
			verifySecondaryCTATitleDetailPg = verifySecondaryCTATitleDetailPg3;
			break;
			
		case 4:
			bySitecoreNewsDetailPageAutomation = bySitecoreNewsDetailPageAutomation4;
			sitecoreEyeBrowDetailPg = sitecoreEyeBrowDetailPg4;
			sitecoreTitleDetailPg = sitecoreTitleDetailPg4;
			sitecoreShortDescriptionDetailPg = sitecoreShortDescriptionDetailPg4;
			sitecoreDetailDescriptionDetailPg = sitecoreDetailDescriptionDetailPg4;
			sitecorePrimaryCtaUrlDetailPg = sitecorePrimaryCtaUrlDetailPg4;
			sitecoreSecondaryCtaUrlDetailPg = sitecoreSecondaryCtaUrlDetailPg4;
			sitecoreNewsDateDetailPg = sitecoreNewsDateDetailPg4;
			sitecorePublicationDateDetailPg = sitecorePublicationDateDetailPg4;
			sitecoreBreadcrumbTitleDetailPg = sitecoreBreadcrumbTitleDetailPg4;
			sitecorePageTitleDetailPg = sitecorePageTitleDetailPg4;
			sitecoreMediaType = sitecoreMediaTypeDetailPg4;
			verifyPrimaryCTATitleDetailPg = verifyPrimaryCTATitleDetailPg4;
			verifySecondaryCTATitleDetailPg = verifySecondaryCTATitleDetailPg4;
			break;
			
		case 5:
			bySitecoreNewsDetailPageAutomation = bySitecoreNewsDetailPageAutomation5;
			sitecoreEyeBrowDetailPg = sitecoreEyeBrowDetailPg5;
			sitecoreTitleDetailPg = sitecoreTitleDetailPg5;
			sitecoreShortDescriptionDetailPg = sitecoreShortDescriptionDetailPg5;
			sitecoreDetailDescriptionDetailPg = sitecoreDetailDescriptionDetailPg5;
			sitecorePrimaryCtaUrlDetailPg = sitecorePrimaryCtaUrlDetailPg5;
			sitecoreSecondaryCtaUrlDetailPg = sitecoreSecondaryCtaUrlDetailPg5;
			sitecoreNewsDateDetailPg = sitecoreNewsDateDetailPg5;
			sitecorePublicationDateDetailPg = sitecorePublicationDateDetailPg5;
			sitecoreBreadcrumbTitleDetailPg = sitecoreBreadcrumbTitleDetailPg5;
			sitecorePageTitleDetailPg = sitecorePageTitleDetailPg5;
			sitecoreMediaType = sitecoreMediaTypeDetailPg5;
			verifyPrimaryCTATitleDetailPg = verifyPrimaryCTATitleDetailPg5;
			verifySecondaryCTATitleDetailPg = verifySecondaryCTATitleDetailPg5;
			break;
			
		case 6:
			bySitecoreNewsDetailPageAutomation = bySitecoreNewsDetailPageAutomation6;
			sitecoreEyeBrowDetailPg = sitecoreEyeBrowDetailPg6;
			sitecoreTitleDetailPg = sitecoreTitleDetailPg6;
			sitecoreShortDescriptionDetailPg = sitecoreShortDescriptionDetailPg6;
			sitecoreDetailDescriptionDetailPg = sitecoreDetailDescriptionDetailPg6;
			sitecorePrimaryCtaUrlDetailPg = sitecorePrimaryCtaUrlDetailPg6;
			sitecoreSecondaryCtaUrlDetailPg = sitecoreSecondaryCtaUrlDetailPg6;
			sitecoreNewsDateDetailPg = sitecoreNewsDateDetailPg6;
			sitecorePublicationDateDetailPg = sitecorePublicationDateDetailPg6;
			sitecoreBreadcrumbTitleDetailPg = sitecoreBreadcrumbTitleDetailPg6;
			sitecorePageTitleDetailPg = sitecorePageTitleDetailPg6;
			sitecoreMediaType = sitecoreMediaTypeDetailPg6;
			verifyPrimaryCTATitleDetailPg = verifyPrimaryCTATitleDetailPg6;
			verifySecondaryCTATitleDetailPg = verifySecondaryCTATitleDetailPg6;
			break;

		case 7:
			bySitecoreNewsDetailPageAutomation = bySitecoreNewsDetailPageAutomation7;
			sitecoreEyeBrowDetailPg = sitecoreEyeBrowDetailPg7;
			sitecoreTitleDetailPg = sitecoreTitleDetailPg7;
			sitecoreShortDescriptionDetailPg = sitecoreShortDescriptionDetailPg7;
			sitecoreDetailDescriptionDetailPg = sitecoreDetailDescriptionDetailPg7;
			sitecorePrimaryCtaUrlDetailPg = sitecorePrimaryCtaUrlDetailPg7;
			sitecoreSecondaryCtaUrlDetailPg = sitecoreSecondaryCtaUrlDetailPg7;
			sitecoreNewsDateDetailPg = sitecoreNewsDateDetailPg7;
			sitecorePublicationDateDetailPg = sitecorePublicationDateDetailPg7;
			sitecoreBreadcrumbTitleDetailPg = sitecoreBreadcrumbTitleDetailPg7;
			sitecorePageTitleDetailPg = sitecorePageTitleDetailPg7;
			sitecoreMediaType = sitecoreMediaTypeDetailPg7;
			verifyPrimaryCTATitleDetailPg = verifyPrimaryCTATitleDetailPg7;
			verifySecondaryCTATitleDetailPg = verifySecondaryCTATitleDetailPg7;
			break;
		}	
	}
	private void fillVariablesByBrand() {
		switch(getBrandName()) {
		case (Constants.BRANDNAME_CASE_CE):			
			frontEndUrl = Constants.SITECORE_FRONTEND_URL_PREFIX_CASE_CE+
						  getSiteCoreAutomationSite().replaceAll(" ", "").toLowerCase()+
						  "/"+sitecoreNewsMainPage;
		break;
		case (Constants.BRANDNAME_CASE_IH):
			frontEndUrl = Constants.SITECORE_FRONTEND_URL_PREFIX_CASE_IH+
						  getSiteCoreAutomationSite().replaceAll(" ", "").toLowerCase()+
					      "/"+sitecoreNewsMainPage;
		break;
		case (Constants.BRANDNAME_STEYR):
			frontEndUrl = Constants.SITECORE_FRONTEND_URL_PREFIX_STEYR+
					  	  getSiteCoreAutomationSite().replaceAll(" ", "").toLowerCase()+
					  	  "/"+Constants.SITECORE_FRONTEND_URL_PREFIX_STEYR_AGRICULTURE+
				          "/"+sitecoreNewsMainPage;
		break;
		case (Constants.BRANDNAME_NEW_HOLLAND):
			frontEndUrl = Constants.SITECORE_FRONTEND_URL_PREFIX_NEW_HOLLAND+
					  	  getSiteCoreAutomationSite().replaceAll(" ", "").toLowerCase()+
				          "/"+sitecoreNewsMainPage;
		break;
		case (Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION):
			frontEndUrl = Constants.SITECORE_FRONTEND_URL_PREFIX_NEW_HOLLAND_CONSTRUCTION+
					  	  getSiteCoreAutomationSite().replaceAll(" ", "").toLowerCase()+
				          "/"+sitecoreNewsMainPage;
		break;	
		}			
	}
	public String changeDateFormat(String inputDate) throws Exception {
		String outputDate = " ";
		try {
			SimpleDateFormat format1 = new SimpleDateFormat("MM/dd/yyyy");
			SimpleDateFormat format2 = new SimpleDateFormat("MMMM dd, yyyy");
			Date date = null;
			date = format1.parse(inputDate);
			outputDate = format2.format(date);
			System.out.println(outputDate);
		} catch (ParseException e) {
			System.out.println(e.getMessage());
			outputDate = e.getMessage();
		}
		return outputDate;
	}
	private void refreshLog() {
		logServiceMsg = "";
	}
	private void log() {	
		logServiceMsg = logExtent(logServiceMsg, responseFromPage.getMessage());
		boolean logServiceStatus = responseFromPage.isTrue();
		responseFromPage = new ResponseFromPage(logServiceStatus, logServiceMsg);
	}

	public static void main(String[] args) throws Exception {
		String path = Constants.CONFIGURATION_FILE_PATH_NEWS;
		String sheet = Constants.BYLOCATORS_SHEET_NEWS;
		ExcelAccess xlutil=new ExcelAccess(path);	
		Field[] fields = NewsService.class.getFields();
		for(int i=0;i<fields.length;i++) {
			xlutil.setCellData(sheet, i+1, 0,fields[i].getName());
			fields[i].setAccessible(true);
			xlutil.setCellData(sheet, i+1, 1,fields[i].get(null).toString());	// By.xpath("	")
		}
	}
}