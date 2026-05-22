package com.utils;

import java.io.FileInputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;

import com.data.ExcelAccess;


public class Constants {	
	private static Field[] fields;
	private static ExcelAccess xlutil;
	public static  String
	pathGenricFile =  "src/main/resources/configurationFile/generic.xlsx",
	MAXIMUM_WAIT_TIME_TO_FIND_ELEMENT = "20",
	MODE_OF_EXECUTION = "offline",
	REPORT_TYPE = "single",
	REPORT_SUITE_NAME = "SiteCoreDefault",
	AUTOMATION_DOWNLOADS_PATH = "C:\\AutomationDownloads\\",
	KICK_OFF_USERS_ENABLE = "yes",
	KICK_OFF_USERS_HOLD_LIMIT = "10",
	NO_OF_USERS_TO_BE_KICKED = "5",
	VIDEO_VERIFICAION_ENABLE="yes",

	//developer
	SITECORE_WINDOW_NUMBER_FOR_BACKEND = "0";
	public static final String
	BRANDNAME_CASE_CE = "Case CE",
	BRANDNAME_CASE_IH = "Case IH",
	BRANDNAME_STEYR = "Steyr",
	BRANDNAME_NEW_HOLLAND = "New Holland",
	BRANDNAME_NEW_HOLLAND_CONSTRUCTION = "New Holland Construction";
	public static  int 
	//general
	MAX_WAIT_TIME_TO_FIND_ELEMENT = Integer.parseInt(MAXIMUM_WAIT_TIME_TO_FIND_ELEMENT),
	//developer	
	SITECORE_WINDOW_FOR_BACKEND = 0;
	public static  String
	EXECUTOR_FILE_PATH = "src/main/resources/ExecutorFile/executor.xlsx",
	EXECUTOR_SHEET_COMPONENTS = "Components",
	CONFIGURATION_FILE_PATH = "src/main/resources/configurationFile/configurationFile.xlsx",
	CONFIGURATION_FILE_PATH_SPLIT_MODULE="src/main/resources/configurationFile/SplitModule.xlsx",
	CONFIGURATION_SHEET_SPLIT_MODULE="SplitModuleConfiguration",
	BYLOCATORS_SHEET_SPLIT_MODULE="SplitModuleByLocator",
	CONFIGURATION_FILE_PATH_LOADER_ICON="src/main/resources/configurationFile/LoadingIcon.xlsx",
	CONFIGURATION_SHEET_LOADER_ICON="LoadingIconConfiguration",
	BYLOCATORS_SHEET_LOADER_ICON="LoadingIconByLocator",
	CONFIGURATION_FILE_PATH_KEEP_IN_TOUCH="src/main/resources/configurationFile/KeepInTouch.xlsx",
	CONFIGURATION_SHEET_KEEP_IN_TOUCH="KeepInTouchConfiguration",
	BYLOCATORS_SHEET_KEEP_IN_TOUCH="KeepInTouchByLocator",
	CONFIGURATION_FILE_PATH_FIND_DEALERS="src/main/resources/configurationFile/FindDealers.xlsx",
	CONFIGURATION_SHEET_FIND_DEALERS="FindDealersConfiguration",
	BYLOCATORS_SHEET_FIND_DEALERS="FindDealersByLocator",
	CONFIGURATION_FILE_PATH_LOGIN="src/main/resources/configurationFile/Login.xlsx",
	CONFIGURATION_SHEET_LOGIN="LoginConfiguration",
	BYLOCATORS_SHEET_LOGIN="LoginByLocator",
	CONFIGURATION_FILE_PATH_PRODUCT_DASHBOARD="src/main/resources/configurationFile/ProductDashboard.xlsx",
	CONFIGURATION_SHEET_PRODUCT_DASHBOARD="ProductDashboardConfiguration",
	BYLOCATORS_SHEET_PRODUCT_DASHBOARD="ProductDashboardByLocator",
	CONFIGURATION_FILE_PATH_CAN_WE_HELP="src/main/resources/configurationFile/CanWeHelp.xlsx",
	CONFIGURATION_SHEET_CAN_WE_HELP="CanWeHelpConfiguration",
	BYLOCATORS_SHEET_CAN_WE_HELP="CanWeHelpByLocator",
	CONFIGURATION_FILE_PATH_USER_EXPERIENCE="src/main/resources/configurationFile/UserExperience.xlsx",
	CONFIGURATION_SHEET_USER_EXPERIENCE="UserExperienceConfiguration",
	BYLOCATORS_SHEET_USER_EXPERIENCE="UserExperienceByLocator",
	CONFIGURATION_FILE_PATH_SITE_SWITCH="src/main/resources/configurationFile/SiteSwitch.xlsx",
	CONFIGURATION_SHEET_SITE_SWITCH="SiteSwitchConfiguration",
	BYLOCATORS_SHEET_SITE_SWITCH="SiteSwitchByLocator",
	CONFIGURATION_FILE_PATH_SUPER_SERIES="src/main/resources/configurationFile/SuperSeries.xlsx",
	CONFIGURATION_SHEET_SUPER_SERIES="SuperSeriesConfiguration",
	BYLOCATORS_SHEET_SUPER_SERIES="SuperSeriesByLocator",
	CONFIGURATION_FILE_PATH_REDIRECTION_FROM_PRODUCT_PAGE="src/main/resources/configurationFile/RedirectionFromProductPage.xlsx",
	CONFIGURATION_SHEET_REDIRECTION_FROM_PRODUCT_PAGE="RedProductPageConfiguration",
	BYLOCATORS_SHEET_REDIRECTION_FROM_PRODUCT_PAGE="RedProductPageByLocator",
	CONFIGURATION_FILE_PATH_REDIRECTION_FROM_EDITORIAL_PAGE="src/main/resources/configurationFile/RedirectionFromEditorialPage.xlsx",
	CONFIGURATION_SHEET_REDIRECTION_FROM_EDITORIAL_PAGE="RedEditorialPageConfiguration",
	BYLOCATORS_SHEET_REDIRECTION_FROM_EDITORIAL_PAGE="RedEditorialPageByLocator",
	CONFIGURATION_FILE_PATH_TEXT_MODULE="src/main/resources/configurationFile/TextModule.xlsx",
	CONFIGURATION_SHEET_TEXT_MODULE="TextModuleConfiguration",
	BYLOCATORS_SHEET_TEXT_MODULE="TextModuleByLocator",
	CONFIGURATION_FILE_PATH_NEWS="src/main/resources/configurationFile/News.xlsx",
	CONFIGURATION_SHEET_NEWS="NewsConfiguration",
	BYLOCATORS_SHEET_NEWS="NewsByLocator",
	CONFIGURATION_FILE_PATH_DEALER_LOCATOR="src/main/resources/configurationFile/DealerLocator.xlsx",
	CONFIGURATION_SHEET_DEALER_LOCATOR="DealerLocatorConfiguration",
	BYLOCATORS_SHEET_DEALER_LOCATOR="DealerLocatorByLocator",
	CONFIGURATION_FILE_PATH_HERO_SECTION="src/main/resources/configurationFile/HeroSection.xlsx",
	CONFIGURATION_SHEET_HERO_SECTION="HeroSectionConfiguration",
	BYLOCATORS_SHEET_HERO_SECTION="HeroSectionByLocator",
	CONFIGURATION_FILE_PATH_SEARCH_AND_FILTER="src/main/resources/configurationFile/SearchAndFilter.xlsx",
	CONFIGURATION_SHEET_SEARCH_AND_FILTER="SearchConfiguration",
	BYLOCATORS_SHEET_SEARCH_AND_FILTER="SearchByLocator",
	CONFIGURATION_FILE_PATH_CONNECT_INEVERY_ASPECT="src/main/resources/configurationFile/ConnectInEveryAspect.xlsx",
	CONFIGURATION_SHEET_CONNECT_INEVERY_ASPECT="ConnectEveryAspectConfiguration",
	BYLOCATORS_SHEET_CONNECT_INEVERY_ASPECT="ConnectEveryAspectSectionByLocator",
	CONFIGURATION_FILE_PATH_HERO_BANNER="src/main/resources/configurationFile/HeroBanner.xlsx",
	CONFIGURATION_SHEET_HERO_BANNER="HeroBannerConfiguration",
	BYLOCATORS_SHEET_HERO_BANNER="HeroBannerByLocator",
	CONFIGURATION_FILE_PATH_SERIES_LISTING="src/main/resources/configurationFile/SeriesListing.xlsx",
	CONFIGURATION_SHEET_SERIESLISTING="SeriesListingConfiguration",
	BYLOCATORS_SHEET_SERIESLISTING="SeriesListingByLocator",
	CONFIGURATION_FILE_PATH_OFFERINGS="src/main/resources/configurationFile/Offerings.xlsx",
	CONFIGURATION_SHEET_OFFERINGS="OfferingsConfiguration",
	BYLOCATORS_SHEET_OFFERINGS="OfferingsByLocator",
	CONFIGURATION_FILE_PATH_PRODUCTFILTER="src/main/resources/configurationFile/ProductFilter.xlsx",
	CONFIGURATION_SHEET_PRODUCTFILTER="ProductFilterConfiguration",
	BYLOCATORS_SHEET_PRODUCTFILTER="ProductFilterByLocator",
	CONFIGURATION_FILE_PATH_CARD_COLUMN_LAYOUT="src/main/resources/configurationFile/CardColumnLayout.xlsx",
	CONFIGURATION_SHEET_CARD_COLUMN_LAYOUT="CardColumnLayoutConfiguration",
	BYLOCATORS_SHEET_CARD_COLUMN_LAYOUT="CardColumnLayoutByLocator",
	CONFIGURATION_FILE_PATH_CUSTOM_HTML="src/main/resources/configurationFile/CustomHtml.xlsx",
	CONFIGURATION_SHEET_CUSTOM_HTML="CustomHtmlConfiguration",
	BYLOCATORS_SHEET_CUSTOM_HTML="CustomHtmlByLocator",
	CONFIGURATION_FILE_PATH_GENERIC_POPUP="src/main/resources/configurationFile/GenericPopup.xlsx",
	CONFIGURATION_SHEET_GENERIC_POPUP="GenericPopupConfiguration",
	BYLOCATORS_SHEET_GENERIC_POPUP="GenericPopupByLocator",
	CONFIGURATION_FILE_PATH_SPECCHECK="src/main/resources/configurationFile/SpecCheck.xlsx",
	CONFIGURATION_SHEET_SPECCHECK="SpecCheckConfiguration",
	BYLOCATORS_SHEET_SPECCHECK="SpecCheckByLocator",
	CONFIGURATION_FILE_PATH_EXPLORE_EQUIPMENT="src/main/resources/configurationFile/ExploreEquipment.xlsx",
	CONFIGURATION_SHEET_EXPLOREEQUIPMENT="ExploreEquipmentConfiguration",
	BYLOCATORS_SHEET_EXPLOREEQUIPMENT="ExploreEquipmentByLocator",
	CONFIGURATION_FILE_PATH_GALLERY_CAROUSELS="src/main/resources/configurationFile/GalleryCarousel.xlsx",
	CONFIGURATION_SHEET_GALLERY_CAROUSELS="GalleryCarouselConfiguration",
	BYLOCATORS_SHEET_GALLERY_CAROUSELS="GalleryCarouselByLocator",
	CONFIGURATION_FILE_PATH_HEADER_FOOTER="src/main/resources/configurationFile/HeaderFooter.xlsx",
	CONFIGURATION_SHEET_HEADER_FOOTER="HeaderFooterConfiguration",
	BYLOCATORS_SHEET_HEADER_FOOTER="HeaderFooterByLocator",
	CONFIGURATION_FILE_PATH_NAVIGATION_BAR="src/main/resources/configurationFile/NavigationBar.xlsx",
	CONFIGURATION_SHEET_NAVIGATION_BAR="NavigationBarConfiguration",
	BYLOCATORS_SHEET_NAVIGATION_BAR="NavigationBarByLocator",
	CONFIGURATION_FILE_PATH_SMALL_QUICK_LINKS="src/main/resources/configurationFile/QuickLinks.xlsx",
	CONFIGURATION_SHEET_QUICK_LINKS="QuickLinksConfiguration",
	BYLOCATORS_SHEET_PRODUCT_QUICK_LINKS="QuickLinksByLocator",
	CONFIGURATION_FILE_PATH_SPECIAL_OFFER="src/main/resources/configurationFile/SpecialOffer.xlsx",
	CONFIGURATION_SHEET_SPECIAL_OFFER="SpecialOfferConfiguration",
	BYLOCATORS_SHEET_SPECIAL_OFFER="SpecialOfferByLocator",
	CONFIGURATION_FILE_PATH_STECHFEATURE="src/main/resources/configurationFile/STechFeature.xlsx",
	CONFIGURATION_SHEET_STECHFEATURE="STechFeatureConfiguration",
	BYLOCATORS_SHEET_STECHFEATURE="STechFeatureByLocator",
	CONFIGURATION_FILE_PATH_BANNER = "src/main/resources/configurationFile/Banner.xlsx",
	CONFIGURATION_SHEET_BANNER = "BannerConfiguration",
	BYLOCATORS_SHEET_BANNER = "BannerByLocator",
	CONFIGURATION_FILE_PATH_DOWNLOAD_BROCHURE = "src/main/resources/configurationFile/DownloadBrochure.xlsx",
	CONFIGURATION_SHEET_DOWNLOAD_BROCHURE = "DownloadBrochureConfiguration",
	BYLOCATORS_SHEET_DOWNLOAD_BROCHURE = "DownloadBrochureByLocator",
	CONFIGURATION_FILE_PATH_SOCIAL_MEDIA = "src/main/resources/configurationFile/SocialMedia.xlsx",
	CONFIGURATION_SHEET_SOCIAL_MEDIA = "SocialMediaConfiguration",
	BYLOCATORS_SHEET_SOCIAL_MEDIA = "SocialMediaByLocator",
	CONFIGURATION_FILE_PATH_CARDCAROUSEL="src/main/resources/configurationFile/CardCarousel.xlsx",
	CONFIGURATION_SHEET_CARDCAROUSEL="CardCarouselConfiguration",
	BYLOCATORS_SHEET_CARDCAROUSEL="CardCarouselByLocator",
	CONFIGURATION_FILE_PATH_HERO_BANNER_CAROUSEL = "src/main/resources/configurationFile/HeroBannerCarousel.xlsx",
	CONFIGURATION_SHEET_HERO_BANNER_CAROUSEL = "HeroBannerCarouselConfiguration",
	BYLOCATORS_SHEET_HERO_BANNER_CAROUSEL = "HeroBannerCarouselByLocator",
	CONFIGURATION_FILE_PATH_LAZYLOAD="src/main/resources/configurationFile/LazyLoad.xlsx",
	CONFIGURATION_SHEET_LAZYLOAD="LazyLoadConfiguration",
	BYLOCATORS_SHEET_LAZYLOAD="LazyLoadByLocator",
	CONFIGURATION_FILE_PATH_BREADCRUMB = "src/main/resources/configurationFile/Breadcrumb.xlsx",
	CONFIGURATION_SHEET_BREADCRUMB = "BreadcrumbConfiguration",
	BYLOCATORS_SHEET_BREADCRUMB = "BreadcrumbByLocator",
	CONFIGURATION_FILE_PATH_NEXT_STEP = "src/main/resources/configurationFile/NextStep.xlsx",
	CONFIGURATION_SHEET_NEXT_STEP = "NextStepConfiguration",
	BYLOCATORS_SHEET_NEXT_STEP = "NextStepByLocator",
	CONFIGURATION_FILE_PATH_SPECIFICATION_TABLE="src/main/resources/configurationFile/SpecificationTable.xlsx",
	CONFIGURATION_SHEET_SPECIFICATION_TABLE = "SpecificationTableConfiguration",
	BYLOCATORS_SHEET_SPECIFICATION_TABLE = "SpecificationTableByLocator",
	CONFIGURATION_FILE_PATH_TABLE = "src/main/resources/configurationFile/Table.xlsx",
	CONFIGURATION_SHEET_TABLE = "TableConfiguration",
	BYLOCATORS_SHEET_TABLE = "TableByLocator",
	CONFIGURATION_FILE_PATH_BUILD_AND_PRICE = "src/main/resources/configurationFile/BuildAndPrice.xlsx",
	CONFIGURATION_SHEET_BUILD_AND_PRICE = "BuildAndPriceConfiguration",
	BYLOCATORS_SHEET_BUILD_AND_PRICE = "BuildAndPriceByLocator",
	CONFIGURATION_FILE_PATH_FEATURES = "src/main/resources/configurationFile/Features.xlsx",
	CONFIGURATION_SHEET_FEATURES = "FeaturesConfiguration",
	BYLOCATORS_SHEET_FEATURES = "FeaturesByLocator",
	CONFIGURATION_FILE_PATH_MEDIA_GALLERY = "src/main/resources/configurationFile/MediaGallery.xlsx",
	CONFIGURATION_SHEET_MEDIA_GALLERY="MediaGalleryConfiguration",
	BYLOCATORS_SHEET_MEDIA_GALLERY="MediaGalleryByLocator",	
	CONFIGURATION_FILE_PATH_ADDTOANYTOOL = "src/main/resources/configurationFile/AddToAnyTool.xlsx",
	CONFIGURATION_SHEET_ADDTOANYTOOL="AddToAnyToolConfiguration",
	BYLOCATORS_SHEET_ADDTOANYTOOL="AddToAnyToolByLocator",
	CONFIGURATION_FILE_PATH_FLOATING_MENU="src/main/resources/configurationFile/FloatingMenu.xlsx",
	CONFIGURATION_SHEET_FLOATING_MENU="FloatingMenuConfiguration",
	BYLOCATORS_SHEET_FLOATING_MENU="FloatingMenuByLocator",
	CONFIGURATION_FILE_PATH_SMALL_HERO_BANNER="src/main/resources/configurationFile/SmallHeroBanner.xlsx",
	CONFIGURATION_SHEET_SMALL_HERO_BANNER="SmallHeroBannerConfiguration",
	BYLOCATORS_SHEET_PRODUCT_SMALL_HERO_BANNER="SmallHeroBannerByLocator",
	CONFIGURATION_FILE_PATH_NEWS_BLOG="src/main/resources/configurationFile/NewsBlog.xlsx",
	CONFIGURATION_SHEET_NEWS_BLOG="NewsBlogConfiguration",
	BYLOCATORS_SHEET_PRODUCT_NEWS_BLOG="NewsBlogByLocator",
	CONFIGURATION_FILE_PATH_CRMFORM="src/main/resources/configurationFile/CrmForm.xlsx",
	CONFIGURATION_SHEET_CRMFORM="CrmFormConfiguration",
	BYLOCATORS_SHEET_CRMFORM="CrmFormByLocator",
	CONFIGURATION_FILE_PATH_MARKETOFORM="src/main/resources/configurationFile/MarketoForm.xlsx",
	CONFIGURATION_SHEET_MARKETOFORM="MarketoFormConfiguration",
	BYLOCATORS_SHEET_MARKETOFORM="MarketoFormByLocator",
	CONFIGURATION_FILE_PATH_MULTISTEPFORM="src/main/resources/configurationFile/MultiStepForm.xlsx",
	CONFIGURATION_SHEET_MULTISTEPFORM="MultiStepFormConfiguration",
	BYLOCATORS_SHEET_MULTISTEPOFORM="MultiStepFormByLocator",
	CONFIGURATION_FILE_PATH_EVENTS="src/main/resources/configurationFile/Events.xlsx",
	CONFIGURATION_SHEET_EVENTS="EventsConfiguration",
	BYLOCATORS_SHEET_EVENTS="EventsByLocator",
	CONFIGURATION_FILE_PATH_SOLUTIONS = "src/main/resources/configurationFile/Solutions.xlsx",
	CONFIGURATION_SHEET_SOLUTIONS = "SolutionsConfiguration",
	BYLOCATORS_SHEET_SOLUTIONS = "SolutionsByLocator",
	//
	BOX_APP_URL ="https://account.box.com/login",
	CONTENT_HUB_LOGIN_URL = "https://cnhi-q-002.sitecorecontenthub.cloud/",
	CONTENT_HUB_LOGIN_USERNAME = "serviceaccount_qa",
	CONTENT_HUB_LOGIN_PASSWORD = "Cnhi@2022!",
	SITECORE_URL="https://qa103-sitecore-cm.azure.cnhind.com/sitecore/login",
	SITECORE_KICK_OFF_USER_URL="https://qa103-sitecore-cm.azure.cnhind.com/sitecore/client/Applications/LicenseOptions/KickUser.aspx",
	SITECORE_DEFAULT_LOGIN_EMAIL_ID="rakesh.reddypala@external.cnhind.com",
	SITECORE_DEFAULT_LOGIN_PASSWORD="@Gi9650037449@Gi",
	SITECORE_CASE_CE_LOGIN_EMAIL_ID="rakesh.reddypala@external.cnhind.com",
	SITECORE_CASE_CE_LOGIN_PASSWORD="@Gi9650037449@Gi",
	SITECORE_CASE_IH_LOGIN_EMAIL_ID="rakesh.reddypala@external.cnhind.com",
	SITECORE_CASE_IH_LOGIN_PASSWORD="@Gi9650037449@Gi",
	SITECORE_STEYR_LOGIN_EMAIL_ID="rakesh.reddypala@external.cnhind.com",
	SITECORE_STEYR_LOGIN_PASSWORD="@Gi9650037449@Gi",
	SITECORE_NEW_HOLLAND_LOGIN_EMAIL_ID="rakesh.reddypala@external.cnhind.com",
	SITECORE_NEW_HOLLAND_LOGIN_PASSWORD="@Gi9650037449@Gi",
	SITECORE_NEW_HOLLAND_CONSTRUCTION_LOGIN_EMAIL_ID="rakesh.reddypala@external.cnhind.com",
	SITECORE_NEW_HOLLAND_CONSTRUCTION_LOGIN_PASSWORD="@Gi9650037449@Gi",
	SITECORE_ADMIN_LOGIN_EMAIL_ID="rakesh.reddypala@external.cnhind.com",
	SITECORE_ADMIN_LOGIN_PASSWORD="@Gi9650037449@Gi",
	SITECORE_ACCOUNT_TYPE_CASE_CE="local",
	SITECORE_ACCOUNT_TYPE_CASE_IH="local",
	SITECORE_ACCOUNT_TYPE_STEYR="local",
	SITECORE_ACCOUNT_TYPE_NEW_HOLLAND="local",
	SITECORE_ACCOUNT_TYPE_NEW_HOLLAND_CONSTRUCTION="local",
	SITECORE_USER_TYPE_CASE_CE="azure",
	SITECORE_USER_TYPE_CASE_IH="azure",
	SITECORE_USER_TYPE_STEYR="azure",
	SITECORE_USER_TYPE_NEW_HOLLAND="azure",
	SITECORE_USER_TYPE_NEW_HOLLAND_CONSTRUCTION="azure",
	

