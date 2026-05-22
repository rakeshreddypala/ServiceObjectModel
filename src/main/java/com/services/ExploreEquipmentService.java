package com.services;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;


import com.utils.ResponseFromPage;

public class ExploreEquipmentService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	ResponseFromPage responseFromPage;
	int listSize;

	//config
	public  String frontEndUrl ="https://qa103.casece.com/en/trainingsite/products/",
	pageTitle = "Products Line | CASE";
	
	
	//byLocators
	By byVerifyExploreEquipment=By.xpath("//a[@class='dashboard-card']");
	
	
	public ExploreEquipmentService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	public ResponseFromPage exploreEquipment() throws Exception{
		
		responseFromPage=verifyTitle(pageTitle);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(5000);
		
		responseFromPage = productlist();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		
		responseFromPage=clickRandom(byVerifyExploreEquipment);
	    if (!responseFromPage.isTrue())return responseFromPage;
        Thread.sleep(8000);
        
        
		 return new ResponseFromPage(true, 
			 "title : "+"<B>"+ pageTitle +"</B>"+ "  is verified  " +"<br/>"+"<br/>"+
		 	 "total product cards are present : "+"<B>"+ listSize +"</B>" +"<br/>"+"<br/>" +
		     "series listing page visited and verified");
	        		
	}
	
    public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToApps(frontEndUrl);
		return responseFromPage;
	}
   
	public ResponseFromPage productlist() throws Exception{
    	ResponseFromPage responseFromPage = new ResponseFromPage(false,"List not available");
		List<WebElement> list = arePresent(byVerifyExploreEquipment);
		if(list!=null) {
			listSize=list.size();
			return new ResponseFromPage (true,"total product cards are present : " +listSize );
		}
		return responseFromPage;	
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
				responseFromPage = new ResponseFromPage(true, "Expected title " + seriesPageTitle + " has   appeared");
			}
		   
		  }
		else {
			return new ResponseFromPage(false,"cannot find product");
		}
	    
		return responseFromPage;
}
 	
}
