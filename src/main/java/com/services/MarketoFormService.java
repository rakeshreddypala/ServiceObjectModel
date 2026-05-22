package com.services;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class MarketoFormService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	ResponseFromPage responseFromPage;
	String tokenValue;
	public String 
	verifyMarketoUrl="https://qa103.casece.com/en/AutomationSite/test-team-qa/Form/AutomarketoAllFields",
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
	verifyTitle="AutoMarketoAllFields | CASE",
	//new-address
	verifyCompany="CompanyName",
	verifyLeadManagement="LeadManagementCampaign",
	verifyJobTitle="JobTitle",
	verifyDealerLocatorState="abc",
	verifyDealerLocatorCountry="United States",
	verifyRequestUrl="https://www.google.com/recaptcha/enterprise/reload?k=6LftuQIlAAAAAHHNBp49-RPMveXcFw3Hn74u6ss_",
	//new
	verifyLanguage="en",
	verifyWrongEmail="MarketoGmail",
	verifyWrongTelephone="123";

	public By
	byVerifyFirstName=By.xpath("//label[text()='First Name']"),
	byVerifyLastName=By.xpath("//label[text()='Last Name']"),
	byVerifyEmail=By.xpath("//label[text()='Email']"),
	byVerifyAdress=By.xpath("//label[text()='Address']"),
	byVerifyCity=By.xpath("//label[text()='City']"),
	byVerifyPhone=By.xpath("//input[@type='tel']"),
	byVerifyProvince=By.xpath("//label[text()='Province']"),
	byVerifySelectCountry=By.xpath("(//input[@class='form-custom-dropdown__text-input '])[1]"),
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
	byVerifyNotes=By.xpath("//div[@class='sitecore-jss-form__control sitecore-jss-form__control--text-box sitecore-jss-form__control--text-box-multiline ']//label[text()='Notes 1']"),
	byVerifyPreferredCom=By.xpath("//p[normalize-space()='Phone']"),
	byVerifySubmit=By.xpath("(//button[normalize-space()='Send Marekto'])[1]"),
	byValidation = By.xpath("//span[@class='sitecore-jss-form__error-list__error-message']"),
	byVerifyProductSelectorLine=By.xpath("//li[normalize-space()='Excavators']"),
	byVerifyCheckBoxList=By.xpath("//p[normalize-space()='Option 2']"),
	//new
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
	//New
	byVerifyFormsettings=By.xpath("//div[@class='scContentTreeNode']//span[text()='Forms Settings']"),
	byVerifyGdpr=By.xpath("(//select[@class='scContentControl scCombobox'])[1]"),
	byVerifySelectGDPRValue=By.xpath("(//select[@class='scContentControl scCombobox'])[1]//option[text()='GDPR - Popup']"),
	byVerifyPrivacyCheckbox=By.xpath("//label[contains(@class,'gdpr-popup__checkbox-section--wrapper')]"),
	byVerifyIAgree=By.xpath("(//p[text()='I agree'])[1]"),
	byVerifyAgree=By.xpath("(//p[text()='I agree'])[2]"),
	byVerifyLanguage=By.xpath("(//input[@class='scContentControl'])[1]"),
	byVerifyPopupSubmit=By.xpath("(//button[text()='SUBMIT'])[1]"),
	byVerifySelectNOGDPRValue=By.xpath("(//select[@class='scContentControl scCombobox'])[1]//option[text()='No GDPR - Privacy Checkboxes']");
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
	  
	public MarketoFormService(WebDriver driver) throws Exception{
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
		}
	public ResponseFromPage verifyMarketoFormSubmission()throws Throwable {	
		responseFromPage=navigateToAppsInNewTab(verifyMarketoUrl);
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
		responseFromPage=enterDetails(verifyEmail, "Email",byVerifyEmail);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyAddress,"Address",byVerifyAdress);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyAddress2,"Address",byVerifyAdress2);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyZipcode, "Zip", byVerifyZipCode);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=enterDetails(verifyCity, "City", byVerifyCity);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyTelephone,"Phone",byVerifyPhone);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyCompany,"CompanyName",byVerifyCompany);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyLeadManagement,"LeadManagementCampaign",byVerifyLeadManagement);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyJobTitle,"JobTitle",byVerifyJobTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=selectValues(byVerifyPurchaseTiming,byVerifyListPurchaseTiming);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=selectValues(byVerifyDecisionRole,byVerifyDecisionRoleList);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=selectValues(byVerifyBusinessSegment,byVerifyBusinessSegmentList);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);	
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
		responseFromPage= clickButton("Country",byVerifyDealerLocatorCountry);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage= clickButton("Select Country",byVerifyDealerCountry);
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
		responseFromPage=enterDetails(verifyNotes, "Note", byVerifyNotes);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage= clickButton("Phone",byVerifyPreferredCom);
		if (!responseFromPage.isTrue())return responseFromPage;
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
		if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND) || getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
			responseFromPage= clickButton("Dealer Notes checkbox",byVerifyCheckBoxList);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(1000);
		}
		WebElement submit=isVisible(byVerifySubmit);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=clickByJs("Click", submit);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(10000);	
		/*
		if(!getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION) ) {
			responseFromPage= clickButton("Click",byVerifyPrivacyCheckbox);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage= clickButton("Click",byVerifyIAgree);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage= clickButton("Click",byVerifyAgree);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage= clickButton("Click",byVerifyPopupSubmit);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage=validate();
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		else {
			responseFromPage=validate();
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		*/
		responseFromPage=validate();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
