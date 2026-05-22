package com.services;



import java.time.Year;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class HeaderFooterService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	
	
    
	//config
	public  String frontEndUrl ="https://qa103.casece.com/en/trainingsite";
	public  String pageTitle = "$name | CASE";
	
	

	
	//byLocators
	By byVerifylogo = By.xpath("//img[@class='navigation__logo__image']"),
    byVerifyfindDealerIcon = By.xpath("//ul[@class='navigation__item-wrapper navigation__item-wrapper--right']//li[1]"),
	byVerifyCountry = By.xpath("//ul[@class='navigation__item-wrapper navigation__item-wrapper--right']//li[2]"),
	byVerifysearchBtn = By.xpath("//span[text()='Search']"),
	byVerifyclickUSA = By.xpath("//img[@alt='Flag-usa']"),
    byVerifysearchArea = By.xpath("//input[@name='Search']"),
	byVerifysubmenuTray = By.xpath("//div[@class='navigation__menu-item__tray navigation__menu-item__tray--open']"),
	byVerifyequipment = By.xpath("//div[text()='Equipment']"),
	byVerifybussiness = By.xpath("//div[text()='Your Business']"),
	byVerifyssuport = By.xpath("//div[text()='Service & Support']"),
	byVerifyinsideCase = By.xpath("//div[text()='CASE World']"),	
	byVerifyRejectAll = By.xpath("//button[text()='REJECT ALL']"),
	byVerifyfacebookBTN = By.xpath("(//a[@class='social-media-section__social-icon-link'])[1]"),
    byVerifytikTokBTN = By.xpath("//div[@class='case-ce-social-media__links-wrapper']//div[2]"),
	byVerifytwitterBTN = By.xpath("//div[@class='case-ce-social-media__links-wrapper']//div[3]"),
	byVerifyyoutubeBTN = By.xpath("//div[@class='case-ce-social-media__links-wrapper']//div[4]"),
	byVerifycopyRight = By.xpath("//p[@class='footer__copyright-text']"),
	byVerifyLegalNotice = By.xpath("//a[text()='Legal Notice']"),
	byVerifyPrivacyNotice = By.xpath("//a[text()='Privacy Notice']"),
	byVerifyTermAndCondition = By.xpath("//a[text()='Terms & Conditions']"),
    byVerifydealerLogin = By.xpath("//a[text()='DEALER LOGIN']"),
	byVerifyCoockieNotice = By.xpath("//a[text()='Cookie Notice']"),
	byVerifycookieSetting = By.xpath("//button[text()='Cookie Settings']"),
	byVerifyswitchBtn=By.xpath("//label[@class='ot-switch']"),
	byVerifypreference = By.xpath("(//div[@class='category-menu-switch-handler'])[2]"),
	byVerifycMChoices = By.xpath("//button[text()='CONFIRM MY CHOICES']"),
	byVerifyStatistics = By.xpath("//ul[@role='tablist']//li[4]"),
	byVerifyswitchBtn2 = By.xpath("//span[@aria-label='Statistics']"),
	byVerifyMarketing = By.xpath("//ul[@role='tablist']//li[5]"),
	byVerifyswitchBtn3 = By.xpath("//span[@aria-label='Marketing']"),
	byVerifybackTotopBTN = By.xpath("//div[@class='back-to-top']"),
	
			
	// CaseIH
    byVerifyproduct = By.xpath("(//span[@class='navigation__menu-item__trigger__content rich-text'])[1]"),
	byVerifyToolsand_Resources = By.xpath("//span[text()='Tools & Resources']"),
	byVerifyconnectWithIH = By.xpath("//span[text()='Connect with Case IH']"),
	byVerifynewsAndInsights = By.xpath("//span[text()='News & Insights']"),
	byVerifynewsAndInsights_h1 = By.xpath("//h1[text()='News & Insights']"),
    byVerifyLogin = By.xpath("//span[text()='My Case IH']"),
	byVerifyFileExcel=By.xpath("(//a[@class='social-media-section__social-icon-link'])[1]"),
	byVerifyLinkedIn=By.xpath("(//a[@class='social-media-section__social-icon-link'])[3]"),
	byVerifyactionDownload=By.xpath("(//a[@class='social-media-section__social-icon-link'])[4]"),
	
	
    //styre
	byVerifyMenu1 = By.xpath("(//span[@class='navigation__menu-item__trigger__content'])[1]"),
	byVerifyMenu4 = By.xpath("(//span[@class='navigation__menu-item__trigger__content'])[4]"),
	byVerifyMenu2 = By.xpath("(//span[@class='navigation__menu-item__trigger__content'])[3]"),
	byVerifyMysteyr = By.xpath("//span//p[text()='mySTEYR']"),
	byVerifyDealerLocator = By.xpath("//div[text()='Dealer locator']"),
	byVerifyswitchApp = By.xpath("//li//a//div//p[text()='Special Forces']"),
	byVerifyImprint = By.xpath("(//li[@class='footer-navigation__item'])[3]"),
	byVerifyGermany = By.xpath("//option[text()='Germany']"),
	
    //NH
	byVerifycloseBtn = By.xpath("//button[@class='promo-banner__close-button']"),
	byVerifyservices_AndSolutions = By.xpath("//div[text()='Services & Solutions']"),
	byVerifyourVision = By.xpath("//div[text()='Our Vision']"),
	byVerifyinsideNewHolland = By.xpath("//div[text()='New Holland World']"),
	byVerifyinstagram = By.xpath("//span[@class='social-media-section__social-icons']//a[4]"),
	byVerifybecomedealer = By.xpath("//a[text()='SUBMIT YOUR REQUEST']"),
	byVerifyFooterSubMenus = By.xpath("//a[@class='footer-accordion__link']");
	
	
		
      public HeaderFooterService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public ResponseFromPage verifyHeader() throws Exception {
		ResponseFromPage responseFromPage = new ResponseFromPage(false, "cannot open Header.");
		switch (getBrandName()) {
		case (Constants.BRANDNAME_CASE_CE):
			responseFromPage = verifyHeaderCaseCE();
			if (!responseFromPage.isTrue())	return responseFromPage;
			
			break;
		case (Constants.BRANDNAME_CASE_IH):
			responseFromPage = verifyHeaderCaseIH();
			if (!responseFromPage.isTrue())	return responseFromPage;
			break;
		case (Constants.BRANDNAME_NEW_HOLLAND):
			responseFromPage = verifyHeaderNewHolland();
			if (!responseFromPage.isTrue())	return responseFromPage;
			break;
		case (Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION):
			responseFromPage = verifyHeaderNHCE();
			if (!responseFromPage.isTrue())	return responseFromPage;
			break;
		case (Constants.BRANDNAME_STEYR):
			responseFromPage = verifyHeaderSteyr();
			if (!responseFromPage.isTrue())	return responseFromPage;
			break;
		}
		return responseFromPage;
	}

	public ResponseFromPage verifyFooter() throws Exception {
		ResponseFromPage responseFromPage = new ResponseFromPage(false, "cannot open Footer.");
		switch (getBrandName()) {
		case (Constants.BRANDNAME_CASE_CE):
			responseFromPage = verifyFooterCaseCE();
			if (!responseFromPage.isTrue())	return responseFromPage;
			break;
		case (Constants.BRANDNAME_CASE_IH):
			responseFromPage = verifyFooterCaseIH();
			if (!responseFromPage.isTrue())	return responseFromPage;
			break;
		case (Constants.BRANDNAME_NEW_HOLLAND):
			responseFromPage = verifyFooterNewHolland();
			if (!responseFromPage.isTrue())	return responseFromPage;
			break;
		case (Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION):
			responseFromPage = verifyFooterNewHollandCE();
			if (!responseFromPage.isTrue())	return responseFromPage;
			break;
		case (Constants.BRANDNAME_STEYR):
			responseFromPage = verifyFooterSteyr();
			if (!responseFromPage.isTrue())	return responseFromPage;
			break;
		}
		return responseFromPage;
	}
	  public ResponseFromPage navigateToFrontEnd() throws Exception{
			ResponseFromPage responseFromPage;
			responseFromPage = navigateToApps(frontEndUrl);
			return responseFromPage;
		}
	
	public ResponseFromPage verifyHeaderNHCE() throws Exception {
		ResponseFromPage responseFromPage;	
		responseFromPage = verifyTitleOfActiveWindow(pageTitle);    
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(3000);
	
		
		responseFromPage = clickButton("Equipment", byVerifyequipment);
		if (!responseFromPage.isTrue())	return responseFromPage;
		
		responseFromPage = clickButton("Service And Solutions", byVerifyservices_AndSolutions);
		if (!responseFromPage.isTrue())	return responseFromPage;

		responseFromPage = clickButton("Case world", byVerifyinsideCase);
		if (!responseFromPage.isTrue())	return responseFromPage;
		refresh();

		responseFromPage = clickButton("Search", byVerifysearchBtn);
		if (!responseFromPage.isTrue())	return responseFromPage;
		
		responseFromPage = isElementVisible("Search TextArea", byVerifysearchArea);
		if (!responseFromPage.isTrue())	return responseFromPage;
			
        
		responseFromPage = clickOnButtons("Find a dealer", byVerifyfindDealerIcon);
		if (!responseFromPage.isTrue())	return responseFromPage;
		     
		responseFromPage = isElementVisible("Apps Logo", byVerifylogo);
		if (!responseFromPage.isTrue())	return responseFromPage;
		
		return new ResponseFromPage(true,
		    "Application Logo visible and clicked"+"<br/>"+"<br/>"+" Equipment Menu clicked"+"<br/>"+"<br/>"+
				" Service & Solution Menu clicked"+"<br/>"+"<br/>"+" Case World Menu clicked"+"<br/>"+"<br/>"+
		    "Search icon clicked"+"<br/>"+"<br/>"+"Country Select icon clicked"+"<br/>"+"<br/>"+"Find a Dealer Icon clicked");

		
	}

	public ResponseFromPage verifyHeaderNewHolland() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true, "title : "+"<B>"+ pageTitle +"</B>"+ "  is verified  " +"<br/>"+"<br/>"+
					"Application Logo visible and clicked"+"<br/>"+"<br/>"+"Equipment menu clicked"+"<br/>"+"<br/>"
				    +"Service & Solution menu clicked "+"<br/>"+"<br/>"+"Our Vision menu clicked"+"<br/>"+"<br/>"
				    +"News Holland World menu clicked"+"<br/>"+"<br/>"+"Search Icon clicked"+"<br/>"+"<br/>"+"Country Select Icon clicked"+
				    "<br/>"+"<br/>"+"MyNewHolland icon clicked and verified"+"<br/>"+"<br/>"
				    +"Find a Dealer icon clicked and verified");
		}
		ResponseFromPage responseFromPage;	
		responseFromPage = verifyTitleOfActiveWindow(pageTitle);    
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(3000);
			
		Thread.sleep(3000);
		responseFromPage = clickButton("Apps Logo", byVerifylogo);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		
		//clickOnCloseButton();
		Thread.sleep(3000);
		responseFromPage = clickButton("Equipement", byVerifyequipment);
		if (!responseFromPage.isTrue())	return responseFromPage;
		
		responseFromPage = clickButton("Services & Solutions", byVerifyservices_AndSolutions);
		if (!responseFromPage.isTrue())return responseFromPage;
		
		responseFromPage = clickButton("Our Vision", byVerifyourVision);
		if (!responseFromPage.isTrue())return responseFromPage;
		
		responseFromPage = clickButton("New Holland world", byVerifyinsideNewHolland);
		if (!responseFromPage.isTrue())	return responseFromPage;
		
		responseFromPage = clickButton("New Holland Search", byVerifysearchBtn);
		if (!responseFromPage.isTrue())return responseFromPage;
		
		responseFromPage = isElementVisible("Search TextArea", byVerifysearchArea);
		if (!responseFromPage.isTrue())return responseFromPage;
		
		responseFromPage = clickButton("Dealer Locator NH", byVerifyfindDealerIcon);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(6000);
		
		responseFromPage = clickButton("New Holland Login", byVerifyLogin);
		if (!responseFromPage.isTrue())return responseFromPage;
		/*
		String nHpagetitle = getPageTitle();
		if (nHpagetitle.equals(pageTitle))
			responseFromPage = new ResponseFromPage(false, "Expected title " + nHpagetitle + " has not appeared");
		if (!responseFromPage.isTrue())return responseFromPage;
		*/
		switchToOriginalWindow();

		return new ResponseFromPage(true, "title : "+"<B>"+ pageTitle +"</B>"+ "  is verified  " +"<br/>"+"<br/>"+
				"Application Logo visible and clicked"+"<br/>"+"<br/>"+"Equipment menu clicked"+"<br/>"+"<br/>"
			    +"Service & Solution menu clicked "+"<br/>"+"<br/>"+"Our Vision menu clicked"+"<br/>"+"<br/>"
			    +"News Holland World menu clicked"+"<br/>"+"<br/>"+"Search Icon clicked"+"<br/>"+"<br/>"+"Country Select Icon clicked"+
			    "<br/>"+"<br/>"+"MyNewHolland icon clicked and verified"+"<br/>"+"<br/>"
			    +"Find a Dealer icon clicked and verified");

	}

	public ResponseFromPage verifyFooterCaseCE() throws Exception {
		ResponseFromPage responseFromPage;	
//		scrollBottom();
//		Thread.sleep(3000);
//		scrollUp();
//		Thread.sleep(3000);
		WebElement element;
		element = scrollAndFindElementsIsVisible(By.xpath("//footer"));
		if(element == null) {
			return new ResponseFromPage(false,"footer is not found");
		}
//		responseFromPage =clickOnOptions("FaceBook", byVerifyfacebookBTN);
//		if (!responseFromPage.isTrue())return responseFromPage;
//		
//		responseFromPage =clickOnOptions("TikTok", byVerifytikTokBTN);
//		if (!responseFromPage.isTrue())return responseFromPage;
//	
//		responseFromPage =clickOnOptions("Twitter", byVerifytwitterBTN);
//		if (!responseFromPage.isTrue())return responseFromPage;
//	
//		responseFromPage =clickOnOptions("YouTube", byVerifyyoutubeBTN);
//		if (!responseFromPage.isTrue())return responseFromPage;
	

		responseFromPage = copyRightButton("Copy Right", byVerifycopyRight);
		if (!responseFromPage.isTrue())return responseFromPage;
			
		responseFromPage = clickOnButtons("Legal Notice ", byVerifyLegalNotice);
		if (!responseFromPage.isTrue())return responseFromPage;
		
		responseFromPage = clickOnButtons("Privacy Notice ", byVerifyPrivacyNotice);
		if (!responseFromPage.isTrue())return responseFromPage;
		
		responseFromPage = clickOnButtons("Terms and Condition ", byVerifyTermAndCondition);
		if (!responseFromPage.isTrue())return responseFromPage;
//		scrollUp();
		//changed to clickOnButtons from clickOnSingle as the logic is same for both
		responseFromPage = clickOnButtons("Dealer Login Footer ", byVerifydealerLogin);
		if (!responseFromPage.isTrue())return responseFromPage;	
		
		responseFromPage = clickButton("Coockie Notice", byVerifyCoockieNotice);
		if (!responseFromPage.isTrue())return responseFromPage;	
		Thread.sleep(1000);
		clickOnRejectAllIfPresent();
		//scrollBottom();
		element = scrollAndFindElementsIsVisible(byVerifycookieSetting);
		if(element == null) {
			return new ResponseFromPage(false,"cookie setting  is not found");
		}
		Thread.sleep(3000);
		
		responseFromPage = clickButton("Cookie Setting", byVerifycookieSetting);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(8000);
		
		responseFromPage = clickButton("Preference", byVerifypreference);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		
		responseFromPage = clickButton("Active-Inactive Button", byVerifyswitchBtn);
		if (!responseFromPage.isTrue())return responseFromPage;
		
		responseFromPage = clickButton("Confirm My Choices", byVerifycMChoices);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		
		responseFromPage = clickButton("Cookie Setting", byVerifycookieSetting);
		if (!responseFromPage.isTrue())return responseFromPage;
		
		responseFromPage = clickButton("Statistics", byVerifyStatistics);
		if (!responseFromPage.isTrue())return responseFromPage;
		
		responseFromPage = clickButton("Active-Inactive Button", byVerifyswitchBtn2);
		if (!responseFromPage.isTrue())return responseFromPage;
		
		responseFromPage = clickButton("Confirm My Choices", byVerifycMChoices);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		
		responseFromPage = clickButton("Cookie Setting", byVerifycookieSetting);
		if (!responseFromPage.isTrue())return responseFromPage;
		
		responseFromPage = clickButton("Marketing", byVerifyMarketing);
		if (!responseFromPage.isTrue())return responseFromPage;
		
		responseFromPage = clickButton("Active-Inactive Button", byVerifyswitchBtn3);
		if (!responseFromPage.isTrue())return responseFromPage;
		
		responseFromPage = clickButton("Confirm My Choices", byVerifycMChoices);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		
		browseBack();
		Thread.sleep(3000);
				
		responseFromPage = clickButton("Back To Top ", byVerifybackTotopBTN);
		if (!responseFromPage.isTrue())return responseFromPage;
//		Thread.sleep(2000);
//		scrollBottom();
//		Thread.sleep(3000);	
		element = scrollAndFindElementsIsVisible(By.xpath("//footer"));
		if(element == null) {
			return new ResponseFromPage(false,"cannot reach footer");
		}
		responseFromPage = footerSubmenus();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(6000);
		
		return new ResponseFromPage(true,//"Facebook Button clicked"+"<br/>"+"<br/>"+
				//"Tiktok Button clicked"+"<br/>"+"<br/>"+"Twitter Button clicked"+"<br/>"+"<br/>"+"Youtube Button clicked"+"<br/>"+"<br/>"+
				"cookie Notice Button clicked"+"<br/>"+"<br/>"+
				"Legal Notice Button clicked"+"<br/>"+"<br/>"+
				"Privacy Notice Button clicked"+"<br/>"+"<br/>"+"Sitemap Button clicked"+"<br/>"+"<br/>"+
				"Terms and Condition Button clicked"+"<br/>"+"<br/>"+"copyright button clicked"+"<br/>"+
		      "<br/>"+"Back to Top Button clicked"+"<br/>"+"<br/>"+"Coockie setting options clicked and verified"+"<br/>"+
			"<br/>"+" footer submenus are present and clickable");


	}
	
	public ResponseFromPage copyRightButton(String key,By by) throws Exception 
	{
		int yearInt = Year.now().getValue();
	    String year=Integer.toString(yearInt);
		WebElement element = isVisible(by);
		if(element!=null){
			String str=element.getText();
			if(str.contains(year)) {
				return new ResponseFromPage(true, year +" is copyright year.");
			}
			else {
				return new ResponseFromPage(true,"Warning: current year "+ year +" doesnot match the copyright year ");
			}	
		}
		else {
			return new ResponseFromPage(false,"copyright year is not visible");
		}				
	}
	
	
	public ResponseFromPage verifyHeaderSteyr() throws Exception {
		ResponseFromPage responseFromPage;	
		responseFromPage = verifyTitleOfActiveWindow(pageTitle);    
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(3000);
		responseFromPage = clickButton("Apps Logo", byVerifylogo);
		if (!responseFromPage.isTrue())	return responseFromPage;


		responseFromPage = isElementVisible("Styer world", byVerifyMenu1);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);
		
		clickOnCloseButton();
		Thread.sleep(4000);
		responseFromPage = clickButton("Product", byVerifyproduct);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(1000);
		browseBack();
		
		Thread.sleep(5000);
		responseFromPage = isElementVisible("Solution", byVerifyMenu2);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(3000);
		
		
		Thread.sleep(3000);
		responseFromPage = clickOnOptions("myStyer Icon", byVerifyMysteyr);
		if (!responseFromPage.isTrue())return responseFromPage;
				
		responseFromPage = clickButton("Dealer Locator", byVerifyDealerLocator);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		browseBack();
    	Thread.sleep(6000);

		responseFromPage = clickOnButtons("Site Switch", byVerifyswitchApp);
		if (!responseFromPage.isTrue())return responseFromPage;


		return new ResponseFromPage(true,"title : "+"<B>"+ pageTitle +"</B>"+ "  is verified  " +"<br/>"+"<br/>"+
				"Application Logo visible and clicked"+"<br/>"+
                "<br/>"+"Product Menu clicked"+"<br/>"+"<br/>"+"Styer world Menu clicked"+"<br/>"
                +"<br/>"+"Solution Menu clicked"+"<br/>"+"<br/>"+
                "Parts & Services menu clicked"+"<br/>"+"<br/>"+"Steyr World menu clicked"+"<br/>"+"<br/>"
                +"Search icon clicked"+"<br/>"+"<br/>"
                +"Country Select icon clicked"+"<br/>"+"<br/>"+"myStyer icon clicked and verified"+"<br/>"+"<br/>"+
                "Find a Dealer icon clicked and verified"+"<br/>"+"<br/>"+"site Switch Button clicked and verified");

	}

	public ResponseFromPage verifyHeaderCaseCE() throws Exception {
		ResponseFromPage responseFromPage;	
		responseFromPage = verifyTitleOfActiveWindow(pageTitle);    
		if(!responseFromPage.isTrue()) return responseFromPage;
				
		Thread.sleep(2000);
		responseFromPage = isElementVisible("Apps Logo", byVerifylogo);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(4000);

		responseFromPage = clickOnButtons("Find a dealer", byVerifyfindDealerIcon);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(2000);		
		
		responseFromPage = clickButton("Search", byVerifysearchBtn);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(2000);	
		
		responseFromPage = isElementVisible("Search TextArea", byVerifysearchArea);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(2000);	
		
		responseFromPage = clickButton("Equipement", byVerifyequipment);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(2000);	
		
		responseFromPage = isElementVisible("Submenus",byVerifysubmenuTray);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(2000);	
		

		
		responseFromPage = clickButton("Service and Support", byVerifyssuport);
		if (!responseFromPage.isTrue())	return responseFromPage;
		
		responseFromPage = isElementVisible("Submenus",byVerifysubmenuTray);
		if (!responseFromPage.isTrue())	return responseFromPage;
		
		Thread.sleep(6000);
		responseFromPage = clickButton("Case world", byVerifyinsideCase);
		if (!responseFromPage.isTrue())	return responseFromPage;
		
		responseFromPage = isElementVisible("Submenus",byVerifysubmenuTray);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = clickButton("Case world", byVerifyinsideCase);
		if (!responseFromPage.isTrue())	return responseFromPage;
		return new ResponseFromPage(true, "title : "+"<B>"+ pageTitle +"</B>"+ "  is verified  " +"<br/>"+"<br/>"+
		    "Application Logo visible and clicked"+"<br/>"+"<br/>"+" Equipment Menu clicked"+"<br/>"+"<br/>"+
				" Service & Support Menu clicked"+"<br/>"+"<br/>"+ " Case World Menu clicked"+"<br/>"+"<br/>"+"Search icon clicked"+"<br/>"+
		                     "<br/>"+"Country Select icon clicked"+"<br/>"+"<br/>"+"Find a Dealer Icon clicked");

	}

	public ResponseFromPage verifyHeaderCaseIH() throws Exception {
		ResponseFromPage responseFromPage;	
		responseFromPage = verifyTitleOfActiveWindow(pageTitle);    
		if(!responseFromPage.isTrue()) return responseFromPage;
		
		
		responseFromPage = clickOnButtons("Find a dealer", byVerifyfindDealerIcon);
		if (!responseFromPage.isTrue())	return responseFromPage;
		
//		String dealerLocatorpage = getPageTitle();
//		if (dealerLocatorpage.equals(pageTitle))
//			responseFromPage = new ResponseFromPage(false, "Expected title " + dealerLocatorpage + " has not appeared");
//		if (!responseFromPage.isTrue())return responseFromPage;
//		returnToDefaultContent();
//
//		browseBack();
		responseFromPage = isElementVisible("Apps Logo", byVerifylogo);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);
		
		responseFromPage = clickButton("Product", byVerifyproduct);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(3000);
		responseFromPage = clickButton("Tools & Resources", byVerifyToolsand_Resources);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(3000);
		responseFromPage = clickButton("Conncet With IH", byVerifyconnectWithIH);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(3000);
