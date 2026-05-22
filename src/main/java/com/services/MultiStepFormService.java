package com.services;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class MultiStepFormService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	ResponseFromPage responseFromPage;
	Actions action;
	public String 
	verifyMultiStepUrl="https://qa103.newholland.com/en/automationsite/test-team-qa/form/automultisteps",
	verifyFirstName="FirstName",
	verifyLastName="LastName",
	verifyEmail="CaseCE@gmail.com",
	verifyAddress="Address",
	verifyAddress2="Address2",
	//  verifyphoneCountry="1928374650",
	verifyTelephone="+391928374650",
	verifyCity="City",
	verifyProvince="Province",
	verifyCountry="United States",
	verifyState="New York",
	verifyZipcode="10001",
	//	verifyline="Tractors2",
	verifyNotes="Notes",
	//verifyState="New York",
	verifyProductSelector="Excavators",
	verifyProductSeries="Midi Excavators",
	verifyProductModule="CX80C Midi Excavators",
	verifyNumber="345264598",
	verifyTitle="AutoMultiSteps | New Holland",
	//new-address
	verifyCompany="CompanyName",
	verifyLeadManagement="LeadManagementCampaign",
	verifyJobTitle="JobTitle",
	verifyDealerLocatorState="abc",
	verifyDealerLocatorCountry="United States",
	verifyDate="27-02-2025",
	verifyRequestUrl="https://www.google.com/recaptcha/enterprise/reload?k=6LftuQIlAAAAAHHNBp49-RPMveXcFw3Hn74u6ss_",
	//new
	verifyLanguage="en",
	verifyThankmsg="Thank You!";

	public By
	byVerifyFirstName=By.xpath("//label[text()='First Name']"),
	byVerifyLastName=By.xpath("//label[text()='Last Name']"),
	byVerifyEmail=By.xpath("//label[text()='Email']"),
	byVerifyAdress=By.xpath("//label[text()='Address']"),
	byVerifyCity=By.xpath("//label[text()='City']"),
	byVerifyPhone=By.xpath("//input[@type='tel']"),
	byVerifyProvince=By.xpath("//label[text()='Province']"),
	byVerifySelectCountry=By.xpath("(//input[contains(@value,'United Kingdom')])[2]"),
//	byVerifyCountry=By.xpath("//li[contains(text(),'United States')]"),
	byVerifySelectState=By.xpath("//label[normalize-space()='cnhi-forms-selector-states']"),
//	byVerifyState=By.xpath("//li[normalize-space()='New York']"),
	byVerifyZipCode=By.xpath("//label[text()='Zip Code']"),
	byVerifyProductOfIntrest=By.xpath("//label[text()='Product Of Interest']"),
	byVerifyListOfProduct=By.xpath("//li[@class='form-custom-dropdown__list-container form-custom-dropdown__list-container--visible']//ul//li"),
	byVerifyPurchaseOfIntension=By.xpath("//label[text()='Purchase Intention']"),
	byVerifyListOfIntension=By.xpath("//li[@class='form-custom-dropdown__list-container form-custom-dropdown__list-container--visible']//li"),
	byVerifyContactReason=By.xpath("//label[text()='Contact Reason']"),
	byVerifyistContactReason=By.xpath("//li[@class='form-custom-dropdown__list-container form-custom-dropdown__list-container--visible']//ul//li"),
	byVerifyProductSelector=By.xpath("//label[normalize-space()='cnhi-forms-fields-product-selector-lines']"),
	byVerifyProductSelectorSeries=By.xpath("//label[normalize-space()='cnhi-forms-fields-product-selector-series']"),
	//	byVerifyProductSelectorSeries=By.xpath("(//input[@class='form-custom-dropdown__text-input '])[3]"),
//	byVerifyProductSelectorSeriesList=By.xpath("//li[normalize-space()='Mini Excavators']"),
	byVerifyProductSelectorModels=By.xpath("//label[normalize-space()='cnhi-forms-fields-product-selector-models']"),
