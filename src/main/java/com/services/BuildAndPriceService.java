package com.services;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class BuildAndPriceService extends ServiceTemplate {
	
	WebDriver driver;
	WebDriverWait wait;
	public String productValue,seriesName,verifyProduct,verifySeries,verifyBuildAndPrice,
	productSeriesListingPage,seriesDetailPage,productSeriesDetailPage,verifyModelName;
	int noOfCountry;
	
	public String 
	verifyBuildAndPriceInSeriesListingPageUrl = "https://qa103.casece.com/en/automationsite/products/excavators",
	verifyBuildAndPriceInSeriesDetailPageUrl = "https://qa103.casece.com/en/automationsite/products/excavators/midi-excavators",
	verifyBuildAndPriceInModelDetailPageUrl = "https://qa103.casece.com/en/automationsite/products/excavators/midi-excavators/cx80c",
	verifyPageTitle = "build-and-price | CASE";

	//byLocators
	public By
	
	byVerifyBuildAndPriceSeriesListing = By.xpath("//div[@class='hero-banner__content']//a[contains(text(),'build')]"),
	byVerifyBuildPriceSeriesDetail = By.xpath("(//div[@class='hero-banner__button-wrapper']//a[text()='cnhi-build-price'])"),
	byVerifyBuildPriceNavigationBar = By.xpath("(//div[@class='navigation-bar-container__button-container']//a[text()='BUILD AND PRICE'])[2]"),
	byVerifyProductNameOnSearchBox = By.xpath("//*[local-name()='svg']//following::span[text()='EXCAVATORS']"),
	byVerifyFrame = By.xpath("//section[@class='externalComponent']//iframe"),
	byVerifySeriesNameOnSearchBox = By.xpath("//*[local-name()='svg']//following::span[text()='Crawler Excavator - Midi']"),
	byVerifyNavigationBar = By.xpath("//div[@class='navigation-bar-container ']"),
	byVerifyBuildPriceModel= By.xpath("//div[@class='product-hero-section__container']//a[contains(text(),'BUILD')]"),
	byVerifyModel = By.xpath("//div[@class='css-1onu966']//h3"),
	byVerifyOverview = By.xpath("//div[@class='series-overview-text']//h2"),
	byVerifyBuildAndPriceOveriew = By.xpath("//div[@class='series-overview-text__link-wrapper']//a[contains(text(),'cnhi-build-price')]"),
	byVerifyAlert = By.xpath("//div[@role='alertdialog']"),
	byVerifyAcceptButton = By.xpath("//button[text()='ALLOW ALL']"),
	byVerifyBreadcrumb = By.xpath("//ul[@class='nav-bar__breadcrumb']//li[text()='Excavators']"),
	byVerifyBreadcrumbProduct = By.xpath("//ul[@class='nav-bar__breadcrumb']//li//a[text()='Excavators']"),
	byVerifyBreadcrumbbarSeries = By.xpath("//ul[@class='nav-bar__breadcrumb']//li[text()='Mini Excavators']"),
	byVerifyConfigureModel = By.xpath("//h3[contains(text(),'CX15EV')]"),
	byVerifyCountry = By.xpath("//div[@id='root']//button//h6[text()='United States']");
	
	
	public BuildAndPriceService(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public ResponseFromPage verifyBuildAndPriceInSeriesListingPage() throws Exception { 
			ResponseFromPage responseFromPage;
			if (!(verifyBuildAndPriceInSeriesListingPageUrl).equals("NA")) {
			responseFromPage = navigateToApps(verifyBuildAndPriceInSeriesListingPageUrl);
			if (!responseFromPage.isTrue())return responseFromPage;
			refresh();
			Thread.sleep(500);
//			responseFromPage = verifyAlert();
//			if (!responseFromPage.isTrue())return responseFromPage;
			if (isPresent(byVerifyBuildAndPriceSeriesListing) != null) {
				System.out.println("build and price is visible");
				WebElement elem = isVisible(byVerifyBreadcrumb);
			    productSeriesListingPage = elem.getText();
//			    String productTrim=productSeriesListingPage.substring(0,productSeriesListingPage.length()-1);
			    System.out.println(productSeriesListingPage);
				WebElement element = isVisible(byVerifyBuildAndPriceSeriesListing);
				verifyBuildAndPrice = element.getText();
    			System.out.println(verifyBuildAndPrice);
				Thread.sleep(1000);
				responseFromPage = clickButton("Build and Price",byVerifyBuildAndPriceSeriesListing);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = verifyTitleOfActiveWindow(verifyPageTitle);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = verifyProductNameOnNavigatedPage(productSeriesListingPage,byVerifyProductNameOnSearchBox);
				if (!responseFromPage.isTrue())return responseFromPage;
				return new ResponseFromPage(true,
						"url: "+"<a href=\""+verifyBuildAndPriceInSeriesListingPageUrl+"\">"+verifyBuildAndPriceInSeriesListingPageUrl+"</a>"+ " is available"+"<br>"
					    +"<b>"+verifyBuildAndPrice +"</b>"+" is Present on"+"<b>"+" Hero Banner"+"</b>"+" Series Listing Page : "+brandName+"<br>"
					    +"Clicked : "+"<b>"+verifyBuildAndPrice +"</b>"+"<br>"
					    +"Navigated to Build and Price page and "+"<b>"+verifyPageTitle+"</b>"+" is verified"+"<br/>"
					    +"Product : "+"<b>"+ verifyProduct +"</b>"+" is preselected on build and price page"+"<br/>"
						);
		     }
			else {
				return new ResponseFromPage(false,"Build and Price is not Present on "+"<b>"+" Hero Banner "+"</b>"+" Series Listing Page :<br> " +"<b>"+brandName+"<b>");
			}
	     }
		return new ResponseFromPage(true,"Build and Price is not applicable on Series Listing Page : " +"<b>"+ getBrandName()+"<b>");
	}
	
	public ResponseFromPage verifyBuildAndPriceInSeriesDetailPageOnHeroBanner() throws Exception {
		ResponseFromPage responseFromPage;
		if(!(verifyBuildAndPriceInSeriesDetailPageUrl).equals("NA")) {
			responseFromPage = navigateToApps(verifyBuildAndPriceInSeriesDetailPageUrl);
			if (!responseFromPage.isTrue())return responseFromPage;
			refresh();
			Thread.sleep(500);
			responseFromPage = verifyAlert();
			if (!responseFromPage.isTrue())return responseFromPage;
			if(isVisible(byVerifyBuildPriceSeriesDetail)!= null) {
				WebElement product = isVisible(byVerifyBreadcrumbProduct);
				Thread.sleep(2000);
			    productSeriesDetailPage = product.getText();
//			    String productTrim=productSeriesListingPage.substring(productSeriesListingPage.length()-1);
			    System.out.println("Breadcrum " +productSeriesDetailPage);
			    Thread.sleep(2000);
			    WebElement series = isVisible(byVerifyBreadcrumbbarSeries);
			    seriesDetailPage = series.getText();
//			    String seriesTrim=seriesDetailPage.substring(seriesDetailPage.length()-1);
			    System.out.println("Breadcrumbar " +seriesDetailPage);
				System.out.println("build and price is visible");
				WebElement element = isVisible(byVerifyBuildPriceSeriesDetail);
				verifyBuildAndPrice = element.getText();
				System.out.println(verifyBuildAndPrice);
				responseFromPage = clickButton("Build and Price",byVerifyBuildPriceSeriesDetail);
	     		if (!responseFromPage.isTrue())return responseFromPage;
	     		Thread.sleep(5000);
	     		responseFromPage = selectCountry();
	     		if (!responseFromPage.isTrue())return responseFromPage;
	     		responseFromPage = verifyTitleOfActiveWindow(verifyPageTitle);
				if (!responseFromPage.isTrue())return responseFromPage;
//				responseFromPage = verifyProductNameOnNavigatedPage(productSeriesDetailPage,byVerifyProductNameOnSearchBox);
//				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = verifyTitleOfActiveWindow(verifyPageTitle);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = verifySeriesNameOnNavigatedPage(seriesDetailPage,byVerifySeriesNameOnSearchBox);
				if (!responseFromPage.isTrue())return responseFromPage;
				browseBack();
				if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)) {
					return new ResponseFromPage(true,
							"url: "+"<a href=\""+verifyBuildAndPriceInSeriesDetailPageUrl+"\">"+verifyBuildAndPriceInSeriesDetailPageUrl+"</a>"+ " is available"+"<br>"
								   +"<b>"+verifyBuildAndPrice +"</b>"+" is Present on "+"<b>"+" Hero Banner"+"</b>"+" Series Detail Page : "+brandName+"<br>"
								   +"Clicked : "+"<b>"+ verifyBuildAndPrice+"</b>"+"<br/>"
								   +"Navigated to Build and Price page and Title : "+"<b>"+verifyPageTitle+"</b>"+" is verified"+"<br/>"
								   +"Series : " +"<b>"+verifySeries +"</b>"+" is preselected "+"<br/>");
				}
				else {
					return new ResponseFromPage(true,
							"url: "+"<a href=\""+verifyBuildAndPriceInSeriesDetailPageUrl+"\">"+verifyBuildAndPriceInSeriesDetailPageUrl+"</a>"+ " is available"+"<br>"
						    +"<b>"+verifyBuildAndPrice +"</b>"+" is Present on "+"<b>"+" Hero Banner"+"</b>"+" Series Detail Page : "+brandName+"<br>"
						    +"Clicked : "+"<b>"+ verifyBuildAndPrice+"</b>"+"<br/>"
						    +"Navigated to Build and Price page and Title : "+"<b>"+verifyPageTitle+"</b>"+" is verified"+"<br/>"
						    +"Product : "+"<b>"+verifyProduct +"</b>"+" is preselected on build and price"+"<br/>"
						    +"Series : " +"<b>"+verifySeries +"</b>"+" is preselected "+"<br/>"
							);
				}
		}
		else {
			return new ResponseFromPage(true,"Build and Price is not Present on "+"<b>"+" Hero Section "+"</b>"+" Series Detail Page :<br> " +"<b>"+ brandName+"</b>");
		   }
		}
		return new ResponseFromPage(false,"Build and Price is not applicable on "+"<b>"+" Hero Section "+"</b>"+" Series Detail Page :<br> " +"<b>" +brandName+"</b>");
	}
	
	public ResponseFromPage verifyBuildAndPriceInSeriesDetailPageOnNavigationBar() throws Exception {
		ResponseFromPage responseFromPage;
		Thread.sleep(1000);
		if(isVisible(byVerifyNavigationBar)!=null) {
			WebElement element = isVisible(byVerifyNavigationBar);
			System.out.println("Build n price is visible for NH");
			scrollToElement(element);
			Thread.sleep(1000);
			WebElement build=isPresent(byVerifyBuildPriceNavigationBar);
			if(build!= null) {
				WebElement product = isVisible(byVerifyBreadcrumbProduct);
			    productSeriesDetailPage = product.getText();
//			    String productTrim=productSeriesListingPage.substring(productSeriesListingPage.length()-1);
			    System.out.println("Breadcrum product " +productSeriesDetailPage);
			    WebElement series = isVisible(byVerifyBreadcrumbbarSeries);
			    seriesDetailPage = series.getText();
//			    String seriesTrim=seriesDetailPage.substring(seriesDetailPage.length()-1);
			    System.out.println("Breadcrumbar series " +seriesDetailPage);
				WebElement buildPriceElem = isVisible(byVerifyBuildPriceNavigationBar);
				verifyBuildAndPrice = buildPriceElem.getText();
				System.out.println(verifyBuildAndPrice);
				responseFromPage = clickButton("Build and Price",byVerifyBuildPriceNavigationBar);
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(5000);
				
				responseFromPage = selectCountry();
	     		if (!responseFromPage.isTrue())return responseFromPage;
				
//				responseFromPage = verifyProductNameOnNavigatedPage(productSeriesDetailPage,byVerifyProductNameOnSearchBox);
//				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = verifyTitleOfActiveWindow(verifyPageTitle);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = verifySeriesNameOnNavigatedPage(seriesDetailPage,byVerifySeriesNameOnSearchBox);
				if (!responseFromPage.isTrue())return responseFromPage;
				browseBack();
				if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)) {
					return new ResponseFromPage(true,
							"url: "+"<a href=\""+verifyBuildAndPriceInSeriesDetailPageUrl+"\">"+verifyBuildAndPriceInSeriesDetailPageUrl+"</a>"+ " is available"+"<br>"
								   +"<b>"+verifyBuildAndPrice +"</b>"+" is Present on "+"<b>"+" Navigation Bar "+"</b>"+" Series Detail Page : "+brandName+"<br>"
								   +"Clicked : "+"<b>"+ verifyBuildAndPrice+"</b>"+"<br/>"
								   +"Navigated to Build and Price page and Title : "+"<b>"+verifyPageTitle+"</b>"+" is verified"+"<br/>"
								   +"Series : " +"<b>"+verifySeries +"</b>"+" is preselected "+"<br/>");
				}
				else {
					return new ResponseFromPage(true,
							"url: "+"<a href=\""+verifyBuildAndPriceInSeriesDetailPageUrl+"\">"+verifyBuildAndPriceInSeriesDetailPageUrl+"</a>"+ " is available"+"<br>"
						    +"<b>"+verifyBuildAndPrice +"</b>"+" is Present on " +"<b>"+" Navigation Bar "+"</b>"+" Series Detail Page  : "+brandName+"<br>"
						    +"Clicked : "+"<b>"+ verifyBuildAndPrice+"</b>"+"<br/>"
						    +"Navigated to Build and Price page and Title : "+"<b>"+verifyPageTitle+"</b>"+" is verified"+"<br/>"
						    +"Product : "+"<b>"+verifyProduct +"</b>"+" is preselected "+"<br/>" 
						    +"Series : " +"<b>"+verifySeries +"</b>"+" is preselected "+"<br/>"
							);
				}
			}
			else {
				return new ResponseFromPage(false,"Build and Price is not applicable on "+"<b>"+" Navigation Bar "+"</b>"+" Series Detail Page :<br> " +"<b>"+ brandName+"</b>");
			}
		}
		return new ResponseFromPage(true,"Build and Price is not Present on "+"<b>"+" Navigation Bar "+"</b>"+" Series Detail Page :<br> " +"<b>"+brandName+"</b>");
   }
	
	public ResponseFromPage verifyBuildAndPriceInSeriesDetailPageOnOverViewBar() throws Exception {
		ResponseFromPage responseFromPage;
		Thread.sleep(1000);
		if(isVisible(byVerifyOverview)!=null) {
			WebElement element = isVisible(byVerifyOverview);
			scrollToElement(element);
			Thread.sleep(1000);
			if(isVisible(byVerifyBuildAndPriceOveriew)!= null) {
				WebElement product = isVisible(byVerifyBreadcrumbProduct);
				
			    productSeriesDetailPage = product.getText();
//			    String productTrim=productSeriesListingPage.substring(productSeriesListingPage.length()-1);
			    System.out.println("Breadcrum product " +productSeriesDetailPage);
			    WebElement series = isVisible(byVerifyBreadcrumbbarSeries);
			    seriesDetailPage = series.getText();
//			    String seriesTrim=seriesDetailPage.substring(seriesDetailPage.length()-1);
			    System.out.println("Breadcrumbar series " +seriesDetailPage);
				WebElement buildprice = isVisible(byVerifyBuildAndPriceOveriew);
				verifyBuildAndPrice = buildprice.getText();
				System.out.println(verifyBuildAndPrice);
				responseFromPage = clickButton("Build and Price",byVerifyBuildAndPriceOveriew);
				if (!responseFromPage.isTrue())return responseFromPage;
				Thread.sleep(5000);
				responseFromPage = selectCountry();
	     		if (!responseFromPage.isTrue())return responseFromPage;
//				responseFromPage = verifyProductNameOnNavigatedPage(productSeriesDetailPage,byVerifyProductNameOnSearchBox);
//				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = verifySeriesNameOnNavigatedPage(seriesDetailPage,byVerifySeriesNameOnSearchBox);
				if (!responseFromPage.isTrue())return responseFromPage;
				browseBack();
				if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)) {
					return new ResponseFromPage(true,
							"url: "+"<a href=\""+verifyBuildAndPriceInSeriesDetailPageUrl+"\">"+verifyBuildAndPriceInSeriesDetailPageUrl+"</a>"+ " is available"+"<br>"
								   +"<b>"+verifyBuildAndPrice +"</b>"+"  is Present on "+"<b>"+" Overview Section "+"</b>"+" Series Detail Page : "+brandName+"<br>"
								   +"Clicked : "+"<b>"+ verifyBuildAndPrice+"</b>"+"<br/>"
								   +"Navigated to Build and Price page and Title : "+"<b>"+verifyPageTitle+"</b>"+" is verified"+"<br/>"
								   +"Series : " +"<b>"+verifySeries +"</b>"+" is preselected "+"<br/>");
				}
				else {
					return new ResponseFromPage(true,
							"url: "+"<a href=\""+verifyBuildAndPriceInSeriesDetailPageUrl+"\">"+verifyBuildAndPriceInSeriesDetailPageUrl+"</a>"+ " is available"+"<br>"
						    +"<b>"+verifyBuildAndPrice +"</b>"+"  is Present on "+"<b>" +" Overview Section "+"</b>"+" Series Detail Page  : "+brandName+"<br>"
						    +"Clicked :"+"<b>"+ verifyBuildAndPrice+"</b>"+"<br/>"
						    +"Navigated to Build and Price page and Title : "+"<b>"+verifyPageTitle+"</b>"+" is verified"+"<br/>"
						    +"Product : "+"<b>"+verifyProduct +"</b>"+" is preselected on build and price"+"<br/>"
						    +"Series : " +"<b>"+verifySeries +"</b>"+" is preselected "+"<br/>"
							);
				}
			}
			else {
				return new ResponseFromPage(false,"Build and Price is not applicable on "+"<b>"+" Overview Section "+"</b>"+" Series Detail Page :<br> " +"<b>"+ brandName+"</b>");
			}
		}
		return new ResponseFromPage(true,"Build and Price is not Present on "+"<b>"+" Overview Section "+"</b>"+" Series Detail Page :<br> " +"<b>"+ brandName+"</b>");
   }
	
	public ResponseFromPage verifyBuildAndPriceOnModelDetailPage() throws Exception {
		ResponseFromPage responseFromPage;
		if (!(verifyBuildAndPriceInModelDetailPageUrl).equals("NA")) {
		responseFromPage = navigateToApps(verifyBuildAndPriceInModelDetailPageUrl);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(500);
		responseFromPage = verifyAlert();
		if (!responseFromPage.isTrue())return responseFromPage;
		WebElement buildAndPrice=isVisible(byVerifyBuildPriceModel);
		if (buildAndPrice != null) {
			WebElement model = isVisible(byVerifyModel);
			verifyModelName = model.getText();
			System.out.println("Model name :"+verifyModelName);
//			WebElement elem = isVisible(byVerifyBuildPriceModel);
//			scrollToElement(buildAndPrice);
			verifyBuildAndPrice = buildAndPrice.getText();
			System.out.println(verifyBuildAndPrice);
			System.out.println("build and price is visible");
			Thread.sleep(1000);
			responseFromPage = clickButton("Build and Price",byVerifyBuildPriceModel);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(3000);
			responseFromPage = verifyTitleOfActiveWindow(verifyPageTitle);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(3000);
			responseFromPage = verifyModelValue(byVerifyConfigureModel,verifyModelName);
			if (!responseFromPage.isTrue())return responseFromPage;
			if(!getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)) {
				return new ResponseFromPage(true,
						"url: "+"<a href=\""+verifyBuildAndPriceInModelDetailPageUrl+"\">"+verifyBuildAndPriceInModelDetailPageUrl+"</a>"+ " is available"+"<br>"
					    +"Clicked : "+"<b>"+ verifyBuildAndPrice+"</b>"+"<br/>"
					    +"Navigated to Build and Price page and Title : "+"<b>"+verifyPageTitle+"</b>"+" is verified"+"<br/>"
					    +"Model : "+"<b>"+verifyModelName +"</b>"+ " is verified "+"<br>"
						);
			}
			else {
				return new ResponseFromPage(true,
						"url: "+"<a href=\""+verifyBuildAndPriceInModelDetailPageUrl+"\">"+verifyBuildAndPriceInModelDetailPageUrl+"</a>"+ " is available"+"<br>"
					    +"Clicked : "+"<b>"+ verifyBuildAndPrice+"</b>"+"<br/>"
					    +"Navigated to Build and Price page and Title : "+"<b>"+verifyPageTitle+"</b>"+" is verified"+"<br/>"
						);
			}
			
	     }
		else {
			return new ResponseFromPage(false," Build and Price is not Present on Model Detail Page :<br> " + verifyBuildAndPrice);
		}
     }
	 return new ResponseFromPage(true," Model Page is not applicable for " +"<b>"+ getBrandName()+"</b>");
   }
	
	public ResponseFromPage verifyProductNameOnNavigatedPage(String key,By by) throws Exception {
		ResponseFromPage responseFromPage;
		//refresh();
		Thread.sleep(4000);
		responseFromPage = verifyTitleOfActiveWindow(verifyPageTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		switchToFrameBy(byVerifyFrame);
		System.out.println("--Frame is switched");
//		isVisible(byVerifyProductNameOnSearchBox);
		WebElement product = isVisible(byVerifyProductNameOnSearchBox);
		if(product!=null) {
			verifyProduct = product.getText();
	
		}
		else {
			return new ResponseFromPage(false,"Build and price is not present on the page");
		}
		if(!(getBrandName()).equals(Constants.BRANDNAME_NEW_HOLLAND)
				&&!(getBrandName()).equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)){
			responseFromPage = verifyPreselectedProductValue(by,key);
//			if (!responseFromPage.isTrue())return responseFromPage;
		}
		else {
			responseFromPage =  verifyPreselectedValueOfSeries(by,key);
//			if (!responseFromPage.isTrue())return responseFromPage;
		}
//		if (!responseFromPage.isTrue())return responseFromPage;
		System.out.println("Executed");
		return responseFromPage;
	}
	
	public ResponseFromPage verifySeriesNameOnNavigatedPage(String key,By by) throws Exception {
		ResponseFromPage responseFromPage;
		Thread.sleep(4000);
		responseFromPage = verifyTitleOfActiveWindow(verifyPageTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		switchToFrameBy(byVerifyFrame);
		System.out.println("--Frame is switched in Series Details page");
		
		WebElement search = isVisible(byVerifySeriesNameOnSearchBox);
		verifySeries = search.getText();
		scrollToElement(search);
		
		responseFromPage =  verifyPreselectedValueOfSeries(by,key);
//		if (!responseFromPage.isTrue())return responseFromPage;
		System.out.println("Executed");
		return responseFromPage;
	}
	
	public ResponseFromPage verifyAlert() throws Exception {
		ResponseFromPage responseFromPage;
		if(isVisible(byVerifyAlert)!=null) {
			System.out.println("alert is there");
			responseFromPage = clickButton("Accept", byVerifyAcceptButton);
		    if(!responseFromPage.isTrue()) return responseFromPage;			
		}
		else {
			return new ResponseFromPage(true,"Pop up is not visible for the brand "+getBrandName());
			}
		return responseFromPage;
	}
	
	public ResponseFromPage verifyPreselectedProductValue(By by,String key) throws Exception {
		WebElement element = isVisible(by);
		String target = key.toLowerCase();
		if(element!=null) {
			productValue=element.getText().toLowerCase();
			int firstSpaceIndex = productValue.indexOf(" ");
		    String result = productValue.toLowerCase().substring(firstSpaceIndex+1).trim();//
			System.out.println("value :"+result);
			boolean isMatch1=result.contains(target);
			if(!isMatch1) {
				String productTrim=target.substring(0,target.length()-1);
				isMatch1=result.contains(productTrim);		
				System.out.println("Target1_A :"+productTrim);
			}
			if(!isMatch1) {
				String productTrim = "nothing";
				String [] var = target.split(" ");
				for(int i=0;i<var.length;i++) {
					if(result.contains(var[i])) {
						isMatch1 = true;
						productTrim = var[i];
						break;
					}	
				}		
				System.out.println("Target1_B :"+productTrim);
			}
			if (isMatch1) {
				System.out.println("Match");
				return new ResponseFromPage(true,"Product name is Pre-selected");
		    }
			 else {
				return new ResponseFromPage(false,"Product name is not Pre-selected");
			}	
	    }
	return  new ResponseFromPage(false,"Product name is not present "+getBrandName());
	}
	
    public ResponseFromPage verifyPreselectedValueOfSeries(By by,String key) throws Exception {
    	WebElement element = isVisible(by);
		String target = key.toLowerCase();
		  if(element!=null) {
				seriesName =element.getText();
				int firstSpaceIndex = seriesName.indexOf(" ");
			    String result = seriesName.substring(firstSpaceIndex+1).toLowerCase();
				System.out.println("Result: " +result);
				boolean isMatch1=result.contains(target);
				if(!isMatch1) {
					String seriesTrim=target.substring(0,target.length()-1);
					isMatch1=result.contains(seriesTrim);		
					System.out.println("Target2_A :"+seriesTrim);
				}
				if(!isMatch1) {
					String seriesTrim = "nothing";
					String [] var = target.split(" ");
					for(int i=0;i<var.length;i++) {
						if(result.contains(var[i])) {
							isMatch1 = true;
							seriesTrim = var[i];
							break;
						}	
					}		
					System.out.println("Target2_B :"+seriesTrim);
				}
				if (isMatch1) {
					System.out.println("Match");
					return new ResponseFromPage(true,"Series name is Pre-selected");
			    }
				else {
					return new ResponseFromPage(false,"Pre-selected value is not matched");
				}
	        }
	return  new ResponseFromPage(false,"Pre-selected value is not present "+getBrandName());
   }


	public ResponseFromPage verifyModelValue(By by,String key) throws Exception {
		switchToFrameBy(byVerifyFrame);
		WebElement element=isVisible(by);
		int index = key.indexOf(" ");
		String name = key.substring(index+1);
		System.out.println(name);
		if(element!=null) {
			Thread.sleep(1000);
			productValue=element.getText();
			int lastSpaceIndex = productValue.lastIndexOf(" ");
	        String result = productValue.substring(lastSpaceIndex + 1);
	        
			System.out.println(result);
			System.out.println("key : "+key);
			
			if((getBrandName()).equals(Constants.BRANDNAME_CASE_IH)) {
				if(name.contains(key)) {
					System.out.println("--Match");
					return new ResponseFromPage(true," Model is verified");	
				}
				else {
					return new ResponseFromPage(false,"Model is not verified");
				}
			}
			else {
				if(key.contains(result)) {
					System.out.println("--Match");
					return new ResponseFromPage(true," Model is verified");	
				 }
				else {
					return new ResponseFromPage(false,"Model is not verified");
				  }
			}
		}
		return new ResponseFromPage(false,"Model is not present");
		}
	
	public ResponseFromPage selectCountry() throws Exception {
		if((getBrandName()).equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			Thread.sleep(2000);
			switchToFrameBy(byVerifyFrame);
			Thread.sleep(3000);
			 System.out.println("--Frame is switched in new holland Details page");
			 Thread.sleep(3000);
			 if(isVisible(byVerifyCountry)!=null) {
				List<WebElement> country = areVisible(byVerifyCountry);
				 int noOfCountry = country.size();
				 System.out.println("no of contry available" +noOfCountry);
				 int randomCountry= getRandomNo(noOfCountry);
				 WebElement elementCountry = country.get(randomCountry-1);
				 System.out.println("Country is visible");
				 scrollToElement(elementCountry);
				 Thread.sleep(2000);
				 clickJs(elementCountry);
				 System.out.println("Country is selected");
			    }
			       return new ResponseFromPage(true," Country is selected");	
		       }
		else {
			return new ResponseFromPage(true," Country selection is not there");
		} 
	}
}

  
  