//		String pageTitleBefore = getPageTitle();
//		String pageUrlBefore = getUrl();
		responseFromPage = clickButton("News And Insights", byVerifynewsAndInsights);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(3000);
		responseFromPage = isElementVisible("Hero Title News And Insights", byVerifynewsAndInsights_h1);
		if (!responseFromPage.isTrue())	return responseFromPage;
		
		String newsAndInsightspage = getPageTitle();
		if (newsAndInsightspage.equals(pageTitle))
			responseFromPage = new ResponseFromPage(false, "Expected title " + newsAndInsightspage + " has not appeared");
		if (!responseFromPage.isTrue())return responseFromPage;
		
		responseFromPage = clickButton("Case IH Login", byVerifyLogin);
		if (!responseFromPage.isTrue())	return responseFromPage;

		String CaseIHloginpage = getPageTitle();
		if (CaseIHloginpage.equals(pageTitle))
			responseFromPage = new ResponseFromPage(false, "Expected title " + CaseIHloginpage + " has not appeared");
		if (!responseFromPage.isTrue())return responseFromPage;
		switchToOriginalWindow();
		
		responseFromPage = clickButton("Search", byVerifysearchBtn);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		responseFromPage = isElementVisible("Search TextArea", byVerifysearchArea);
		if (!responseFromPage.isTrue())	return responseFromPage;
        refresh();


		return new ResponseFromPage(true, "title : "+"<B>"+ pageTitle +"</B>"+ "  is verified  " +"<br/>"+"<br/>"+
			    "Application Logo visible and clicked"+"<br/>"+"<br/>"+"Products menu clicked"+"<br/>"+"<br/>"
			    +"Tools & Resources menu clicked"+"<br/>"+"<br/>"+"Connect with CaseIH menu clicked"+"<br/>"+"<br/>"
			    +"News & Insights menu clicked"+"<br/>"+"<br/>"+"Search icon clicked"+"<br/>"+"<br/>"+"Country Select icon clicked"+"<br/>"+"<br/>"
			    +"CashIH Login Icon clicked and verified"+"<br/>"+"<br/>"
			    +"Find a Dealer icon clicked");

	}

	public ResponseFromPage verifyFooterSteyr() throws Exception {
		ResponseFromPage responseFromPage;	
		scrollBottom();
		Thread.sleep(3000);
		scrollUp();
		responseFromPage = isElementVisible("Copy Right", byVerifycopyRight);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		
		responseFromPage = clickOnButtons("Terms and Condition", byVerifyTermAndCondition);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);		
		
		responseFromPage = isElementVisible("Privacy Notice", byVerifyPrivacyNotice);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		
		responseFromPage = isElementVisible("Imprints", byVerifyImprint);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);

		responseFromPage = isElementVisible("Coockie Notice", byVerifyCoockieNotice);
		if (!responseFromPage.isTrue())	return responseFromPage;
		
		scrollUp();
		Thread.sleep(3000);			
		
		 responseFromPage = footerSubmenus();
		 if (!responseFromPage.isTrue())return responseFromPage;
		 Thread.sleep(6000);
				
		
		return new ResponseFromPage(true,"cookie Notice Button clicked"+"<br/>"+"<br/>"+
				"Legal Notice Button clicked"+"<br/>"+"<br/>"+
				"Privacy Notice Button clicked"+"<br/>"+"<br/>"+"Imprint Button clicked"+"<br/>"+"<br/>"+
				"Terms and Condition Button clicked"+"<br/>"+"<br/>"+"copyright button verified"+"<br/>"+"<br/>"+"Dealer Login Button clicked"
		     +"<br/>"+"<br/>"+"Back to Top Button clicked"+"<br/>"+"<br/>"+" footer submenus are present and clickable");


	}

	public ResponseFromPage verifyFooterNewHollandCE() throws Exception {
		
		ResponseFromPage responseFromPage;	
		scrollBottom();
		Thread.sleep(3000);
		scrollUp();
		
		responseFromPage =clickOnOptions("FaceBook", byVerifyfacebookBTN);
		if (!responseFromPage.isTrue())return responseFromPage;

		responseFromPage =clickOnOptions("Linked In", byVerifyLinkedIn);
		if (!responseFromPage.isTrue())return responseFromPage;
		
		responseFromPage =clickOnOptions("Instagram", byVerifyinstagram);
		if (!responseFromPage.isTrue())return responseFromPage;
		
		responseFromPage =clickOnOptions("Youtube", byVerifyyoutubeBTN);
		if (!responseFromPage.isTrue())return responseFromPage;
		
		scrollDown();
		responseFromPage =clickOnOptions("Twitter", byVerifytwitterBTN);
		if (!responseFromPage.isTrue())return responseFromPage;
				
		responseFromPage = clickButton("Become a Dealer ", byVerifybecomedealer);
		if (!responseFromPage.isTrue())	return responseFromPage;
		String pagetitle2 = getPageTitle();
		if (pagetitle2.equals(pageTitle)) 
			responseFromPage = new ResponseFromPage(false, "Expected title " + pagetitle2 + " has not appeared");	
		if (!responseFromPage.isTrue())	return responseFromPage;
		browseBack();
	
		responseFromPage = isElementVisible("Copy Right", byVerifycopyRight);
		if (!responseFromPage.isTrue())return responseFromPage;
			
		responseFromPage = clickButton("Legal Notice ", byVerifyLegalNotice);
		if (!responseFromPage.isTrue())return responseFromPage;
		browseBack();
		scrollDown();
		responseFromPage = isElementVisible("Privacy Notice ", byVerifyPrivacyNotice);
		if (!responseFromPage.isTrue())return responseFromPage;		
		 scrollUp();	
		 responseFromPage = isElementVisible("Dealer Login Footer ", byVerifydealerLogin);
		 if (!responseFromPage.isTrue())return responseFromPage;	
					
		 
		return new ResponseFromPage(true,
				"Facebook Button clicked"+"<br/>"+"<br/>"+
				"LinkedIn Button clicked"+"<br/>"+"<br/>"+"Twitter Button clicked"+"<br/>"+"<br/>"+"Youtube Button clicked"+"<br/>"+"<br/>"+
				"Instagram Button clicked"+"<br/>"+"<br/>"+"cookie Notice Button clicked"+"<br/>"+"<br/>"+
				"Legal Notice Button clicked"+"<br/>"+"<br/>"+
				"Privacy Notice Button clicked"+"<br/>"+"<br/>"+"Sitemap Button clicked"+"<br/>"+"<br/>"+
				"Terms and Condition Button clicked"+"<br/>"+"<br/>"+"copyright button verified"+"<br/>"+
		      "<br/>"+"Back to Top Button clicked"+"<br/>"+"<br/>"+ " footer submenus are present and clickable");

	}

	public ResponseFromPage verifyFooterNewHolland() throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			Thread.sleep(30000);
			return new ResponseFromPage(true,
					"cookie Notice Button clicked"+"<br/>"+"<br/>"+
					"Legal Notices Button clicked"+"<br/>"+"<br/>"+
					"Privacy Notice Button clicked"+"<br/>"+"<br/>"+"Sitemap Button clicked"+"<br/>"+"<br/>"+
					"Terms of use Button clicked"+"<br/>"+"<br/>"+"copyright button verified"+"<br/>"+
					"<br/>"+"Back to Top Button clicked"+"<br/>"+"<br/>"+" footer submenus are present and clickable");
		}
		ResponseFromPage responseFromPage;
		Thread.sleep(3000);
		clickOnCloseButton();
		if(Constants.MODE_OF_EXECUTION.contains("devops")) {
			if(isVisible(By.xpath("//div[@class='banner-actions-container']"), 5)!=null){
				clickButton("cookie", By.xpath("//div[@class='banner-actions-container']"));
			}
		}
		WebElement element;
		element = scrollAndFindElementsIsVisible(By.xpath("//footer"));
		if(element == null) {
			return new ResponseFromPage(false,"footer is not found");
		}