//	byVerifyProductSelectorModelsList=By.xpath("//li[normalize-space()='CX17C Mini Excavator']"),
	byVerifyNumber=By.xpath("//label[normalize-space()='Number']"),
	byVerifyNotes=By.xpath("//label[text()='Comments']"),
	byVerifyPreferredCom=By.xpath("//p[normalize-space()='Phone']"),
	byVerifySubmit=By.xpath("//button[normalize-space()='Submit']"),
	byValidation = By.xpath("//span[@class='sitecore-jss-form__error-list__error-message']"),
	byVerifyProductSelectorLine=By.xpath("//li[normalize-space()='Excavators']"),
	byVerifyCheckBoxList=By.xpath("//span[normalize-space()='NA']"),
	byVerifyAdress2=By.xpath("//label[text()='Address 2']"),
	byVerifyCompany=By.xpath("//label[text()='Company Name']"),
	byVerifyLeadManagement=By.xpath("//label[text()='Lead Management Campaign']"),
	byVerifyJobTitle=By.xpath("//label[text()='Job Title']"),
	byVerifyPurchaseTiming=By.xpath("//label[text()='Purchase Timing']"),
	byVerifyListPurchaseTiming=By.xpath("//li[@class='form-custom-dropdown__list-container form-custom-dropdown__list-container--visible']//ul/li"),
	byVerifyDecisionRole=By.xpath("//label[text()='Decision role']"),
	byVerifyDecisionRoleList=By.xpath("//li[@class='form-custom-dropdown__list-container form-custom-dropdown__list-container--visible']//ul/li"),
	byVerifyBusinessSegment=By.xpath("//label[text()='Business Segment']"),
	byVerifyBusinessSegmentList=By.xpath("//li[@class='form-custom-dropdown__list-container form-custom-dropdown__list-container--visible']//ul/li"),
	byVerifyDealerLocatorCountry=By.xpath("//span[text()='cnhi-formsDealerLocatorCountry']"),
	byVerifyDealerCountryList=By.xpath("//div[@class='preferred-dealer-search__text-search-suggestions']//ul/li"),
	byVerifyDealerLocatorState=By.xpath("//label[text()='cnhi-formsDealerLocatorSearchByLocationOrDealer']"),
	byVerifyDealerState=By.xpath("(//li[@class='preferred-dealer-search__list-item '])[2]"),
	byVerifyDealerCard=By.xpath("//div[contains(@class,'slick-active')]"),
	byVerifyStateList=By.xpath("//div[@class='preferred-dealer-search__text-search-suggestions']//ul//li"),
	byVerifyDealerCountry=By.xpath("//li[@class='preferred-dealer-search__list-item ']"),

	byVerifyDate=By.xpath("//input[contains(@class,'date')]"),
	byVerifyNext=By.xpath("//button[normalize-space()='Next']"),
	//new
	byVerifyPrivacyCheckbox=By.xpath("//label[contains(@class,'gdpr-popup__checkbox-section--wrapper')]"),
//	byVerifyIAgree=By.xpath("(//p[contains(text(),'Wyrażam zgodę')])[1]"),
	byVerifyIAgree=By.xpath("(//p[contains(text(),'I agree')])[1]"),
//	byVerifyAgree=By.xpath("(//p[contains(text(),'Wyrażam zgodę')])[2]"),		
	byVerifyAgree=By.xpath("(//p[contains(text(),'I agree')])[2]"),
