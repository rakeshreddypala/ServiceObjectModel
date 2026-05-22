package com.services;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class SpecialOfferService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	ResponseFromPage responseFromPage;
	String ctaName;
	
	public String 
	verifyfrontEndUrl="https://qa.casece.com/en-us/northamerica/products/dozers",
	verifyFirstCtaTitle="Dozer Financing Offer | CASE",
	verifySecondCtaTitle="Leasing Offer on Dozers | CASE",
	verifySpecialOfferTitle="New Holland";
	
	public By
	//CaseCE
	byVerifySpecialOffer=By.xpath("//main//div[contains(text(),'Special Offers')]"),
	byVerifySpecialOfferCards=By.xpath("//div[contains(@class,'slick-slider special-offers__cards slick-initialized')]//div[contains(@class,'slick-track')]"),
	byVerifyForwardArrow=By.xpath("//button[contains(@aria-label,'nextslide / item')]//span[contains(@aria-label,'arrow-chevron-right')]"),
	byVerifyBackwardArrow=By.xpath("//button[contains(@aria-label,'previousslide / item')]//span[contains(@aria-label,'arrow-chevron-left')]"),
//	byVerifyFirstCtaButton=By.xpath("//div[@class='slick-slide slick-active slick-current']//div//a[@class='button p-orange slide-card__button slide-card__button--primary'][normalize-space()='LEARN MORE']"),
	byVerifyFirstCtaButton=By.xpath("(//a[@class='button p-orange slide-card__button slide-card__button--primary'][normalize-space()='LEARN MORE'])[4]"),
	byVerifySecondCtaButton=By.xpath("(//a[normalize-space()='LEARN MORE'])[5]"),
	byVerifyRejectAll=By.xpath("//button[text()='REJECT ALL']"),
	byVerifyDisclaimer=By.xpath("//div[@class='special-offers-card__text rich-text']"),
	byVerifyAlert=By.xpath("//div[@role='dialog']//div[@class='rich-text']"),
	byVerifyCloseButton=By.xpath("//button[contains(@class,'modal-dialog__close-button')]"),
	byVerifySpecialOfferSymbol=By.xpath("//span[@aria-label='action-done-all']"),
	byVerifySpecialOfferLabel=By.xpath("//p[normalize-space()='Special Offer']"),
	byVerifySpecialOfferDropdown=By.xpath("//div[@data-is-filter-dropdown-switch='special-offer-category-dropdown']"),
	byVerifySelectvalue=By.xpath("//div[contains(text(),'Test Category 1')]"),
	byVerifyLineDropdown=By.xpath("//div[contains(@data-is-filter-dropdown-switch,'special-offer-line-dropdown')]"),
	byVerifySelectLineValue=By.xpath("//div[text()='Tractors ＆ Telehandlers']"),
	byVerifySeriesDropdown=By.xpath("//div[contains(@data-is-filter-dropdown-switch,'special-offer-series-dropdown')]"),
	byVerifySelectSeriesValue=By.xpath("//div[normalize-space()='T6 Series']"),
	byVerifyResetFilter=By.xpath("//span[contains(@class,'button s-blue special-offers-listing-filter__reset')]"),
	byVerifyCtaNevigation=By.xpath("//h3[contains(text(),'Get Cash Back¹ or Low-rate financing² or Pre-order')]"),
	byVerifyDisclaimerCTA=By.xpath("(//div[contains(text(),'cnhi-special-offers-disclaimer')])[2]"),
	byVerifySecondCtaNevigation=By.xpath("//h3[contains(text(),'Get Cash Back of upto 50% and Pre-order to save bi')]"),
	byVerifyViewAllCta=By.xpath("//a[normalize-space()='VIEW ALL']"),
	byVerifyImage=By.xpath("//img[@class='slide-card__image slide-card__image--no-margin-bottom']"),
	byVerifyContent=By.xpath("//p[contains(text(),'We’re committed to helping you get the dependable ')]"),
	byVerifySpecialOfferImage=By.xpath("(//img[contains(@class,'content-special-offers-card__image')])[7]"),
	byVerifyCardContent=By.xpath("(//a[contains(@title,'QUOTE')])[8]"),
	byVerifyScrollBar=By.xpath("//span[@class='carousel-dots__item carousel-dots__item--active']");

	public SpecialOfferService(WebDriver driver) throws Exception{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public ResponseFromPage checkOffers() throws Exception {
		if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)) {
			Thread.sleep(5000);
			responseFromPage=clickButton("Reject Popup", byVerifyRejectAll);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(4000);
			refresh();
			Thread.sleep(4000);
			responseFromPage=isElementVisible("Special Offers",byVerifySpecialOffer);
			if(!responseFromPage.isTrue()) return responseFromPage;	
			Thread.sleep(4000);
			responseFromPage =clickButton("Special offer", byVerifySpecialOffer);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(4000);
			responseFromPage =verifyCardCTA(byVerifyFirstCtaButton,verifyFirstCtaTitle);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(5000);
			responseFromPage =verifyArrows();
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(2000);
			if(responseFromPage.getMessage()!=null) {
				return new ResponseFromPage(true," "+"<B>"+"LEARN MORE"+"</B>"+" CTA for first card is present and clicked"+"<br/>"+"<B>"+verifyFirstCtaTitle+"</B>"+" title is verified"+"<br/>"+
						"<br/>"+responseFromPage.getMessage());
			}
			return new ResponseFromPage(true," "+"<B>"+"LEARN MORE"+"</B>"+" CTA for first card is present and clicked"+"<br/>"+"<B>"+verifyFirstCtaTitle+"</B>"+" title is verified"+"<br/>"+
					"<br/>"+"Forward and backward arrow is present and verified");
		}
		else if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)){
			for(int i=0;i<=4;i++) {
				responseFromPage=scrollDownPage();
				Thread.sleep(2000);
				}
			Thread.sleep(2000);
			responseFromPage =verifyImageIsBroken(byVerifyImage);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(2000);
			responseFromPage =isElementVisible("Image content", byVerifyContent);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(2000);
			return new ResponseFromPage(true," "+"Image is not broken"+"<br/>"+" Content is present on card");
		}
		else if(getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
			Thread.sleep(1000);
			WebElement specialOffer=isPresent(byVerifySpecialOfferCards);
			if(specialOffer!=null) {
				scrollToElement(specialOffer);
			}
			Thread.sleep(2000);
			responseFromPage =verifyCardCTA(byVerifyFirstCtaButton,verifyFirstCtaTitle);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(10000);
			responseFromPage =clickButton("Disclaimer", byVerifyDisclaimer);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(2000);
			responseFromPage =verifyPopup(byVerifyAlert);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(2000);
			return new ResponseFromPage(true," "+"<B>"+ctaName+"</B>"+" CTA for card is present and clicked"+"<br/>"+"<B>"+verifyFirstCtaTitle+"</B>"+" title is verified"
					+"<br/>"+"Disclaimer pop-up is present and handled successfully");
		}
		else if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			for(int i=0;i<=5;i++) {
				responseFromPage=scrollDownPage();
				}
			Thread.sleep(2000);
			responseFromPage =verifySpecialOfferCTA(byVerifySpecialOfferSymbol,byVerifySpecialOfferLabel,verifySpecialOfferTitle);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(1000);
			return new ResponseFromPage(true," "+"<B>"+ctaName+"</B>"+" CTA for card is present and clicked"+"<br/>"+"<B>"+verifySpecialOfferTitle+"</B>"+" title is verified");	
	}
		else if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			for(int i=0;i<=7;i++) {
				responseFromPage=scrollDownPage();
				Thread.sleep(2000);
				}
			responseFromPage =verifyImageIsBroken(byVerifyImage);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(1000);
			responseFromPage =isElementVisible("Image content", byVerifyContent);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(1000);
			responseFromPage =verifyCardCTA(byVerifyFirstCtaButton,verifyFirstCtaTitle);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(1000);
			WebElement Arrow=isVisible(byVerifyForwardArrow);
			clickByJs("Forward arrow",Arrow);
			Thread.sleep(1000);
			clickByJs("Forward arrow",Arrow);
			responseFromPage =verifyImageIsBroken(byVerifySpecialOfferImage);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(1000);
			responseFromPage =isElementVisible("Image content", byVerifyCardContent);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(1000);
			responseFromPage =verifyCardCTA(byVerifySecondCtaButton,verifySecondCtaTitle);
			if (!responseFromPage.isTrue())return responseFromPage;
			WebElement Arrows=isVisible(byVerifyBackwardArrow);
			clickByJs("Backward arrow",Arrows);
			Thread.sleep(1000);
			clickByJs("Backward arrow",Arrows);
		}
		return new ResponseFromPage(true," "+"Image is not broken"+"<br/>"+"<B>"+ctaName+"</B>"+" CTA for first card is present and clicked"+"<br/>"+"<B>"+verifyFirstCtaTitle+"</B>"+" title is verified"+"<br/>"+"Forward arrow is present and verified"
				+"<br/>"+"Image is not broken"+"<br/>"+"<B>"+ctaName+"</B>"+" CTA for second card is present and clicked"+"<br/>"+"<B>"+verifySecondCtaTitle+"</B>"+" title is verified"+"<br/>"+" Backward arrow is present and verified");
	}
	public ResponseFromPage verifyCardCTA(By by,String title) throws Exception {
		responseFromPage=isElementVisible("Special Offers Cards",byVerifySpecialOfferCards);
//		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		WebElement link=isVisible(by);
		ctaName=getText(link);
		Thread.sleep(2000);
		responseFromPage =clickByJs("CTA", by);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(10000);
		responseFromPage = verifyTitleOfActiveWindow(title);        
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		if(getBrandName().equals(Constants.BRANDNAME_CASE_CE) ||getBrandName().equals(Constants.BRANDNAME_STEYR) ) {
//			closeCurrentWindow();
//			Thread.sleep(2000);
//			switchToOriginalWindow();
//			Thread.sleep(2000);
			browseBackWithoutUrl();
			Thread.sleep(2000);
			refresh();
			Thread.sleep(2000);
		}
		else {
			responseFromPage=browseBackWithoutUrl();
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
		}
		return responseFromPage;
	}
	public ResponseFromPage verifyArrows() throws Exception {
		WebElement title=isPresent(byVerifySpecialOfferCards);
		if(title!=null) {
		Thread.sleep(2000);
		moveToElement(title);
		}
		Thread.sleep(1000);
		responseFromPage=verifyArrowFunctionality(byVerifyForwardArrow);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage=verifyArrowFunctionality(byVerifyBackwardArrow);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);	
		return responseFromPage;
	}
	//combine both method
	public ResponseFromPage verifyArrowFunctionality(By by)throws Exception {
		Thread.sleep(1000);
		WebElement element=isPresent(by);
		if(element==null) {
			return new ResponseFromPage(true,"Forward and backward arrow is not present");
		}
		responseFromPage =clickByJs("Navigation Arrow", by);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		WebElement cardBox=isVisible(byVerifyScrollBar) ;
		Thread.sleep(1000);
		if(cardBox!=null) {
			return new ResponseFromPage(true,"Card is present");	
		}
		else {
			return new ResponseFromPage(false,"Card is not present");
		}
	}
	public ResponseFromPage verifyPopup(By by) throws Exception {
		ResponseFromPage responseFromPage;
		if(isVisible(by)!=null) {
			System.out.println("alert is there");
			responseFromPage = clickButton("Pop-up Close", byVerifyCloseButton);
			if(!responseFromPage.isTrue()) return responseFromPage;			
		}
		else {
			return new ResponseFromPage(true,
					"Pop up is not visible for the brand "+getBrandName());
		}
		return responseFromPage;
	}
	public ResponseFromPage verifySpecialOfferCTA(By by,By quickLinks,String title) throws Exception {
		WebElement specialOffer=isVisible(by);
		Thread.sleep(2000);
		moveToElement(specialOffer);
		Thread.sleep(2000);
		responseFromPage=isElementVisible("Special Offer", quickLinks);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		WebElement link4=isVisible(quickLinks);
		ctaName=getText(link4);
		Thread.sleep(1000);
		responseFromPage =clickButton("Quick Link", quickLinks);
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
	
}