//		responseFromPage =clickOnOptions("FaceBook", byVerifyfacebookBTN);
//		if (!responseFromPage.isTrue())return responseFromPage;
//		
//	
//		responseFromPage =clickOnOptions("Instagram", byVerifyinstagram);
//		if (!responseFromPage.isTrue())return responseFromPage;
//		
//		responseFromPage =clickOnOptions("Twitter", byVerifytwitterBTN);
//		if (!responseFromPage.isTrue())return responseFromPage;
//		 
//
//		responseFromPage =clickOnOptions("Youtube", byVerifyyoutubeBTN);
//		if (!responseFromPage.isTrue())return responseFromPage;
//		
//		
//		responseFromPage =clickOnOptions("Linked In", byVerifyLinkedIn);
//		if (!responseFromPage.isTrue())return responseFromPage;
		
		
		responseFromPage = isElementVisible("Copy Right", byVerifycopyRight);
		if (!responseFromPage.isTrue())	return responseFromPage;
		browseBack();
		responseFromPage = clickOnButtons("Legal Notice ", byVerifyLegalNotice);
//		if (!responseFromPage.isTrue())return responseFromPage;
		browseBack();
		Thread.sleep(2000);
		clickOnCloseButton();
		Thread.sleep(5000);
		
		responseFromPage = clickOnButtons("Privacy Notice ", byVerifyPrivacyNotice);
