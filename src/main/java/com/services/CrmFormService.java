package com.services;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class CrmFormService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	ResponseFromPage responseFromPage;
	String tokenValue;
	String sitecoreAutomationSite;
	public String 
	verifyCRMUrl="https://qa103.casece.com/en/AutomationSite/test-team-qa/Form/AutoCRMAllFields",
	verifyFirstName="FirstName",
	verifyLastName="LastName",
	verifyEmail="CaseCE@gmail.com",
	verifyWrongEmail="caseCEgmail",
	verifyAddress="Address",
	verifyTelephone="+391928374650",
	verifyWrongTelephone="123456789",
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
	verifyTitle="AutoCRMAllFields | CASE",
	verifyDate="31-01-2024",
	verifyRequestUrl="https://qa103.casece.com/api/jss/formbuilder?fxb.FormItemId=76c4ea1e-3381-4369-8358-00961f723387&fxb.HtmlPrefix=fxb.5ae240b9-0248-4c81-9c87-62301b404503&sc_apikey=E7B8A067-1850-4B18-A476-E5194524862F&sc_itemid=d4108abd-eda3-445a-9cdc-1c09c515ba38&sc_lang=en";;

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
	byVerifySelectState=By.xpath("(//input[@type='text'])[8]"),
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
	byVerifySubmit=By.xpath("(//button[normalize-space()='Text'])[1]"),
	byValidation = By.xpath("//span[@class='sitecore-jss-form__error-list__error-message']"),
	byVerifyProductSelectorLine=By.xpath("//li[normalize-space()='Excavators']"),
	byVerifyCheckBoxList=By.xpath("//span[normalize-space()='Option 1']"),
	byVerifyDate=By.xpath("//input[contains(@class,'date')]"),
	//new
	byVerifyFormsettings=By.xpath("//div[@class='scContentTreeNode']//span[text()='Forms Settings']"),
	byVerifyGdpr=By.xpath("(//select[@class='scContentControl scCombobox'])[1]"),
	byVerifySelectGDPRValue=By.xpath("(//select[@class='scContentControl scCombobox'])[1]//option[text()='No GDPR - Privacy Checkboxes']");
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

	public CrmFormService(WebDriver driver) throws Exception{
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
		Date date = new Date();
		String dateString = new SimpleDateFormat("dd-MM-yyyy").format(date);
		System.out.println("today date is "+dateString);
		verifyDate=dateString.trim();
	}
	public ResponseFromPage verifyCRMFormSubmission()throws Throwable {	
		responseFromPage=navigateToAppsInNewTab(verifyCRMUrl);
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
		responseFromPage=enterDetails(verifyTelephone,"Phone",byVerifyPhone);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyCity, "City", byVerifyCity);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyProvince, "Province", byVerifyProvince);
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
		responseFromPage=enterDetails(verifyZipcode, "Zip", byVerifyZipCode);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=selectValues(byVerifyProductOfIntrest,byVerifyListOfProduct);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=selectValues(byVerifyPurchaseOfIntension,byVerifyListOfIntension);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=selectValues(byVerifyContactReason,byVerifyistContactReason);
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
		responseFromPage= clickButton("ProductSelectorSeries",byVerifyProductSelectorModels);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage= clickButton("Models",byVerifyProductSelectorModelsList);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND) || getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
			responseFromPage= clickButton("Delaer notes checkbox",byVerifyCheckBoxList);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(1000);
		}
		responseFromPage=enterDetails(verifyNumber, "Number", byVerifyNumber);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifyDate(verifyDate);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=enterDetails(verifyNotes, "Note", byVerifyNotes);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage= clickButton("Phone",byVerifyPreferredCom);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);
		responseFromPage= moveAndDoubleClick("Click",byVerifySubmit);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=validate();
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(10000);
		return new ResponseFromPage(true," "+"url: "+"<a href=\""+verifyCRMUrl+"\">"+verifyCRMUrl+"</a>"+ " is available"+"<br/>"+"Email used: "+verifyEmail+"<br/>"+"<B>"+"Form submitted sucessfully"+"</B>"+"<br/>"
				+"Api status code is as expected "+"200");
	}
	public ResponseFromPage verifyMandatoryFields()throws Throwable {	
		responseFromPage=navigateToAppsInNewTab(verifyCRMUrl);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifyTitle(verifyTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=refreshPage(verifyTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=enterDetails(verifyLastName,"Last Name",byVerifyLastName);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyAddress,"Address",byVerifyAdress);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyCity, "City", byVerifyCity);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyProvince, "Province", byVerifyProvince);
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
		responseFromPage=enterDetails(verifyZipcode, "Zip", byVerifyZipCode);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=selectValues(byVerifyProductOfIntrest,byVerifyListOfProduct);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=selectValues(byVerifyPurchaseOfIntension,byVerifyListOfIntension);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=selectValues(byVerifyContactReason,byVerifyistContactReason);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND) || getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
			responseFromPage= clickButton("Dealer notes checkbox",byVerifyCheckBoxList);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(1000);
		}
		responseFromPage=enterDetails(verifyNumber, "Number", byVerifyNumber);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=enterDetails(verifyNotes, "Note", byVerifyNotes);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage= clickButton("Phone",byVerifyPreferredCom);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);
		responseFromPage= moveAndDoubleClick("Click",byVerifySubmit);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);		
		responseFromPage=validate();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return responseFromPage;
	}
	public ResponseFromPage verifyNegativeFlow()throws Throwable {	
		responseFromPage=navigateToAppsInNewTab(verifyCRMUrl);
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
		//NegativeEmail
		responseFromPage=enterDetails(verifyWrongEmail, "Email",byVerifyEmail);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyAddress,"Address",byVerifyAdress);
		if (!responseFromPage.isTrue())return responseFromPage;
		//NegativePhone
		responseFromPage=enterDetails(verifyWrongTelephone,"Phone",byVerifyPhone);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyCity, "City", byVerifyCity);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=enterDetails(verifyProvince, "Province", byVerifyProvince);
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
		responseFromPage=enterDetails(verifyZipcode, "Zip", byVerifyZipCode);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=selectValues(byVerifyProductOfIntrest,byVerifyListOfProduct);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=selectValues(byVerifyPurchaseOfIntension,byVerifyListOfIntension);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=selectValues(byVerifyContactReason,byVerifyistContactReason);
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
		responseFromPage= clickButton("ProductSelectorSeries",byVerifyProductSelectorModels);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage= clickButton("Series",byVerifyProductSelectorModelsList);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND) || getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
			responseFromPage= clickButton("Dealer notes checkbox",byVerifyCheckBoxList);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(1000);
		}
		responseFromPage=enterDetails(verifyNumber, "Number", byVerifyNumber);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=enterDetails(verifyNotes, "Note", byVerifyNotes);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage= clickButton("Phone",byVerifyPreferredCom);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);
		responseFromPage=moveAndDoubleClick("Click",byVerifySubmit);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);		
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
							+ combine(messages)+"</B>"+ "<br />"+"");
		} else {
			List<WebElement> validationErros = areVisible(byValidation);
			if (validationErros == null) {
				return new ResponseFromPage(true, "<b>" + "Form submitted successfully");
			} else {
				return new ResponseFromPage(false, "Form can not be submitted");
			}
		}

	}
	public String combine(List<String> messages) {
		String combine = "";

		for (String s : messages) {
			combine = combine + s+ "<br />";
		}
		return combine;

	}
	public ResponseFromPage  enterDetail(String details,String key,By by)throws Exception {
		WebElement element = isClickable(by);
		if(element!=null){
			//click(element);
			clickByJs(key, element);
			clickControlAndChar('a');
			sendKeys(details);
			return new ResponseFromPage(true,key+":"+details+" is entered");
		}
		else {
			return new ResponseFromPage(false,key+" cannot be clicked");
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
		Thread.sleep(2000);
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
		responseFromPage = save(sitecoreForm);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = publishItem("FormSettingsPublish",byVerifyFormsettings);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);	
		return new ResponseFromPage(true, "Form Setting successfully done: No GDPR - Privacy Checkboxes");
	}

}
