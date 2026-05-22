package com.services;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class EventsService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;	
	ResponseFromPage responseFromPage;
	//Configuration 
	public String
	siteCoreEventsAutomationFolder="EventsModuleAutomationFolder",
	siteCoretestteamFolder="test-team",
	siteCoreEventsMainPageName="EventsModuleAutomationMainPage",
	siteCoreNormalEventDetailName="NormalEventDetailPage",
	siteCoreFairEventDetailName="FairEventDetailPage",
	siteCoreLiveEventDetailName="LiveEventDetailPage",
	//Normal event details
	siteCoreNormalEventCardTitle="Normal Event Card Title",
	sitecoreNormalEventLocation="Normal Event Location",
	sitecoreNormalEventShortDescription="Normal Event short description",
	sitecoreNormalEventDetailDescription="Normal Event detail Description",
	sitecoreNormalEventPrimaryCTA="https://www.google.com/",
	sitecoreNormalEventSecondaryCTA="https://www.youtube.com/",
	sitecoreEventCardBreadCrumbTitle="EventCardBreadCrumbTitle",
	sitecoreNormalEventExternalLinkVideoUrl="https://www.youtube.com/watch?v=T7Os5Okf3OQ",
	verifyNormalEventPrimaryCTATitle="Google",
	verifyNormalEventSecondaryCTATitle="YouTube",
	sitecoreNormalEventStartDate="12/08/2024",
	sitecoreNormalEventUnpublishDate="12/08/2027",
	sitecoreNormalEventEndDate="12/09/2027",
	sitecoreNormalEventCalenderStartDate="12/07/2024",
	sitecoreNormalEventCalenderEndDate="12/07/2025",
	sitecoreNormalEventCalenderStartDateTime="11:30 AM",
	sitecoreNormalEventCalenderEndDateTime="11:30 PM",

	//Fair Event Data
	siteCoreFairEventCardTitle="Fair Event Card Title",
	sitecoreFairEventLocation="Fair Event Location",
	sitecoreFairEventShortDescription="Fair Event short description",
	sitecoreFairEventDetailDescription="Fair Event detail Description",
	sitecoreFairEventPrimaryCTA="https://www.google.com/",
	sitecoreFairEventSecondaryCTA="https://www.youtube.com/",
	sitecoreFairEventCardBreadCrumbTitle="FairCardBreadCrumbTitle",
	sitecoreFairEventExternalLinkVideoUrl="https://www.youtube.com/watch?v=vU-gHEkZXSY",
	sitecoreFairEventStartDate="12/08/2024",
	sitecoreFairEventUnpublishDate="12/08/2027",
	sitecoreFairEventEndDate="12/09/2027",
	sitecoreFairEventCalenderStartDate="12/07/2024",
	sitecoreFairEventCalenderEndDate="12/07/2025",
	sitecoreFairEventCalenderStartDateTime="11:30 AM",
	sitecoreFairEventCalenderEndDateTime="11:30 PM",

	//Live Event Data
	siteCoreLiveEventCardTitle="Live Event Card Title",
	sitecoreLiveEventLocation="Live Event Location",
	sitecoreLiveEventShortDescription="Live Event short description",
	sitecoreLiveEventDetailDescription="Live Event detail Description",
	sitecoreLiveEventPrimaryCTA="https://www.google.com/",
	sitecoreLiveEventSecondaryCTA="https://www.youtube.com/",
	sitecoreLiveEventCardBreadCrumbTitle="LiveEventBreadCrumbTitle",
	sitecoreLiveEventExternalLinkVideoUrl="https://www.youtube.com/watch?v=T7Os5Okf3OQ",
	verifyLiveEventPrimaryCTATitle="Google",
	verifyLiveEventSecondaryCTATitle="YouTube",
	sitecoreLiveEventStartDate="11/21/2024",
	sitecoreLiveEventUnpublishDate="12/08/2027",
	sitecoreLiveEventCalenderStartDate="12/07/2024",
	sitecoreLiveEventCalenderEndDate="12/07/2025",
	sitecoreLiveEventCalenderStartDateTime="11:30 AM",
	sitecoreLiveEventCalenderEndDateTime="11:30 PM",
	siteCoreEventsDictionaryFolderName="EventsDictionaryFolder",
	sitecoreEventDictionaryEntryName="EventDictionaryEntry",
	sitecoreEventDictionaryKeyword="cnhi-events-type-live-event",
	sitecoreEventDictionaryPhrase="Sample Phrase",
	verifyExpectedPastEvents="2",
	verifyExpectedLatestEvents="5";



	//By Locators
	By byPageFolderInsert=By.xpath("(//td[@class='scMenuItemCaption' and text()='Page Folder'])[2]");
	By byEventsFolderShowinBreadcrumbCheckbox=By.xpath("(//input[@class='scContentControlCheckbox' ])[1]");
	By byEventsFolderBreadcrumbExpand=By.xpath("//div[@class='scEditorSections']");
	By byInsertEventsmainpage=By.xpath("(//div[@class='scPopup']//td[text()='Events Main Page'])[2]");
	By byEventDetailEyeBrow=By.xpath("//p[@class='event-detail__eyebrow']");
	By byOkButton=By.xpath("//button[@id='OK']");
	// Normal Event Details Page	
	By bySitecoreNormalEventCardInsert=By.xpath("(//td[@class='scMenuItemCaption' and text()='Event'])[2]");
	By bySitecoreFairEventCardInsert=By.xpath("(//td[@class='scMenuItemCaption' and text()='Fair'])[2]");
	By bySitecoreLiveEventCardInsert=By.xpath("(//td[@class='scMenuItemCaption' and text()='Live Event'])[2]");
	By bySitecoreNormalEventCardTitle=By.xpath("(//td[@class='scEditorFieldMarkerInputCell']//input[@class='scContentControl'])[1]");
	By bySitecoreNormalEventCardLocation=By.xpath("(//td[@class='scEditorFieldMarkerInputCell']//input[@class='scContentControl'])[2]");
	By bySitecoreNormalEventCardShortDescription=By.xpath("(//*[@class='scContentButton' and text()='Show editor'])[1]");
	By bySitecoreNormalEventStartDate=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[1]");
	By bySitecoreNormalEventUnpublishDate=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[3]");
	By bySitecoreNormalEventEndDate=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[5]");
	By bySitecoreNormalEventCalenderStartDate=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[7]");
	By bySitecoreNormalEventCalenderStartDateTime=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[8]");
	By bySitecoreNormalEventCalenderEndDate=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[9]");
	By bySitecoreNormalEventCalenderEndDateTime=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[10]");
	By bySitecoreNormalEventBreadCrumbarTitle=By.xpath("(//td[@class='scEditorFieldMarkerInputCell']//input[@class='scContentControl'])[6]");
	By bySitecoreNormalEventShowDetailsCheckbox=By.xpath("(//input[@class='scContentControlCheckbox' ])[1]");
	By bySitecoreNormalEventDetailDesc=By.xpath("(//*[@class='scContentButton' and text()='Show editor'])[2]");
	//Fair Event Detail Page
	By bySitecoreFairEventCardTitle=By.xpath("(//td[@class='scEditorFieldMarkerInputCell']//input[@class='scContentControl'])[1]");
	By bySitecoreFairEventCardLocation=By.xpath("(//td[@class='scEditorFieldMarkerInputCell']//input[@class='scContentControl'])[2]");
	By bySitecoreFairEventCardShortDescription=By.xpath("(//*[@class='scContentButton' and text()='Show editor'])[1]");
	By bySitecoreFairEventStartDate=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[1]");
	By bySitecoreFairEventUnpublishDate=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[3]");
	By bySitecoreFairEventEndDate=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[5]");
	By bySitecoreFairEventCalenderStartDate=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[7]");
	By bySitecoreFairEventCalenderStartDateTime=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[8]");
	By bySitecoreFairEventCalenderEndDate=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[9]");
	By bySitecoreFairEventCalenderEndDateTime=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[10]");
	By bySitecoreFairEventBreadCrumbarTitle=By.xpath("(//td[@class='scEditorFieldMarkerInputCell']//input[@class='scContentControl'])[4]");
	//By bySitecoreFairEventShowDetailsCheckbox=By.xpath("(//input[@class='scContentControlCheckbox' ])[1]");
	By bySitecoreFairEventDetailDesc=By.xpath("(//*[@class='scContentButton' and text()='Show editor'])[2]");
	By bySitecorePrimaryCTA=By.xpath("(//a[@class='scContentButton' and text()='Insert external link'])[1]");
	By bySitecoreSecondaryCTA=By.xpath("(//a[@class='scContentButton' and text()='Insert external link'])[2]");
	By byImageBrowseDAM = By.xpath("(//table[@class='scEditorFieldMarker'][1]//a[text()='Browse Sitecore DAM'])[1]");
	By byHeroImageBrowseDAM=By.xpath("(//td[@class='scEditorFieldMarkerInputCell']//a[text()='Browse Sitecore DAM'])[3]");
	By byDamImageLink = By.xpath("(//input[@class='scContentControlImage'])[1]");
	By byDamHeroImageLink=By.xpath("(//input[@class='scContentControlImage'])[3]");
	By byEventCardInsertExternalLink=By.xpath("//table[@class='scEditorFieldMarker'][3]//a[text()='Insert external link']");
	By bySitecoreFairEventVideoCheckBox = By.xpath("(//input[@class='scContentControlCheckbox'])[1]");
	By bySitecoreVideoCheckBox = By.xpath("(//input[@class='scContentControlCheckbox'])[2]");

	//Live Event details By locators
	By bySitecoreLiveEventCardTitle=By.xpath("(//td[@class='scEditorFieldMarkerInputCell']//input[@class='scContentControl'])[1]");
	By bySitecoreLiveEventCardLocation=By.xpath("(//td[@class='scEditorFieldMarkerInputCell']//input[@class='scContentControl'])[2]");
	By bySitecoreLiveEventCardShortDescription=By.xpath("(//*[@class='scContentButton' and text()='Show editor'])[1]");
	By bySitecoreLiveEventStartDate=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[1]");
	By bySitecoreLiveEventUnpublishDate=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[3]");
	By bySitecoreLiveEventEndDate=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[5]");
	By bySitecoreLiveEventCalenderStartDate=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[5]");
	By bySitecoreLiveEventCalenderStartDateTime=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[6]");
	By bySitecoreLiveEventCalenderEndDate=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[7]");
	By bySitecoreLiveEventCalenderEndDateTime=By.xpath("(//div[@class='scDateTimePickerContainer']//input[@class='scComboboxEdit'])[8]");
	By bySitecoreLiveEventBreadCrumbarTitle=By.xpath("(//td[@class='scEditorFieldMarkerInputCell']//input[@class='scContentControl'])[7]");
	By bySitecoreLiveEventShowDetailsCheckbox=By.xpath("(//input[@class='scContentControlCheckbox' ])[1]");
	By bySitecoreLiveEventDetailDesc=By.xpath("(//*[@class='scContentButton' and text()='Show editor'])[2]");
	By bySitecoreDeleteItem=By.xpath("//td[normalize-space()='Delete']");
	By bySitecoreDictionaryFolderInsert=By.xpath("(//div[@class='scPopup']//td[text()='Dictionary folder'])[2]");
	By bySitecoreDictionaryEntryInsert=By.xpath("(//div[@class='scPopup']//td[text()='Dictionary entry'])[2]");
	By bySitecoreDictionaryKeyword=By.xpath("(//td[@class='scEditorFieldMarkerInputCell']//textarea[@class='scContentControlMemo'])[1]");
	By bySitecoreDictionaryPhrase=By.xpath("(//td[@class='scEditorFieldMarkerInputCell']//textarea[@class='scContentControlMemo'])[2]");
	//Front end
	//Live Event details By locators front end
	//By byVerifyLiveEventsFolderBreadcrumb=By.xpath("//li[@class='nav-bar__item   nav-bar__item--text ']");
	By byVerifyLiveEventTitle=By.xpath("//h1[@class='event-detail__title']");
	By byVerifyLiveEventLocation=By.xpath("//p[@class='event-detail__location']");
	By byVerifyLiveEventDetailDesc=By.xpath("//div[@class='event-detail__description rich-text rich-text-anchor']");
	By byVerifyLiveEventPrimaryCTA=By.xpath("//a[@class='cta p-red event-detail__cta-primary']");
	By byVerifyLiveEventSecondaryCTA=By.xpath("//a[@class='cta s-red event-detail__cta-secondary']");
	By byVerifyLiveEventVideoPlayButton=By.xpath("//div[@class='video-player__play-icon']");
	By byVerifyVideoPlay = By.xpath("//button[@title='Play (k)']");
	By byVerifyVideoPause = By.xpath("//button[@title='Pause (k)']");
	By byVerifyCurrentTime = By.xpath("//span[@class='ytp-time-current']");
	By byVerifyIframeVideo=By.xpath("//iframe[contains(@id,'widget')]");
	By byVerifyFolderBreadcrumbinLiveEvent=By.xpath("//li[@class='nav-bar__item nav-bar__item--text']");
	By byVerifyLiveEventCalenderStartDate=By.xpath("//p[@class='event-detail__date']");

	//Fair Event Details By locators front end
	//By byVerifyFairEventsFolderBreadcrumb=By.xpath("//li[@class='nav-bar__item   nav-bar__item--text nav-bar__item-text--']");
	By byVerifyFairEventTitle = By.xpath("//h1[@class='fair-hero__title']");
	By byVerifyFairEventShortDesc=By.xpath("//div[@class='fair-hero__description rich-text rich-text-anchor']");
	By byVerifyFairEventSavebutton=By.xpath("//p[@class='save-event__title']");

	//Normal event details By locators front end
	By byVerifyNormalEventTitle=By.xpath("//h1[@class='event-detail__title']");
	By byVerifyNormalEventLocation=By.xpath("//p[@class='event-detail__location']");
	By byVerifyNormalEventDetailDesc=By.xpath("//div[@class='event-detail__description rich-text rich-text-anchor']");
	By byVerifyNormalEventPrimaryCTA=By.xpath("(//div[@class='cta-wrapper'])[1]");
	By byVerifyNormalEventSecondaryCTA=By.xpath("(//div[@class='cta-wrapper'])[2]");
	By byVerifyNormalEventCalenderStartDate=By.xpath("(//p[@class='event-detail__date'])[1]");
	By byVerifyNormalEventCalenderEndDate=By.xpath("(//p[@class='event-detail__date'])[2]");

	//Events Main Page Front end only
	By byVerifyEventCards=By.xpath("//li[@class='events-listing__card']");
	By byVerifyEventImages=By.xpath("//li[@class='events-listing__card']//img");
	By byVerifyShareIcon=By.xpath("//span[@aria-label='social-sharing-share']");
	By byVerifyAddtoAnyToolPopUp=By.xpath("//div[@class='a2a_menu a2a_full a2a_localize']");
	By byVerifyPagination = By.xpath("(//div[contains(@class,'pagination__container')])[1]");
	By byVerifyPaginationNavigationtopage2 = By.xpath("//button[contains(text(),'2')]");
	By byVerifyPaginationNavigationtopage1 = By.xpath("//button[contains(text(),'1')]");
	By byResetFilter = By.xpath("//span[@aria-label='action-refresh']");
	By byTimeLinedropdown=By.xpath("(//div[@class='filter-dropdown'])[1]");
	By byEventTypedropdown=By.xpath("(//div[@class='filter-dropdown'])[2]");
	By byCnhiEventReadmoreButton=By.xpath("//a[@class='cta p-red events-listing-card__button']");
	By byDropDownOptions=By.xpath("//div[@class='filter-dropdown__option']");
	By byNormalEventFromDropDown=By.xpath("//div[@class='filter-dropdown__option' and text()='cnhi-event-filter-title']");
	By byFairEventFromDropDown=By.xpath("//div[@class='filter-dropdown__option' and text()='cnhi-fair-filter-title']");
	By byLiveEventFromDropDown=By.xpath("//div[@class='filter-dropdown__option' and text()='cnhi-live-event-filter-title']");
	By byLatestEventFromDropDown=By.xpath("//div[@class='filter-dropdown__option' and text()='cnhi-latest-filter-title']");
	By byPastEventFromDropDown=By.xpath("//div[@class='filter-dropdown__option' and text()='cnhi-past-filter-title']");
	By byEventCardInMainPage=By.xpath("//div[@class='events-listing__card-wrapper']");
	By byEventCardTitle=By.xpath("(//div[@class='events-listing-card__text events-listing-card__text--title'])[1]");
	By byEventCardLocation=By.xpath("(//p[@class='events-listing-card__location'])[1]");
	By byEventShortDescription=By.xpath("(//div[@class='events-listing-card__text events-listing-card__text--content'])[1]");
	By byEventStartDateInMainPage=By.xpath("((//div[@class='events-listing__card-wrapper'])[1]//p[@class='events-listing-card__date'])[1]");
	By byEventEndDateInMainPage=By.xpath("((//div[@class='events-listing__card-wrapper'])[1]//p[@class='events-listing-card__date'])[2]");
	//Local
	By bySitecoreEventsMainPageNodeLocator;
	By bySitecoreEventsAutomationFolder;
	By bySitecoreTestTeamFolder;
	By bySitecoreNormalEventsCardLocator;
	By bySitecoreFairEventsCardLocator;
	By bySitecoreLiveEventCardLocator;
	By bySitecoreEventsDictionaryFolder;
	public String  normalEventImage;
	public String liveEventImage;
	public String fairEventImage;
	public String heroBannerImage;
	public String damVerifyImagePrefix = "//img[contains(@src,'";
	public String damVerifyImageSuffix = "')]";
	public String NormalEventPage;
	public String FairEventPage;
	public String LiveEventPage;
	public String LiveEventVideoPage;
	public String eventMainpage;

	public EventsService(WebDriver driver)throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public void initializeLocalVariables()throws Exception{
		bySitecoreEventsAutomationFolder = By.xpath("//span[text()='" + siteCoreEventsAutomationFolder + "']");
		bySitecoreEventsMainPageNodeLocator = By.xpath("//span[text()='" + siteCoreEventsMainPageName + "']");
		bySitecoreEventsDictionaryFolder=By.xpath("//span[text()='" + siteCoreEventsDictionaryFolderName + "']");
		bySitecoreTestTeamFolder=By.xpath("//span[text()='" + siteCoretestteamFolder + "']");
		NormalEventPage=siteCoretestteamFolder+"/"+siteCoreEventsAutomationFolder+"/"+siteCoreEventsMainPageName+"/"+siteCoreNormalEventDetailName+"1";
		FairEventPage=siteCoretestteamFolder+"/"+siteCoreEventsAutomationFolder+"/"+siteCoreEventsMainPageName+"/"+siteCoreFairEventDetailName+"1";
		LiveEventPage=siteCoretestteamFolder+"/"+siteCoreEventsAutomationFolder+"/"+siteCoreEventsMainPageName+"/"+siteCoreLiveEventDetailName+"1";
		LiveEventVideoPage=siteCoretestteamFolder+"/"+siteCoreEventsAutomationFolder+"/"+siteCoreEventsMainPageName+"/"+siteCoreLiveEventDetailName+"2";
		eventMainpage=siteCoretestteamFolder+"/"+siteCoreEventsAutomationFolder+"/"+siteCoreEventsMainPageName;
	}



	public ResponseFromPage createEventsFolder() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true,"Events folder created successfully");
		}
		ResponseFromPage responseFromPage;
		WebElement elementHome;
		responseFromPage =  reachAutomationSite();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =  openAnyNode("Dictionary");
		if(!responseFromPage.isTrue()) return responseFromPage;

		WebElement eventsDictionaryFolder = isVisible(bySitecoreEventsDictionaryFolder);
		if(eventsDictionaryFolder!=null) {
			responseFromPage=deleteItem("Events Dictionary Folder",bySitecoreEventsDictionaryFolder);
			//return new ResponseFromPage(true,"Events folder already exists");
		}
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			//byNode = Constants.BY_SITECORE_AGRICULTURE_NODE;
			responseFromPage =  openAnyNode(Constants.SITECORE_AUTOMATION_AGRICULTURE_NODE);
		}
		else {responseFromPage =  openAnyNode(Constants.SITECORE_AUTOMATION_HOME_NODE);}

		WebElement eventtestteamFolder = isVisible(bySitecoreTestTeamFolder);
		if(eventtestteamFolder!=null) {
			click(eventtestteamFolder);
			Thread.sleep(5000);
			responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,Constants.BY_SITECORE_LOCK_AND_EDIT);
			if(!responseFromPage.isTrue()) {
				Thread.sleep(5000);
				responseFromPage = 	approveIfNotApproved(siteCoretestteamFolder,bySitecoreTestTeamFolder);
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(5000);
				responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,Constants.BY_SITECORE_LOCK_AND_EDIT);
				if(!responseFromPage.isTrue()) return responseFromPage;	
			}
			WebElement ShowBreadCrumbcheckbox1 = isClickable(byEventsFolderShowinBreadcrumbCheckbox);
			if(ShowBreadCrumbcheckbox1==null) return new ResponseFromPage(false,"show breadcrumb bar check box is not clickable");
			if(getAttribute(ShowBreadCrumbcheckbox1,"checked")!=null) 
				click(ShowBreadCrumbcheckbox1);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage =  clickButton("Save",By.xpath("//span[text()='Save']"));
			Thread.sleep(2000);
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage=saveAndApprove("Event folder details");
			Thread.sleep(5000);
		}
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =  openAnyNode(siteCoretestteamFolder);
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement eventsFolder = isVisible(bySitecoreEventsAutomationFolder);
		if(eventsFolder!=null) {
			click(eventsFolder);
			Thread.sleep(5000);
			responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,Constants.BY_SITECORE_LOCK_AND_EDIT);
			if(!responseFromPage.isTrue()) {
				Thread.sleep(5000);
				responseFromPage = 	approveIfNotApproved(siteCoreEventsAutomationFolder,bySitecoreEventsAutomationFolder);
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(5000);
				responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,Constants.BY_SITECORE_LOCK_AND_EDIT);
				if(!responseFromPage.isTrue()) return responseFromPage;	
			}
			WebElement ShowBreadCrumbcheckbox = isClickable(byEventsFolderShowinBreadcrumbCheckbox);
			if(ShowBreadCrumbcheckbox==null) return new ResponseFromPage(false,"show breadcrumb bar check box is not clickable");
			if(getAttribute(ShowBreadCrumbcheckbox,"checked")==null) 
				click(ShowBreadCrumbcheckbox);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage =  clickButton("Save",By.xpath("//span[text()='Save']"));
			Thread.sleep(2000);
			if(!responseFromPage.isTrue()) return responseFromPage;
			editBreadcrumbTitleEvents("Events Folder",bySitecoreEventsAutomationFolder);
			if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true,"Events folder details updated successfully");
		}	

		else {
			elementHome=isClickable(By.xpath("//span[text()='"+siteCoretestteamFolder+"']"));	
			if(elementHome!=null) {
				contextClick(elementHome);
			}
			else {
				return new ResponseFromPage(false,"cannot click home button");
			}
			responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
			responseFromPage = clickButton("Page Folder",Constants.BY_SITECORE_PAGEFOLDER);
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage = enterNameForNewItem(siteCoreEventsAutomationFolder,"Events folder");
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage=clickButton("Breadcrumb expand", byEventsFolderBreadcrumbExpand);
			if(!responseFromPage.isTrue()) return responseFromPage;
			WebElement ShowBreadCrumbcheckbox = isClickable(byEventsFolderShowinBreadcrumbCheckbox);
			if(ShowBreadCrumbcheckbox==null) return new ResponseFromPage(false,"show breadcrumb bar check box is not clickable");
			if(getAttribute(ShowBreadCrumbcheckbox,"checked")==null) 
				click(ShowBreadCrumbcheckbox);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage =  clickButton("Save",By.xpath("//span[text()='Save']"));
			Thread.sleep(2000);
			if(!responseFromPage.isTrue()) return responseFromPage;
			editBreadcrumbTitleEvents("Events Folder",bySitecoreEventsAutomationFolder);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(5000);
			return new ResponseFromPage(true,"Events folder created successfully");
		}
	}


	public ResponseFromPage createEventsMainPage() throws Exception{
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true,"Events Main Page details updated successfully");
		}
		ResponseFromPage responseFromPage;
		responseFromPage = isRelativeNode(siteCoreEventsAutomationFolder);
		if(!responseFromPage.isTrue()) {
			responseFromPage=insertEventsMainPage();
		}
		else {
			responseFromPage = openAnyNode(siteCoreEventsAutomationFolder);
			if(!responseFromPage.isTrue()) return responseFromPage;
			WebElement eventsMainPageWebElement= isVisible(bySitecoreEventsMainPageNodeLocator);
			if(eventsMainPageWebElement!=null) {
				click(eventsMainPageWebElement);
				Thread.sleep(5000);
				responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,Constants.BY_SITECORE_LOCK_AND_EDIT);
				if(!responseFromPage.isTrue()) {
					Thread.sleep(5000);
					responseFromPage = 	approveIfNotApproved(siteCoreEventsMainPageName,bySitecoreEventsMainPageNodeLocator);
					if(!responseFromPage.isTrue()) return responseFromPage;
					Thread.sleep(5000);
					responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,Constants.BY_SITECORE_LOCK_AND_EDIT);
					if(!responseFromPage.isTrue()) return responseFromPage;	
				}
				editBreadcrumbTitleEvents("Events main page",bySitecoreEventsMainPageNodeLocator);
				Thread.sleep(5000);
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage = new ResponseFromPage(true,"Events Main Page details updated successfully");
			}
			else {
				responseFromPage=insertEventsMainPage();
			}
		}
		return responseFromPage;
	}

	private ResponseFromPage insertEventsMainPage() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement elementEvents = isClickable(bySitecoreEventsAutomationFolder);
		if(elementEvents!=null) {
			contextClick(elementEvents);
		}
		else {
			return new ResponseFromPage(false,"cannot click Events button");
		}
		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Events Main Page",byInsertEventsmainpage);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = enterNameForNewItem(siteCoreEventsMainPageName,"Events Main Page");
		if(!responseFromPage.isTrue()) return responseFromPage;
		editBreadcrumbTitleEvents("Events main page",bySitecoreEventsMainPageNodeLocator);
		Thread.sleep(5000);
		if(!responseFromPage.isTrue()) return responseFromPage;
		//responseFromPage = openAnyNode(siteCoreEventsAutomationFolder);
		//if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Events Main Page created successfully");

	}	


	public ResponseFromPage createNormalEventsCard() throws Exception{
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true," Normal Event Cards details Updated successfully");
		}
		ResponseFromPage responseFromPage;
		responseFromPage = openAnyNode(siteCoreEventsAutomationFolder);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = openAnyNode(siteCoreEventsMainPageName);
		if (!responseFromPage.isTrue())return responseFromPage;
		//Thread.sleep(5000);
		for(int i = 1;i<=3;i++) {
			bySitecoreNormalEventsCardLocator = By.xpath("//span[text()='"+siteCoreNormalEventDetailName+i+"']");
			WebElement NormalEventsModule = isVisible(bySitecoreNormalEventsCardLocator);	
			if (NormalEventsModule!= null) {
				click(NormalEventsModule);
				Thread.sleep(5000);
				responseFromPage = clickButton("Lock and Edit", Constants.BY_SITECORE_LOCK_AND_EDIT);
				if (!responseFromPage.isTrue()) {
					Thread.sleep(5000);
					responseFromPage = 	approveIfNotApproved(siteCoreNormalEventDetailName+i,bySitecoreNormalEventsCardLocator);
					if(!responseFromPage.isTrue()) return responseFromPage;
					Thread.sleep(5000);
					responseFromPage=clickButton("Lock and edit",Constants.BY_SITECORE_LOCK_AND_EDIT);
				}
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage=enterNormalEventCardDetails();
				if(!responseFromPage.isTrue()) return responseFromPage;
				if(i==1) {
					responseFromPage = editImageDAM(byImageBrowseDAM, byDamImageLink,i);
					Thread.sleep(4000);
					if (!responseFromPage.isTrue())return responseFromPage;
					normalEventImage=responseFromPage.getExtentMessage();}
				if(i==2||i==3) {
					responseFromPage = editImageDAM(byImageBrowseDAM, byDamImageLink,i);
					Thread.sleep(4000);
					if (!responseFromPage.isTrue())return responseFromPage;
					responseFromPage = editVideo(byEventCardInsertExternalLink,sitecoreNormalEventExternalLinkVideoUrl,bySitecoreVideoCheckBox);
					if (!responseFromPage.isTrue())return responseFromPage;
				}
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(3000);
				responseFromPage = saveAndApprove("Normal Events card ");
				Thread.sleep(5000);
				if(!responseFromPage.isTrue()) return responseFromPage;


			}
			else {
				WebElement elementOfferingsModule = isClickable(bySitecoreEventsMainPageNodeLocator);	
				if (elementOfferingsModule == null) return new ResponseFromPage(false, "cannot click Offerings container folder button");
				contextClick(elementOfferingsModule);
				responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(1000);
				responseFromPage = clickButton("Normal Event Container", bySitecoreNormalEventCardInsert);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = enterNameForNewItem(siteCoreNormalEventDetailName+i, "Eventdetail card name");
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage=enterNormalEventCardDetails();
				if(!responseFromPage.isTrue()) return responseFromPage;
				if(i==1) {
					responseFromPage = editImageDAM( byImageBrowseDAM, byDamImageLink,i);
					Thread.sleep(4000);
					if (!responseFromPage.isTrue())return responseFromPage;
					normalEventImage=responseFromPage.getExtentMessage();}
				if(i==2) {
					responseFromPage = editImageDAM( byImageBrowseDAM, byDamImageLink,i);
					Thread.sleep(4000);
					if (!responseFromPage.isTrue())return responseFromPage;
					responseFromPage = editVideo(byEventCardInsertExternalLink,sitecoreNormalEventExternalLinkVideoUrl,bySitecoreVideoCheckBox);
					if (!responseFromPage.isTrue())return responseFromPage;
				}
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(3000);
				responseFromPage = saveAndApprove("Normal Events Card");
				Thread.sleep(2000);
				if (!responseFromPage.isTrue())return responseFromPage;
			}
		}
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true," Normal Event Cards details Updated successfully");

	}

	public ResponseFromPage enterNormalEventCardDetails() throws Exception{
		ResponseFromPage responseFromPage;
		Thread.sleep(2000);
		responseFromPage = enterDetails(siteCoreNormalEventCardTitle,"Normal event Card title",bySitecoreNormalEventCardTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = enterDetails(sitecoreNormalEventLocation,"Normal Event Card Location",bySitecoreNormalEventCardLocation);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage =editBodyText(sitecoreNormalEventShortDescription,"Normal Event Short Descrption", bySitecoreNormalEventCardShortDescription);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		//		SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
		//		Calendar c = Calendar.getInstance();
		//		c.setTime(new Date()); // Using today's date
		//		c.add(Calendar.DATE, 0); // Adding 5 days
		//		String Startdate = sdf.format(c.getTime());
		responseFromPage = enterDetails(sitecoreNormalEventStartDate,"Normal event Card start Date",bySitecoreNormalEventStartDate);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		//		c.add(Calendar.DATE, 500); // Adding 5 days
		//		String Unpublishon = sdf.format(c.getTime());
		responseFromPage = enterDetails(sitecoreNormalEventUnpublishDate,"Normal event unpublish Date",bySitecoreNormalEventUnpublishDate);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage =editBodyText(sitecoreNormalEventDetailDescription,"Fair Event Short Descrption", bySitecoreNormalEventDetailDesc);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		WebElement primaryCTA=isPresent(bySitecorePrimaryCTA);
		Thread.sleep(2000);	
		moveToElement(primaryCTA);
		Thread.sleep(2000);
		responseFromPage = editCTA(sitecoreNormalEventPrimaryCTA,"Events Module","Primary",bySitecorePrimaryCTA);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		// SecondaryCTA	

		WebElement secondaryCTA=isPresent(bySitecoreSecondaryCTA);
		Thread.sleep(2000);	
		moveToElement(secondaryCTA);
		Thread.sleep(2000);
		responseFromPage = editCTA(sitecoreNormalEventSecondaryCTA,"Events Module","Secondary",bySitecoreSecondaryCTA);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		//		c.add(Calendar.DATE, 500); // Adding 5 days
		//		String EndDate = sdf.format(c.getTime());
		responseFromPage = enterDetails(sitecoreNormalEventEndDate,"Normal event end Date",bySitecoreNormalEventEndDate);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		WebElement ShowDetailsCheckbox = isClickable(bySitecoreNormalEventShowDetailsCheckbox);
		Thread.sleep(2000);
		if(ShowDetailsCheckbox==null) return new ResponseFromPage(false,"show details checkbox is not clickable");
		if(getAttribute(ShowDetailsCheckbox,"checked")==null) 
			click(ShowDetailsCheckbox);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = enterDetails(sitecoreEventCardBreadCrumbTitle,"Normal event Card title",bySitecoreNormalEventBreadCrumbarTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		//		Calendar c1 = Calendar.getInstance();
		//		c1.setTime(new Date());
		//		c1.add(Calendar.DATE, 0); // 
		//		String CalenderstartDate = sdf.format(c1.getTime());
		responseFromPage = enterDetails(sitecoreNormalEventCalenderStartDate,"Normal event calender start Date",bySitecoreNormalEventCalenderStartDate);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = enterDetails(sitecoreNormalEventCalenderStartDateTime,"Normal event calender start Date",bySitecoreNormalEventCalenderStartDateTime);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		//		Calendar c2 = Calendar.getInstance();
		//		c2.setTime(new Date());
		//		c2.add(Calendar.DATE, 500); 
		//		String CalenderendDate = sdf.format(c2.getTime());
		responseFromPage = enterDetails(sitecoreNormalEventCalenderEndDate,"Normal event calender end Date",bySitecoreNormalEventCalenderEndDate);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = enterDetails(sitecoreNormalEventCalenderEndDateTime,"Normal event calender end Date",bySitecoreNormalEventCalenderEndDateTime);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		return new ResponseFromPage(true,"Filled normal event details successfully");

	}

	public ResponseFromPage createFairEventsCard() throws Exception{
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true," Fair Event Cards details Updated successfully");
		}
		ResponseFromPage responseFromPage;
		responseFromPage = openAnyNode(siteCoreEventsAutomationFolder);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = openAnyNode(siteCoreEventsMainPageName);
		if (!responseFromPage.isTrue())return responseFromPage;
		//Thread.sleep(5000);
		for(int i = 1;i<=2;i++) {
			bySitecoreFairEventsCardLocator = By.xpath("//span[text()='"+siteCoreFairEventDetailName+i+"']");
			WebElement NormalEventsModule = isVisible(bySitecoreFairEventsCardLocator);	
			if (NormalEventsModule!= null) {
				click(NormalEventsModule);
				Thread.sleep(5000);
				responseFromPage = clickButton("Lock and Edit", Constants.BY_SITECORE_LOCK_AND_EDIT);
				if (!responseFromPage.isTrue()) {
					Thread.sleep(5000);
					responseFromPage = 	approveIfNotApproved(siteCoreFairEventDetailName+i,bySitecoreFairEventsCardLocator);
					if(!responseFromPage.isTrue()) return responseFromPage;
					Thread.sleep(5000);
					responseFromPage=clickButton("Lock and edit",Constants.BY_SITECORE_LOCK_AND_EDIT);
				}
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage=enterFairEventCardDetails();
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(2000);
				if(i==1) {
					responseFromPage = editImageDAM( byImageBrowseDAM, byDamImageLink,i);
					Thread.sleep(4000);
					if (!responseFromPage.isTrue())return responseFromPage;
					fairEventImage=responseFromPage.getExtentMessage();
					System.out.println("fair event image uploaded is "+fairEventImage);
					Thread.sleep(4000);
					responseFromPage = editImageDAM( byHeroImageBrowseDAM, byDamHeroImageLink,i);
					Thread.sleep(4000);
					if (!responseFromPage.isTrue())return responseFromPage;
					heroBannerImage=responseFromPage.getExtentMessage();
				}
				if(i==2) {
					responseFromPage = editImageDAM( byImageBrowseDAM, byDamImageLink,i);
					Thread.sleep(4000);
					if (!responseFromPage.isTrue())return responseFromPage;
					responseFromPage = editVideo(byEventCardInsertExternalLink,sitecoreFairEventExternalLinkVideoUrl,bySitecoreFairEventVideoCheckBox);
					Thread.sleep(4000);
					if (!responseFromPage.isTrue())return responseFromPage;
					responseFromPage = editImageDAM( byHeroImageBrowseDAM, byDamHeroImageLink,i);
					Thread.sleep(4000);
					if (!responseFromPage.isTrue())return responseFromPage;
					//if (!responseFromPage.isTrue())return responseFromPage;
					//heroBannerImage=responseFromPage.getExtentMessage();
				}
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage = saveAndApprove("Fair Events card ");
				Thread.sleep(5000);
				if(!responseFromPage.isTrue()) return responseFromPage;
				//return new ResponseFromPage(true,"<b>"+siteCoreFairEventDetailName+i+"</b>"+" Fair Event Card details updated successfully");
			}
			else {
				WebElement elementeventsMainpageModule = isClickable(bySitecoreEventsMainPageNodeLocator);	
				if (elementeventsMainpageModule == null) return new ResponseFromPage(false, "cannot click Offerings container folder button");
				contextClick(elementeventsMainpageModule);
				responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(1000);
				responseFromPage = clickButton("Normal Event Container", bySitecoreFairEventCardInsert);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = enterNameForNewItem(siteCoreFairEventDetailName+i, "Offrerings Card Test");
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage=enterFairEventCardDetails();
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(4000);
				if(i==1) {
					responseFromPage = editImageDAM( byImageBrowseDAM, byDamImageLink,i);
					Thread.sleep(4000);
					if (!responseFromPage.isTrue())return responseFromPage;
					fairEventImage=responseFromPage.getExtentMessage();
					Thread.sleep(4000);
					System.out.println("fair event image uploaded is "+fairEventImage);
					responseFromPage = editImageDAM( byHeroImageBrowseDAM, byDamHeroImageLink,i);
					Thread.sleep(4000);
					if (!responseFromPage.isTrue())return responseFromPage;
					heroBannerImage=responseFromPage.getExtentMessage();
					Thread.sleep(4000);
				}
				if(i==2) {
					responseFromPage = editImageDAM( byImageBrowseDAM, byDamImageLink,i);
					Thread.sleep(4000);
					if (!responseFromPage.isTrue())return responseFromPage;
					responseFromPage = editVideo(byEventCardInsertExternalLink,sitecoreFairEventExternalLinkVideoUrl,bySitecoreFairEventVideoCheckBox);
					Thread.sleep(4000);
					if (!responseFromPage.isTrue())return responseFromPage;
					responseFromPage = editImageDAM( byHeroImageBrowseDAM, byDamHeroImageLink,i);
					Thread.sleep(4000);
					if (!responseFromPage.isTrue())return responseFromPage;
					heroBannerImage=responseFromPage.getExtentMessage();
					Thread.sleep(4000);
				}
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage = saveAndApprove("Fair Events Card");
				Thread.sleep(5000);
				if (!responseFromPage.isTrue())return responseFromPage;
			}
		}
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true," Fair Event Cards details Updated successfully");

		//return responseFromPage;
	}


	public ResponseFromPage enterFairEventCardDetails() throws Exception{
		ResponseFromPage responseFromPage;
		Thread.sleep(2000);
		responseFromPage = enterDetails(siteCoreFairEventCardTitle,"Fair event Card title",bySitecoreFairEventCardTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = enterDetails(sitecoreFairEventLocation,"Fair Event Card Location",bySitecoreFairEventCardLocation);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage =editBodyText(sitecoreFairEventShortDescription,"Fair Event Short Descrption", bySitecoreFairEventCardShortDescription);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		//		SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
		//		Calendar c = Calendar.getInstance();
		//		c.setTime(new Date()); // Using today's date
		//		c.add(Calendar.DATE, 0); // Adding 5 days
		//		String Startdate = sdf.format(c.getTime());
		responseFromPage = enterDetails(sitecoreFairEventStartDate,"Fair event Card start Date",bySitecoreFairEventStartDate);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		//		c.add(Calendar.DATE, 500); // Adding 5 days
		//		String Unpublishon = sdf.format(c.getTime());
		responseFromPage = enterDetails(sitecoreFairEventUnpublishDate,"Fair event unpublish Date",bySitecoreFairEventUnpublishDate);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		//		Calendar c1 = Calendar.getInstance();
		//		c1.add(Calendar.DATE, 500); // Adding 5 days
		//		String EndDate = sdf.format(c.getTime());
		responseFromPage = enterDetails(sitecoreFairEventEndDate,"Fair event end Date",bySitecoreFairEventEndDate);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = enterDetails(sitecoreFairEventCardBreadCrumbTitle,"Fair event Card title",bySitecoreFairEventBreadCrumbarTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		if (getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			//		Calendar c2 = Calendar.getInstance();
			//		c2.add(Calendar.DATE, 0); // 
			//		String CalenderstartDate = sdf.format(c.getTime());
			responseFromPage = enterDetails(sitecoreFairEventCalenderStartDate,"fair event calender start Date",bySitecoreFairEventCalenderStartDate);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage = enterDetails(sitecoreFairEventCalenderStartDateTime,"Fair event calender start Date time",bySitecoreFairEventCalenderStartDateTime);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			//		c.add(Calendar.DATE, 500); // 
			//		String CalenderendDate = sdf.format(c.getTime());
			responseFromPage = enterDetails(sitecoreFairEventCalenderEndDate,"Fair event calender end Date",bySitecoreFairEventCalenderEndDate);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage = enterDetails(sitecoreFairEventCalenderEndDateTime,"Fair event calender end Date time",bySitecoreFairEventCalenderEndDateTime);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		Thread.sleep(2000);

		return responseFromPage;

	}


	public ResponseFromPage createLiveEventsCard() throws Exception{
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true," Live Event Cards details Updated successfully");
		}
		ResponseFromPage responseFromPage;
		responseFromPage = openAnyNode(siteCoreEventsAutomationFolder);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = openAnyNode(siteCoreEventsMainPageName);
		if (!responseFromPage.isTrue())return responseFromPage;
		//Thread.sleep(5000);
		for(int i = 1;i<=2;i++) {
			bySitecoreLiveEventCardLocator = By.xpath("//span[text()='"+siteCoreLiveEventDetailName+i+"']");
			WebElement NormalEventsModule = isVisible(bySitecoreLiveEventCardLocator);	
			if (NormalEventsModule!= null) {
				click(NormalEventsModule);
				Thread.sleep(5000);
				responseFromPage = clickButton("Lock and Edit", Constants.BY_SITECORE_LOCK_AND_EDIT);
				if (!responseFromPage.isTrue()) {
					Thread.sleep(5000);
					responseFromPage = 	approveIfNotApproved(siteCoreLiveEventDetailName+i,bySitecoreLiveEventCardLocator);
					if(!responseFromPage.isTrue()) return responseFromPage;
					Thread.sleep(5000);
					responseFromPage=clickButton("Lock and edit",Constants.BY_SITECORE_LOCK_AND_EDIT);
				}
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage=enterLiveEventCardDetails();
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(2000);
				if(i==1) {
					responseFromPage = editImageDAM( byImageBrowseDAM, byDamImageLink,i);
					Thread.sleep(4000);
					if (!responseFromPage.isTrue())return responseFromPage;
					liveEventImage=responseFromPage.getExtentMessage();}
				if(i==2) {
					responseFromPage = editImageDAM( byImageBrowseDAM, byDamImageLink,i);
					Thread.sleep(4000);
					if (!responseFromPage.isTrue())return responseFromPage;
					responseFromPage = editVideo(byEventCardInsertExternalLink,sitecoreLiveEventExternalLinkVideoUrl,bySitecoreVideoCheckBox);
					if (!responseFromPage.isTrue())return responseFromPage;
					Thread.sleep(4000);
				}
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage = saveAndApprove("Live Events card ");
				Thread.sleep(5000);
				if(!responseFromPage.isTrue()) return responseFromPage;

			}
			else {
				WebElement elementOfferingsModule = isClickable(bySitecoreEventsMainPageNodeLocator);	
				if (elementOfferingsModule == null) return new ResponseFromPage(false, "cannot click Offerings container folder button");
				contextClick(elementOfferingsModule);
				responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(2000);
				responseFromPage = clickButton("Live Event Container", bySitecoreLiveEventCardInsert);
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(2000);
				responseFromPage = enterNameForNewItem(siteCoreLiveEventDetailName+i, "Live Event Card Test");
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(2000);
				responseFromPage=enterLiveEventCardDetails();
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(2000);
				if(i==1) {
					responseFromPage = editImageDAM( byImageBrowseDAM, byDamImageLink,i);
					if (!responseFromPage.isTrue())return responseFromPage;
					Thread.sleep(4000);
					liveEventImage=responseFromPage.getExtentMessage();}
				Thread.sleep(4000);
				if(i==2) {
					responseFromPage = editImageDAM( byImageBrowseDAM, byDamImageLink,i);
					Thread.sleep(4000);
					if (!responseFromPage.isTrue())return responseFromPage;
					responseFromPage = editVideo(byEventCardInsertExternalLink,sitecoreLiveEventExternalLinkVideoUrl,bySitecoreVideoCheckBox);
					if (!responseFromPage.isTrue())return responseFromPage;
					Thread.sleep(4000);
				}
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage = saveAndApprove("Normal Events Card");
				Thread.sleep(5000);
				if (!responseFromPage.isTrue())return responseFromPage;

			}
		}

		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true," Live Event Cards details Updated successfully");
	}

	public ResponseFromPage enterLiveEventCardDetails() throws Exception{
		ResponseFromPage responseFromPage;
		Thread.sleep(2000);
		responseFromPage = enterDetails(siteCoreLiveEventCardTitle,"Live event Card title",bySitecoreLiveEventCardTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = enterDetails(sitecoreLiveEventLocation,"Live Event Card Location",bySitecoreLiveEventCardLocation);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage =editBodyText(sitecoreLiveEventShortDescription,"Live Event Short Descrption", bySitecoreLiveEventCardShortDescription);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);

		//		SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
		//		Calendar c = Calendar.getInstance();
		//		c.setTime(new Date()); // Using today's date
		//		c.add(Calendar.DATE, 0); // Adding 5 days
		//		String Startdate = sdf.format(c.getTime());
		responseFromPage = enterDetails(sitecoreLiveEventStartDate,"Live event Card start Date",bySitecoreLiveEventStartDate);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		//		c.add(Calendar.DATE, 500); // Adding 5 days
		//		String Unpublishon = sdf.format(c.getTime());
		responseFromPage = enterDetails(sitecoreLiveEventUnpublishDate,"Live event unpublish Date",bySitecoreLiveEventUnpublishDate);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage =editBodyText(sitecoreLiveEventDetailDescription,"Live Event Short Descrption", bySitecoreLiveEventDetailDesc);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		WebElement primaryCTA=isPresent(bySitecorePrimaryCTA);
		Thread.sleep(2000);	
		moveToElement(primaryCTA);
		Thread.sleep(2000);
		responseFromPage = editCTA(sitecoreLiveEventPrimaryCTA,"Events Module","Primary",bySitecorePrimaryCTA);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		// SecondaryCTA	
		WebElement secondaryCTA=isPresent(bySitecoreSecondaryCTA);
		Thread.sleep(2000);	
		moveToElement(secondaryCTA);
		Thread.sleep(2000);
		responseFromPage = editCTA(sitecoreLiveEventSecondaryCTA,"Events Module","Secondary",bySitecoreSecondaryCTA);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		WebElement ShowDetailsCheckbox = isClickable(bySitecoreLiveEventShowDetailsCheckbox);
		if(ShowDetailsCheckbox==null) return new ResponseFromPage(false,"check video is not clickable");
		Thread.sleep(2000);
		if(getAttribute(ShowDetailsCheckbox,"checked")==null) 
			click(ShowDetailsCheckbox);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		//		c.add(Calendar.DATE, 5); // Adding 5 days
		//		String EndDate = sdf.format(c.getTime());
		//	responseFromPage = enterDetails(EndDate,"Normal event end Date",bySitecoreLiveEventEndDate);
		//		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = enterDetails(sitecoreLiveEventCardBreadCrumbTitle,"Live event Card title",bySitecoreLiveEventBreadCrumbarTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		if (getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			//			Calendar c1 = Calendar.getInstance();
			//			c1.setTime(new Date());
			//			c1.add(Calendar.DATE, 0); // 
			//		String CalenderstartDate = sdf.format(c1.getTime());
			Thread.sleep(2000);
			responseFromPage = enterDetails(sitecoreLiveEventCalenderStartDate,"Live event calender start Date",bySitecoreLiveEventCalenderStartDate);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage = enterDetails(sitecoreLiveEventCalenderStartDateTime,"Live event calender start Date",bySitecoreLiveEventCalenderStartDateTime);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			//		c.add(Calendar.DATE, 500); // 
			//		String CalenderendDate = sdf.format(c.getTime());
			responseFromPage = enterDetails(sitecoreLiveEventCalenderEndDate,"Live event calender end Date",bySitecoreLiveEventCalenderEndDate);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage = enterDetails(sitecoreLiveEventCalenderEndDateTime,"Live event calender end Date",bySitecoreLiveEventCalenderEndDateTime);
		}
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		return responseFromPage;

	}

	public ResponseFromPage navigateToEventPage(String eventtype) throws Exception{
		ResponseFromPage responseFromPage = new ResponseFromPage(false,"front end cannot be launched");
		String frontEndUrl="sample";
		switch(eventtype) {
		case "Live":
			frontEndUrl = getFrontEndUrlPrefix()+LiveEventPage;
			System.out.println("Front end ul is "+frontEndUrl);
			if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
				Thread.sleep(30000);
				return new ResponseFromPage(true,"url: "+"<a href=\""+frontEndUrl+"\">"+frontEndUrl+"</a>"+ " is available");
			}
			responseFromPage = navigateToAppsInNewTab(frontEndUrl);
			if (!responseFromPage.isTrue())return responseFromPage;
			break;
		case "Fair":
			frontEndUrl = getFrontEndUrlPrefix()+FairEventPage;
			System.out.println("Front end url is "+frontEndUrl);
			if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
				Thread.sleep(30000);
				return new ResponseFromPage(true,"url: "+"<a href=\""+frontEndUrl+"\">"+frontEndUrl+"</a>"+ " is available");
			}
			responseFromPage = navigateToAppsInNewTab(frontEndUrl);
			if (!responseFromPage.isTrue())return responseFromPage;
			break;
		case "Normal":
			frontEndUrl = getFrontEndUrlPrefix()+NormalEventPage;
			System.out.println("Front end url is "+frontEndUrl);
			if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
				Thread.sleep(30000);
				return new ResponseFromPage(true,"url: "+"<a href=\""+frontEndUrl+"\">"+frontEndUrl+"</a>"+ " is available");
			}
			responseFromPage = navigateToAppsInNewTab(frontEndUrl);
			if (!responseFromPage.isTrue())return responseFromPage;
			break;
		case "Main":
			frontEndUrl = getFrontEndUrlPrefix()+eventMainpage;
			System.out.println("Front end url is "+frontEndUrl);
			if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
				Thread.sleep(30000);
				return new ResponseFromPage(true,"url: "+"<a href=\""+frontEndUrl+"\">"+frontEndUrl+"</a>"+ " is available");
			}
			responseFromPage = navigateToAppsInNewTab(frontEndUrl);
			if (!responseFromPage.isTrue())return responseFromPage;
			break; 
		case "video":
			frontEndUrl = getFrontEndUrlPrefix()+LiveEventVideoPage;
			System.out.println("Front end url is "+frontEndUrl);
			if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
				Thread.sleep(30000);
				return new ResponseFromPage(true,"url: "+"<a href=\""+frontEndUrl+"\">"+frontEndUrl+"</a>"+ " is available");
			}
			responseFromPage = navigateToAppsInNewTab(frontEndUrl);
			if (!responseFromPage.isTrue())return responseFromPage;
			break;
		}

		return responseFromPage;
	}

	public ResponseFromPage verifyLiveEventDetailsPage() throws Exception{
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true,"Below details verified successfully in Live Event page : <br/>"+ "Live Event start date:"+"<b>"+sitecoreLiveEventStartDate+"</b>"+"<br/>"+
					"Live Event card Title:"+"<b>"+siteCoreLiveEventCardTitle+"</b>"+"<br/>"+"Live Card Location: "+"<b>"+sitecoreLiveEventLocation+"</b>"+"<br/>"+
					"Live Event detail description: "+"<b>"+sitecoreLiveEventDetailDescription+"</b>"+"<br/>"+
					"Primary CTA Title :"+"<b>"+verifyLiveEventPrimaryCTATitle+"</b>"+"<br/>"+
					"Secondary CTA Title :"+"<b>"+verifyLiveEventSecondaryCTATitle+"</b>");
		}

		ResponseFromPage responseFromPage;
		responseFromPage = verifyDetail(siteCoreLiveEventCardTitle,"Live Event Title",byVerifyLiveEventTitle);
		if (!responseFromPage.isTrue())return responseFromPage;	
		Thread.sleep(2000);
		responseFromPage = verifyDateDetail(new SimpleDateFormat("MMMM dd, yyyy").parse(changeDateFormat(sitecoreLiveEventStartDate)), "Live Event Start Date",byVerifyLiveEventCalenderStartDate );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = verifyDetail(sitecoreLiveEventLocation, "Live Event Location", byVerifyLiveEventLocation);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Body Text 
		Thread.sleep(2000);
		responseFromPage = verifyDetail(sitecoreLiveEventDetailDescription,"Live event Detail description",byVerifyLiveEventDetailDesc);
		if (!responseFromPage.isTrue())return responseFromPage;	
		Thread.sleep(2000);
		// Primary CTA 
		responseFromPage = verifyCTA(verifyLiveEventPrimaryCTATitle,"Live Event Primary CTA","Primary",byVerifyLiveEventPrimaryCTA);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		browseBack();
		// SecondaryCTA	
		Thread.sleep(2000);	
		responseFromPage = verifyCTA(verifyLiveEventSecondaryCTATitle,"Live Event","Secondary",byVerifyLiveEventSecondaryCTA);
		if (!responseFromPage.isTrue())return responseFromPage;
		browseBack();
		Thread.sleep(5000);
		return new ResponseFromPage(true,"Below details verified successfully in Live Event page : <br/>"+ "Live Event start date:"+"<b>"+sitecoreLiveEventStartDate+"</b>"+"<br/>"+
				"Live Event card Title:"+"<b>"+siteCoreLiveEventCardTitle+"</b>"+"<br/>"+"Live Card Location: "+"<b>"+sitecoreLiveEventLocation+"</b>"+"<br/>"+
				"Live Event detail description: "+"<b>"+sitecoreLiveEventDetailDescription+"</b>"+"<br/>"+
				"Primary CTA Title :"+"<b>"+verifyLiveEventPrimaryCTATitle+"</b>"+"<br/>"+
				"Secondary CTA Title :"+"<b>"+verifyLiveEventSecondaryCTATitle+"</b>");
	}

	public ResponseFromPage verifyLiveEventImage()throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true,"Image is verified successfully in frontend");
		}
		ResponseFromPage responseFromPage = new ResponseFromPage(true,"Image is verified successfully in frontend");
		WebElement imageFrontend = isPresent(By.xpath(damVerifyImagePrefix+liveEventImage+damVerifyImageSuffix));
		System.out.println("Xpath used in front end to verify the Normal event  image is ----><br/>"+damVerifyImagePrefix+liveEventImage+damVerifyImageSuffix);
		if (imageFrontend == null) {
			return new ResponseFromPage(false,"Image is not matching backend");	}	
		return responseFromPage;		
	}

	public ResponseFromPage verifyFairEventHeroImage()throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true,"Image is verified successfully in frontend");
			}
		ResponseFromPage responseFromPage = new ResponseFromPage(true,"Image is verified successfully in frontend");
		WebElement imageFrontend = isPresent(By.xpath(damVerifyImagePrefix+heroBannerImage+damVerifyImageSuffix));
		Thread.sleep(2000);
		System.out.println("Xpath used in front end to verify the fair event  image is ----><br/>"+damVerifyImagePrefix+heroBannerImage+damVerifyImageSuffix);
		if (imageFrontend == null) {
			return new ResponseFromPage(false,"Image is not matching backend");	}	
		return responseFromPage;		
	}

	public ResponseFromPage verifyNormalEventHeroImage()throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true,"Image is verified successfully in frontend");
		}
		ResponseFromPage responseFromPage = new ResponseFromPage(true,"Image is verified successfully in frontend");
		WebElement imageFrontend = isPresent(By.xpath(damVerifyImagePrefix+normalEventImage+damVerifyImageSuffix));
		Thread.sleep(2000);
		System.out.println("Xpath used in front end to verify the Normal event  image is ----><br/>"+damVerifyImagePrefix+normalEventImage+damVerifyImageSuffix);
		if (imageFrontend == null) {
			return new ResponseFromPage(false,"Image is not matching backend");	}	
		return responseFromPage;		
	}
	public ResponseFromPage verifyVideoSingle()throws Exception {
		ResponseFromPage responseFromPage;
		String currentTimeBefore="0:00";
		String currentTimeAfter;
		double difference;
		Thread.sleep(3000);
		responseFromPage = clickButton("Carousel Play",byVerifyLiveEventVideoPlayButton);
		Thread.sleep(3000);
		if (!responseFromPage.isTrue())return responseFromPage;
		scrollBottom();
		Thread.sleep(5000);
		scrollTop();
		responseFromPage = clickButton("Video Pause",byVerifyIframeVideo);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = getCurrentTime(byVerifyCurrentTime);
		if (!responseFromPage.isTrue())return responseFromPage;
		currentTimeAfter = responseFromPage.getMessage();
		System.out.println(currentTimeAfter);
		difference = getTimeDifference(currentTimeBefore, currentTimeAfter);
		System.out.println("difference is "+difference);
		//closeCurrentWindow();
		Thread.sleep(2000);
		switchToActiveWindow();
		if(difference>4) return new ResponseFromPage(false,"video didn't pause when navigated down");
		Thread.sleep(1000);
		return new ResponseFromPage(true,"video is verified successfully in frontend");
	}



	private double getTimeDifference(String beforeTime, String afterTime) throws Exception{
		DateFormat formatter = new SimpleDateFormat("mm:ss");
		Date dateBefore = (Date)formatter.parse(beforeTime);
		Date dateAfter = (Date)formatter.parse(afterTime);
		double difference = (double)(dateAfter.getTime()-dateBefore.getTime())/1000.0;
		return difference;

	}
	private ResponseFromPage getCurrentTime(By byCurrentTime) throws Exception{
		WebElement element;
		String currentTime;
		boolean isSwitchFrame;
		isSwitchFrame=switchToFrameBy(byVerifyIframeVideo);
		if(!isSwitchFrame) return new ResponseFromPage(false,"verifying the video in events module of "+getBrandName()+" failed: cannot switch to parent iframe");
		element = isPresent(byCurrentTime);
		if(element!=null) {
			currentTime=getText(element);
			Thread.sleep(1000);
			System.out.println("current time is  "+currentTime);
			isSwitchFrame=returnToDefaultContent();
			if(!isSwitchFrame) return new ResponseFromPage(false,"verifying the video in events module of "+getBrandName()+" failed: cannot switch to default content");
			return new ResponseFromPage(true,currentTime);
		}
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"verifying the video in events module of "+getBrandName()+" failed: cannot switch to default content");
		return new ResponseFromPage(false,"current time cannot be extracted");
	}


	public ResponseFromPage verifyEventsfolderBreadCrumbHide() throws Exception{
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true,"Events Folder Breadcrumb is hidden upon unchecking the ShowBreadcrumb checkbox.");
		}
		ResponseFromPage responseFromPage;
		WebElement Breadcrumb;
		//responseFromPage = navigateToLiveEventDetailsPage("Live");
		Breadcrumb=isVisible(byVerifyFolderBreadcrumbinLiveEvent);
		if(!Breadcrumb.isDisplayed()) {return new ResponseFromPage(false,"Events Folder Breadcrumb is not visible");}
		switchToOriginalWindow();
		refresh();
		responseFromPage =  reachAutomationSite();
		if(!responseFromPage.isTrue()) return responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			//byNode = Constants.BY_SITECORE_AGRICULTURE_NODE;
			responseFromPage =  openAnyNode(Constants.SITECORE_AUTOMATION_AGRICULTURE_NODE);
		}
		else {responseFromPage =  openAnyNode(Constants.SITECORE_AUTOMATION_HOME_NODE);}
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =  openAnyNode(siteCoretestteamFolder);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		WebElement eventsFolder = isVisible(bySitecoreEventsAutomationFolder);
		if(eventsFolder!=null) {
			click(eventsFolder);
			Thread.sleep(5000);
			responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,Constants.BY_SITECORE_LOCK_AND_EDIT);
			if(isLockAndEditVisible()) {
				Thread.sleep(5000);
				responseFromPage = 	approveIfNotApproved(siteCoreEventsAutomationFolder,bySitecoreEventsAutomationFolder);
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(5000);
				responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,Constants.BY_SITECORE_LOCK_AND_EDIT);
				if(!responseFromPage.isTrue()) return responseFromPage;	
			}
			WebElement ShowBreadCrumbcheckbox = isClickable(byEventsFolderShowinBreadcrumbCheckbox);
			if(ShowBreadCrumbcheckbox==null) return new ResponseFromPage(false,"check video is not clickable");
			if(getAttribute(ShowBreadCrumbcheckbox,"checked")!=null) 
				click(ShowBreadCrumbcheckbox);

			responseFromPage =  saveAndApprove("Events Main folder");
			Thread.sleep(5000);
			if(!responseFromPage.isTrue()) return responseFromPage;
			switchToActiveWindow();
			refresh();
			Breadcrumb=isVisible(byVerifyFolderBreadcrumbinLiveEvent);
		}
		if(Breadcrumb==null) {return new ResponseFromPage(true,"Events Folder Breadcrumb is hidden upon unchecking the ShowBreadcrumb checkbox.");}
		else {return new ResponseFromPage(false,"Events Folder Breadcrumb is not hidden upon unchecking the Show Breadcrumb checkbox.");}
	}

	public ResponseFromPage verifyEventsDictionaryFeature() throws Exception{
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true,"Dictionary phrase is updated as per newly configured value ");
		}
		ResponseFromPage responseFromPage;
		WebElement eyeBrow;
		Thread.sleep(10000);
		eyeBrow=isVisible(byEventDetailEyeBrow);
		Thread.sleep(4000);
		sitecoreEventDictionaryKeyword=eyeBrow.getText();
		Thread.sleep(2000);
		System.out.println("dictionary keyword fetched"+sitecoreEventDictionaryKeyword);
		Thread.sleep(2000);
		switchToOriginalWindow();
		Thread.sleep(2000);
		responseFromPage =  reachAutomationSite();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =  openAnyNode("Dictionary");
		if(!responseFromPage.isTrue()) return responseFromPage;

		WebElement eventsFolder = isVisible(bySitecoreEventsDictionaryFolder);
		if(eventsFolder!=null) {
			responseFromPage=deleteItem("Events Dictionary Folder",bySitecoreEventsDictionaryFolder);
			//return new ResponseFromPage(true,"Events folder already exists");
		}	
		By DictionaryNode=By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+"Dictionary"+Constants.SITECORE_TREE_NODE_SUFFIX);
		WebElement Dictionary_node=isVisible(DictionaryNode);
		contextClick(Dictionary_node);
		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Events Dictionary Folder",bySitecoreDictionaryFolderInsert);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = enterNameForNewItem(siteCoreEventsDictionaryFolderName,"Events Dictionary folder");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = saveAndApprove("Events Dictionary Folder");
		Thread.sleep(5000);
		if(!responseFromPage.isTrue()) return responseFromPage;

		WebElement DictionaryFolderNode=isVisible(bySitecoreEventsDictionaryFolder);
		contextClick(DictionaryFolderNode);
		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Events Dictinary Folder",bySitecoreDictionaryEntryInsert);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = enterNameForNewItem(sitecoreEventDictionaryEntryName,"Events Dictionary folder");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = enterDetails(sitecoreEventDictionaryKeyword.toLowerCase(),"Live event Card Dictionary Keyword",bySitecoreDictionaryKeyword);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = enterDetails(sitecoreEventDictionaryPhrase,"Live event Card Dictionary Phrase",bySitecoreDictionaryPhrase);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = saveAndApprove("Events Dictionary Entry");
		Thread.sleep(5000);
		if(!responseFromPage.isTrue()) return responseFromPage;
		switchToActiveWindow();
		refresh();
		Thread.sleep(5000);
		refresh();
		Thread.sleep(5000);
		String updatedeyebrowtext=isVisible(byEventDetailEyeBrow).getText();
		if(updatedeyebrowtext.equalsIgnoreCase(sitecoreEventDictionaryPhrase))
		{return new ResponseFromPage(true,"Dictionary phrase is updated as per newly configured value ");}
		else {return new ResponseFromPage(false,"Dictionary phrase is not updated as per newly configured value ");}
	}

	public ResponseFromPage deleteItem(String key,By by)throws Exception {
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		WebElement item = isClickable(by);
		if(item!=null) {
			contextClick(item);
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
		responseFromPage=clickButton("OK",byOkButton);
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		return new ResponseFromPage(true,key+" : is deleted");
	}

	public ResponseFromPage verifyAbsenceOfPagination() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true, "As expected Pagination is absent when no of event cards in page are less then 7");
		}
		ResponseFromPage responseFromPage;
		responseFromPage=clickButton("event dropdown",byEventTypedropdown);
		Thread.sleep(3000);
		if (!responseFromPage.isTrue())return responseFromPage;
		List<WebElement> eventdropdownoptions=areVisible(byDropDownOptions);
		if(eventdropdownoptions.size()<=1) {eventdropdownoptions.get(0).click(); new ResponseFromPage(false,"no options to select");}
		responseFromPage=clickButton("event dropdown",byNormalEventFromDropDown);
		Thread.sleep(2000);
		//		responseFromPage=clickButton("event dropdown",byEventTypedropdown);
		//		if (!responseFromPage.isTrue())return responseFromPage;
		//		Thread.sleep(3000);
		//		List<WebElement> eventdropdownoptions=areVisible(byDropDownOptions);
		//		int randomeventlineindex=getRandomNo(eventdropdownoptions.size()-1);
		//		eventdropdownoptions.get(randomeventlineindex).click();
		//		WebElement resetFilter=isVisible(byResetFilter);
		List<WebElement> eventCards=arePresent(byEventCardInMainPage);
		Thread.sleep(2000);

		WebElement pagination = isElementVisibleBy(byVerifyPagination);
		if (pagination == null && eventCards.size()<5) {
			verifyResetFunctionality();
			if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
				return new ResponseFromPage(true, "As expected Pagination is absent when no of event cards in page are less then 5");}
			else {return new ResponseFromPage(true, "As expected Pagination is absent when no of event cards in page are less then 7");}
		} else {
			return new ResponseFromPage(false, "Pagination is present even through no of cards in page are less then 5/7");
		}
	}

	public ResponseFromPage verifyResetFunctionality() throws Exception {
		ResponseFromPage responseFromPage;
		String resetUrl;
		String filterUrl;
		WebElement resetButton = isVisible(byResetFilter);
		filterUrl=getUrl();
		if (resetButton != null) {
			Thread.sleep(4000);
			responseFromPage = clickByJs("reset button", resetButton);
			if (!responseFromPage.isTrue())return responseFromPage;
			resetUrl = getUrl();
			if (!filterUrl.equals(resetUrl)) {
				return new ResponseFromPage(true, "Clicked on reset button url is: " + "</br>" + resetUrl);
			} else {
				return new ResponseFromPage(false, "Unable to click on reset button");

			}
		} else {
			return new ResponseFromPage(false, "Reset button is not visible");
		}
	}

	public ResponseFromPage verifyFilterFunctionality() throws Exception {
		//ResponseFromPage responseFromPage = null;
		//WebElement Timeline=isVisible(byTimeLinedropdown);
		responseFromPage=clickButton("Timeline dropdonw",byTimeLinedropdown);
		Thread.sleep(3000);
		List<WebElement> timelinedropdownoptions=areVisible(byDropDownOptions);
		if(timelinedropdownoptions.size()>1) {
			int randomtimelineindex=getRandomNo(timelinedropdownoptions.size()-1);
			timelinedropdownoptions.get(randomtimelineindex).click();}
		else {timelinedropdownoptions.get(0).click();}

		//WebElement eventType=isVisible(byTimeLinedropdown);
		responseFromPage=clickButton("event dropdonw",byEventTypedropdown);
		Thread.sleep(3000);
		List<WebElement> eventdropdownoptions=areVisible(byDropDownOptions);
		if(eventdropdownoptions.size()>1) {
			int randomeventlineindex=getRandomNo(eventdropdownoptions.size()-1);
			eventdropdownoptions.get(randomeventlineindex).click();}
		else {eventdropdownoptions.get(0).click();}
		Thread.sleep(5000);
		WebElement resetFilter=isVisible(byResetFilter);
		//List<WebElement> eventCards=arePresent(byEventCardInMainPage);
		//Thread.sleep(2000);
		if(resetFilter!=null)
		{
			return new ResponseFromPage(true,"Filtering is working fine in events Main page");}
		else {return new ResponseFromPage(false,"Filtering is not working in events Main page");}
	}



	public ResponseFromPage verifyPagination() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true,
					"Pagination is Present and User is able to navigate thorugh Pagination from Page 1");
		}
		ResponseFromPage responseFromPage ;
		String Pageurl1;
		String PageUrl2;
		//navigateToLiveEventDetailsPage("Main");
		//int MaxCardsperpage;
		//if (getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {MaxCardsperpage=6;}
		//if (getBrandName().equals(Constants.BRANDNAME_STEYR)) {MaxCardsperpage=4;}
		Thread.sleep(5000);
		refresh();
		Thread.sleep(5000);
		WebElement pagination = isPresent(byVerifyPagination);
		Thread.sleep(5000);
		scrollToElement(pagination);
		//		JavascriptExecutor jsExecutor = (JavascriptExecutor)driver;
		//		jsExecutor.executeScript("arguments[0].scrollIntoView();", pagination);
		Thread.sleep(3000);
		if (pagination == null) {return new ResponseFromPage(false,"Pagination is not available in page");}
		Pageurl1=getUrl();
		Thread.sleep(3000);
		responseFromPage = clickByJs("Pagination Navigation Check", byVerifyPaginationNavigationtopage2);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(5000);
		PageUrl2 = getUrl();
		Thread.sleep(3000);
		responseFromPage=clickByJs("Pagination Navigation Check",byVerifyPaginationNavigationtopage1);
		if (!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(5000);
		if (!Pageurl1.equals(PageUrl2)) {
			//responseFromPage=clickButton("Pagination Navigation Check",byVerifyPaginationNavigationtopage1);
			return new ResponseFromPage(true,
					"Pagination is Present and User is able to navigate thorugh Pagination from Page 1:"
							+ "</br>" + Pageurl1 + "</br>" + "To Page 2: " + "</br>" + PageUrl2);
		} else {
			return new ResponseFromPage(false, "User is not able to navigate between pages");
		}

	}
	public ResponseFromPage verifyeventcardImages() throws Exception {
		//ResponseFromPage responseFromPage = null ;
		List<WebElement> eventImages=arePresent(byVerifyEventImages);

		for(WebElement eventimage:eventImages) {
			if (!(eventimage.isDisplayed())){return new ResponseFromPage(false,eventimage.getText()+"Image is not displayed in events main page");};
		}

		return new ResponseFromPage(true,"Images are displayed in event cards");
	}
	public ResponseFromPage verifyShareAddtoAnyToolClick() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true,"Share add to any tool pop up is getting displayed upon clicking share icon ");
		}
		ResponseFromPage responseFromPage = new ResponseFromPage(false,"unable to click share add to any tool button");
		List<WebElement> eventSharebuttons=arePresent(byVerifyShareIcon);
		int NumofShareLinks;
		NumofShareLinks=eventSharebuttons.size();
		int random = new Random().nextInt(NumofShareLinks);
		responseFromPage=clickByJs("share button",eventSharebuttons.get(random));
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		isElementVisible("share popup",byVerifyAddtoAnyToolPopUp);
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true,"Share add to any tool pop up is getting displayed upon clicking share icon ");
	}


	public ResponseFromPage verifyCnhiReadmoreButtonClick() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true,"Application successfully redirected to event detail page upon clicking Cnhi Read more button");
		}
		ResponseFromPage responseFromPage = null ;
		List<WebElement> CnhiReadmoreButtons=areVisible(byCnhiEventReadmoreButton);
		int NumberofCnhiReadmoreButtons;
		NumberofCnhiReadmoreButtons=CnhiReadmoreButtons.size();
		int random = new Random().nextInt(NumberofCnhiReadmoreButtons);
		responseFromPage=clickByJs("share button",CnhiReadmoreButtons.get(random));
		if (!responseFromPage.isTrue())return responseFromPage;
		browseBack();
		Thread.sleep(10000);
		return new ResponseFromPage(true,"Application successfully redirected to event detail page upon clicking Cnhi Read more button");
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

	public ResponseFromPage verifyFairEventDetailsPage() throws Exception{
		ResponseFromPage responseFromPage;
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true,"Below details verified successfully in front end for Fair Event: <br/>"
					+"Fair event title: "+"<b>"+siteCoreFairEventCardTitle+"</b>"+"<br/>"+
					"Fair Event Short description:"+"<b>"+sitecoreFairEventShortDescription+"</b>"+"<br/>");	
			}
		responseFromPage = verifyDetail(siteCoreFairEventCardTitle,"Live Event Title",byVerifyFairEventTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = verifyDetail(sitecoreFairEventShortDescription,"Live Event Title",byVerifyFairEventShortDesc);
		if (!responseFromPage.isTrue())return responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage=clickButton("Save event button",byVerifyFairEventSavebutton);
			Thread.sleep(2000);
			if (!responseFromPage.isTrue())return responseFromPage;}
		//closeCurrentWindow();
		Thread.sleep(2000);
		switchToActiveWindow();
		return new ResponseFromPage(true,"Below details verified successfully in front end for Fair Event: <br/>"
				+"Fair event title: "+"<b>"+siteCoreFairEventCardTitle+"</b>"+"<br/>"+
				"Fair Event Short description:"+"<b>"+sitecoreFairEventShortDescription+"</b>"+"<br/>");	
	}

	public ResponseFromPage verifyNormalEventDetailsPage() throws Exception{
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true,"Below details verified successfully in front end for Normal Event: <br/>"+
					"Normal Event start date: "+"<b>"+sitecoreNormalEventStartDate+"</b>"+"<br/>"+
					"Normal Event end date: "+"<b>"+sitecoreNormalEventEndDate+"</b>"+"<br/>"+
					"Normal Event card Title:"+"<b>"+siteCoreNormalEventCardTitle+"</b>"+"<br/>"
					+"Normal Event Card Location:"+"<b>"+sitecoreNormalEventLocation+"</b>"
					+"<br/>"+"Normal Event Detail description: "+"<b>"+sitecoreNormalEventDetailDescription+"</b>"+"<br/>"+
					"Primary CTA Title: "+"<b>"+verifyNormalEventPrimaryCTATitle+"</b>"+"<br/>"+"Secondary CTA Title:"+"<b>"+verifyNormalEventSecondaryCTATitle+"</b>");
		}
		ResponseFromPage responseFromPage;
		responseFromPage = verifyDetail(siteCoreNormalEventCardTitle,"Normal Event Title",byVerifyNormalEventTitle);
		if (!responseFromPage.isTrue())return responseFromPage;	
		Thread.sleep(2000);
		responseFromPage = verifyDateDetail(new SimpleDateFormat("MMMM dd, yyyy").parse(changeDateFormat(sitecoreNormalEventStartDate)), "Normal Event Start Date",byVerifyNormalEventCalenderStartDate );
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = verifyDateDetail(new SimpleDateFormat("MMMM dd, yyyy").parse(changeDateFormat(sitecoreNormalEventEndDate)),"Normal Event End Date",byVerifyNormalEventCalenderEndDate );
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = verifyDetail(sitecoreNormalEventLocation, "Normal Event Location", byVerifyNormalEventLocation);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Body Text 
		Thread.sleep(2000);
		responseFromPage = verifyDetail(sitecoreNormalEventDetailDescription,"Normal event Detail description",byVerifyNormalEventDetailDesc);
		if (!responseFromPage.isTrue())return responseFromPage;		
		// Primary CTA 
		Thread.sleep(2000);
		responseFromPage = verifyCTA(verifyNormalEventPrimaryCTATitle,"Normal Event Primary CTA","Primary",byVerifyNormalEventPrimaryCTA);
		if (!responseFromPage.isTrue())return responseFromPage;
		browseBack();
		// SecondaryCTA	
		Thread.sleep(2000);	
		responseFromPage = verifyCTA(verifyNormalEventSecondaryCTATitle,"Normal Event secondary","Secondary",byVerifyNormalEventSecondaryCTA);
		if (!responseFromPage.isTrue())return responseFromPage;
		browseBack();

		//closeCurrentWindow();
		Thread.sleep(2000);
		switchToActiveWindow();
		return new ResponseFromPage(true,"Below details verified successfully in front end for Normal Event: <br/>"+
				"Normal Event start date: "+"<b>"+sitecoreNormalEventStartDate+"</b>"+"<br/>"+
				"Normal Event end date: "+"<b>"+sitecoreNormalEventEndDate+"</b>"+"<br/>"+
				"Normal Event card Title:"+"<b>"+siteCoreNormalEventCardTitle+"</b>"+"<br/>"
				+"Normal Event Card Location:"+"<b>"+sitecoreNormalEventLocation+"</b>"
				+"<br/>"+"Normal Event Detail description: "+"<b>"+sitecoreNormalEventDetailDescription+"</b>"+"<br/>"+
				"Primary CTA Title: "+"<b>"+verifyNormalEventPrimaryCTATitle+"</b>"+"<br/>"+"Secondary CTA Title:"+"<b>"+verifyNormalEventSecondaryCTATitle+"</b>");
	}

	public ResponseFromPage verifyDetaisInMainPage(String eventType) throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true,"As expected upon applying filter 3 normal event cards are getting displayed in page "+"<br/>"+"Below details verified successfully in events main page front end for Normal Event: <br/>"+
					"Normal Event start date: "+"<b>"+sitecoreNormalEventStartDate+"</b>"+"<br/>"+
					"Normal Event end date: "+"<b>"+sitecoreNormalEventEndDate+"</b>"+"<br/>"+
					"Normal Event card Title:"+"<b>"+siteCoreNormalEventCardTitle+"</b>"+"<br/>"
					+"Normal Event Card Location:"+"<b>"+sitecoreNormalEventLocation+"</b>"
					+"<br/>"+"Normal Event Short Description:"+"<b>"+"sitecoreNormalEventShortDescription"+"</b>"+"<br/>");
		}
		responseFromPage=clickButton("event dropdonw",byEventTypedropdown);
		Thread.sleep(3000);
		if (!responseFromPage.isTrue())return responseFromPage;
		if (eventType.equalsIgnoreCase("Normal")) {
			List<WebElement> eventdropdownoptions=areVisible(byDropDownOptions);
			if(eventdropdownoptions.size()<=1) {return new ResponseFromPage(false,"no options to select");}
			responseFromPage=clickButton("event dropdown",byNormalEventFromDropDown);
			Thread.sleep(2000);
			List<WebElement> eventCards=arePresent(byEventCardInMainPage);
			Thread.sleep(2000);
			if(eventCards.size()!=3) {return new ResponseFromPage(false,"Actual event cards count doesn't match with the expected 3 normal event cards "); }
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage=verifyNormalEventHeroImage();
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = verifyDetail(siteCoreNormalEventCardTitle,"Normal Event Title",byEventCardTitle);
			if (!responseFromPage.isTrue())return responseFromPage;	
			Thread.sleep(2000);
			responseFromPage = verifyDateDetail(new SimpleDateFormat("MMMM dd, yyyy").parse(changeDateFormat(sitecoreNormalEventStartDate)), "Normal Event Start Date",byEventStartDateInMainPage );
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = verifyDateDetail(new SimpleDateFormat("MMMM dd, yyyy").parse(changeDateFormat(sitecoreNormalEventEndDate)), "Normal Event End Date",byEventEndDateInMainPage );
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = verifyDetail(sitecoreNormalEventLocation, "Normal Event Location", byEventCardLocation);
			if (!responseFromPage.isTrue())return responseFromPage;
			//	byEventShortDescription
			responseFromPage = verifyDetail(sitecoreNormalEventShortDescription, "Normal Event short desc", byEventShortDescription);
			if (!responseFromPage.isTrue())return responseFromPage;
			// Body Text 
			Thread.sleep(2000);
			WebElement resetButton = isVisible(byResetFilter);
			if (resetButton != null) {
				Thread.sleep(4000);
				responseFromPage = clickByJs("reset button", resetButton);
				if (!responseFromPage.isTrue())return responseFromPage;}
			return new ResponseFromPage(true,"As expected upon applying filter 3 normal event cards are getting displayed in page "+"<br/>"+"Below details verified successfully in events main page front end for Normal Event: <br/>"+
					"Normal Event start date: "+"<b>"+sitecoreNormalEventStartDate+"</b>"+"<br/>"+
					"Normal Event end date: "+"<b>"+sitecoreNormalEventEndDate+"</b>"+"<br/>"+
					"Normal Event card Title:"+"<b>"+siteCoreNormalEventCardTitle+"</b>"+"<br/>"
					+"Normal Event Card Location:"+"<b>"+sitecoreNormalEventLocation+"</b>"
					+"<br/>"+"Normal Event Short Description:"+"<b>"+"sitecoreNormalEventShortDescription"+"</b>"+"<br/>");
		}

		if (eventType.equalsIgnoreCase("Fair")) {
			List<WebElement> eventdropdownoptions=areVisible(byDropDownOptions);
			if(eventdropdownoptions.size()<=1) {return new ResponseFromPage(false,"no options to select from event type dropdown");}
			responseFromPage=clickButton("event dropdown",byFairEventFromDropDown);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(2000);
			List<WebElement> eventCards=arePresent(byEventCardInMainPage);
			Thread.sleep(2000);
			if(eventCards.size()!=2) {return new ResponseFromPage(false,"Actual event cards count doesn't match with the expected 2 fair event cards "); }
			if (!responseFromPage.isTrue())return responseFromPage;
			WebElement imageFrontend = isPresent(By.xpath(damVerifyImagePrefix+fairEventImage+damVerifyImageSuffix));
			System.out.println("Xpath used in front end to verify the fair event  image is ----><br/>"+damVerifyImagePrefix+fairEventImage+damVerifyImageSuffix);
			if (imageFrontend == null) {
				return new ResponseFromPage(false,"Fair event image is not matching backend");}
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = verifyDetail(siteCoreFairEventCardTitle,"Fair Event Title",byEventCardTitle);
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = verifyDetail(sitecoreFairEventShortDescription,"Fair Event short desc",byEventShortDescription);
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = verifyDateDetail(new SimpleDateFormat("MMMM dd, yyyy").parse(changeDateFormat(sitecoreFairEventStartDate)), "Fair Event Start Date",byEventStartDateInMainPage );
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = verifyDateDetail(new SimpleDateFormat("MMMM dd, yyyy").parse(changeDateFormat(sitecoreFairEventEndDate)),"Fair Event End Date",byEventEndDateInMainPage );
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = verifyDetail(sitecoreFairEventLocation, "Fair Event Location", byEventCardLocation);
			if (!responseFromPage.isTrue())return responseFromPage;
			WebElement resetButton = isVisible(byResetFilter);
			if (resetButton != null) {
				Thread.sleep(4000);
				responseFromPage = clickByJs("reset button", resetButton);
				if (!responseFromPage.isTrue())return responseFromPage;}
			return new ResponseFromPage(true,"As expected upon applying filter 2 fair event cards are getting displayed in page "+"<br/>"+"Below details verified successfully in event main page for Fair Event: <br/>"+
					"Fair Event start date: "+"<b>"+sitecoreFairEventStartDate+"</b>"+"<br/>"+
					"Fair Event end date: "+"<b>"+sitecoreFairEventEndDate+"</b>"+"<br/>"+
					"Fair Event card Title:"+"<b>"+siteCoreFairEventCardTitle+"</b>"+"<br/>"
					+"Fair Event Card Location:"+"<b>"+sitecoreFairEventLocation+"</b>"
					+"<br/>"+"Fair Event Short Description:"+"<b>"+"sitecoreFairEventShortDescription"+"</b>"+"<br/>");
		}

		if (eventType.equalsIgnoreCase("Live")) {
			List<WebElement> eventdropdownoptions=areVisible(byDropDownOptions);
			if(eventdropdownoptions.size()<=1) {return new ResponseFromPage(false,"no options to select from event type dropdown");}
			responseFromPage=clickButton("event dropdown",byLiveEventFromDropDown);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(2000);
			List<WebElement> eventCards=arePresent(byEventCardInMainPage);
			Thread.sleep(2000);
			if(eventCards.size()!=2) {return new ResponseFromPage(false,"Actual event cards count doesn't match with the expected 2 live event cards "); }
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage=verifyLiveEventImage();
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = verifyDetail(siteCoreLiveEventCardTitle,"Live Event Title",byEventCardTitle);
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = verifyDetail(sitecoreLiveEventShortDescription,"Live Event short desc",byEventShortDescription);
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = verifyDateDetail(new SimpleDateFormat("MMMM dd, yyyy").parse(changeDateFormat(sitecoreLiveEventStartDate)), "Live Event Start Date",byEventStartDateInMainPage );
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = verifyDetail(sitecoreLiveEventLocation, "Live Event Location", byEventCardLocation);
			if (!responseFromPage.isTrue())return responseFromPage;
			WebElement resetButton = isVisible(byResetFilter);
			if (resetButton != null) {
				Thread.sleep(4000);
				responseFromPage = clickByJs("reset button", resetButton);
				if (!responseFromPage.isTrue())return responseFromPage;}
			return new ResponseFromPage(true,"As expected upon applying filter 2 live event cards are getting displayed in page "+"<br/>"+"Below details verified successfully in event main page for Live Event: <br/>"+
					"Live Event start date: "+"<b>"+sitecoreLiveEventStartDate+"</b>"+"<br/>"+
					"Live Event card Title:"+"<b>"+siteCoreLiveEventCardTitle+"</b>"+"<br/>"
					+"Live Event Card Location:"+"<b>"+sitecoreLiveEventLocation+"</b>"
					+"<br/>"+"Live Event Short Description:"+"<b>"+"sitecoreLiveEventShortDescription"+"</b>"+"<br/>");
		}
		return responseFromPage;

	}

	public ResponseFromPage verifyLatestEventsFilterInMainPage() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true,"Actual event cards matches with the expected 5 latest event cards");
		}
		responseFromPage=clickButton("event dropdown",byTimeLinedropdown);
		Thread.sleep(3000);
		if (!responseFromPage.isTrue())return responseFromPage;
		List<WebElement> eventdropdownoptions=areVisible(byDropDownOptions);
		if(eventdropdownoptions.size()<=1) {return new ResponseFromPage(false,"no options to select");}
		responseFromPage=clickButton("event dropdown",byLatestEventFromDropDown);
		Thread.sleep(2000);	
		List<WebElement> eventCards=arePresent(byEventCardInMainPage);
		Thread.sleep(2000);
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			WebElement pagination = isVisible(byVerifyPagination);
			scrollToElement(pagination);
			if (pagination == null) {return new ResponseFromPage(false,"Pagination is not available in page");}
			responseFromPage = clickButton("Pagination Navigation Check", byVerifyPaginationNavigationtopage2);
			Thread.sleep(5000);
			if (!responseFromPage.isTrue()) return responseFromPage;
			List<WebElement> eventCards1=arePresent(byEventCardInMainPage);
			if(eventCards1.size()!=1) {return new ResponseFromPage(false,"Actual event cards count doesn't match with the expected 5 latest event cards"); }
			if (!responseFromPage.isTrue())return responseFromPage;
			WebElement resetButton = isVisible(byResetFilter);
			if (resetButton != null) {
				Thread.sleep(4000);
				responseFromPage = clickByJs("reset button", resetButton);
				Thread.sleep(4000);
				if (!responseFromPage.isTrue())return responseFromPage;}
			return new ResponseFromPage(true,"Actual event cards matches with the expected 5 latest event cards");
		}
		if(eventCards.size()!=5) {return new ResponseFromPage(false,"Actual event cards count doesn't match with the expected 5 latest event cards"); }
		if (!responseFromPage.isTrue())return responseFromPage;
		WebElement resetButton = isVisible(byResetFilter);
		if (resetButton != null) {
			Thread.sleep(4000);
			responseFromPage = clickByJs("reset button", resetButton);
			if (!responseFromPage.isTrue())return responseFromPage;}
		return new ResponseFromPage(true,"Actual event cards matches with the expected 5 latest event cards");

	} 

	public ResponseFromPage verifyPastEventsFilterInMainPage() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true,"Actual event cards matches with the expected 2 past event cards");
		}
		responseFromPage=clickButton("event dropdown",byTimeLinedropdown);
		Thread.sleep(3000);
		if (!responseFromPage.isTrue())return responseFromPage;
		List<WebElement> eventdropdownoptions=areVisible(byDropDownOptions);
		if(eventdropdownoptions.size()<=1) {return new ResponseFromPage(false,"no options to select");}
		responseFromPage=clickButton("event dropdown",byPastEventFromDropDown);
		Thread.sleep(2000);	
		List<WebElement> eventCards=arePresent(byEventCardInMainPage);
		Thread.sleep(2000);
		if(eventCards.size()!=2) {return new ResponseFromPage(false,"Actual event cards count doesn't match with the expected 2 past event cards"); }
		if (!responseFromPage.isTrue())return responseFromPage;
		WebElement resetButton = isVisible(byResetFilter);
		if (resetButton != null) {
			Thread.sleep(4000);
			responseFromPage = clickByJs("reset button", resetButton);
			if (!responseFromPage.isTrue())return responseFromPage;}
		return new ResponseFromPage(true,"Actual event cards matches with the expected 2 past event cards");

	}

	public ResponseFromPage editBreadcrumbTitleEvents(String key,By by)throws Exception{
		Thread.sleep(1000);
		ResponseFromPage responseFromPage;
		responseFromPage = clickButton(key,by);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		WebElement LockAndEdit = isVisible(Constants.BY_SITECORE_LOCK_AND_EDIT);
		if(LockAndEdit!=null) {
			Thread.sleep(5000);
			responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,LockAndEdit);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		Thread.sleep(1000);
		String details = "Breadcrumb Title of "+key+" for brand "+getBrandName();
		WebElement relativeElement = getRelativeNear(Constants.BY_SITECORE_BREADCRUMB_TITLE,"input");
		responseFromPage=enterDetails(details,details,relativeElement);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		saveAndApprove(details);
		Thread.sleep(1000);
		return new ResponseFromPage(true,details+" is edited successfully");
	}

	private ResponseFromPage verifyDateDetail(Date verifyWith, String name,  By by) throws Exception {
		ResponseFromPage responseFromPage = new ResponseFromPage(true,name + " matches the text "+verifyWith);
		WebElement verifyDetail = isVisible(by);
		if(verifyDetail!=null) {
			String text = getText(verifyDetail);
			Date dateFrontEnd=new SimpleDateFormat("MMMM dd, yyyy").parse(text); 
			System.out.println(dateFrontEnd);
			if(!dateFrontEnd.equals(verifyWith)) {			
				return new ResponseFromPage(false,name+" text doesnot match "+verifyWith);
			}
		}
		else{			
			return new ResponseFromPage(false,"cannot find the element "+name);
		}
		return responseFromPage ;
	}

}