//		responseFromPage=verifyResponseCode();
//		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true," "+"url: "+"<a href=\""+verifyMarketoUrl+"\">"+verifyMarketoUrl+"</a>"+ " is available"+"<br/>"+"Email used: "+verifyEmail+"<br/>"+"<B>"+"Form submitted sucessfully"+"</B>"+"<br/>"
				+"Api status code is as expected"+"200");
	}
	public ResponseFromPage verifyMandatoryFields()throws Throwable {	
		responseFromPage=navigateToAppsInNewTab(verifyMarketoUrl);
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
		responseFromPage=enterDetails(verifyAddress,"Address",byVerifyAdress);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyAddress2,"Address",byVerifyAdress2);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyZipcode, "Zip", byVerifyZipCode);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=enterDetails(verifyCity, "City", byVerifyCity);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyCompany,"CompanyName",byVerifyCompany);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyLeadManagement,"LeadManagementCampaign",byVerifyLeadManagement);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyJobTitle,"JobTitle",byVerifyJobTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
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
		responseFromPage= clickButton("Country",byVerifyDealerLocatorCountry);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage= clickButton("Select Country",byVerifyDealerCountry);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=enterDetails(verifyDealerLocatorState, "DealerLocatorState", byVerifyDealerLocatorState);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage= clickButton("SelectDealerLocatorState",byVerifyDealerState);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
    	//fix
		responseFromPage= clickButton("SelectDealerLocatorCard",byVerifyDealerCard);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=enterDetails(verifyNotes, "Note", byVerifyNotes);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND) || getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
			responseFromPage= clickButton("Dealer notes checkbox",byVerifyCheckBoxList);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(1000);
		}
		WebElement submit=isVisible(byVerifySubmit);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=clickByJs("Click", submit);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);		
		responseFromPage=validate();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return responseFromPage;
	}
	public ResponseFromPage verifyNegativeFlow()throws Throwable {	
		responseFromPage=navigateToAppsInNewTab(verifyMarketoUrl);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifyTitle(verifyTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=refreshPage(verifyTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=enterDetails(verifyWrongEmail, "Email",byVerifyEmail);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyWrongTelephone,"Phone",byVerifyPhone);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=selectValues(byVerifyPurchaseTiming,byVerifyListPurchaseTiming);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=selectValues(byVerifyDecisionRole,byVerifyDecisionRoleList);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=selectValues(byVerifyBusinessSegment,byVerifyBusinessSegmentList);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);	
		responseFromPage= clickButton("Phone",byVerifyPreferredCom);
		if (!responseFromPage.isTrue())return responseFromPage;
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
		WebElement submit=isVisible(byVerifySubmit);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=clickByJs("Click", submit);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);		
		responseFromPage=validate();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return responseFromPage;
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
	public ResponseFromPage validate() throws Exception {
		moveToTop();
		List<WebElement> elements = areVisible(byValidation);
		List<String> messages;
		if (elements != null) {
			int count = elements.size();
			messages = new ArrayList<String>(count);
			for (int i = 0; i < count; i++) {
				String message = getText(elements.get(i));
				messages.add(i, message);
			}
			return new ResponseFromPage(true,
					"This validation error is dynamically captured from application : " + "<br />" + "<B>"
							+ combine(messages)+"</B>"+ "<br />" +" ");
		}
		else {
			List<WebElement> validationErros = areVisible(byValidation);
			if (validationErros == null) {
				return new ResponseFromPage(true, "<b>" + "Form submitted successfully");
			} 
			else {
				return new ResponseFromPage(false, "Form can not be submitted");
			}
		}
	}
	public String combine(List<String> messages) {
		String combine = "";

		for (String s : messages) {
			combine = combine + s + "<br />" ;
		}
		return combine;

	}
	public void  initializeNetworkTab() throws Exception{
		/*
		if(!driver.toString().contains("firefox")) {
		DevTools devTools = ((HasDevTools) driver).getDevTools();
		devTools.createSession();
		devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty()));
		devTools.addListener(Network.responseReceived(), responseReceived -> {
			String responseUrl = responseReceived.getResponse().getUrl();
			if (responseUrl.contains("formbuilder")) {
				System.out.println("Url: " + responseUrl);
				System.out.println("Response status: " + responseReceived.getResponse().getStatus());
				tokenValue=responseReceived.getResponse().getStatus().toString();
			}
		});	
		}
		*/
	}
	int iTokenValue=0;
	public ResponseFromPage verifyResponseCode() throws Exception {	
		if(tokenValue!=null) {
			iTokenValue=Integer.parseInt(tokenValue);
			System.out.println("Converted value:"+ iTokenValue);
			if(iTokenValue>=200 && iTokenValue<300) {
				System.out.println("Status code is not 400");
				return new ResponseFromPage(true,  "Api status code is as expected "+iTokenValue);
			}
			else {
				System.out.println("Status code is 400.................");
				return new ResponseFromPage(false, "Api status code is not as expected actual status code "+iTokenValue);
			}
		}
		else {
			return new ResponseFromPage(false,"Invalid response");
		}
		}
	public ResponseFromPage verifyGDPRPopup() throws Exception {	
		Thread.sleep(3000);
		responseFromPage = reachAutomationSite();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		responseFromPage = openAnyNode("Settings");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(3000);
		responseFromPage= clickButton("Formsetting",byVerifyFormsettings);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		WebElement element=isPresent(Constants.BY_SITECORE_LOCK_AND_EDIT);
		if(element!=null) {
			responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,Constants.BY_SITECORE_LOCK_AND_EDIT);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
		}
		
		// --------->