	//Developer
	SITECORE_HOME_PAGE_TITLE="Sitecore Launchpad",
	SITECORE_CONTENTEDITOR_PAGE_TITLE="Content Editor",
	SITECORE_CONTENTEHUB_PAGE_TITLE_BEFORE_LOGIN="Sign in",
	SITECORE_CONTENTEHUB_PAGE_TITLE="Home",
	SITECORE_TREE_NODE_PREFIX="//div[@class='scContentTreeNode']//span[text()='",
	SITECORE_TREE_NODE_SUFFIX="']",
	//General
	SITECORE_AUTOMATION_SITE="Training Site",
	SITECORE_AUTOMATION_SITE_CASE_CE="Training Site",
	SITECORE_AUTOMATION_SITE_CASE_IH="Training Site",
	SITECORE_AUTOMATION_SITE_STEYR="Training Site",
	SITECORE_AUTOMATION_SITE_NEW_HOLLAND="Training Site",
	SITECORE_AUTOMATION_SITE_NEW_HOLLAND_CONSTRUCTION="Training Site",
	//Developer
	SITECORE_AUTOMATION_HOME_NODE="Home",
	SITECORE_AUTOMATION_AGRICULTURE_NODE="agriculture",
	SITECORE_LOCK_AND_EDIT="Lock and edit",
	SITECORE_ADD_HERE = "//span[text()='Add here']",
	SITECORE_ADD_HERE_PREFIX = "(//span[text()='Add here'])",

