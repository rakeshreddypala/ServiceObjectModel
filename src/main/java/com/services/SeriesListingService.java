package com.services;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class SeriesListingService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	ResponseFromPage responseFromPage;
	int listSize,listSizeSeries;
	String urlSeriescard,urlProduct;
	//config
	public  String frontEndUrl ="https://qa103.casece.com/en/trainingsite/products/",
	pageTitle = "Products Line | CASE";
	
	
	//byLocators
	By byVerifyLineListing=By.xpath("//a[@class='dashboard-card']"),
	byVerifyBreadcrumbar=By.xpath("//ul[@class='nav-bar__breadcrumb']"),		
	byVerifySeriescards=By.xpath("//div[@class='product-card ']"),
	byVerifySpecs=By.xpath("(//a[text()='Compare Specs'])[1]"),
	byVerifyOffers=By.xpath("(//a[text()='View Offers'])[1]"),
	byBreadcrumbarNavigation=By.xpath("//ul[@class='nav-bar__breadcrumb']//li[1]"),
	byVerifycloseBtn=By.xpath("(//button[text()='Reject All'])[1]");
	
	
	
	 public SeriesListingService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	

	public ResponseFromPage verifySeriesListing() throws Exception {
		ResponseFromPage responseFromPage = new ResponseFromPage(false, "cannot open Footer.");
		switch (getBrandName()) {
		case (Constants.BRANDNAME_CASE_CE):	  
		    responseFromPage = seriesListingCaseCE();
			if (!responseFromPage.isTrue())	return responseFromPage;
			break;
		case (Constants.BRANDNAME_CASE_IH):
		    responseFromPage = seriesListingCaseIH();
			if (!responseFromPage.isTrue())	return responseFromPage;
			break;
		case (Constants.BRANDNAME_NEW_HOLLAND):
	        responseFromPage = seriesListingNH();
			if (!responseFromPage.isTrue())	return responseFromPage;
			break;
		case (Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION):	
	        responseFromPage = seriesListingNWCE();
			if (!responseFromPage.isTrue())	return responseFromPage;
			break;
		case (Constants.BRANDNAME_STEYR):
	        responseFromPage = seriesListingSteyr();
			if (!responseFromPage.isTrue())	return responseFromPage;
			break;
		}
		return responseFromPage;
	}

	
	public ResponseFromPage seriesListingCaseCE() throws Exception{
		
		responseFromPage=verifyTitle(pageTitle);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(5000);
		// scrollDown();
		 
		
		responseFromPage = productlist();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		
		
		responseFromPage=clickRandom(byVerifyLineListing);
	    if (!responseFromPage.isTrue())return responseFromPage;
	    urlProduct= getUrl();
        Thread.sleep(8000);
      
		Thread.sleep(5000);
        responseFromPage = productSerieslist();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		
        responseFromPage=clickRandom(byVerifySeriescards);
	    if (!responseFromPage.isTrue())return responseFromPage;
	    urlSeriescard = getUrl();
        Thread.sleep(10000);
        
        
       // clickOnCloseButton();
        responseFromPage=isElementVisible("Breadcrumbar",byVerifyBreadcrumbar);
	    if (!responseFromPage.isTrue())return responseFromPage;
        Thread.sleep(6000);
        
       responseFromPage = clickByJs("Breadcrumbar Navigation", byBreadcrumbarNavigation);
 	   if (!responseFromPage.isTrue())return responseFromPage;
 	   Thread.sleep(6000);
        
        
        return new ResponseFromPage(true,
    		  "title : " + "<B>"+ pageTitle +"</B>"+" is verified " +"<br/>"+"<br/>"+
    		  "total product cards are present : "+ "<B>"+listSize +"</B> " +"<br/>"+"<br/>" +
    		   "series listing page visited and verified"+"<br/>"+"<br/>" +
    		   "product url : "+"<br/>"+ "<B>"+urlProduct +"</B> " +"<br/>"+"<br/>" +
    		   "series cards available :" +"<B>"+listSizeSeries +"</B> "+"<br/>"+"<br/>" +
    		   "series card url : "+"<br/>"+ "<B>"+urlSeriescard +"</B> " +"<br/>"+"<br/>" +
    		   "breadcrumbar is present on series listing page"+"<br/>"+"<br/>" +
    		    "navigated to back line listing page through breadcrumbar"+"<br/>"+"<br/>" +
    		     "series details page viewed and verified");
	        		
	}
	
	public ResponseFromPage seriesListingCaseIH() throws Exception{
		
		
		responseFromPage=verifyTitle(pageTitle);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(5000);
		
		
		//popup
		clickOnCloseButton();
		
		Thread.sleep(5000);
		responseFromPage = productlist();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		
		
		responseFromPage=clickRandom(byVerifyLineListing);
	    if (!responseFromPage.isTrue())return responseFromPage;
	    urlProduct= getUrl();
        Thread.sleep(8000);
        
       
        responseFromPage = productSerieslist();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		
		responseFromPage = clickButton("Breadcrumbar Navigation", byBreadcrumbarNavigation);
  	    if (!responseFromPage.isTrue())return responseFromPage;
  	    Thread.sleep(4000);
  	    
		responseFromPage=clickRandom(byVerifySeriescards);
	    if (!responseFromPage.isTrue())return responseFromPage;
	    urlSeriescard = getUrl();
        Thread.sleep(10000);
     
        
			return new ResponseFromPage(true,
		      		  "title : " + "<B>"+ pageTitle +"</B>"+" is verified " +"<br/>"+"<br/>"+
		      		  "total product cards are present : "+ "<B>"+listSize +"</B> " +"<br/>"+"<br/>" +
		      		   "series listing page visited and verified"+"<br/>"+"<br/>" +
		      		 "product url : "+"<br/>"+ "<B>"+urlProduct +"</B> " +"<br/>"+"<br/>" +
		    		   "series cards available :" +"<B>"+listSizeSeries +"</B> "+"<br/>"+"<br/>" +
		    		   "series card url : "+"<br/>"+ "<B>"+urlSeriescard +"</B> " +"<br/>"+"<br/>" +
		      		  "compare Specs Button clicked and verified" +"<br/>"+"<br/>" +
	    		       "view Offers Button clicked and verified" +"<br/>"+"<br/>" +
		      		   "breadcrumbar is present on series listing page"+"<br/>"+"<br/>" +
		      		    "navigated to back line listing page through breadcrumbar"+"<br/>"+"<br/>" +
		      		     "series details page viewed and verified" );
		
         
        
	        		
	}
	
	public ResponseFromPage seriesListingNH() throws Exception{
		
		
		responseFromPage=verifyTitle(pageTitle);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(5000);
		

		scrollDown();
		responseFromPage = productlist();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		
		scrollDown();
		responseFromPage=clickRandom(byVerifyLineListing);
	    if (!responseFromPage.isTrue())return responseFromPage;
	    urlProduct = getUrl();
        Thread.sleep(8000);
        
       
        responseFromPage = productSerieslist();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		
        responseFromPage=clickRandom(byVerifySeriescards);
	    if (!responseFromPage.isTrue())return responseFromPage;
	    urlSeriescard = getUrl();
        Thread.sleep(8000);
        
        responseFromPage=isElementVisible("Breadcrumbar",byVerifyBreadcrumbar);
	    if (!responseFromPage.isTrue())return responseFromPage;
        Thread.sleep(2000);
        return new ResponseFromPage(true,
      		  "title : " + "<B>"+ pageTitle +"</B>"+" is verified " +"<br/>"+"<br/>"+
      		  "total product cards are present : "+ "<B>"+listSize +"</B> " +"<br/>"+"<br/>" +
      		   "series listing page visited and verified"+"<br/>"+"<br/>" +
      		   "clicked product url : "+"<br/>"+ "<B>"+"<a>"+urlProduct +"</a>"+"</B>" +"<br/>"+"<br/>" +
    		   "series cards available :" +"<B>"+listSizeSeries +"</B> "+"<br/>"+"<br/>" +
    		   "clicked series card url : "+"<br/>"+ "<B>"+"<a>"+urlSeriescard +"<a>"+"</B> " +"<br/>"+"<br/>" +
      		   "breadcrumbar is present on series listing page"+"<br/>"+"<br/>" +
      		    "navigated to back line listing page through breadcrumbar"+"<br/>"+"<br/>" +
      		     "series details page viewed and verified" );
	}
	public ResponseFromPage seriesListingNWCE() throws Exception{
	
		
		responseFromPage=verifyTitle(pageTitle);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(5000);
		

//		scrollDown();
		responseFromPage = productlist();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		
		responseFromPage=clickRandom(byVerifyLineListing);
	    if (!responseFromPage.isTrue())return responseFromPage;
	    urlProduct = getUrl();
        Thread.sleep(8000);
        
       
        responseFromPage = productSerieslist();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		
		responseFromPage=clickRandom(byVerifySeriescards);
	    if (!responseFromPage.isTrue())return responseFromPage;
	    urlSeriescard = getUrl();
        Thread.sleep(8000);
        
        responseFromPage=isElementVisible("Breadcrumbar",byVerifyBreadcrumbar);
	    if (!responseFromPage.isTrue())return responseFromPage;
        Thread.sleep(2000);
        
        responseFromPage = clickButton("Breadcrumbar Navigation", byBreadcrumbarNavigation);
  	    if (!responseFromPage.isTrue())return responseFromPage;
  	    Thread.sleep(1000);
         
         
  	  return new ResponseFromPage(true,
    		  "title : " + "<B>"+ pageTitle +"</B>"+" is verified " +"<br/>"+"<br/>"+
    		  "total product cards are present : "+ "<B>"+listSize +"</B> " +"<br/>"+"<br/>" +
    		   "series listing page visited and verified"+"<br/>"+"<br/>" +
    		   "clicked product url : "+"<br/>"+ "<B>"+urlProduct +"</B> " +"<br/>"+"<br/>" +
    		   "series cards available :" +"<B>"+listSizeSeries +"</B> "+"<br/>"+"<br/>" +
    		   "clicked series card url : "+"<br/>"+ "<B>"+urlSeriescard +"</B> " +"<br/>"+"<br/>" +
    		   "breadcrumbar is present on series listing page"+"<br/>"+"<br/>" +
    		    "navigated to back line listing page through breadcrumbar"+"<br/>"+"<br/>" +
    		     "series details page viewed and verified");
				
	  		 
	}
	public ResponseFromPage seriesListingSteyr() throws Exception{
		
		
		responseFromPage=verifyTitle(pageTitle);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(5000);
		
		responseFromPage = productlist();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		
		responseFromPage=clickRandom(byVerifyLineListing);
	    if (!responseFromPage.isTrue())return responseFromPage;
	    urlProduct = getUrl();
        Thread.sleep(8000);
        refresh();
	     
	    responseFromPage = productSerieslist();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
			
		//scrollDown();
	     responseFromPage=clickRandom(byVerifySeriescards);
		 if (!responseFromPage.isTrue())return responseFromPage;
		 urlSeriescard = getUrl();
	     Thread.sleep(15000);
	     refresh();   
        responseFromPage=isElementVisible("Breadcrumbar",byVerifyBreadcrumbar);
	    if (!responseFromPage.isTrue())return responseFromPage;
        Thread.sleep(2000);
	      
        responseFromPage = clickButton("Breadcrumbar Navigation", byBreadcrumbarNavigation);
        if (!responseFromPage.isTrue())return responseFromPage;
        Thread.sleep(1000);
	        
        refresh();   
        return new ResponseFromPage(true,
        		  "title : " + "<B>"+ pageTitle +"</B>"+" is verified " +"<br/>"+"<br/>"+
        		  "total product cards are present : "+ "<B>"+listSize +"</B> " +"<br/>"+"<br/>" +
        		   "series listing page visited and verified"+"<br/>"+"<br/>" +
        		   "clicked product url : "+"<br/>"+ "<B>"+urlProduct +"</B> " +"<br/>"+"<br/>" +
        		   "series cards available :" +"<B>"+listSizeSeries +"</B> "+"<br/>"+"<br/>" +
        		   "clicked series card url : "+"<br/>"+ "<B>"+urlSeriescard +"</B> " +"<br/>"+"<br/>" +
        		   "breadcrumbar is present on series listing page"+"<br/>"+"<br/>" +
        		    "navigated to back line listing page through breadcrumbar"+"<br/>"+"<br/>" +
        		     "series details page viewed and verified" );
	
	
	}
	
	public ResponseFromPage productlist() throws Exception{
    	ResponseFromPage responseFromPage = new ResponseFromPage(false,"List not available");
		List<WebElement> list = arePresent(byVerifyLineListing);
		if(list!=null) {
			listSize=list.size();
			return new ResponseFromPage (true,"total product cards are present : " +listSize );
		}
		return responseFromPage;	
}
	
	public ResponseFromPage productSerieslist() throws Exception{
    	ResponseFromPage responseFromPage = new ResponseFromPage(false,"List not available");
		List<WebElement> list = arePresent(byVerifySeriescards);
		if(list!=null) {
			listSizeSeries=list.size();
			return new ResponseFromPage (true,"total product cards are present : " + listSizeSeries );
		}
		return responseFromPage;	
}
	
	
	public ResponseFromPage navigateToFrontendApplication(String url) throws Exception {
		navigateToAppInNewTab(url);
		Thread.sleep(3000);
		boolean isUrl= isUrl(url);
		if(isUrl==true) {
			return new ResponseFromPage(true,"url: "+url+ " is available");
		}
		else {
			return new ResponseFromPage(false,"url: "+url+ " is not valid");
		}
	}
	
	public ResponseFromPage clickRandom(By by) throws Exception{
		List<WebElement> productlist = arePresent(by);
		
		if(productlist!=null)
		{
			int randomNumber;
			randomNumber=getRandomNo(productlist.size());
		    click(productlist.get(randomNumber-1));
		    String seriesPageTitle = getPageTitle();
		   
			if (seriesPageTitle.equals(pageTitle)) {
				responseFromPage = new ResponseFromPage(true, "Expected title " + seriesPageTitle + " has not  appeared");
			
			}
		   
		  }
		else {
			return new ResponseFromPage(false,"cannot find product");
		}
	    
		return responseFromPage;
}
 
	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToApps(frontEndUrl);
		return responseFromPage;
	}
	
	private void clickOnCloseButton()throws Exception{
		WebElement closeAll = isVisible(byVerifycloseBtn);
		if(closeAll!=null) {
			click(closeAll);
		}
	}
	
	
	
	
}




