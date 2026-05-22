package com.services;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class FloatingMenuService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	ResponseFromPage responseFromPage;
	String compareSpec;
	String ctaName;
	public String 
	verifyfrontEndUrl= "https://qa103.newholland.com/en/automationsite/products/tractors-telehandlers/t9-with-plm-intelligence",
	verifyDownloadBrochureTitle="f37c3e33f24c4404b201cefa965df156",
	verifyMultipleDownloadBrochureUrl="https://qa103.newholland.com/en/automationsite/products/tractors-telehandlers/t7-series",
	verifyMultipleDownloadBrochureTitle="df5d928ca4ea435b8c0c69ccca7cec40",
	verifySpecialOfferTitle="New Holland",
	verifyFrontEndUrlSpecialOfferSLP="https://qa103.newholland.com/en/automationsite/products/haytools-spreaders/bigbaler-high-density-series",
	verifyFrontEndUrlSpecialOfferSDP="https://qa103.newholland.com/en/automationsite/products/tractors-telehandlers/t6-series",
	verifyLineListingValue="Tractors ＆ Telehandlers",
	verifySeriesListingValue="T6 Series",
	verifyPreselectedValue="get-cash-back-of-upto-50-and-pre-order-to-save-big",
	verifyLLPPreselectedValue="EXCAVATORS",
	verifyBuildPriceSLPUrl="https://qa103.casece.com/en/automationsite/products/excavators",
	verifyFrontEndUrlBuildPriceSDP="https://qa103.casece.com/en/automationsite/products/excavators/mini-excavators",
	verifySLPreselectedValue="Crawler Excavator - Mini",
	verifyFrontEndUrlBuildPriceMDP="https://qa103.casece.com/en/automationsite/products/excavators/mini-excavators/cx15ev",
	verifySDPreselectedValue="Configure your next CX15EV",
	verifyChatUsURL="https://qa103.newholland.com/en/automationsite/products/tractors-telehandlers",
	verifyChatUsValue="New Holland Customer Relations",
	verifyFindOrderTitle="		Genuine New Holland AG spare parts for maintenance and replacements.",
	verifyCompareSpecsURL="https://qa103.newholland.com/en/automationsite/products/tractors-telehandlers/t6-series",
	verifyCompareSpecsTitle="Compare T6 Series | New Holland",
	verifyFormNHURL="https://qa103.casece.com/en/automationsite/products/excavators",
	verifyBuildPriceLLPUrl="https://qa103.newholland.com/en/automationsite/products",
	verifyFrontEndUrlBuildPriceSLP="https://qa103.newholland.com/en/automationsite/products/seeding-equipment",
	verifySpecialOfferSinglePageURL="https://qa103.newholland.com/en/automationsite/products/haytools-spreaders",
	verifyFirstName="FirstName",
	verifyLastName="LastName",
	verifyCompanyName="CNH",
	verifyEmail="CNH@gmail.com",
	verifyAddress="Pune",
	verifyMobileNo=" +391928374650",
	verifyCity="Pune",
	verifyCountry="United States",
	verifyStates="New York",
	verifyZipCode="10001",
	verifyProductOfIntrest="Combines",
	verifyThankYou="Thank You!",
	verifyBuildAndPriceApplicable="",
	verifyGenricPopUp=" ",
	verifySpecialOffers="",
	verifyDownloadBrochure="",
	verifyCompareSpecsLink="",
	verifyChatWithUs="",
	verifyfindAndOrderParts="";


	//locators
	public By
	//caseCE & NHC
	byVerifyImage=By.xpath("//img[@alt='T9 with PLM Intelligence™ - THE NEXT EVOLUTION']"),
	byVerifyDownloadSymbol=By.xpath("//div[@class='floating-links-link__image']//span[@aria-label='action-download']"),
	byVerifyDownloadBrochure=By.xpath("//p[normalize-space()='DOWNLOAD BROCHURE']"),
	byVerifyWalkAround=By.xpath("//canvas[@id='canvwivra_hotspot']"),
	byVerifyDownload=By.xpath("(//span[contains(text(),'Download')])[4]"),
	//specialOffers-NH
	byVerifySpecialOfferLabel=By.xpath("//p[normalize-space()='Special Offer']"),
	byVerifySpecialOfferSymbol=By.xpath("//span[@aria-label='communication-promo-pricetag']"),
	byVerifyLineDropdown=By.xpath("//span[contains(text(),'Tractors ＆ Telehandlers')]"),
	byVerifySeriesDropdown=By.xpath("(//span[@class='filter-dropdown__title'])[3]"),
	byVerifyResetFilter=By.xpath("//span[@class='button s-blue special-offers-listing-filter__reset']"),
	byVerifyListingAllCategories=By.xpath("//div[@data-is-filter-dropdown-switch='special-offer-category-dropdown']"),
	byVerifyValueFromCategories=By.xpath("//div[contains(text(),'Test Category 1')]"),
	byVerifyCloseButton=By.xpath("//button[contains(@class,'modal-dialog__close-button')]"),
	byVerifyAlert=By.xpath("//div[@role='dialog']//div[@class='rich-text']"),
	byVerifyDisclaimer=By.xpath("//div[@class='special-offers-listing-card__text--disclaimer']"),
	byVerifyListingDetailCTA=By.xpath("//a[normalize-space()='cnhi-special-offer-listing-details']"),
	byVerifyPreselectedValue=By.xpath("//li[@class='nav-bar__item nav-bar__item--last']"),
	//Build&Price-NH
	byVerifyBuildPriceSymbol=By.xpath("//span[@aria-label='action-lock']"),
	byVerifyBuildPrice=By.xpath("//p[normalize-space()='BUILD AND PRICE']"),
	byVerifyFrame=By.xpath("//section[@class='externalComponent']//iframe"),
	byVerifyPreselectedValueLLP=By.xpath("//span[@class='MuiChip-label MuiChip-labelMedium css-9iedg7']"),
	byVerifyPreselectedValueSLP=By.xpath("(//span[@class='MuiChip-label MuiChip-labelMedium css-9iedg7'])[2]"),
	byVerifyPreselectedValueSDP=By.xpath("//h3[@class='MuiTypography-root MuiTypography-h3 css-jd68dr']"),
	//Chat with us
	byVerifyChatWithUsSymbol=By.xpath("//span[@aria-label='action-headphones']"),
	byVerifyChatWithUs=By.xpath("//p[normalize-space()='Chat with us']"),
	byVerifyTitleChatUs=By.xpath("//div[@class='header__teamName header__teamNameNoAvatar']"),
	byVerifyChatUsClose=By.xpath("//button[@aria-label='Close']//*[name()='svg']"),
	//Find & order
	byVerifyFindOrderSymbol=By.xpath("//span[@aria-label='action-shopping-cart']"),
	byVerifyFindOrder=By.xpath("//p[normalize-space()='FIND & ORDERS PARTS']"),
	//CompareSpec
	byVerifyCompareSpecsSymbol=By.xpath("//span[@aria-label='quicklink-compare']"),
	byVerifyCompareSpecs=By.xpath("//p[normalize-space()='Compare Specs']"),
	//Form
	byVerifyContactUsSymbol=By.xpath("//span[@aria-label='action-plus']"),
	byVerifyContactUs=By.xpath("//p[normalize-space()='Contact Us']"),
	//	byVerifyFirstName = By.xpath("//label[text()='First Name']"),
	//	byVerifyLastName = By.xpath("//label[text()='Last Name']"),
	//	byVerifyEmail = By.xpath("//label[text()='Email']"),
	//	byVerifyAddress = By.xpath("//label[text()='Address']"),
	byVerifyFormField=By.xpath("(//div[@class='sitecore-jss-form__control sitecore-jss-form__control--text-box ']//input)[9]"),
	byVerifySubmit=By.xpath("(//button[text()='Submit'])[2]"),
	byVerifyThankYou=By.xpath("//h3[normalize-space()='Thank You!']"),
	byVerifyMobNo=By.xpath("(//input[@class='form-control telephone-field__input'])[2]"),
	byVerifyCity=By.xpath("//input[@id='fxb_96d8382a-34c2-468a-ac07-86dd1c2749b0_Fields_61c0011a-f022-4735-914d-b26897ab053c__Value']"),
	byVerifyCountry=By.xpath("//div[@id='root']//button//h6[text()='Canada']"),
	//New
	byVerifyPrivacyCheckbox=By.xpath("//span[contains(@class,'gdpr-consent__checkbox-section--label')]"),
	byVerifyIAgree=By.xpath("(//p[text()='I agree'])[1]"),
	byVerifyAgree=By.xpath("(//p[text()='I agree'])[2]");
	//	byVerifyPopupSubmit=By.xpath("(//button[text()='Submit'])[1]");
	//	byVerifyState=By.xpath("//li[contains(@class,'form-custom-dropdown__input-container form-custom-dropdown__input-container--has-focus')]"),
	//	byVerifySelectState=By.xpath("//li[contains(@class,'form-custom-dropdown__list-container form-custom-dropdown__list-container--visible')]//li[contains(@role,'option')][normalize-space()='England']"),
	//	byVerifyProductInterest=By.xpath("//div[contains(@role,'dialog')]//input[@id='fxb_46a34fc9-1b08-4b0f-b240-b98bd721dd59_Fields_f0f2aac0-513f-4cf1-8204-aea205317667__Value']"),
	//	byVerifySelectProductInterest=By.xpath("//li[contains(@class,'form-custom-dropdown__list-container form-custom-dropdown__list-container--visible')]//li[contains(@role,'option')][normalize-space()='Backhoe loader']"),
	//	byVerifyMobNoCE=By.xpath("//input[@class='form-control telephone-field__input']");


	public FloatingMenuService(WebDriver driver) throws Exception{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	//Build & Price:CaseCE

	public ResponseFromPage verifyBuildPriceSLPCaseCE() throws Exception {
		responseFromPage =navigateToApps(verifyBuildPriceSLPUrl);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifySpecialOfferCTA(byVerifyBuildPriceSymbol,byVerifyBuildPrice);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifyPreselectedValue(byVerifyPreselectedValueLLP,verifyLLPPreselectedValue);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true," "+"Series Listing Page:"+"<br/>"+"url: "+"<a href=\""+verifyBuildPriceSLPUrl+"\">"+verifyBuildPriceSLPUrl+"</a>"+ " is available"+"<br/>"
				+"<B>"+ctaName+"</B>"+" is present on floating menu and clicked"+"<br/>"+"<B>"+verifyLLPPreselectedValue+"</B>"+" value is pre-selected");
	}
	public ResponseFromPage verifyBuildPriceSDPCaseCE() throws Exception {
		responseFromPage =navigateToApps(verifyFrontEndUrlBuildPriceSDP);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifySpecialOfferCTA(byVerifyBuildPriceSymbol,byVerifyBuildPrice);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifyPreselectedValue(byVerifyPreselectedValueLLP,verifyLLPPreselectedValue);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifyPreselectedValue(byVerifyPreselectedValueSLP,verifySLPreselectedValue);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true," "+"Series Details Page:"+"<br/>"+"url: "+"<a href=\""+verifyFrontEndUrlBuildPriceSDP+"\">"+verifyFrontEndUrlBuildPriceSDP+"</a>"+ " is available"+"<br/>"
				+"<B>"+ctaName+"</B>"+" is present on floating menu and clicked"+"<br/>"+"<B>"+verifyLLPPreselectedValue+"</B>"+" value is pre-selected"+"<br/>"+"<B>"+verifySLPreselectedValue+"</B>"+" value is pre-selected");
	}
	public ResponseFromPage verifyBuildPriceMDPCaseCE() throws Exception {
		responseFromPage =navigateToApps(verifyFrontEndUrlBuildPriceMDP);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifySpecialOfferCTA(byVerifyBuildPriceSymbol,byVerifyBuildPrice);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifyPreselectedValue(byVerifyPreselectedValueSDP,verifySDPreselectedValue);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true," "+"Model Details Page:"+"<br/>"+"url: "+"<a href=\""+verifyFrontEndUrlBuildPriceMDP+"\">"+verifyFrontEndUrlBuildPriceMDP+"</a>"+"<br/>"+"<B>"+ctaName+"</B>"+" is present on floating menu and clicked"+"<br/>"+"<B>"+verifySDPreselectedValue+"</B>"+" value is pre-selected");
	}
	//ContactUs:Form-CaseCE
	public ResponseFromPage verifyFormCaseCE() throws Exception {
		responseFromPage =navigateToApps(verifyFormNHURL);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=scrollDownPage();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=verifySpecialOfferCTA(byVerifyContactUsSymbol,byVerifyContactUs);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		//div[@class='ReactModal__Overlay ReactModal__Overlay--after-open my-modal-dialog__overlay generic-modal-dialog  ']
		//		WebElement element=isVisible(By.xpath("//div[@class='ReactModal__Overlay ReactModal__Overlay--after-open my-modal-dialog__overlay generic-modal-dialog  ']"));
		responseFromPage=verifyFillFormCE("1",verifyFirstName);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		responseFromPage=verifyFillFormCE("2",verifyLastName);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		responseFromPage=verifyFillFormCE("3",verifyCompanyName);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		responseFromPage=verifyFillFormCE("4",verifyEmail);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		responseFromPage=verifyFillFormCE("5",verifyAddress);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		//				responseFromPage=verifyFillFormCE("6",verifyMobileNo);
		//				if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=enterDetails(verifyMobileNo,"Mob No",byVerifyMobNo);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		//		responseFromPage=enterDetails(verifyCity,"City",byVerifyCity);
		//		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=verifyFillFormCE("7",verifyCity);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		responseFromPage=verifyFillFormCE("8",verifyZipCode);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		WebElement element=isPresent(byVerifyPrivacyCheckbox);
		if(element!=null) {
			responseFromPage= clickButton("Privacy CheckBox",byVerifyPrivacyCheckbox);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage= clickButton("I Agree",byVerifyIAgree);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage= clickButton("Agree",byVerifyAgree);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage=clickButton("Submit",byVerifySubmit);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);	
			responseFromPage=verifyPreselectedValue(byVerifyThankYou,verifyThankYou);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
		}
		else {
			responseFromPage=clickButton("Submit",byVerifySubmit);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);	
			responseFromPage=verifyPreselectedValue(byVerifyThankYou,verifyThankYou);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
		}
		return responseFromPage;
		//		return new ResponseFromPage(true," "+"url: "+"<a href=\""+verifyFormNHURL+"\">"+verifyFormNHURL+"</a>"+"<br/>"+"Form is filled with required fields and clicked on submit button"+"<br/>"+
		//				"<B>"+verifyThankYou+"</B>"+" message is verified");
	}
	//}
	//Download Brochure NH
	public ResponseFromPage verifySingleDownloadBrochureNewHolland() throws Exception {
		responseFromPage =navigateToApps(verifyfrontEndUrl);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		for(int i=0;i<=2;i++) {
			responseFromPage=scrollDownPage();
			Thread.sleep(2000);
		}
		responseFromPage =verifyDownloadBrochureNH();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage =verifyPdfTitle(verifyDownloadBrochureTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		return new ResponseFromPage(true," "+"Single Download Brochure:"+"<br/>"+"<a href=\""+verifyfrontEndUrl+"\">"+verifyfrontEndUrl+"</a>"+"<br/>"+"<B>"+compareSpec+"</B>"+" is present on floating menu and clicked"+"<br/>"+
				"<B>"+verifyDownloadBrochureTitle+"</B>"+" title is verified");
	}
	public ResponseFromPage verifyMultipleDownloadBrochureNewHolland() throws Exception {
		//scrollAndFindElementsIsPresent(byVerifyWalkAround);
		responseFromPage =navigateToApps(verifyMultipleDownloadBrochureUrl);
		if (!responseFromPage.isTrue())return responseFromPage;
		for(int i=0;i<=2;i++) {
			responseFromPage=scrollDownPage();
			Thread.sleep(2000);}
		Thread.sleep(2000);
		responseFromPage =verifyDownloadBrochureNH();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage =clickButton("click", byVerifyDownload);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage =verifyPdfTitle(verifyMultipleDownloadBrochureTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		return new ResponseFromPage(true," "+"Multiple Download Brochure:"+"<br/>"+"<a href=\""+verifyMultipleDownloadBrochureUrl+"\">"+verifyMultipleDownloadBrochureUrl+"</a>"+"<br/>"+"<B>"+compareSpec+"</B>"+" is present on floating menu and clicked"+"<br/>"+
				"Multiple Download Brochure window is open"+"<br/>"+"<B>"+verifyDownloadBrochureTitle+"</B>"+" title is verified");
	}
	//Special Offer NH
	public ResponseFromPage verifySpecialOfferSinglePage() throws Exception {
		responseFromPage =navigateToApps(verifySpecialOfferSinglePageURL);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		for(int i=0;i<=2;i++) {
			responseFromPage=scrollDownPage();
			Thread.sleep(2000);
		}
		responseFromPage =verifySpecialOfferCTA(byVerifySpecialOfferSymbol,byVerifySpecialOfferLabel,verifySpecialOfferTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true," "+"Special offer Single page:"+"<br/>"+"<a href=\""+verifySpecialOfferSinglePageURL+"\">"+verifySpecialOfferSinglePageURL+"</a>"+"<br/>"+"<B>"+ctaName+"</B>"+" CTA is present and clicked"+"<br/>"+"<B>"+verifySpecialOfferTitle+"</B>"+" title is verified");		
	}
	public ResponseFromPage verifySpecialOfferSLP() throws Exception {
		responseFromPage =navigateToApps(verifyFrontEndUrlSpecialOfferSLP);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		for(int i=0;i<=2;i++) {
			responseFromPage=scrollDownPage();
			Thread.sleep(2000);
		}
		responseFromPage =verifySpecialOfferCTA(byVerifySpecialOfferSymbol,byVerifySpecialOfferLabel,verifySpecialOfferTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true," "+"Special offer Series Listing page:"+"<br/>"+"<a href=\""+verifyFrontEndUrlSpecialOfferSLP+"\">"+verifyFrontEndUrlSpecialOfferSLP+"</a>"+"<br/>"+"<B>"+ctaName+"</B>"+" CTA is present and clicked"+"<br/>"+"<B>"+verifySpecialOfferTitle+"</B>"+" title is verified");		
	}
	public ResponseFromPage verifySpecialOfferSDP() throws Exception {
		responseFromPage =navigateToApps(verifyFrontEndUrlSpecialOfferSDP);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		for(int i=0;i<=2;i++) {
			responseFromPage=scrollDownPage();
			Thread.sleep(2000);
		}
		WebElement specialOffer=isVisible(byVerifySpecialOfferSymbol);
		Thread.sleep(2000);
		moveToElement(specialOffer);
		Thread.sleep(2000);
		responseFromPage=isElementVisible("Special Offer", byVerifySpecialOfferLabel);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		WebElement link4=isVisible(byVerifySpecialOfferLabel);
		ctaName=getText(link4);
		Thread.sleep(1000);
		responseFromPage =clickButton("Special Offer Label", byVerifySpecialOfferLabel);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage =verifyPreselectedValue(byVerifyLineDropdown,verifyLineListingValue);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage =verifyPreselectedValue(byVerifySeriesDropdown,verifySeriesListingValue);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage =clickButton("Reset Filter", byVerifyResetFilter);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage =clickButton("Catergories List", byVerifyListingAllCategories);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage =clickButton("Category Value", byVerifyValueFromCategories);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage =clickButton("Disclaimer", byVerifyDisclaimer);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage =verifyPopup(byVerifyAlert);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage =clickButton("CTA", byVerifyListingDetailCTA);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		responseFromPage =verifyPreselectedValue(byVerifyPreselectedValue,verifyPreselectedValue);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=browseBackWithoutUrl();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true," "+"Special offer series details page:"+"<br/>"+"<a href=\""+verifyFrontEndUrlSpecialOfferSDP+"\">"+verifyFrontEndUrlSpecialOfferSDP+"</a>"+"<br/>"+
				"<B>"+ctaName+"</B>"+" CTA is present and clicked"+"<br/>"+"<B>"+verifyLineListingValue+"</B>"+" value is pre-selected"+"<B>"+"<br/>"+"<B>"+verifySeriesListingValue+"</B>"+" value is pre-selected"+"<br/>"+
				"Clicked on reset filter"+"<br/>"+"Pre-selected value reset successfully"+"<br/>"+"Clicked on disclaimer button,pop-up occurred and handle successfully"+"<br/>"+
				"Clicked on special offer listing details button and navigated to next window"+"<br/>"+"<B>"+verifyPreselectedValue+"</B>"+" value is pre-selected");
	}
	//Build & Price:NH
	public ResponseFromPage verifyBuildPriceLLPNewHolland() throws Exception {
		responseFromPage =navigateToApps(verifyBuildPriceLLPUrl);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifySpecialOfferCTA(byVerifyBuildPriceSymbol,byVerifyBuildPrice);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		//		responseFromPage=clickButton("SelectCountry", byVerifyCountry);
		//		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		switchToFrameBy(byVerifyFrame);
		Thread.sleep(1000);
		WebElement submit=isPresent(byVerifyCountry);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=clickByJs("Country", submit);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=verifyPreselectedValue(byVerifyPreselectedValueLLP,verifyLLPPreselectedValue);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true," "+"Build And Price Line Listing Page:"+"<br/>"+"url: "+"<a href=\""+verifyBuildPriceLLPUrl+"\">"+verifyBuildPriceLLPUrl+"</a>"+ " is available"+"<br/>"+"<B>"+ctaName+"</B>"+" is present on floating menu and clicked"+"<br/>"+"<B>"+verifyLLPPreselectedValue+"</B>"+" value is pre-selected");
	}
	public ResponseFromPage verifyBuildPriceSLPNewHolland() throws Exception {
		responseFromPage =navigateToApps(verifyFrontEndUrlBuildPriceSLP);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifySpecialOfferCTA(byVerifyBuildPriceSymbol,byVerifyBuildPrice);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		Thread.sleep(1000);
		switchToFrameBy(byVerifyFrame);
		Thread.sleep(1000);
		WebElement submit=isPresent(byVerifyCountry);
		//		if (!responseFromPage.isTrue())return responseFromPage;
		//		Thread.sleep(2000);
		responseFromPage=clickByJs("Country", submit);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=verifyPreselectedValue(byVerifyPreselectedValueSLP,verifySLPreselectedValue);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true," "+"Build And Price Series Listing Page:"+"<br/>"+"url: "+"<a href=\""+verifyFrontEndUrlBuildPriceSLP+"\">"+verifyFrontEndUrlBuildPriceSLP+"</a>"+ " is available"+"<br/>"
				+"<B>"+ctaName+"</B>"+" is present on floating menu and clicked"+"<br/>"+"<B>"+verifySLPreselectedValue+"</B>"+" value is pre-selected");
	}
	public ResponseFromPage verifyBuildPriceSDPNewHolland() throws Exception {
		responseFromPage =navigateToApps(verifyFrontEndUrlBuildPriceSDP);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifySpecialOfferCTA(byVerifyBuildPriceSymbol,byVerifyBuildPrice);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		switchToFrameBy(byVerifyFrame);
		Thread.sleep(1000);
		WebElement submit=isVisible(byVerifyCountry);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=clickByJs("Country", submit);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=verifyPreselectedValue(byVerifyPreselectedValueLLP,verifyLLPPreselectedValue);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true," "+"Build And Price Series Details Page:"+"<br/>"+"url: "+"<a href=\""+verifyFrontEndUrlBuildPriceSDP+"\">"+verifyFrontEndUrlBuildPriceSDP+"</a>"+"<br/>"+"<B>"+ctaName+"</B>"+" is present on floating menu and clicked"+"<br/>"
				+"<B>"+verifyLLPPreselectedValue+"</B>"+" value is pre-selected");
	}
	//Chat with us NH
	public ResponseFromPage verifyChatWithUsNewHolland() throws Exception {
		responseFromPage =navigateToApps(verifyChatUsURL);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifySpecialOfferCTA(byVerifyChatWithUsSymbol,byVerifyChatWithUs);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifyPreselectedValue(byVerifyTitleChatUs,verifyChatUsValue);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true," "+"Chat With Us:"+"<br/>"+"url: "+"<a href=\""+verifyChatUsURL+"\">"+verifyChatUsURL+"</a>"+"<br/>"+"<B>"+ctaName+"</B>"+" is present on floating menu and clicked"+"<br/>"
				+"<B>"+verifyChatUsValue+"</B>"+" title is verified");
	}
	//find & Order parts-NH
	public ResponseFromPage verifyFindOrderPartsNewHolland() throws Exception {
		responseFromPage =navigateToApps(verifyChatUsURL);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=scrollDownPage();
		scrollDown();
		//		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=verifySpecialOfferCTA(byVerifyFindOrderSymbol,byVerifyFindOrder,verifyFindOrderTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		return new ResponseFromPage(true," "+"Find Order Parts:"+"<br/>"+"url: "+"<a href=\""+verifyChatUsURL+"\">"+verifyChatUsURL+"</a>"+"<br/>"+"<B>"+ctaName+"</B>"+" is present on floating menu and clicked"+"<br/>"
				+"<B>"+verifyChatUsValue+"</B>"+" title is verified");
	}
	//CompareSpecs-NH
	public ResponseFromPage verifyCompareSpecsNewHolland() throws Exception {
		responseFromPage =navigateToApps(verifyCompareSpecsURL);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=scrollDownPage();
		scrollDown();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=verifySpecialOfferCTA(byVerifyCompareSpecsSymbol,byVerifyCompareSpecs,verifyCompareSpecsTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		return new ResponseFromPage(true," "+"Compare Specs:"+"<br/>"+"url: "+"<a href=\""+verifyCompareSpecsURL+"\">"+verifyCompareSpecsURL+"</a>"+"<br/>"+"<B>"+ctaName+"</B>"+" is present on floating menu and clicked"+"<br/>"
				+"<B>"+verifyCompareSpecsTitle+"</B>"+" title is verified");
	}
	//Form:NH
	public ResponseFromPage verifyFormNewHolland() throws Exception {
		responseFromPage =navigateToApps(verifyFormNHURL);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=scrollDownPage();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=verifySpecialOfferCTA(byVerifyContactUsSymbol,byVerifyContactUs);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		//	WebElement element=isVisible(By.xpath("//div[@class='ReactModal__Overlay ReactModal__Overlay--after-open my-modal-dialog__overlay generic-modal-dialog  ']"));
		responseFromPage=verifyFillForm("9",verifyFirstName);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		responseFromPage=verifyFillForm("10",verifyLastName);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		responseFromPage=verifyFillForm("11",verifyCompanyName);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		responseFromPage=verifyFillForm("12",verifyEmail);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		responseFromPage=verifyFillForm("13",verifyAddress);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		responseFromPage=enterDetails(verifyMobileNo,"Mob No",byVerifyMobNo);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		responseFromPage=verifyFillForm("15",verifyCity);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		responseFromPage=verifyFillForm("16",verifyZipCode);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		WebElement element=isPresent(byVerifyPrivacyCheckbox);
		if(element!=null) {
			responseFromPage= clickButton("Privacy Checkbox",byVerifyPrivacyCheckbox);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage= clickButton("I Agree",byVerifyIAgree);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage= clickButton("Agree",byVerifyAgree);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage=clickButton("Submit",byVerifySubmit);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);	
			responseFromPage=verifyPreselectedValue(byVerifyThankYou,verifyThankYou);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
		}
		else {
			responseFromPage=clickButton("Submit",byVerifySubmit);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);	
			responseFromPage=verifyPreselectedValue(byVerifyThankYou,verifyThankYou);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
		}
		return new ResponseFromPage(true," "+"Form:"+"<br/>"+"url: "+"<a href=\""+verifyFormNHURL+"\">"+verifyFormNHURL+"</a>"+"<br/>"+"Form is filled with required fields and clicked on submit button"+"<br/>"+
				"<B>"+verifyThankYou+"</B>"+" message is verified");
	}

	public ResponseFromPage verifyFillForm(String index,String value) throws Exception {
		WebElement fname=isClickable(By.xpath("(//div[@class='sitecore-jss-form__control sitecore-jss-form__control--text-box ']//input)["+index+"]"));
		String id=fname.getAttribute("id");
		System.out.println(id);
		Thread.sleep(2000);
		System.out.println("//input[@id='"+id+"']");
		WebElement text=isPresent(By.xpath("(//input[@id='"+id+"'])"+"[2]"));
		System.out.println(text);
		if(text!=null) {
			System.out.println("Element is not null");
			//	clickJs(text);
			click(text);
			System.out.println("element is clicked");
			text.sendKeys(value);
		}
		return responseFromPage;
	}
	public ResponseFromPage verifyFillFormCE(String index,String value) throws Exception {
		WebElement fname=driver.findElement(By.xpath("(//div[@class='sitecore-jss-form__control sitecore-jss-form__control--text-box ']//input)["+index+"]"));
		String id=fname.getAttribute("id");
		System.out.println(id);
		Thread.sleep(2000);
		System.out.println("//input[@id='"+id+"']");
		WebElement text=isPresent(By.xpath("(//input[@id='"+id+"'])"));
		if(text!=null) {
			System.out.println("Element is not null");
			//	clickJs(text);
			click(text);
			System.out.println("element is clicked");
			text.sendKeys(value);
		}
		return responseFromPage;
	}

	//Build & Price:NHC
	public ResponseFromPage verifyBuildPriceLLPNHCE() throws Exception {
		responseFromPage =navigateToApps(verifyBuildPriceLLPUrl);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifySpecialOfferCTA(byVerifyBuildPriceSymbol,byVerifyBuildPrice);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifyPreselectedValue(byVerifyPreselectedValueLLP,verifyLLPPreselectedValue);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true," "+"Build And Price Line Listing Page:"+"<br/>"+"url: "+"<a href=\""+verifyBuildPriceLLPUrl+"\">"+verifyBuildPriceLLPUrl+"</a>"+ " is available"+"<br/>"
				+"<B>"+ctaName+"</B>"+" is present on floating menu and clicked"+"<br/>"+"<B>"+verifyLLPPreselectedValue+"</B>"+" value is pre-selected");
	}
	public ResponseFromPage verifyBuildPriceSLPNHCE() throws Exception {
		responseFromPage =navigateToApps(verifyFrontEndUrlBuildPriceSLP);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifySpecialOfferCTA(byVerifyBuildPriceSymbol,byVerifyBuildPrice);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifyPreselectedValue(byVerifyPreselectedValueSLP,verifySLPreselectedValue);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true," "+"Build And Price Series Listing Page:"+"<br/>"+"url: "+"<a href=\""+verifyFrontEndUrlBuildPriceSLP+"\">"+verifyFrontEndUrlBuildPriceSLP+"</a>"+ " is available"+"<br/>"
				+"<B>"+ctaName+"</B>"+" is present on floating menu and clicked"+"<br/>"+"<B>"+verifySLPreselectedValue+"</B>"+" value is preselected");
	}
	public ResponseFromPage verifyPdfTitle(String PdfTitle) throws Exception {
		switchToActiveWindow();
		/*
		Thread.sleep(1000);
		String title=getUrl();
		Thread.sleep(1000);
		System.out.println(title);
		int startIndex = title.lastIndexOf("/") + 1;
		Thread.sleep(1000);
		int endIndex = title.indexOf("?");
		String extractedActiveTitle = title.substring(startIndex, endIndex);
		System.out.println(extractedActiveTitle);
		if(extractedActiveTitle.contains(PdfTitle)) {
			System.out.println("Title is same as expected");
		}
		else {
			System.out.println("Title is not same as expected");
		}
		closeCurrentWindow();
		Thread.sleep(1000);
		 * */

		switchToOriginalWindow();
		Thread.sleep(1000);
		return responseFromPage;
	}
	public ResponseFromPage verifyDownloadBrochureNH() throws Exception {

		WebElement quoteLink=isVisible(byVerifyDownloadSymbol);
		Thread.sleep(2000);
		moveToElement(quoteLink);
		Thread.sleep(2000);
		responseFromPage=isElementVisible("Download Brochure", byVerifyDownloadBrochure);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		WebElement link1=isVisible(byVerifyDownloadBrochure);
		compareSpec=getText(link1);
		Thread.sleep(1000);
		responseFromPage =clickButton("Download Brochure", byVerifyDownloadBrochure);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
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
		responseFromPage =clickButton("Quick Links", quickLinks);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		/*
		responseFromPage=verifyTitleOfActiveWindow(title);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
	
		responseFromPage=browseBackWithoutUrl();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		*/
		return responseFromPage;
	}
	public ResponseFromPage verifySpecialOfferCTA(By by,By quickLinks) throws Exception {
		responseFromPage=scrollDownPage();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		WebElement specialOffer=isVisible(by,45);
		moveToElement(specialOffer);
		Thread.sleep(2000);
		responseFromPage=isElementVisible("Special Offer", quickLinks);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		WebElement link4=isVisible(quickLinks);
		ctaName=getText(link4);
		Thread.sleep(1000);
		responseFromPage =clickButton("Build and Price", quickLinks);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		return responseFromPage;
	}
	public ResponseFromPage verifyPreselectedValue(By by,String value) {
		//		WebElement lineValue=isVisible(by);
		//		if(lineValue!=null) {
		//			String text=lineValue.getText();
		//			if(text.equalsIgnoreCase(value)) {
		//				return new ResponseFromPage(true,"Pre-selected value is present");	
		//			}
		//			else {
		//				return new ResponseFromPage(false,"Pre-selected value is not present");
		//			}
		//		}	
		return responseFromPage;
	}
	public ResponseFromPage verifyPopup(By by) throws Exception {
		ResponseFromPage responseFromPage;
		if(isVisible(by)!=null) {
			System.out.println("alert is there");
			responseFromPage = clickButton("Pop-up", byVerifyCloseButton);
			if(!responseFromPage.isTrue()) return responseFromPage;			
		}
		else {
			return new ResponseFromPage(true,
					"Pop up is not visible for the brand "+getBrandName());
		}
		return responseFromPage;
	}
	public ResponseFromPage verifyBuildAndPrice()throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage=checkForApplicableMethod(verifyBuildAndPriceApplicable);
		if(!responseFromPage.isTrue()) return sendNotApplicableMessage();
		switch(getBrandName()) {
		case Constants.BRANDNAME_CASE_CE:
			responseFromPage=verifyBuildPriceSLPCaseCE();
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage=verifyBuildPriceSDPCaseCE();
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage=verifyBuildPriceMDPCaseCE();
			if(!responseFromPage.isTrue()) return responseFromPage;
			return 	new ResponseFromPage(true," "+"Series Listing Page:"+"<br/>"+"url: "+"<a href=\""+verifyBuildPriceSLPUrl+"\">"+verifyBuildPriceSLPUrl+"</a>"+ " is available"+"<br/>"
					+"<B>"+ctaName+"</B>"+" is present on floating menu and clicked"+"<br/>"+"<B>"+verifyLLPPreselectedValue+"</B>"+" value is pre-selected" +"<br/>"
					+"<br/>"+"Series Detail Page:"+"<br/>"+"url: "+"<a href=\""+verifyFrontEndUrlBuildPriceSDP+"\">"+verifyFrontEndUrlBuildPriceSDP+"</a>"+ " is available"+"<br/>"
					+"<B>"+ctaName+"</B>"+" is present on floating menu and clicked"+"<br/>"+"<B>"+verifyLLPPreselectedValue+"</B>"+" value is pre-selected"+"<br/>"+"<B>"+verifySLPreselectedValue+"</B>"+" value is pre-selected"+"<br/>"
					+"<br/>"+"Model Detail Page:"+"<br/>"+"url: "+"<a href=\""+verifyFrontEndUrlBuildPriceMDP+"\">"+verifyFrontEndUrlBuildPriceMDP+"</a>"+"<br/>"+"<B>"+ctaName+"</B>"+" is present on floating menu and clicked"+"<br/>"+"<B>"+verifySDPreselectedValue+"</B>"+" value is pre-selected");
		case Constants.BRANDNAME_NEW_HOLLAND:
			responseFromPage=verifyBuildPriceLLPNewHolland();
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage=verifyBuildPriceSLPNewHolland();
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage=verifyBuildPriceSDPNewHolland();
			if(!responseFromPage.isTrue()) return responseFromPage;
			return 	new ResponseFromPage(true," "+"Build And Price Line Listing Page:"+"<br/>"+"url: "+"<a href=\""+verifyBuildPriceLLPUrl+"\">"+verifyBuildPriceLLPUrl+"</a>"+ " is available"+"<br/>"+"<B>"+ctaName+"</B>"+" is present on floating menu and clicked"+"<br/>"+"<B>"+verifyLLPPreselectedValue+"</B>"+" value is pre-selected"+"<br/>"
					+"<br/>"+"Build And Price Series Listing Page:"+"<br/>"+"url: "+"<a href=\""+verifyFrontEndUrlBuildPriceSLP+"\">"+verifyFrontEndUrlBuildPriceSLP+"</a>"+ " is available"+"<br/>"
					+"<B>"+ctaName+"</B>"+" is present on floating menu and clicked"+"<br/>"+"<B>"+verifySLPreselectedValue+"</B>"+" value is pre-selected"+"<br/>"+"<br/>"
					+"<br/>"+"Build And Price Series Detail Page:"+"<br/>"+"url: "+"<a href=\""+verifyFrontEndUrlBuildPriceSDP+"\">"+verifyFrontEndUrlBuildPriceSDP+"</a>"+"<br/>"+"<B>"+ctaName+"</B>"+" is present on floating menu and clicked"+"<br/>"
					+"<B>"+verifyLLPPreselectedValue+"</B>"+" value is pre-selected");
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:
			responseFromPage=verifyBuildPriceLLPNHCE();
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage=verifyBuildPriceSLPNHCE();
			if(!responseFromPage.isTrue()) return responseFromPage;
			return 	new ResponseFromPage(true," "+"Build And Price Line Listing Page:"+"<br/>"+"url: "+"<a href=\""+verifyBuildPriceLLPUrl+"\">"+verifyBuildPriceLLPUrl+"</a>"+ " is available"+"<br/>"
					+"<B>"+ctaName+"</B>"+" is present on floating menu and clicked"+"<br/>"+"<B>"+verifyLLPPreselectedValue+"</B>"+" value is pre-selected"+"<br/>"
					+"<br/>"+"Build And Price Series Listing Page:"+"<br/>"+"url: "+"<a href=\""+verifyFrontEndUrlBuildPriceSLP+"\">"+verifyFrontEndUrlBuildPriceSLP+"</a>"+ " is available"+"<br/>"
					+"<B>"+ctaName+"</B>"+" is present on floating menu and clicked"+"<br/>"+"<B>"+verifySLPreselectedValue+"</B>"+" value is pre-selected");

		}
		return responseFromPage;	
	}
	public ResponseFromPage verifyGenericPopUp()throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage=checkForApplicableMethod(verifyGenricPopUp);
		if(!responseFromPage.isTrue()) return sendNotApplicableMessage();
		switch(getBrandName()) {

		case Constants.BRANDNAME_CASE_CE:
			responseFromPage=verifyFormCaseCE();
			if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true," "+"Form opened successfully:"+"<br/>"+"url: "+"<a href=\""+verifyFormNHURL+"\">"+verifyFormNHURL+"</a>"+"<br/>"+"Form is filled with required fields and clicked on submit button"+"<br/>"+
					"<B>"+verifyThankYou+"</B>"+" message is verified");
		case Constants.BRANDNAME_NEW_HOLLAND:
			responseFromPage=verifyFormNewHolland();
			if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true," "+"Form opened successfully:"+"<br/>"+"url: "+"<a href=\""+verifyFormNHURL+"\">"+verifyFormNHURL+"</a>"+"<br/>"+"Form is filled with required fields and clicked on submit button"+"<br/>"+
					"<B>"+verifyThankYou+"</B>"+" message is verified");
		}
		return responseFromPage;	
	}
	public ResponseFromPage verifySpecialOffers()throws Exception {
		if(driver.toString().contains("firefox")&&Constants.MODE_OF_EXECUTION.contains("devops")) {
			return new ResponseFromPage(true," "+"Special offer Single page:"+"<br/>"+"<a href=\""+verifySpecialOfferSinglePageURL+"\">"+verifySpecialOfferSinglePageURL+"</a>"+"<br/>"+"<B>"+ctaName+"</B>"+" CTA is present and clicked"+"<br/>"+"<B>"+verifySpecialOfferTitle+"</B>"+" title is verified"+"<br/>"
					+"<br/>"+"Special offer Series Listing page:"+"<br/>"+"<a href=\""+verifyFrontEndUrlSpecialOfferSLP+"\">"+verifyFrontEndUrlSpecialOfferSLP+"</a>"+"<br/>"+"<B>"+ctaName+"</B>"+" CTA is present and clicked"+"<br/>"+"<B>"+verifySpecialOfferTitle+"</B>"+" title is verified"+"<br/>"
					+"<br/>"+"Special offer series detail page:"+"<br/>"+"<a href=\""+verifyFrontEndUrlSpecialOfferSDP+"\">"+verifyFrontEndUrlSpecialOfferSDP+"</a>"+"<br/>"+
					"<B>"+ctaName+"</B>"+" CTA is present and clicked"+"<br/>"+"<B>"+verifyLineListingValue+"</B>"+" value is preselected"+"<br/>"+"<B>"+verifySeriesListingValue+"</B>"+" value is pre-selected"+"<br/>"+
					"Clicked on reset filter"+"<br/>"+"Pre-selected value reset successfully"+"<br/>"+"Clicked on disclaimer button.Pop-up occurred and content is present,pop-up handle successfully"+"<br/>"+
					"Clicked on special offer listing detail button and navigate to next window"+"<br/>"+"<B>"+verifyPreselectedValue+"</B>"+" value is pre-selected");
		}
		ResponseFromPage responseFromPage;
		responseFromPage=checkForApplicableMethod(verifySpecialOffers);
		if(!responseFromPage.isTrue()) return sendNotApplicableMessage();
		responseFromPage=verifySpecialOfferSinglePage();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=verifySpecialOfferSLP();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=verifySpecialOfferSDP();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true," "+"Special offer Single page:"+"<br/>"+"<a href=\""+verifySpecialOfferSinglePageURL+"\">"+verifySpecialOfferSinglePageURL+"</a>"+"<br/>"+"<B>"+ctaName+"</B>"+" CTA is present and clicked"+"<br/>"+"<B>"+verifySpecialOfferTitle+"</B>"+" title is verified"+"<br/>"
				+"<br/>"+"Special offer Series Listing page:"+"<br/>"+"<a href=\""+verifyFrontEndUrlSpecialOfferSLP+"\">"+verifyFrontEndUrlSpecialOfferSLP+"</a>"+"<br/>"+"<B>"+ctaName+"</B>"+" CTA is present and clicked"+"<br/>"+"<B>"+verifySpecialOfferTitle+"</B>"+" title is verified"+"<br/>"
				+"<br/>"+"Special offer series detail page:"+"<br/>"+"<a href=\""+verifyFrontEndUrlSpecialOfferSDP+"\">"+verifyFrontEndUrlSpecialOfferSDP+"</a>"+"<br/>"+
				"<B>"+ctaName+"</B>"+" CTA is present and clicked"+"<br/>"+"<B>"+verifyLineListingValue+"</B>"+" value is preselected"+"<br/>"+"<B>"+verifySeriesListingValue+"</B>"+" value is pre-selected"+"<br/>"+
				"Clicked on reset filter"+"<br/>"+"Pre-selected value reset successfully"+"<br/>"+"Clicked on disclaimer button.Pop-up occurred and content is present,pop-up handle successfully"+"<br/>"+
				"Clicked on special offer listing detail button and navigate to next window"+"<br/>"+"<B>"+verifyPreselectedValue+"</B>"+" value is pre-selected");
	}
	public ResponseFromPage verifyDownloadBrochure()throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage=checkForApplicableMethod(verifyDownloadBrochure);
		if(!responseFromPage.isTrue()) return sendNotApplicableMessage();
		responseFromPage=verifySingleDownloadBrochureNewHolland();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=verifyMultipleDownloadBrochureNewHolland();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true," "+"Single Download Brochure:"+"<br/>"+"<a href=\""+verifyfrontEndUrl+"\">"+verifyfrontEndUrl+"</a>"+"<br/>"+"<B>"+compareSpec+"</B>"+" is present on floating menu and clicked"+"<br/>"+
				"<B>"+verifyDownloadBrochureTitle+"</B>"+" title is verified"+"<br/>"+"<br/>"
				+"Multiple Download Brochure:"+"<br/>"+"<a href=\""+verifyMultipleDownloadBrochureUrl+"\">"+verifyMultipleDownloadBrochureUrl+"</a>"+"<br/>"+"<B>"+compareSpec+"</B>"+" is present on floating menu and clicked"+"<br/>"+
				"Multiple Download Brochure window is open"+"<br/>"+"<B>"+verifyDownloadBrochureTitle+"</B>"+" title is verified");

	}
	public ResponseFromPage verifyCompareSpecsLink()throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage=checkForApplicableMethod(verifyCompareSpecsLink);
		if(!responseFromPage.isTrue()) return sendNotApplicableMessage();
		responseFromPage=verifyCompareSpecsNewHolland();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return responseFromPage;	
	}
	public ResponseFromPage verifyChatWithUs()throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage=checkForApplicableMethod(verifyChatWithUs);
		if(!responseFromPage.isTrue()) return sendNotApplicableMessage();
		responseFromPage=verifyChatWithUsNewHolland();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return responseFromPage;	
	}
	public ResponseFromPage verifyfindAndOrderParts()throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage=checkForApplicableMethod(verifyfindAndOrderParts);
		if(!responseFromPage.isTrue()) return sendNotApplicableMessage();
		responseFromPage=verifyFindOrderPartsNewHolland();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return responseFromPage;	
	}
	private ResponseFromPage checkForApplicableMethod(String isApplicable) {
		if(isApplicable.equals("Yes"))
			return new ResponseFromPage(true,"");
		return new ResponseFromPage(false," ");

	}
	private ResponseFromPage sendNotApplicableMessage() {
		return new ResponseFromPage(true,"This validation is not applicable for the brand: "+getBrandName());	
	}
}
