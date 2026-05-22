package com.services;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class NavigationBarService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	ResponseFromPage responseFromPage;
	

	//config
	public  String frontEndUrl ="https://qa103.casece.com/en/trainingsite/products/",		
	pageTitle = "Products Line | CASE",
	navigationType="type1";
	
	
	//byLocators
	By byVerifyExploreEquipment=By.xpath("//a[@class='dashboard-card']"),
	byVerifyDropDownClick=By.xpath("(//span[@class='navigation-bar-container__dropdown-data'])[2]"),
	byVerifyDropDown=By.xpath("//ul[@class='navigation-bar-container__dropdown-list']//li"),
	byVerifyDropdownText=By.xpath("//div[@class='product-hero-section-text']"),
	byVerifycloseBtn=By.xpath("//button[text()='REJECT ALL']"),
	byNavigationTab1=By.xpath("((//ul[@class='navigation-bar-container__tabs'])[2]//li)[1]"),
    byNavigationTab2=By.xpath("//div[text()='Models']"),
    byNavigationTab3=By.xpath("(//div[text()='Features'])[1]"),
    byNavigationTab4=By.xpath("(//div[text()='Special Offers'])[1]"),
    byNavigationTab5=By.xpath("(//ul[@class='navigation-bar__tabs'])[2]//li[5]"),
    byVerifyTab1Text=By.xpath("//div[@class='product-hero-section-text']"),
	byVerifyTab2Text=By.xpath("(//h2[@class='heading__title'])[1]"),
	byVerifyTab3Text=By.xpath("//p[@class='product-feature__title']"),
	byVerifyTab4Text=By.xpath("(//h2[@class='heading__title'])[3]"),
	byVerifyTab5Text=By.xpath("//h2[@class='heading__title']");
	
	
	
	
	//local
	public  String	productName,  selectedElement,tab1Text,tab1SectionText,tab2SectionText,tab3SectionText,
	        tab4SectionText,tab5SectionText,tab2Text,tab3Text,tab4Text,tab5Text;
	
	public NavigationBarService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	public ResponseFromPage verifyDropdownInNavigationBar() throws Exception{
		clickOnCloseButton();
		Thread.sleep(3000);
		responseFromPage=verifyTitle(pageTitle);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(5000);
		scrollDown();
		responseFromPage=clickByJs("click dropdown" ,byVerifyDropDownClick);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);
			
		
		responseFromPage=clickNavigationbarDropDown(byVerifyDropDown);
	    if (!responseFromPage.isTrue())return responseFromPage;
        Thread.sleep(15000);
        
        WebElement element=isVisible(byVerifyDropDownClick);
        String selectedElement=element.getText();
        Thread.sleep(5000);
        
        responseFromPage=verifyDropdownText();
	    if (!responseFromPage.isTrue())return responseFromPage;
        Thread.sleep(9000);
        
		 return new ResponseFromPage(true, 
		  "title : "+"<B>"+ pageTitle +"</B>"+ "  is verified  " +"<br/>"+"<br/>"+
		  "selected and verified element from dropdown :  "+"<B>"+  selectedElement +"</B>");
	        		
	}
	
    public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToApps(frontEndUrl);
		return responseFromPage;
	}
   
    public ResponseFromPage  verifyTabsPresentOnNavigationBar()throws Exception{
    	ResponseFromPage responseFromPage = new ResponseFromPage(false, "cannot open ");
		switch (getBrandName()) {
		case (Constants.BRANDNAME_CASE_CE):
			responseFromPage = verifyTabsType1NavigationBar();
			if (!responseFromPage.isTrue())	return responseFromPage;
			break;
		case (Constants.BRANDNAME_CASE_IH):
			responseFromPage = verifyTabsTypeNavigationBarCashIH();
			if (!responseFromPage.isTrue())	return responseFromPage;
			break;
		case (Constants.BRANDNAME_NEW_HOLLAND):
			responseFromPage = verifyTabsType1NavigationBar();
			if (!responseFromPage.isTrue())	return responseFromPage;
			break;
		case (Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION):
			responseFromPage = verifyTabsType1NavigationBar();
			if (!responseFromPage.isTrue())	return responseFromPage;
			break;
		case (Constants.BRANDNAME_STEYR):
			responseFromPage = verifyTabsType1NavigationBar();
			if (!responseFromPage.isTrue())	return responseFromPage;
			break;
		}
		return responseFromPage;
    }
    
    
    public ResponseFromPage verifyTabsTypeNavigationBarCashIH() throws Exception{
    	
    
    	   responseFromPage=clickTab1Button(byNavigationTab1,byVerifyTab1Text);
 		   if (!responseFromPage.isTrue())	return responseFromPage;
 		   Thread.sleep(5000);
 		
 		   responseFromPage=clickTab2Button(byNavigationTab2,byVerifyTab2Text);
 		   if (!responseFromPage.isTrue())	return responseFromPage;
 		   Thread.sleep(5000);
 		
 		 
 		   responseFromPage=clickTab3Button(byNavigationTab3,byVerifyTab3Text);
 		   if (!responseFromPage.isTrue())	return responseFromPage;
 		   Thread.sleep(5000);
 		
		    responseFromPage=clickTab4Button(byNavigationTab4,byVerifyTab4Text);
			if (!responseFromPage.isTrue())	return responseFromPage;
			Thread.sleep(5000);
			
		     responseFromPage=clickTab5Button(byNavigationTab5,byVerifyTab5Text);
		     if (!responseFromPage.isTrue())	return responseFromPage;
		     Thread.sleep(5000);	
		
		
    	
    			return new ResponseFromPage(true, 
    					 " clicked tab and successfully navigated to section : " +"<B>"+ tab1Text +"</B>"+"<br/>"+"<br>"+
    							 	" clicked tab and successfully navigated to section : "+"<B>" +tab2Text +"</B>"+"<br/>"+"<br>"+
    							 	" clicked tab and successfully navigated to section : " + "<B>" +tab3Text +"</B>" +"<br/>"+"<br>"+
    							 	" clicked tab and successfully navigated to section: " +"<B>" + tab4Text +"</B>" +"<br/>"+"<br>"+
    							 	" clicked tab and successfully navigated to section: " + "<B>" +tab5Text+"</B>");
    }
    
    
    
    public ResponseFromPage verifyTabsType1NavigationBar() throws Exception{
    	
 	       responseFromPage=clickTab1Button(byNavigationTab1,byVerifyTab1Text);
		   if (!responseFromPage.isTrue())	return responseFromPage;
		   Thread.sleep(5000);
		
		   responseFromPage=clickTab2Button(byNavigationTab2,byVerifyTab2Text);
		   if (!responseFromPage.isTrue())	return responseFromPage;
		   Thread.sleep(10000);
		
		   responseFromPage=clickTab3Button(byNavigationTab3,byVerifyTab3Text);
		   if (!responseFromPage.isTrue())	return responseFromPage;
		   Thread.sleep(10000);

		    responseFromPage=clickTab4Button(byNavigationTab4,byVerifyTab4Text);
			if (!responseFromPage.isTrue())	return responseFromPage;
			Thread.sleep(10000);
			return new ResponseFromPage(true, 
					 " clicked tab and successfully navigated to section : " +"<B>"+ tab1Text +"</B>"+"<br/>"+"<br>"+
							 	" clicked tab and successfully navigated to section : "+"<B>" +tab2Text +"</B>"+"<br/>"+"<br>"+
							 	" clicked tab and successfully navigated to section : " + "<B>" +tab3Text +"</B>" +"<br/>"+"<br>"+
							 	" clicked tab and successfully navigated to section: " +"<B>" + tab4Text +"</B>" );
 }
 
   
    public ResponseFromPage clickTab1Button(By by,By byText) throws Exception {
		WebElement element = isClickable(by);
		WebElement elementText = isVisible(byText);
		if(element!=null){
			responseFromPage=clickByJs("tab1",element);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(9000);
			tab1Text=element.getText();
			Thread.sleep(9000);
			if(elementText!=null)
			{
				tab1SectionText=elementText.getText();
				Thread.sleep(4000);
			}			
			return new ResponseFromPage(true,"after clicking on tabs text is : " + tab1Text );
		}
		else {
			return new ResponseFromPage(false," button cannot be clicked");
		}			
	}
    
    public ResponseFromPage clickTab2Button(By by,By byText) throws Exception {
		WebElement element = isClickable(by);
		
		WebElement elementText = isVisible(byText);
		if(element!=null){
			responseFromPage=clickByJs("tab2",element);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(9000);
			tab2Text=element.getText();
			System.out.println(element);
			Thread.sleep(9000);
			if(elementText!=null)
			  {
				tab2SectionText=elementText.getText();
				if(tab2SectionText.contains(tab2Text))
					return new ResponseFromPage(true,by + " is clicked and navigation is done. " + tab2Text );
				Thread.sleep(4000);
			  }	
		}		
		else {
			return new ResponseFromPage(false," button cannot be clicked");
		}	
		return responseFromPage;
	}
    public ResponseFromPage clickTab3Button(By by,By byText) throws Exception {
    	WebElement element = isClickable(by);
		
		WebElement elementText = isVisible(byText);
		if(element!=null){
			responseFromPage=clickByJs("tab3",element);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(9000);
			tab3Text=element.getText();
			System.out.println(element);
			Thread.sleep(9000);
			if(elementText!=null)
			  {
				tab3SectionText=elementText.getText();
				if(tab3SectionText.contains(tab3Text))
					return new ResponseFromPage(true,by + " is clicked and navigation is done. " +tab3Text );
				Thread.sleep(4000);
			  }	
		}		
		else {
			return new ResponseFromPage(false," button cannot be clicked");
		}	
		return responseFromPage;	
	}
    

    public ResponseFromPage clickTab4Button(By by,By byText) throws Exception {
    	WebElement element = isClickable(by);
		
		WebElement elementText = isVisible(byText);
		if(element!=null){
			responseFromPage=clickByJs("tab4",element);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(9000);
			tab4Text=element.getText();
			System.out.println(element);
			Thread.sleep(9000);
			if(elementText!=null)
			  {
				tab4SectionText=elementText.getText();
				if(tab4SectionText.contains(tab4Text))
					return new ResponseFromPage(true,by + " is clicked and navigation is done. " + tab4Text);
				Thread.sleep(4000);
			  }	
		}		
		else {
			return new ResponseFromPage(false," button cannot be clicked");
		}	
		return responseFromPage;	
	}
    
    public ResponseFromPage verifyDropdownText() throws Exception{
    	ResponseFromPage responseFromPage = new ResponseFromPage(false,"List not available");
		WebElement element = isPresent(byVerifyDropdownText);
		if(element!=null) {
		    String series=element.getText();
			if(series.equals(selectedElement))
			{
				return new ResponseFromPage (true,"series cards present : ");
			}
			else {
				return new ResponseFromPage (true,"series cards  not present : ");
			}
						
		}
		return responseFromPage;	
}
    
    public ResponseFromPage clickTab5Button(By by,By byText) throws Exception {
    	WebElement element = isClickable(by);
		
		WebElement elementText = isVisible(byText);
		if(element!=null){
			responseFromPage=clickByJs("tab5",element);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(9000);
			tab5Text=element.getText();
			System.out.println(element);
			Thread.sleep(9000);
			if(elementText!=null)
			  {
				tab5SectionText=elementText.getText();
				if(tab5SectionText.contains(tab5Text))
					return new ResponseFromPage(true,by + " is clicked and navigation is done. " + tab5Text);
				Thread.sleep(4000);
			  }	
		}		
		else {
			return new ResponseFromPage(false," button cannot be clicked");
		}	
		return responseFromPage;	
	}
    
    private void clickOnCloseButton()throws Exception{
		WebElement rejectAll = isVisible(byVerifycloseBtn);
		if(rejectAll!=null) {
			click(rejectAll);
		}
	}
	
    public ResponseFromPage clickNavigationbarDropDown(By by) throws Exception{
		List<WebElement> productlist = arePresent(by);
		if(productlist!=null)
		{
			  Thread.sleep(3000);
			  responseFromPage= clickByJs("",productlist.get(1));  
			  if(!responseFromPage.isTrue()) return responseFromPage;
		      Thread.sleep(9000);
		      
		  }
		else {
			return new ResponseFromPage(false,"cannot find product");
		}
		return responseFromPage;
}
 	
}