	//default values
	SITECORE_DEFAULT_BREADCRUMB_TITLE = "default breadcrumb title",
	SITECORE_DEFAULT_EYEBROW = "default eyebrow",
	SITECORE_DEFAULT_TITLE = "default title",
	SITECORE_DEFAULT_PAGE_TITLE = "default page title",
	SITECORE_DEFAULT_SUBTITLE = "default subtitle",
	SITECORE_DEFAULT_SHORTDESCRIPTION = "default short description",
	SITECORE_DEFAULT_DETAILDESCRIPTION = "default detail description",
	SITECORE_DEFAULT_BODYTEXT = "default body text",
	SITECORE_DEFAULT_BACKGROUNDCOLOR = "Black_rgb(0;0;0)",
	SITECORE_DEFAULT_ALLIGNMENT = "center",
	SITECORE_DEFAULT_TEXTCOLOR = "Black_rgb(0;0;0)",
	SITECORE_DEFAULT_PRIMARY_CTA_COLOR = "white",
	SITECORE_DEFAULT_SECONDARY_CTA_COLOR = "white",
	SITECORE_DEFAULT_PRIMARY_CTA_DESCRIPTION = "Google",
	SITECORE_DEFAULT_DOWNLOADCTA_URL = "https://accounts.google.com/",
	SITECORE_DEFAULT_PRIMARYCTA_URL = "https://www.google.com/",
	SITECORE_DEFAULT_SECONDARYCTA_URL = "https://www.youtube.com/",
	SITECORE_DEFAULT_VIDEO_URL = "https://www.youtube.com/watch?v=vU-gHEkZXSY",
	SITECORE_DEFAULT_LOGIN_EMAIL_ID_="default@default.com",
	SITECORE_DEFAULT_LOGIN_PASSWORD_="defaultPassword",
	SITECORE_DEFAULT_LOGIN_PAGE_URL="https://www.google.com/$",
	SITECORE_DEFAULT_HEADING = "default heading",
	SITECORE_DEFAULT_CONTACTHOTLINE = "default contact hotline",
	SITECORE_DEFAULT_SERVICEHOTLINE = "default service hotline",
	SITECORE_DEFAULT_SERVICEHOTLINE_LABEL = "default service hotline",
	SITECORE_DEFAULT_DATE = "1/1/2024",
	SITECORE_EDITORIAL_SELECT_HEROBANNER = "Hero Banner",
	SITECORE_DEFAULT_MEDIA = "image",
	VERIFY_DEFAULT_DOWNLOAD_CTA_TITLE = "Sign in - Google Accounts",
	VERIFY_DEFAULT_PRIMARY_CTA_TITLE = "Google",
	VERIFY_DEFAULT_SECONDARY_CTA_TITLE = "YouTube",
	VERIFY_DEFAULT_PAGE_TITLE="default title",
	VERIFY_DEFAULT_RGB="rgb(0,0,0)",
	//Generic popup
	SITECORE_HEROBANNER_TITLE ="AutomationTestTitle",
	SITECORE_HEROBANNER_ITEM_NAME = "HeroBannerTestAutomation",
	//front end end points
	SITECORE_FRONTEND_URL_PREFIX_CASE_CE = "https://qa.casece.com/en/",
	SITECORE_FRONTEND_URL_PREFIX_CASE_IH = "https://qa.caseih.com/en/",
	SITECORE_FRONTEND_URL_PREFIX_NEW_HOLLAND = "https://qa.newholland.com/en/",
	SITECORE_FRONTEND_URL_PREFIX_STEYR = "https://qa.steyr-traktoren.com/en/",
	SITECORE_FRONTEND_URL_PREFIX_STEYR_AGRICULTURE = "agriculture/",
	SITECORE_FRONTEND_URL_PREFIX_NEW_HOLLAND_CONSTRUCTION = "https://qa-ce.newholland.com/en/",