//	byVerifyPopupSubmit=By.xpath("//button[contains(text(),'ZATWIERDŹ')]"),
	byVerifyPopupSubmit=By.xpath("(//button[normalize-space()='SUBMIT'])[1]"),
	byVerifyPrevious=By.xpath("(//button[normalize-space()='Previous'])[1]"),
	byVerifyLine=By.xpath("(//input[@class='form-custom-dropdown__text-input '])[3]"),
	byVerifySeries=By.xpath("(//input[@class='form-custom-dropdown__text-input '])[4]"),
	byVerifyModels=By.xpath("(//input[@class='form-custom-dropdown__text-input '])[5]"),
	byVerifyFormsettings=By.xpath("//div[@class='scContentTreeNode']//span[text()='Forms Settings']"),
	byVerifyGdpr=By.xpath("(//select[@class='scContentControl scCombobox'])[1]"),
	byVerifySelectGDPRValue=By.xpath("(//select[@class='scContentControl scCombobox'])[1]//option[text()='GDPR - Popup']"),
	byVerifySelectNOGDPRValue=By.xpath("(//select[@class='scContentControl scCombobox'])[1]//option[text()='No GDPR - Privacy Checkboxes']"),
	byVerifyLanguage=By.xpath("(//input[@class='scContentControl'])[1]"),
	byVerifyPopupEmail=By.xpath("//p[normalize-space()='Adres e-mail']"),
	byVerifyDealercountry=By.xpath("(//span[text()='United States'])[1]"),
	byVerifyDealerstate=By.xpath("//input[@value='ABC Rd, Lake Wales, FL, USA']"),
	byVerifyProgressBar=By.xpath("(//li[@class='form-page-navigation__step form-page-navigation__step--passed'])[5]"),
	byVerifyThankyou=By.xpath("//h2[normalize-space()='Thank You!']");

	//local
	public String sitecoreForm="Forms Settings" ,
	VerifyProductSelectorSeriesList="Mini Excavators",
			VerifyProductSelectorModelsList="CX17C Mini Excavator",
			VerifyCountry="United States",
			VerifyState="New York";
	
	 public By 
	  //  byVerifyProductSelectorLine,
	    byVerifyProductSelectorSeriesList,
	    byVerifyProductSelectorModelsList,
	    byVerifyCountry,
	    byVerifyState;
	 
	public MultiStepFormService(WebDriver driver) throws Exception{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public void intializeLocalVariables()throws Exception{	
		//	byVerifyProductSelectorLine=By.xpath("//li[normalize-space()='"+verifyproductselectorLine+"']");
			byVerifyProductSelectorSeriesList=By.xpath("//li[normalize-space()='"+VerifyProductSelectorSeriesList+"']");
			byVerifyProductSelectorModelsList=By.xpath("//li[normalize-space()='"+VerifyProductSelectorModelsList+"']");
			byVerifyCountry=By.xpath("//li[contains(text(),'"+VerifyCountry+"')]");
			byVerifyState=By.xpath("//li[normalize-space()='"+VerifyState+"']");
			/*
			Date date = new Date();
			String dateString = new SimpleDateFormat("dd-MM-yyyy").format(date);
			System.out.println("today date is "+dateString);
			verifyDate=dateString.trim();
			*/
		}
	public ResponseFromPage verifyMultistepFormSubmission()throws Throwable {		
		responseFromPage=navigateToAppsInNewTab(verifyMultiStepUrl);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifyTitle(verifyTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=refreshPage(verifyTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=enterDetails(verifyFirstName,"First Name",byVerifyFirstName);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyLastName,"Last Name",byVerifyLastName);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyTelephone,"Phone",byVerifyPhone);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyEmail, "Email",byVerifyEmail);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage= clickButton("Next",byVerifyNext);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=enterDetails(verifyAddress,"Address",byVerifyAdress);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyCity, "City", byVerifyCity);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyZipcode, "Zip", byVerifyZipCode);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		
		if(driver.toString().contains("firefox")) {
			WebElement nextBtn=isPresent(byVerifyNext);
			if(nextBtn!=null) {
				System.out.println("double click");
			Thread.sleep(5000);
			doubleClick(nextBtn);
		}}
		Thread.sleep(5000);
		responseFromPage= clickButton("Next",byVerifyNext);
		if (!responseFromPage.isTrue())return responseFromPage;
		
		Thread.sleep(4000);
		responseFromPage= clickButton("Country",byVerifySelectCountry);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage= clickButton("Country",byVerifyCountry);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage= clickButton("State",byVerifySelectState);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage= clickButton("State",byVerifyState);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		//DealerLocator
		responseFromPage= clickButton("DealerCountry",byVerifyDealerLocatorCountry);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage= clickButton("SelectDealerCountry",byVerifyDealerCountry);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=enterDetails(verifyDealerLocatorState, "DealerLocatorState", byVerifyDealerLocatorState);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage= clickButton("SelectDealerLocatorState",byVerifyDealerState);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		//		//fix
		responseFromPage= clickButton("SelectDealerLocatorCard",byVerifyDealerCard);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		//ProductSelector
		Thread.sleep(2000);
		responseFromPage= clickButton("ProductSelectorLine",byVerifyProductSelector);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage= clickButton("Line",byVerifyProductSelectorLine);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage= clickButton("ProductSelectorSeries",byVerifyProductSelectorSeries);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage= clickButton("Series",byVerifyProductSelectorSeriesList);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage= clickButton("ProductSelectorModels",byVerifyProductSelectorModels);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage= clickButton("Models",byVerifyProductSelectorModelsList);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		if(driver.toString().contains("firefox")) {
			WebElement nextBtn=isPresent(byVerifyNext);
			if(nextBtn!=null) {
				System.out.println("double click");
				scrollDown();
			Thread.sleep(5000);
			doubleClick(nextBtn);
		}}
		Thread.sleep(5000);
		responseFromPage= clickButton("Next",byVerifyNext);
		if (!responseFromPage.isTrue())return responseFromPage;
		
		Thread.sleep(2000);
		responseFromPage=selectValues(byVerifyPurchaseOfIntension,byVerifyListOfIntension);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=selectValues(byVerifyProductOfIntrest,byVerifyListOfProduct);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=selectValues(byVerifyPurchaseTiming,byVerifyListPurchaseTiming);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		if(driver.toString().contains("firefox")) {
			WebElement prevBtn=isPresent(byVerifyPrevious);
			if(prevBtn!=null) {
				System.out.println("double click");
			Thread.sleep(5000);
			doubleClick(prevBtn);
		}}
		Thread.sleep(2000);
		responseFromPage= clickButton("Previous",byVerifyPrevious);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);
		responseFromPage= isEmpty(byVerifyDealerstate);
