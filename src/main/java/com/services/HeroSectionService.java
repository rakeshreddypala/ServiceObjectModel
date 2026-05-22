package com.services;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class HeroSectionService extends ServiceTemplate {
	
	WebDriver driver;
	WebDriverWait wait;
	String values,verifyCTATitle;
	
	public String 
	verifySeriesDetailPageUrl = "https://qa103.casece.com/en-us/northamerica/products/excavators/mini-excavators",
    verifyModelDetailPageUrl = "https://qa103.casece.com/en-gb/europe/products/excavators/e-series-crawler-excavators/cx130e",
	verifySeriesName = "Mini Excavators",
	verifyModelName = "CX130E",
	verifyHeroCorouselInSeries = null,
	verifyHeroCorouselInModel = null;
	
	//byLocators
	public By
	byVerifyHeroSection =By.xpath("//section[@class='product-hero-section']"),
	byVerifyImage = By.xpath("//picture[@class='shared-hero-section-carousel-card__picture']//img"),
	byVerifyProductName =  By.xpath("(//span[@class='navigation-bar-container__dropdown-data'])[2]"),
	byVerifyTitle = By.xpath("//div[@class='product-hero-section-text__description rich-text']//h3"),
	byVerifyDescription = By.xpath("//div[@class='product-hero-section-text__description rich-text']//div//div"),
	byVerifyAlert = By.xpath("//div[@role='alertdialog']"),
	byVerifyAcceptButton = By.xpath("//button[text()='ALLOW ALL']"),
	byVerifyBrochuresButton = By.xpath("//div[@class='generic-popup__button']//a[contains(text(),'BROCHURES')]"),
	byVerifyBrochuresPopUp = By.xpath("//div[@class='download-brochure-container product-white-spacer']"),
	byVerifyBrochureCloseButton = By.xpath("//button[@class='my-modal-dialog__close-button ']"),
    byVerifyCookie = By.xpath("//div[@id='onetrust-banner-sdk']//div[contains(@aria-label,'This website uses')]"),
	byVerifyProceed = By.xpath("//div[@id='onetrust-button-group']//button[text()='PROCEED']"),
	byVerifyModelTitle = By.xpath("//h1[@class='product-hero-section-text__title']"),
	byVerifyHeroSectionModel = By.xpath("//section[@class='product-hero-section']"),
	byVerifyImageModelPage = By.xpath("(//picture[@class='product-hero-section-carousel__fixed-aspect-ratio'])[2]"),  
	byVerifyCTAButton = By.xpath("//a[text()='View Offer']"),
	byVerifyNavigatePage = By.xpath("//div[@class='small-hero hero-banner ']//h1"),
	byVerifyHeroSectionCoursel = By.xpath("//button[@aria-label='nextslide / item']"),     
	byVerifyCourselPreviuos = By.xpath("//button[@aria-label='previousslide / item']");
	
	public HeroSectionService(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public ResponseFromPage verifyHeroSectionInSeriesPage() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToApps(verifySeriesDetailPageUrl);
		if(!responseFromPage.isTrue()) return responseFromPage;
		refresh();
		Thread.sleep(2000);
		responseFromPage = verifyAlert();
		if(!responseFromPage.isTrue()) return responseFromPage;
		if(isPresent(byVerifyHeroSection)!=null) {
			System.out.println("In hero section");
			WebElement product = isVisible(byVerifyProductName);
			scrollToElement(product);
			System.out.println("Scroll");
			scrollDown();
			WebElement ele = isVisible(byVerifyDescription);
			scrollToElement(ele);
			System.out.println("Scroll");
			responseFromPage = verifyValues(verifySeriesName,byVerifyTitle);
	    	if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true,
					 "url: "+"<a href=\""+verifySeriesDetailPageUrl+"\">"+verifySeriesDetailPageUrl+"</a>"+ " is available"+"<br>"
					 +"Hero Section is Present and Verified on Series Detail Page of : "+"<b>"+brandName+"</b>"+"<br>" 
					 +"Series Title: " +"<b>"+verifySeriesName+"</b>"+" is verified"+"</b>"+"<br/>");
		}  
	    else{
				return new ResponseFromPage(false,"Hero Section is not Present on the :<br> "+"<b>"+verifySeriesName+"</b>");
			}
	}
	
	public ResponseFromPage verifyHeroSectionInModelPage() throws Exception {
		ResponseFromPage responseFromPage;
		if(!getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)&&(!getBrandName().equals(Constants.BRANDNAME_STEYR))) {
    	responseFromPage = navigateToApps(verifyModelDetailPageUrl);
    	if(!responseFromPage.isTrue()) return responseFromPage;
    	refresh();
    	Thread.sleep(2000);
    	responseFromPage = verifyPopup();
		if(!responseFromPage.isTrue()) return responseFromPage;
    	if(isPresent(byVerifyHeroSectionModel)!=null) {
    		System.out.println("in hero setion in model page");
    		Thread.sleep(1000);
    		responseFromPage = verifyValues(verifyModelName,byVerifyModelTitle);
    		Thread.sleep(1000);
        	if(!responseFromPage.isTrue()) return responseFromPage;
        	return new ResponseFromPage(true, "url: "+"<a href=\""+verifyModelDetailPageUrl+"\">"+verifyModelDetailPageUrl+"</a>"+ " is available"+"<br>"
    				+"Hero Section is Present and Verified on Model Detail Page of : "+"<b>"+brandName+"</b>"+"<br>" 
    				+"Model Title :" +"<b>"+verifyModelName+"</b>"+" is verified"+"<br/>" );
        	}
        	else {
    			return new ResponseFromPage(false,"Hero Section is not Present on the : "+"<b>"+verifyModelName+"</b>");
    		}
		}
		return new ResponseFromPage(true,"Model Detail Page is not applicable for " +"<b>"+ getBrandName()+"</b>");
	}
	
	public ResponseFromPage verifyPopup() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement popup=isPresent(byVerifyAcceptButton);
		if(popup!=null) {
			System.out.println("alert is there");
			responseFromPage = clickButton("Accept", popup);
		    if(!responseFromPage.isTrue()) return responseFromPage;			
		}
		else {
			return new ResponseFromPage(true,"Pop up is not visible for the brand "+getBrandName());
			}
		return new ResponseFromPage(true,"Pop up is visible for the brand "+getBrandName());
	}
	public ResponseFromPage verifyAlert() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement popup=isPresent(byVerifyAlert);
		if(popup!=null) {
			System.out.println("alert is there");
			responseFromPage = clickButton("Accept", popup);
		    if(!responseFromPage.isTrue()) return responseFromPage;			
		}
		else {
			return new ResponseFromPage(true,"Pop up is not visible for the brand "+getBrandName());
			}
		return new ResponseFromPage(true,"Pop up is visible for the brand "+getBrandName());
	}

	
	public ResponseFromPage verifyBrouchurePresence(String title) throws Exception {
		ResponseFromPage responseFromPage;
    	if(isVisible(byVerifyBrochuresButton)!=null) {
    		WebElement element = isVisible(byVerifyBrochuresButton);
    		scrollToElement(element);
    		responseFromPage = verifyBrochures("Brochure", byVerifyBrochuresButton);
			if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true,"Brouchure is present and verified on : "+"<b>"+title+"</b>");
    	}else {
			return new ResponseFromPage(true,"Brouchure is not present on :"+"<b>"+title+"</b>");
			}
	}
	
	public ResponseFromPage verifyBrouchurePresenceInModelPage(String title) throws Exception {
		ResponseFromPage responseFromPage;
		if(!getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)&&(!getBrandName().equals(Constants.BRANDNAME_STEYR))) {
			if(isVisible(byVerifyBrochuresButton)!=null) {
    		WebElement element = isVisible(byVerifyBrochuresButton);
    		scrollToElement(element);
    		responseFromPage = verifyBrochures("Brochure", byVerifyBrochuresButton);
			if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true,"Brouchure is present and verified: "+"<b>"+title+"</b>");
    	}else {
			return new ResponseFromPage(true,"Brouchure is not present on : "+"<b>"+title+"</b>");
			}
		}
	  return new ResponseFromPage(true,"Brouchure is not applicable on Model Detail Page for: "+"<b>"+getBrandName()+"</b>");
	} 
	
	public ResponseFromPage verifyBrochures(String key,By byBrochureElem) throws Exception {
    	ResponseFromPage responseFromPage;
		WebElement brouchurElem = isVisible(byBrochureElem);
		if(brouchurElem!=null){
			verifyCTATitle = brouchurElem.getText();
			responseFromPage = clickByJs("Brochures",byVerifyBrochuresButton);
			if(!responseFromPage.isTrue()) return responseFromPage;
			System.out.println("button is clicked");
			Thread.sleep(1000);
			isVisible(byVerifyBrochuresPopUp);
		    if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
			
			responseFromPage = clickButton("Close", byVerifyBrochureCloseButton);
			if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true,key+" : " + " is present and verified");
		 }else {
			return new ResponseFromPage(false,key+" not present");
		}	  	 
	}
		
	public ResponseFromPage verifyCTAPresent(String title) throws Exception {
		ResponseFromPage responseFromPage;
		if(isVisible(byVerifyCTAButton)!=null) {
			Thread.sleep(2000);
			responseFromPage=verifyAlert();
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage = verifyCtaNavigation();
	        if(!responseFromPage.isTrue()) 
	        return new ResponseFromPage(true,"CTA is present and verified on : "+"<b>"+title+"</b>");
		}
		else {
			return new ResponseFromPage(true,"CTA is not present on : "+"<b>"+title+"</b>");
			}
	   return responseFromPage;
	}
	
	public ResponseFromPage verifyCTAPresentInModelPage(String title) throws Exception {
		ResponseFromPage responseFromPage;
		if(!getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)&&(!getBrandName().equals(Constants.BRANDNAME_STEYR))){
			if(isVisible(byVerifyCTAButton)!=null) {
			responseFromPage = verifyCtaNavigation();
	        if(!responseFromPage.isTrue()) return responseFromPage;
	        return new ResponseFromPage(true,"CTA is present and verified on :"+"<b>"+title+"</b>");
		   }
		else {
			return new ResponseFromPage(true,"CTA is not present on : "+"<b>"+title+"</b>");
			}
		}
		return new ResponseFromPage(true,"CTA is not applicable on Model Detail page : "+"<b>"+getBrandName()+"</b>");
	}
	
	public ResponseFromPage verifyCtaNavigation() throws Exception{
    	ResponseFromPage responseFromPage;
		if(isVisible(byVerifyCTAButton)!=null){
//			responseFromPage = verifyAlert();
//			if(!responseFromPage.isTrue()) return responseFromPage;
			WebElement element = isVisible(byVerifyCTAButton);
			Thread.sleep(1000);
			verifyCTATitle = element.getText();
			responseFromPage = clickButton("Link",byVerifyCTAButton);
			if(!responseFromPage.isTrue()) return responseFromPage;
			refresh();
			Thread.sleep(1000);
			WebElement ele = isVisible(byVerifyNavigatePage);
			Thread.sleep(1000);
			String text = ele.getText();
			responseFromPage = verifyValues(text,byVerifyNavigatePage);
			if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true,"CTA is present and navigation is verified");
		}
		else {
			return new ResponseFromPage(true,"CTA not present");
		}
    }
	
	public ResponseFromPage verifyValues(String key,By by) throws Exception {
    	WebElement element = isVisible(by);
    	if(element!=null){
    		if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
    			values = getText(element);
    			String text = values.replaceAll("™","");
    			System.out.println(text);
    			if(text.equals(key)) {
    				System.out.println(key+" verified");
    				return new ResponseFromPage(true,key+" : " + " title is verified");
    			}
    			else {
    				return new ResponseFromPage(false,key+" title cannot verified");
    			}
    		}
    		else {
    			values = getText(element);
    			if(values.equalsIgnoreCase(key)) {
    				System.out.println(key+" verified");
    				return new ResponseFromPage(true,key+" : " + " title is verified");
    			}else {
    				return new ResponseFromPage(false,key+" title cannot verified");
    			}
		     }
    	}
		return new ResponseFromPage(false,key+" title cannot present");
	}
	
	public ResponseFromPage verifyImageOrCourselInSeriesPage(String title) throws Exception{
		ResponseFromPage responseFromPage;
		if(verifyHeroCorouselInSeries.equals("Yes")) {
	    	responseFromPage = verifyHeroSectionCoursel();
	    	if(!responseFromPage.isTrue()) return responseFromPage;
	    	return new ResponseFromPage(true,"Hero Section Coursel is Present on Series Detail Page : " +"<b>"+getBrandName()+"</b>"
	    			                       +"</br>"
	    		                           +"Next and previous button are verified : " +"<b>"+getBrandName()+"</b>");
	    }else {
		    responseFromPage = verifyImageIsBroken(byVerifyImage);
			if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true,"Hero Section Image is Present and not broken on Series Detail Page : " 
					 +"<b>"+getBrandName()+"</b>"+"</br>");
	    }
	}
	
	public ResponseFromPage verifyImageOrCourselInModelPage(String title) throws Exception{
		ResponseFromPage responseFromPage;
		if(!getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)&&(!getBrandName().equals(Constants.BRANDNAME_STEYR))) { 
		if(verifyHeroCorouselInModel.equals("Yes")) {
	    	responseFromPage = verifyHeroSectionCoursel();
	    	if(!responseFromPage.isTrue()) return responseFromPage;
	    	return new ResponseFromPage(true,"Hero Section Coursel is Present on Model Page :"+"<b>"+getBrandName()+"</b>"
	    			                        +"</br>"
	    			                        +"Next and previous button are verified : " +"<b>"+getBrandName()+"</b>");
	    }else {
		    responseFromPage = verifyImageIsBroken(byVerifyImageModelPage);
			if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true,"Hero Section Image is Present and not broken on Model Detail Page : "+"<b>"
			+getBrandName()+"</b>");
	    }
		}
		return new ResponseFromPage(true, "Hero Section is not applicable for " + "<b>"+getBrandName()+"</b>");
	}
	
	public ResponseFromPage verifyHeroSectionCoursel() throws Exception{
    	ResponseFromPage responseFromPage;
    	System.out.println("in hero setion");
        Thread.sleep(2000);
        if(isVisible(byVerifyCourselPreviuos)!=null) {
        	Thread.sleep(1000);
            responseFromPage = clickButton("Previous", byVerifyCourselPreviuos);
            if(!responseFromPage.isTrue()) return responseFromPage;
            Thread.sleep(500);
            WebElement next = driver.findElement(byVerifyHeroSectionCoursel);
            responseFromPage = clickByJs("Next",next);
            if(!responseFromPage.isTrue()) return responseFromPage;
            Thread.sleep(500);
            System.out.println("next click");
            responseFromPage = clickButton("Previous",byVerifyCourselPreviuos);
            if(!responseFromPage.isTrue()) return responseFromPage;
            return new ResponseFromPage(true,"Hero Section Coursel is Visible and Verified "+"<b>"+getBrandName()+"</b>");	
            }else {
        	return new ResponseFromPage(false,"Hero Section Coursel is not present "+"<b>"+getBrandName()+"</b>");
        }
    } 
}