	//Dam
	DAM_DYNAMIC_IMAGE_PREFIX = "//p[text()='",
	DAM_DYNAMIC_IMAGE_SUFFIX = "']";
		
	public static  List<String>
	BRANDNAMES = List.of(BRANDNAME_CASE_CE,BRANDNAME_CASE_IH,BRANDNAME_STEYR,BRANDNAME_NEW_HOLLAND,BRANDNAME_NEW_HOLLAND_CONSTRUCTION);
	public static  By
	//general
	BY_SITECORE_AZURE_AD_BUTTON = By.xpath("//a[@class='btn btn-default']"),
	BY_SITECORE_EMAIL_TEXT_BOX=By.xpath("//input[@type='email']"),
	BY_SITECORE_USERNAME_TEXT_BOX_EXTERNAL_USER=By.xpath("//input[@id='Username']"),
	BY_SITECORE_NEXT_BUTTON=By.xpath("//input[@id='idSIButton9']"),
	BY_SITECORE_PASSWORD_TEXT_BOX=By.xpath("//input[@type='password']"),
	BY_SITECORE_PASSWORD_TEXT_BOX_EXTERNAL_USER=By.xpath("//input[@id='Password']"),
	BY_SITECORE_SIGN_IN_BUTTON=By.xpath("//div[@id='lightbox']//input[@value='Sign in']"),
	BY_SITECORE_LOG_IN_BUTTON_EXTERNAL_USER=By.xpath("//button[text()='Log in']"),
	BY_SITECORE_NO_BUTTON=By.xpath("//div[@id='lightbox']//input[@value='No']"),
	BY_SITECORE_KICK_OFF_USER_BUTTON=By.xpath("//span[text()='Kick off user']"),
	BY_SITECORE_KICK_OFF_USER_NAME=By.xpath("//table[@class='sc-table table']//tr"),
	BY_SITECORE_KICK_OFF_USER_BUTTON_AT_END=By.xpath("//button[@data-sc-id='KickButton']"),
	BY_SITECORE_KICK_OFF_LOGOUT_BUTTON=By.xpath("//a[text()='Log out']"),
	BY_SITECORE_KICK_OFF_DRAGGER=By.xpath("//div[@class='mCSB_dragger']"),
	BY_SITECORE_LOGOUT_IFRAME = By.xpath("//header[@class='sc-globalHeader']"),
	BY_SITECORE_LOGOUT_BUTTON=By.xpath("//span[text()='Log out']"),
	BY_SITECORE_CONTENT_EDITOR_BUTTON=By.xpath("//span[@class='icon']//img[@alt='Content Editor']"),
	BY_SITECORE_CONTENT_EDITOR_TREE_NODE=By.xpath("//div[@class='scContentTreeNode']//span[text()='Content']"),
	BY_SITECORE_CASE_CE_TREE_NODE=By.xpath("//div[@class='scContentTreeNode']//span[text()='CaseCE']"),
	BY_SITECORE_CASE_IH_TREE_NODE=By.xpath("//div[@class='scContentTreeNode']//span[text()='CaseIH']"),
	BY_SITECORE_STEYER_TREE_NODE=By.xpath("//div[@class='scContentTreeNode']//span[text()='Steyr']"),
	BY_SITECORE_NEW_HOLLAND_TREE_NODE=By.xpath("//div[@class='scContentTreeNode']//span[text()='NewHolland']"),
	BY_SITECORE_NEW_HOLLAND_CONSTRUCTION_TREE_NODE=By.xpath("//div[@class='scContentTreeNode']//span[text()='NewHollandCE']"),
	//Local
	BY_SITECORE_HOME_NODE =By.xpath(SITECORE_TREE_NODE_PREFIX+SITECORE_AUTOMATION_HOME_NODE+SITECORE_TREE_NODE_SUFFIX),
	BY_SITECORE_AGRICULTURE_NODE =By.xpath(SITECORE_TREE_NODE_PREFIX+SITECORE_AUTOMATION_AGRICULTURE_NODE+SITECORE_TREE_NODE_SUFFIX),
	//general
	BY_SITECORE_INSERT=By.xpath("//div[@class='scPopup']//td[text()='Insert']"),
	BY_SITECORE_DELETE=By.xpath("//td[text()='Delete']"),
	BY_SITECORE_EDIT=By.xpath("//div[@class='scPopup']//td[text()='Edit']"),
	BY_SITECORE_CONFORM_OK=By.xpath("//button[@id='OK']"),
	BY_SITECORE_EXPERIENCE_EDITOR=By.xpath("//div[@class='scPopup']//td[text()='Experience Editor']"),
	BY_SITECORE_CONTENTHUB_USERNAME = By.xpath("//input[@placeholder='Username']"),
	BY_SITECORE_CONTENTHUB_PASSWORD = By.xpath("//input[@placeholder='Password']"),
	BY_SITECORE_CONTENTHUB_SIGNIN = By.xpath("//input[@value='Sign in']"),
	BY_SITECORE_PAGEFOLDER=By.xpath("(//div[@class='scPopup']//td[text()='Page Folder'])[2]"),
	BY_SITECORE_PAGE=By.xpath("(//div[@class='scPopup']//td[text()='Page'])[2]"),
	 

	BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME=By.xpath("//iframe[@id='jqueryModalDialogsFrame']"),
	BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME=By.xpath("//iframe[@id='scContentIframeId0']"),
	BY_SITECORE_ENTER_NEW_ITEM_DAM_IFRAME=By.xpath("//iframe[@class='MFrame']"),
	BY_SITECORE_CONTROL_PROPERTIES_IFRAME = By.xpath("//iframe[@id='scContentIframeId1']"),
	BY_SITECORE_ENTER_NEW_ITEM_SAVE=By.xpath("//span[text()='Save']"),
	BY_SITECORE_ENTER_NEW_ITEM_REVIEW=By.xpath("//div[@class='scRibbonNavigatorButtonsGroupButtons']//a[text()='Review']"),
	BY_SITECORE_ENTER_NEW_ITEM_RIBBON_PUBLISH=By.xpath("//div[@class='scRibbonNavigatorButtonsGroupButtons']//a[text()='Publish']"),
	BY_SITECORE_ENTER_NEW_ITEM_RIBBON_PUBLISH_ITEM=By.xpath("//div[@class='scPopup']//td[text()='Publish item']"),
	BY_SITECORE_ENTER_NEW_ITEM_APPROVE=By.xpath("//a[@class='scRibbonToolbarSmallButton']//span[text()='Approve']"),
	BY_SITECORE_ENTER_NEW_ITEM_CHECKIN=By.xpath("//a[@class='scRibbonToolbarSmallButton']//span[text()='Check In']"),
	BY_SITECORE_ENTER_NEW_ITEM_PUBLISH=By.xpath("//span[text()='Publish']"),
	BY_SITECORE_ENTER_NEW_ITEM_PUBLISH_ITEM=By.xpath("//td[text()='Publish Item']"),
	BY_SITECORE_ENTER_NEW_ITEM_TEXTBOX=By.xpath("//input[@id='Value']"),
	BY_SITECORE_ENTER_NEW_ITEM_OK_BUTTON=By.xpath("//button[@id='OK']"),
	BY_SITECORE_ENTER_NEW_ITEM_PUBLISH_BUTTON=By.xpath("//button[text()='Publish']"),
	BY_SITECORE_ENTER_NEW_ITEM_CLOSE_BUTTON=By.xpath("//button[text()='Close']"),
	BY_SITECORE_RICHTEXT_ACCEPT = By.xpath("//div[@class='footerOkCancel']//button[@id='OkButton']"),
	BY_SITECORE_EXTERNAL_LINK_DESCRIPTION = By.xpath("//*[@id='Text']"),
	BY_SITECORE_EXTERNAL_LINK_URL = By.xpath("//*[@id='Url']"),
	BY_SITECORE_EXTERNAL_LINK_INSERT = By.xpath("//button[text()='Insert']"),
	BY_SITECORE_BREADCRUMB_TITLE = By.xpath("//td[@class='scEditorFieldMarkerInputCell']//div[text()='Breadcrumb Title:']"),
	BY_SITECORE_LOCK_AND_EDIT = By.xpath("//a[text()='Lock and Edit']"),			 
	BY_SITECORE_RIBBON_LOCK_AND_EDIT = By.xpath("//span[text()='Edit']"),
	BY_SITECORE_EXPERIENCE_EDITOR_IFRAME_HOME_RIBBON = By.xpath("//iframe[@id='scWebEditRibbon']"),
	BY_SITECORE_EXPERIENCE_EDITOR_HOME = By.xpath("//a[@id='PageEditorStrip_ribbon_tab']"),
	BY_SITECORE_EXPERIENCE_EDITOR_LOCK = By.xpath("//span[text()='Lock']"),
	BY_SITECORE_EXPERIENCE_EDITOR_UNLOCK = By.xpath("//span[text()='Unlock']"),
	BY_SITECORE_EXPERIENCE_EDITOR_LOCK_AND_EDIT = By.xpath("//div[@title='Lock or unlock the item for editing.']"),
	BY_SITCORE_EXPERIENCE_EDITOR_SAVE = By.xpath("//div[@title='Save changes.']"),	
	BY_SITECORE_EXPERINCE_EDITOR_APPROVE = By.xpath("//a[text()='Approve']"),
	BY_SITECORE_EXPERIENCE_EDITOR_OK = By.xpath("//input[@value='OK']"),
	BY_SITECORE_EXPERIENCE_EDITOR_QUICK_INSERT = By.xpath("//a[@data-sc-id='QuickInsert-Component']"),
	BY_SITECORE_EXPERIENCE_EDITOR_ADD_HERE_ABOVE =By.xpath("(//span[text()='Add here'])[1]"),
	BY_SITECORE_EXPERIENCE_EDITOR_ADD_HERE_BELOW =By.xpath("(//span[text()='Add here'])[2]"),
	BY_SITECORE_EXPERIENCE_EDITOR_MODULES_IN_A_PAGE = By.xpath("//div[@sc-part-of='placeholder rendering']"),
	BY_SITECORE_EXPERIENCE_EDITOR_REMOVE_COMPONENT_IN_A_PAGE= By.xpath("(//div[@class='scChromeControls']//a[@title='Remove component.'])[2]"),
	BY_SITECORE_EDITORIAL_SELECT = By.xpath("//button[text()='Select']"),
	BY_SITECORE_EDITORIAL_OK = By.xpath("//button[text()='OK']"),
	//Local
	BY_SITECORE_EDITORIAL_SELECT_HEROBANNER = By.xpath("//span[text()='"+SITECORE_EDITORIAL_SELECT_HEROBANNER+"']"),
	//general
	BY_SITECORE_RICHTEXT = By.xpath("/html/body"),
	
