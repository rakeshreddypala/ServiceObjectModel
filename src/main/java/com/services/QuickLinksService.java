package com.services;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class QuickLinksService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	ResponseFromPage responseFromPage;
	String dealer;
	String build;
	public String 
	verifyfrontEndUrl= "https://qa103.casece.com/en-gb/europe",
	verifyRequestQuoteTitle="Request a quote | CASE UK",
	verifyBuyPartTitle= "		CASE Construction | Genuine Parts and Accessories for Construction Equipment and Assemblies  | MyCNH EU Store",
	verifyContactUsTitle="Contact Us Page | CASE UK",
	verifyFindDealerTitle="Locate a CASE dealer near you | CASE UK",
	//NH
	verifyCompareSpecificationTitle="Compare | New Holland",
	verifyBuildPriceTitle="Build & Price - Configurator  | New Holland",
	verifyDownloadBroshureTitle="growing-energy | New Holland",
	verifyOperatorManualTitle="My New Holland",
	verifyOfferPromotionTitle="growing-energy | New Holland";
	//locators
	public By
	//caseCE & NHC
	byVerifyRequestQuoteSymbol=By.xpath("span[aria-label='quicklink-request-a-quote']"),
	byVerifyRequestQuote=By.xpath("//p[normalize-space()='REQUEST A QUOTE']"),
	byVerifyProceed=By.xpath("//button[text()='PROCEED']"),
	byVerifyBuyPartSymbol=By.xpath("//span[@aria-label='action-shopping-cart']"),
	byVerifyBuyPart=By.xpath("//p[normalize-space()='BUY PARTS']"),
	byVerifyContactUsSymbol=By.xpath("//span[@aria-label='phone-messages-mess-circle']"),
	byVerifyContactUs=By.xpath("//p[normalize-space()='Contact Us']"),
	byVerifyFindDealerSymbol=By.xpath("//span[@aria-label='person-people']"),
	byVerifyFinddealer=By.xpath("//p[normalize-space()='FIND A DEALER']"),
	//NH
	byVerifyCompareSymbol=By.xpath("//div[@class='quick-links-link__image']//span[@aria-label='quicklink-compare']"),
	byVerifyCompareSpecification=By.xpath("//p[normalize-space()='Compare specifications']"),
	byVerifyBuildPriceSymbol=By.xpath("//div[contains(@class,'quick-links-link__image')]//span[contains(@aria-label,'quicklink-configure')]"),
	byVerifyBuildPrice=By.xpath("//p[normalize-space()='BUILD & PRICE']"),
	byVerifyDownloadBroshureSymbol=By.xpath("//span[@aria-label='action-download']"),
	byVerifyDownloadBroshure=By.xpath("//p[normalize-space()='Download brochure']"),
	byVerifyOperatorManualsSymbol=By.xpath("//span[contains(@aria-label,'quicklink-operators-manual')]"),
	byVerifyOperatorManuals=By.xpath("//p[normalize-space()='Operator Manuals']"),
	byVerifyOfferPromationSymbol=By.xpath("//span[contains(@aria-label,'communication-promo-pricetag')]"),
	byVerifyOfferPromation=By.xpath("//p[normalize-space()='Offers & Promotions']"),
	byverifyImage=By.xpath("//img[@alt='NH_Discover_Financing.jpg']"),
	//Steyr
	byVerifyConfigureMachineSymbol=By.xpath("//span[@aria-label='quicklink-configure']"),
	byVerifyConfigureMachine=By.xpath("//p[normalize-space()='Configure your machine']"),
	byVerifyFindRightProductSymbol=By.xpath("//span[@aria-label='quicklink-find-product']"),
	byVerifyFindRightProduct=By.xpath("//p[normalize-space()='Find the right product']");


	public QuickLinksService(WebDriver driver) throws Exception{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public ResponseFromPage verifyQuickLinks() throws Throwable {
		ResponseFromPage responseFromPage;
		switch (getBrandName()) {
		case (Constants.BRANDNAME_CASE_CE):
			responseFromPage = verifyQuickLinksOnCaseCE();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		break;
		case (Constants.BRANDNAME_STEYR):
			responseFromPage = verifyQuickLinksOnSteyr() ;
		if (!responseFromPage.isTrue())
			return responseFromPage;
		break;
		case (Constants.BRANDNAME_NEW_HOLLAND):
			responseFromPage = verifyQuickLinksOnNH();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		break;
		case (Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION):
			responseFromPage = verifyQuickLinksOnNHC();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		break;
		default:
			return new ResponseFromPage(false, "Incorrect Brand");
		}
		return responseFromPage;
	}
	public ResponseFromPage verifyQuickLinksOnCaseCE()  throws Exception{
		ResponseFromPage responseFromPage;
		Thread.sleep(2000);
		responseFromPage=clickButton("Proceed", byVerifyProceed);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		//Contact Us
		responseFromPage=verifyCTA(byVerifyContactUsSymbol,byVerifyContactUs,verifyContactUsTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		//Find Dealer
		responseFromPage=verifyCTA(byVerifyFindDealerSymbol,byVerifyFinddealer,verifyFindDealerTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;				
		Thread.sleep(1000);
		return new ResponseFromPage(true," "+"<B>"+"CONTACT US"+"</B>"+" CTA is present and clicked"+"<br/>"+"<B>"+verifyContactUsTitle+"</B>"+" title is verified"+"<br/>"+"<B>"+dealer+"</B>"+" CTA is present and clicked"
				+"<br/>"+"<B>"+verifyFindDealerTitle+"</B>"+" title is verified");
	}
	public ResponseFromPage verifyQuickLinksOnNHC()  throws Exception{
		ResponseFromPage responseFromPage;
		Thread.sleep(2000);
		//REQUEST A QUOTE
		responseFromPage=verifyCTA(byVerifyRequestQuoteSymbol,byVerifyRequestQuote,verifyRequestQuoteTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		//Buy Part  
		responseFromPage=verifyQuickLinkCTA(byVerifyBuyPartSymbol,byVerifyBuyPart,verifyBuyPartTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true," "+"<B>"+dealer+"</B>"+" CTA is present and clicked"
				+"<br/>"+"<B>"+verifyRequestQuoteTitle+"</B>"+" title is verified"+"<br/>"+"<B>"+build+"</B>"+" CTA is present and clicked"+"<br/>"+"<B>"+verifyBuyPartTitle+"</B>"+" title is verified");
	}
	public ResponseFromPage verifyQuickLinksOnNH()  throws Exception{
		ResponseFromPage responseFromPage;
		for(int i=0;i<=2;i++) {
			responseFromPage=scrollDownPage();
			Thread.sleep(2000);
		}
		//Compare Specification
		responseFromPage=verifyQuickLinkCTA(byVerifyCompareSymbol,byVerifyCompareSpecification,verifyCompareSpecificationTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		//Build & Price
		WebElement compareImage=isVisible(byverifyImage);
		moveToElement(compareImage);
		Thread.sleep(1000);
		responseFromPage=verifyQuickLinkCTA(byVerifyBuildPriceSymbol,byVerifyBuildPrice,verifyBuildPriceTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true," "+"<B>"+"COMPARE SPECIFICATIONS"+"</B>"+" CTA is present and clicked"+"<br/>"
				+"<B>"+verifyCompareSpecificationTitle+"</B>"+" title is verified"+"<br/>"+"<B>"+build+"</B>"+" CTA is present and clicked"+"<br/>"
				+"<B>"+verifyBuildPriceTitle+"</B>"+" title is verified");
	}
	
	public ResponseFromPage verifyQuickLinksOnSteyr()  throws Exception{
		ResponseFromPage responseFromPage;
		//Contact Us
		for(int i=0;i<=2;i++) {
			responseFromPage=scrollDownPage();
			Thread.sleep(2000);
		}
		Thread.sleep(2000);
		responseFromPage=verifyCTA(byVerifyContactUsSymbol,byVerifyContactUs,verifyContactUsTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		//Find Dealer
		responseFromPage=scrollDownPage();
		Thread.sleep(2000);
		WebElement images=isVisible(byverifyImage);
		moveToElement(images);
		Thread.sleep(2000);
		responseFromPage=verifyCTA(byVerifyFindDealerSymbol,byVerifyFinddealer,verifyFindDealerTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true," "+"<B>"+"Get a quote"+"</B>"+" CTA is present and clicked"
				+"<br/>"+"<B>"+verifyContactUsTitle+"</B>"+" title is verified"+"<br/>"+"<B>"+dealer+"</B>"+" CTA is present and clicked"+"<br/>"+"<B>"+verifyFindDealerTitle+"</B>"+" title is verified ");
	}
	public ResponseFromPage verifyCTA(By by,By quickLinks,String title) throws Exception {
		WebElement finddealer=isVisible(by);
		Thread.sleep(2000);
		moveToElement(finddealer);
		Thread.sleep(2000);
		responseFromPage=isElementVisible("Find Dealer", quickLinks);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		WebElement link4=isVisible(quickLinks);
		dealer=getText(link4);
		Thread.sleep(1000);
		responseFromPage =clickButton("Quick Links", quickLinks);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = verifyTitleOfOriginalWindow(title);         
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=browseBackWithoutUrl();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return responseFromPage;
	}
	public ResponseFromPage verifyQuickLinkCTA(By by,By quickLinks,String title) throws Exception {
		WebElement finddealer=isVisible(by);
		Thread.sleep(2000);
		moveToElement(finddealer);
		Thread.sleep(2000);
		responseFromPage=isElementVisible("Find Dealer", quickLinks);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		WebElement link4=isVisible(quickLinks);
		build=getText(link4);
		Thread.sleep(1000);
		responseFromPage =clickButton("Quick Links", quickLinks);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = verifyTitleOfActiveWindow(title);          
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		closeCurrentWindow();
		Thread.sleep(1000);
		switchToOriginalWindow();
		Thread.sleep(1000);
		return responseFromPage;
	}
}