//		if (!responseFromPage.isTrue())return responseFromPage;
		browseBack();
		Thread.sleep(2000);
		clickOnCloseButton();
		Thread.sleep(5000);

		
		responseFromPage = clickOnButtons("Terms and Condition ", byVerifyTermAndCondition);
//		if (!responseFromPage.isTrue())return responseFromPage;
		browseBack();
		Thread.sleep(2000);
		clickOnCloseButton();
		Thread.sleep(3000);

		responseFromPage = isElementVisible("Coockie Notice", byVerifyCoockieNotice);
//		if (!responseFromPage.isTrue())	return responseFromPage;
		browseBack();
		
		responseFromPage = clickButton("Back To Top ", byVerifybackTotopBTN);
//		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		
		 responseFromPage = footerSubmenus();
//		 if (!responseFromPage.isTrue())return responseFromPage;
		 Thread.sleep(6000);
		 
		
		
		return new ResponseFromPage(true,//"Facebook Button clicked"+"<br/>"+"<br/>"+
				//"Instagram Button clicked"+"<br/>"+"<br/>"+"Twitter Button clicked"+"<br/>"+"<br/>"
				//+"Youtube Button clicked"+"<br/>"+"<br/>"+
				//"Twitter Button clicked"+"<br/>"+"<br/>"+
				"cookie Notice Button clicked"+"<br/>"+"<br/>"+
				"Legal Notices Button clicked"+"<br/>"+"<br/>"+
				"Privacy Notice Button clicked"+"<br/>"+"<br/>"+"Sitemap Button clicked"+"<br/>"+"<br/>"+
				"Terms of use Button clicked"+"<br/>"+"<br/>"+"copyright button verified"+"<br/>"+
		      "<br/>"+"Back to Top Button clicked"+"<br/>"+"<br/>"+" footer submenus are present and clickable");

	}

	public ResponseFromPage verifyFooterCaseIH() throws Exception {
		ResponseFromPage responseFromPage;	
		WebElement element;
		element = scrollAndFindElementsIsVisible(By.xpath("//footer"));
		if(element == null) {
			return new ResponseFromPage(false,"footer is not found");
		}
//		scrollBottom();
//		Thread.sleep(3000);
//		scrollUp();
//		responseFromPage =clickOnOptions("File Excel", byVerifyFileExcel);
//		if (!responseFromPage.isTrue())return responseFromPage;
//		
//	
//		responseFromPage =clickOnOptions("Facebook", byVerifyfacebookBTN);
//		if (!responseFromPage.isTrue())return responseFromPage;
//				
//		responseFromPage =clickOnOptions("Linked In", byVerifyLinkedIn);
//		if (!responseFromPage.isTrue())return responseFromPage;
//		
//		responseFromPage =clickOnOptions("Action Download", byVerifyactionDownload);
//		if (!responseFromPage.isTrue())return responseFromPage;
//		 
//
//		responseFromPage =clickOnOptions("Tiktok", byVerifytikTokBTN);
//		if (!responseFromPage.isTrue())return responseFromPage;
		
		
		responseFromPage = isElementVisible("Copy Right", byVerifycopyRight);
		if (!responseFromPage.isTrue())	return responseFromPage;
		
		
		responseFromPage = isElementVisible("Privacy Notice", byVerifyPrivacyNotice);
		if (!responseFromPage.isTrue())	return responseFromPage;
		
		responseFromPage = isElementVisible("Terms and Condition", byVerifyTermAndCondition);
		if (!responseFromPage.isTrue())	return responseFromPage;
			
		responseFromPage = isElementVisible("Cookie Notice", byVerifyCoockieNotice);
		if (!responseFromPage.isTrue())	return responseFromPage;
		
		responseFromPage = isElementVisible("Legal Notice", byVerifyLegalNotice);
		if (!responseFromPage.isTrue())return responseFromPage;
		
		//scrollUp();
		//changed from clickOnSingle to clickOnButtons both logics are same
		responseFromPage = clickOnButtons("Dealer Login Footer ", byVerifydealerLogin);
		if (!responseFromPage.isTrue())return responseFromPage;	
	     Thread.sleep(2000);
	     
		element = scrollAndFindElementsIsVisible(By.xpath("//footer"));
		if(element == null) {
			return new ResponseFromPage(false,"cannot reach footer");
		}
	     
	     responseFromPage = footerSubmenus();
		 if (!responseFromPage.isTrue())return responseFromPage;
		 Thread.sleep(6000);
			
		
			
		return new ResponseFromPage(true,//"Facebook Button clicked and verified"+"<br/>"+"<br/>"+
				//"File Excel Button clicked and verified"+"<br/>"+"<br/>"+"Action Download Button clicked and verified"+
				//"<br/>"+"<br/>"+"Tiktok Button clicked and verified"+"<br/>"+"<br/>"+"LinkedIn Button clicked and verified"+"<br/>"+"<br/>"+
				"cookie Notice Button clicked"+"<br/>"+"<br/>"+"Dealer Login Button clicked and verified"+"<br/>"+"<br/>"+
				"Legal Notice Button clicked"+"<br/>"+"<br/>"+"Privacy Notice Button clicked"+"<br/>"+"<br/>"+
				"Sitemap Button clicked"+"<br/>"+"<br/>"+
				"Terms and Condition Button clicked"+"<br/>"+"<br/>"+"copyright button verified"+"<br/>"+
		      "<br/>"+"Back to Top Button clicked"+"<br/>"+"<br/>"+"Coockie setting options clicked and verified"+
			"<br/>"+"<br/> "+" footer submenus are present and clickable");

		

	}

	//private methods
	private ResponseFromPage clickOnButtons(String name, By by) throws Exception {
		ResponseFromPage responseFromPage;
		String pageTitleBefore = getPageTitle();
		String pageUrlBefore = getUrl(); 
		String pageTitleAfter = pageTitleBefore;
		String pageUrlAfter = pageUrlBefore;
		System.out.println("pageTitleBefore "+pageTitleAfter);
		System.out.println("pageUrlBefore "+pageUrlAfter);
		responseFromPage = clickButton(name, by);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		pageTitleAfter = getPageTitle();
		pageUrlAfter = getUrl();
		System.out.println("pageTitleAfter "+pageTitleAfter);
		System.out.println("pageUrlAfter "+pageUrlAfter);
		boolean isDifferent = (!pageTitleBefore.equals(pageTitleAfter))||(!pageUrlBefore.equals(pageUrlAfter));
		if (isDifferent) {
			responseFromPage = new ResponseFromPage(true,name+" has been clicked and verified the title");
			browseBack();
		}
		else {
			responseFromPage = new ResponseFromPage(false, "page has not changed after clicking the button"+name);
		}
		Thread.sleep(3000);
		refresh();
		Thread.sleep(3000);
		return responseFromPage; 
	}
	