	//generic popup
	BY_GENERICPOPUP_PLACEHOLDER = By.xpath("//div[@class='scEnabledChrome scEmptyPlaceholder']"),
	BY_GENERICPOPUP_PLACEHOLDER_CLOSE=By.xpath("//span[contains(@class,'close')]"),
	BY_GENERICPOPUP = By.xpath("//a[text()='Generic Pop Up']"),
	BY_GENERICPOPUP_ADD_HERE = By.xpath("//span[normalize-space()='Add here']"),
	BY_GENERICPOPUP_OPTION = By.xpath("//span[text()='Generic Pop Up']"),
	BY_GENERICPOPUP_SELECT = By.xpath("//button[text()='Select']"),
	BY_GENERICPOPUP_CLOSE = By.xpath("//div[@class='my-modal-dialog__close-button editor_popup__close']"),
	BY_GENERICPOPUP_MODAL = By.xpath("//section[@sc-part-of='placeholder rendering']"),
	//local
	BY_HEROBANNER_TITLE = By.xpath("//span[text()='"+SITECORE_HEROBANNER_TITLE+"']"),
	BY_SITECORE_HEROBANNER_ITEM_NAME = By.xpath("//span[text()='"+SITECORE_HEROBANNER_ITEM_NAME+"']"),
	//sitecore select browse
	BY_BROWSE_CARD_TREEBTN = By.xpath("//button[@data-sc-id='TreeViewToggleButton']"),
	BY_BROWSE_SELECET = By.xpath("//div[@class='sc-dialogFooter-content-buttons']//button[1]"),
	// sitecore select dam images
	 BY_IMAGE_BROWSE_DAM = By.xpath("//table[@class='scEditorFieldMarker'][1]//a[text()='Browse Sitecore DAM']"),
	 BY_DAM_MAXIMIZE = By.xpath("//span[text()='maximize']"),
	 BY_DAM_SELECT_BRAND = By.xpath("//span[text()='CaseCE']"),
	 BY_DAM_SELECT_CASECE = By.xpath("//span[text()='CaseCE']"),
	 BY_DAM_SELECT_CASEIH = By.xpath("//span[text()='CaseIH']"),
	 BY_DAM_SELECT_STEYR = By.xpath("//span[text()='SteyrAG']"),
	 BY_DAM_SELECT_NHAG = By.xpath("//span[text()='NHAG']"),
	 BY_DAM_SELECT_NHCE = By.xpath("//span[text()='NHCE']"),
	 BY_DAM_SEARCH = By.xpath("//textarea[@placeholder='Search']"),
	 BY_DAM_SEARCH_BUTTON = By.xpath("//div[@role='search']//i[@aria-label='m-icon-magnify']"),
	 BY_DAM_IMAGES = By.xpath("//p[@data-has-line-clamp='false']"),
	 BY_DAM_FILTER_IMAGES = By.xpath("//span[text()='Images']"),
	 BY_DAM_SELECT_BROCHURE=By.xpath("//span[text()='Brochure']"),
	 BY_DAM_PUBLIC_BROCHURE = By.xpath("//i[@aria-label='Public links exist']");
	