//		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage= isEmpty(byVerifyLine);
//		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage= isEmpty(byVerifySeries);
//		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage= isEmpty(byVerifyModels);
//		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		if(driver.toString().contains("firefox")) {
			WebElement nextBtn=isPresent(byVerifyNext);
			if(nextBtn!=null) {
				System.out.println("double click");
				scrollDown();
			Thread.sleep(5000);
			doubleClick(nextBtn);
		}}
		Thread.sleep(4000);
		responseFromPage= clickButton("Next",byVerifyNext);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);
		scrollUp();
		Thread.sleep(1000);
		if(driver.toString().contains("firefox")) {
			WebElement nextBtn=isPresent(byVerifyNext);
			if(nextBtn!=null) {
				System.out.println("double click");
			Thread.sleep(5000);
			doubleClick(nextBtn);
		}else{
			responseFromPage=new ResponseFromPage(true, "Clicked double but unable to reach to notes page.");
			}
		}
		WebElement element = isVisible(byVerifyNext);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		click(element);
		Thread.sleep(2000);
		scrollUp();
		Thread.sleep(5000);
		responseFromPage=enterDetails(verifyNotes, "Note", byVerifyNotes);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		//calender
		responseFromPage=verifyDate(verifyDate);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		if(driver.toString().contains("firefox")) {
			WebElement submit=isPresent(byVerifySubmit);
			if(submit!=null) {
				System.out.println("double click");
				scrollDown();
			Thread.sleep(5000);
			doubleClick(submit);
		}}
		Thread.sleep(2000);
		responseFromPage= clickButton("Submit",byVerifySubmit);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		
		responseFromPage= clickButton("GDPR popup Privacy Checkbox",byVerifyPrivacyCheckbox);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage= clickButton("I Agree",byVerifyIAgree);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage= clickButton("I Agree",byVerifyAgree);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		/*
		responseFromPage= clickButton("Email/SMS",byVerifyPopupEmail);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		*/
		Thread.sleep(2000);
		WebElement submit=isVisible(byVerifyPopupSubmit);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