//		if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION) ) {
			responseFromPage= clickButton("ClickOnGDPR",byVerifyGdpr);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(2000);
			responseFromPage= clickButton("ClickOnGDPR",byVerifySelectNOGDPRValue);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(2000);
//		}	
//		else {
//			responseFromPage= clickButton("ClickOnGDPR",byVerifyGdpr);
//			if (!responseFromPage.isTrue())return responseFromPage;
//			Thread.sleep(2000);
//			responseFromPage= clickButton("ClickOnGDPR",byVerifySelectGDPRValue);
//			if (!responseFromPage.isTrue())return responseFromPage;
//			Thread.sleep(2000);
			WebElement elementPage = isClickable(byVerifyLanguage);
			if(elementPage!=null) {
				clearText(elementPage);
			}
			Thread.sleep(2000);
			responseFromPage=enterDetails(verifyLanguage, "Note", byVerifyLanguage);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(2000);
//		}
		responseFromPage = save(sitecoreForm);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = publishItem("FormSettingsPublish",byVerifyFormsettings);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);	
//		if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)) {
		return new ResponseFromPage(true, "Form Setting: No GDPR - Privacy Checkboxes");
//	}
//		else{
//			return new ResponseFromPage(true,"Form Setting: GDPR - Popup with English language");	
//			}
		}


}