	public static void updateConfigurations() throws Exception{
		fields = Constants.class.getDeclaredFields();
		List<String> sheets = new ArrayList<>();
		sheets = getAllSheets();
		xlutil=new ExcelAccess(pathGenricFile);
		for(int i=0;i<fields.length;i++) {
			fields[i].setAccessible(true);
			}
		for(int i=0; i<sheets.size();i++) {
			if(sheets.get(i).contains("ByLocators")) {
				getByLocators(sheets.get(i));
			}
			else {
				getConfiguration(sheets.get(i));
			}			
		}
		getCredentials();
	}

	public static void initializeLoccalVariables() {
		MAX_WAIT_TIME_TO_FIND_ELEMENT = Integer.parseInt(MAXIMUM_WAIT_TIME_TO_FIND_ELEMENT);
		SITECORE_WINDOW_FOR_BACKEND = Integer.parseInt(SITECORE_WINDOW_NUMBER_FOR_BACKEND);
		BRANDNAMES = List.of(BRANDNAME_CASE_CE,BRANDNAME_CASE_IH,BRANDNAME_STEYR,BRANDNAME_NEW_HOLLAND,BRANDNAME_NEW_HOLLAND_CONSTRUCTION);
		BY_SITECORE_HOME_NODE =By.xpath(SITECORE_TREE_NODE_PREFIX+SITECORE_AUTOMATION_HOME_NODE+SITECORE_TREE_NODE_SUFFIX);
		BY_SITECORE_AGRICULTURE_NODE =By.xpath(SITECORE_TREE_NODE_PREFIX+SITECORE_AUTOMATION_AGRICULTURE_NODE+SITECORE_TREE_NODE_SUFFIX);
		BY_SITECORE_EDITORIAL_SELECT_HEROBANNER = By.xpath("//span[text()='"+SITECORE_EDITORIAL_SELECT_HEROBANNER+"']");
		BY_HEROBANNER_TITLE = By.xpath("//span[text()='"+SITECORE_HEROBANNER_TITLE+"']");
		BY_SITECORE_HEROBANNER_ITEM_NAME = By.xpath("//span[text()='"+SITECORE_HEROBANNER_ITEM_NAME+"']");
	}
	private static void getConfiguration(String sheet) throws Exception{	
		Map<String,String> configVariables = new HashMap<>();		
		int totalrows=xlutil.getRowCount(sheet);	
		for(int i=1;i<=totalrows;i++) { //1
			configVariables.put(xlutil.getCellData(sheet, i, 0),xlutil.getCellData(sheet, i, 1));
		}
		for(int i=0;i<fields.length;i++) {
			fields[i].setAccessible(true);
			if (configVariables.containsKey(fields[i].getName())) {
				fields[i].set(null,configVariables.get(fields[i].getName()));
			}		
		}
	}
	private static void getByLocators(String sheet) throws Exception{	
		Map<String,String> configVariables = new HashMap<>();		
		int totalrows=xlutil.getRowCount(sheet);	
		for(int i=1;i<=totalrows;i++) { //1
			configVariables.put(xlutil.getCellData(sheet, i, 0),xlutil.getCellData(sheet, i, 1));
		}
		for(int i=0;i<fields.length;i++) {
			fields[i].setAccessible(true);
			if (configVariables.containsKey(fields[i].getName())) {
				fields[i].set(null,By.xpath(configVariables.get(fields[i].getName())));
			}		
		}
	}
	//configuration with .properties file
	private static  void getCredentials() throws Exception{	
		String filepath = "src/main/resources/configurationFile/credentials.properties";
		Set<Object> configVariables=new HashSet<Object>();
		Properties properties = new Properties();
		FileInputStream fis = new FileInputStream(filepath);
		properties.load(fis);
		System.out.println(properties.keySet().toString());
		configVariables=properties.keySet();
		//Field[] fields = className.getDeclaredFields();
		for(int i=0;i<fields.length;i++) {
			fields[i].setAccessible(true);
			if (configVariables.contains(fields[i].getName())) {
				fields[i].set(null,properties.getProperty(fields[i].getName()));
			}		
		}
	}
	private static List<String> getAllSheets() throws Exception {
		List<String> sheets = new ArrayList<>();
		FileInputStream fi=new FileInputStream(pathGenricFile);
		XSSFWorkbook workbook=new XSSFWorkbook(fi);	
		int totalSheets = workbook.getNumberOfSheets();
		for(int j=0; j<totalSheets; j++) {
			sheets.add(workbook.getSheetName(j));
			System.out.println(workbook.getSheetName(j));
		}
		workbook.close();
		return sheets;
	}
	
	
			
	
			
}