//		if(driver.toString().contains("firefox")) {
//			if(submit!=null) {
//				System.out.println("double click");
//			Thread.sleep(5000);
//			doubleClick(submit);
//		}}
		Thread.sleep(2000);
		responseFromPage=clickByJs("Submit", byVerifyPopupSubmit);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(9000);	
		responseFromPage=verifyPreselectedValue(byVerifyThankyou,verifyThankmsg);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		responseFromPage=isElementVisible("ProgressBar",byVerifyProgressBar);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true," "+"url: "+"<a href=\""+verifyMultiStepUrl+"\">"+verifyMultiStepUrl+"</a>"+ " is available"+"<br/>"+"Navigation bar progress is successfully verified"+
				"<br/>"+"Form submitted sucessfully"+"<br/>"+"<B>"+verifyThankmsg+"</B>"+" message is verified");
	}	
	public ResponseFromPage selectValues(By by, By values) throws Exception {
		WebElement element = isClickable(by);
		clickByJs("Click",element);
		Thread.sleep(500);
		List<WebElement> elements = areVisible(values);
		if (elements != null) {
			int size = elements.size();
			System.out.println(size);
			int randnMumber = ThreadLocalRandom.current().nextInt(1, size);
			WebElement value = elements.get(randnMumber);
			String selectedValue = value.getText();
			if (selectedValue == null || selectedValue.isBlank() || selectedValue.isEmpty()) {
				Thread.sleep(500);
				value.click();
			} else {
				value.click();
			}
			System.out.println(selectedValue);
			return new ResponseFromPage(true, selectedValue + " is Selected");
		} else {
			return new ResponseFromPage(false, "Can not be selected");
		}
	}
	public ResponseFromPage verifyDate(String Date)throws Exception {	
		WebElement W=isPresent(byVerifyDate);
		if(W!=null) {
			try {
				System.out.println("I am here");
				moveToElement(W);
				Thread.sleep(1000);
				W.sendKeys(Date);//31-01-2024
				Thread.sleep(1000);
				responseFromPage=new ResponseFromPage(true, "Successfully date is entered");
			} catch (Exception e) {
				System.out.println(e.getMessage());
				return new ResponseFromPage(false,"Exception in editing calender");
			}
		}
		else {
			return new ResponseFromPage(false,"Element is not present");		
		}
		return responseFromPage;	
	}
	public ResponseFromPage isEmpty(By by) throws Exception {
		WebElement element = isClickable(by);
		Thread.sleep(3000);
		//		JavascriptExecutor j = (JavascriptExecutor) driver;
		//	      j.executeScript("arguments[0].click();", element);
		clickByJs("click",element);
		//    click(element);
		//    clickButton("Click",by);
		Thread.sleep(3000);
		String value = element.getAttribute("value");
		Thread.sleep(3000);
		System.out.println("Pre-Selected value :" + value);
		if(value!=null){
			return new ResponseFromPage(true, "Entered data is same and present");
		}
		else {
			return new ResponseFromPage(false, "Entered data is same and present");
		}
	}
	public ResponseFromPage verifyGDPRPopup() throws Exception {	
		Thread.sleep(1000);
		responseFromPage = reachAutomationSite();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = openAnyNode("Settings");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage= clickButton("Formsetting",byVerifyFormsettings);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		WebElement element=isPresent(Constants.BY_SITECORE_LOCK_AND_EDIT);
		if(element!=null) {
			responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,Constants.BY_SITECORE_LOCK_AND_EDIT);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);}
		responseFromPage= clickButton("ClickOnGDPR",byVerifyGdpr);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage= clickButton("ClickOnGDPR",byVerifySelectGDPRValue);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		WebElement elementPage = isClickable(byVerifyLanguage);
		if(elementPage!=null) {
			clearText(elementPage);
		}
		Thread.sleep(2000);
		responseFromPage=enterDetails(verifyLanguage, "Language", byVerifyLanguage);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = save(sitecoreForm);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = publishItem("FormSettingsPublish",byVerifyFormsettings);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		return new ResponseFromPage(true,"Form Setting: GDPR - Popup with English language");
	}
	public ResponseFromPage verifyPreselectedValue(By by,String value) {
		WebElement lineValue=isVisible(by);
		if(lineValue!=null) {
			//	String text=lineValue.getAttribute("Text");
			String text=lineValue.getText();
			if(text.equalsIgnoreCase(value)) {
				return new ResponseFromPage(true,"Thank you message is not displayed");	
			}
			else {
				return new ResponseFromPage(false,"Thank you message is displayed");
			}
		}	
		else {
			return new ResponseFromPage(false,"Thank you message is not displayed");
		}
	}
}
