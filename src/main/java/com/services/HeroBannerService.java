package com.services;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class HeroBannerService extends ServiceTemplate {
	
	WebDriver driver;
	WebDriverWait wait;
	public String values,verifyCTATitle,verifyLineListing,verifySeriesDetailTitle,verifyBreadcrumb,
	verifyBreadcrumbDetailPage;
	
	public String 
	verifySeriesListingPageUrl = "https://qa.casece.com/en-us/northamerica/products/excavators",
	verifySeriesDetailPageUrl = "https://qa.casece.com/en-us/northamerica/products/excavators/mini-excavators";
	
	//byLocators
	public By
	byVerifyHeroBanner = By.xpath("//div[@class='hero-banner product-hero-banner']"),
	byVerifyImage = By.xpath("//picture[@class='hero-banner__image-wrapper']//img//[@class='hero-banner__image']"),
	byVerifyTitle = By.xpath("//div[@class='hero-banner__content']//h1"),
	byVerifyAlert = By.xpath("//div[@role='alertdialog']"),
	byVerifyAcceptButton = By.xpath("//button[text()='ALLOW ALL']"),
	byVerifyBreadcrumbbar = By.xpath("(//ul[@class='nav-bar__breadcrumb']//li)[2]"),
	byVerifyBreadcrumbDetailPage = By.xpath("(//ul[@class='nav-bar__breadcrumb']//li)[3]"),
	byVerifyHeroBannerSeriesPage = By.xpath("//div[@class='hero-banner hero-banner--series-detail']"),
	byVerifySeriesTitle = By.xpath("//div[contains(@class,'hero-banner__content')]//h1"),
	byVerifyImageSeriesDetail = By.xpath("//picture//img[@class='hero-banner__image']"),
	byVerifyCTA = By.xpath("//div[@class='hero-banner__content hero-banner__content--align-top']//a[text()='View Offers']"),
	byVerifyNavigatePage = By.xpath("//div[@class='small-hero hero-banner ']//h1");
	
	public HeroBannerService(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public ResponseFromPage verifyHeroBannerOnSeriesListingPage() throws Exception {
			ResponseFromPage responseFromPage;
			if (!(verifySeriesListingPageUrl).equals("NA")) {
			responseFromPage = navigateToApps(verifySeriesListingPageUrl);
			if (!responseFromPage.isTrue())return responseFromPage;
			refresh();
			Thread.sleep(500);
			responseFromPage = verifyAlert();
			if (!responseFromPage.isTrue())return responseFromPage;
			if (isPresent(byVerifyHeroBanner) != null) {
				System.out.println("In Hero Banner");
				isVisible(byVerifyImage);
				System.out.println("Image is there");
				responseFromPage = verifyImageIsBroken(byVerifyImage);
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(2000);
				WebElement element = isVisible(byVerifyTitle);
				verifyLineListing = element.getText();
				responseFromPage = verifyValues(verifyLineListing, byVerifyTitle);
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(1000);
				WebElement breadcrumbElem = isVisible(byVerifyBreadcrumbbar);
				verifyBreadcrumb = breadcrumbElem.getText();
				responseFromPage = verifyBreadcrumbBar(verifyLineListing,byVerifyBreadcrumbbar);
				if (!responseFromPage.isTrue())return responseFromPage;
				return new ResponseFromPage(true,
						"url: "+"<a href=\""+verifySeriesListingPageUrl+"\">"+verifySeriesListingPageUrl+"</a>"+ " is available"+"<br>"
					    +"Hero Banner is Present on Series Listing Page : "+"<b>"+brandName+"</b>"+"<br>"
					    +"Product Title: " +"<b>"+ verifyLineListing +"</b>"+ " is present on hero banner and verified"+"<br/>"
						+"Hero Banner Image is present and not broken on Series Listing Page: "+"<b>"+verifyLineListing+"</b>"+"<br>"
						+"<b>"+verifyBreadcrumb +"</b>"+ " : is present on breadcrumb bar"
						);
		     }
			else {
				return new ResponseFromPage(false,"Hero Banner is not Visible and Verified on Series Listing Page : " +"<b>"+ verifyLineListing+"</b>");
			}
	     }
		 return new ResponseFromPage(true, "Series Listing Page is not applicable for : " +"<b>"+ getBrandName()+"</b>");
	}
	
	public ResponseFromPage verifyHeroBannerOnSeriesDetail() throws Exception {
		ResponseFromPage responseFromPage;
		if (!getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			responseFromPage = navigateToAppsInNewTab(verifySeriesDetailPageUrl);
			if (!responseFromPage.isTrue())return responseFromPage;
			refresh();
			Thread.sleep(1000);
			responseFromPage = verifyAlert();
			if (!responseFromPage.isTrue())return responseFromPage;
			if (isPresent(byVerifyHeroBannerSeriesPage) != null) {
				System.out.println("in hero banner");
				Thread.sleep(1000);
				isVisible(byVerifyImage);
				System.out.println("Image is there");
				responseFromPage = verifyImageIsBroken(byVerifyImageSeriesDetail);
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(1000);
				WebElement element = isVisible(byVerifySeriesTitle);
				verifySeriesDetailTitle = element.getText();
				responseFromPage = verifyValues(verifySeriesDetailTitle, byVerifySeriesTitle);
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(1000);
				WebElement breadcrumbElem = isVisible(byVerifyBreadcrumbDetailPage);
				verifyBreadcrumbDetailPage = breadcrumbElem.getText();
				responseFromPage = verifyBreadcrumbBarInSeriesDetailPage(verifySeriesDetailTitle,byVerifyBreadcrumbDetailPage);
				if (!responseFromPage.isTrue())return responseFromPage;
				return new ResponseFromPage(true,
						 "url: "+"<a href=\""+verifySeriesDetailPageUrl+"\">"+verifySeriesDetailPageUrl+"</a>"+ " is available"+"<br>"
						 +"Hero Banner is Present on Series Detail Page : "+"<b>"+brandName+"</b>"+"<br>" 
						 +"Series Title: " +"<b>"+verifySeriesDetailTitle+"</b>"+" is present on hero banner and verified"+"<br/>" 
						 +"Hero Banner Image is present and not broken on Series Listing Page: "+"<b>"+verifySeriesDetailTitle+"</b>"+"<br>"
						 +"<b>"+verifyBreadcrumbDetailPage+"</b>" + " : is present on breadcrumb bar"
								);
			} else {
				return new ResponseFromPage(false,
						"Hero Banner is not Present and Verified on Series Detail page : " +"<b>"+ verifyLineListing+"</b>");
			}
		}
		else {
			responseFromPage = verifyHeroBannerOnSeriesDetailPageNH();
			if (!responseFromPage.isTrue())return responseFromPage;
		}
		return responseFromPage;
	}
	
	public ResponseFromPage verifyHeroBannerOnSeriesDetailPageNH() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToApps(verifySeriesDetailPageUrl);
		if (!responseFromPage.isTrue())return responseFromPage;
	    refresh();
		Thread.sleep(1000);
		if (isPresent(byVerifyHeroBannerSeriesPage) != null) {
			System.out.println("in hero setion");
			Thread.sleep(500);
			isVisible(byVerifyImageSeriesDetail);
			System.out.println("Image is there");
			responseFromPage = verifyImageIsBroken(byVerifyImageSeriesDetail);
			if (!responseFromPage.isTrue())return responseFromPage;
			WebElement element = isVisible(byVerifySeriesTitle);
			verifySeriesDetailTitle = element.getText().replaceAll("™","");
			responseFromPage = verifyValues(verifySeriesDetailTitle, byVerifySeriesTitle);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(500);
			return new ResponseFromPage(true,
					 "url: "+"<a href=\""+verifySeriesDetailPageUrl+"\">"+verifySeriesDetailPageUrl+"</a>"+ " is available"+"<br>"
					+"Hero Banner is Visible and Verified on Series Detail Page : "+"<b>"+brandName+"</b>"+"<br>" 
					+"Series Title: " +"<b>"+verifySeriesDetailTitle+"</b>"+" is present on hero banner and verified "+"<br/>" 
					+"Hero Banner Image is present and not broken on Series Listing Page : "+"<b>"+verifySeriesDetailTitle+"</b>"+" page"+"<br>"
					+"<b>"+verifySeriesDetailTitle +"</b>"+ " is present on breadcrumb bar");
		} else {
			return new ResponseFromPage(false,
					"Hero Banner is not Visible and Verified on Series Detail page for:<br> " +"<b>"+verifySeriesDetailTitle+"</b>");
		}
	}
	
	public ResponseFromPage verifyCTAPresentInSeriesListingPage() throws Exception {
		ResponseFromPage responseFromPage;
		if(isVisible(byVerifyCTA)!=null) {
			responseFromPage = verifyCTAOnHeroBanner(byVerifyCTA);
			if(!responseFromPage.isTrue()) 
	        return new ResponseFromPage(true,"CTA is present and verified on :"+"<b>"+verifyLineListing+"</b>"+" Page");
		   }
		else {
			return new ResponseFromPage(true,"CTA is not present on the page");
			}
		return responseFromPage;
	    }
	
	public ResponseFromPage verifyCTAPresentInSeriesDetailPage() throws Exception {
	ResponseFromPage responseFromPage;
	if(isVisible(byVerifyCTA)!=null) {
		responseFromPage = verifyCTAOnHeroBanner(byVerifyCTA);
		if(!responseFromPage.isTrue()) 
        return new ResponseFromPage(true,"CTA is present and verified on Page");
	   }
	else {
		return new ResponseFromPage(true,"CTA is not present on the page");
		}
	return responseFromPage;
    }
	
	public ResponseFromPage verifyCTAOnHeroBanner(By byCtaElem) throws Exception{
    	ResponseFromPage responseFromPage;
    	WebElement element = isVisible(byCtaElem);
    	if(isVisible(byCtaElem)!=null){
			verifyCTATitle = element.getText();
			responseFromPage = clickButton("CTA",byCtaElem);
			if(!responseFromPage.isTrue()) return responseFromPage;
			System.out.println("Clicked");
			refresh();
			Thread.sleep(1000);
			responseFromPage = verifyAlert();
			if (!responseFromPage.isTrue())return responseFromPage;
			WebElement ele = isVisible(byVerifyNavigatePage);
			Thread.sleep(1000);
			String text = ele.getText();
			responseFromPage = verifyValues(text,byVerifyNavigatePage);
			if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true,"CTA :"+"<b>"+verifyCTATitle+"</b>"+" is present and navigation is verified");
		}	
    	else {
    			return new ResponseFromPage(false,"CTA not present");
    		}
        }
	
	
	public ResponseFromPage verifyAlert() throws Exception {
		ResponseFromPage responseFromPage;
		if(isVisible(byVerifyAlert)!=null) {
			System.out.println("alert is there");
			responseFromPage = clickButton("Accept", byVerifyAcceptButton);
		    if(!responseFromPage.isTrue()) return responseFromPage;			
		}
		else {
			return new ResponseFromPage(true,"Pop up is not visible for the brand "+"<b>"+getBrandName()+"</b>");
			}
		return responseFromPage;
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
    			}
    			else {
    				return new ResponseFromPage(false,key+" title cannot verified");
    			}
		     }
    	}
    	else {
			return new ResponseFromPage(false,key+" title cannot present");
    	}
	}  
	
	public ResponseFromPage verifyBreadcrumbBar(String name,By byElement) throws Exception {
		ResponseFromPage responseFromPage;
		//if (!getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage = verifyValues(name,byElement);
			if (!responseFromPage.isTrue())return responseFromPage;
		//} /*else {
			//responseFromPage = verifyValues(verifyLineListing,byVerifyBreadcrumbSteyr);
			//if (!responseFromPage.isTrue())
			//	return responseFromPage;
		//} */
		return responseFromPage;
	}
	
	public ResponseFromPage verifyBreadcrumbBarInSeriesDetailPage(String seriesName,By byBreadcrumbEle) throws Exception {
		ResponseFromPage responseFromPage;
		//if (!getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage = verifyValues(seriesName,byBreadcrumbEle);
			if (!responseFromPage.isTrue())return responseFromPage;
		//} /*
			 // else { responseFromPage = verifyValues(verifySeriesDetailTitle,
			 // byVerifyBreadcrumbDetailSteyr); if (!responseFromPage.isTrue()) return
			 //responseFromPage; }
		return responseFromPage;
	}
}