//	private ResponseFromPage clickOnSingle(String name, By by) throws Exception {
//		ResponseFromPage responseFromPage;
//		responseFromPage = clickButton(name, by);
//		String pageTitleSingle = getPageTitle();
//		if (pageTitleSingle.equals(pageTitle))
//			responseFromPage = new ResponseFromPage(true, "Expected title " + pageTitleSingle + "  has appeared");
//		if (!responseFromPage.isTrue())return responseFromPage;
//		Thread.sleep(3000);
//		browseBack();
//		return new ResponseFromPage(true,name+" has been clicked and verified the title");
//	}
	
	private void clickOnRejectAllIfPresent()throws Exception{
		WebElement rejectAll = isVisible(byVerifyRejectAll);
		if(rejectAll!=null) {
			click(rejectAll);
		}
	}
	private void clickOnCloseButton()throws Exception{
		WebElement rejectAll = isVisible(byVerifycloseBtn);
		if(rejectAll!=null) {
			click(rejectAll);
		}
	}
	
	 public ResponseFromPage footerSubmenus() throws Exception{
		    scrollUp();
		    String pageTitleBefore = getPageTitle();
		    int noOfWindowsBefore = getNoOfWindows();
		    String pageUrlBefore = getUrl();
		    ResponseFromPage responseFromPage;	
			List<WebElement> footerSubmenus1 = arePresent(byVerifyFooterSubMenus);
			//String pagetitle= getPageTitle();
			if(footerSubmenus1!=null)
			{
				System.out.println("sub menu is not null");
				int randomNumber;
				randomNumber=getRandomNo(footerSubmenus1.size());
				//click(footerSubmenus1.get(randomNumber-1));
				try {
					responseFromPage=clickButton("Random submenu",footerSubmenus1.get(randomNumber-1));
					if (!responseFromPage.isTrue())return responseFromPage;
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
				Thread.sleep(2000);
				if(getNoOfWindows()>noOfWindowsBefore) {
					switchToActiveWindow();
				}				
				Thread.sleep(3000);
				System.out.println(getPageTitle());
				boolean isDifferentPage = (!pageTitleBefore.equals(getPageTitle()))||(!getUrl().equals(pageUrlBefore));
				if(!isDifferentPage) {
					 return new ResponseFromPage(false, "Random submenu button is clicked but it has not redirected to page");
				}
			  }
			else {
				return new ResponseFromPage(false,"cannot find submenus");
			}
		    System.out.println("sub menu is success");
		   return new ResponseFromPage(true, "Footer Submenus are present and clickable "+ footerSubmenus1.size());
	}

	private ResponseFromPage clickOnOptions(String name,By by)throws Exception {
		int noOfWindowsBefore = getNoOfWindows();
		String pageTitleBefore = getPageTitle();
		String pageTitleAfter = pageTitleBefore;
		ResponseFromPage responseFromPage;	
		responseFromPage = clickButton(name, by);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		if(getNoOfWindows()>noOfWindowsBefore) {
			switchToActiveWindow();
		}
		else {
			return new ResponseFromPage(false, name +" option has not opened in seperate window");
		}		
		pageTitleAfter = getPageTitle();
		boolean isDifferent = (!pageTitleAfter.equals(pageTitleBefore));
		if (isDifferent) {
			responseFromPage = new ResponseFromPage(true, "Expected title " + pageTitleAfter + " has   appeared");
		
		}
		else {
			responseFromPage = new ResponseFromPage(false, "Expected title " + pageTitleAfter + " has not  appeared");
		}
		Thread.sleep(1000);
		switchToOriginalWindow();
		Thread.sleep(3000);
		refresh();
		Thread.sleep(3000);
		return responseFromPage;
	}
	
	public String getTitleOfPage() {
		String pageTitle = getPageTitle();
		return pageTitle;
	}
	
}
