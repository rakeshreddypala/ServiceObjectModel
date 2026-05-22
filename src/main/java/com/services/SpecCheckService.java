package com.services;



import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.utils.Constants;
import com.utils.ResponseFromPage;

public class SpecCheckService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	ResponseFromPage responseFromPage;
	
	
	
	//configuration
 	public String 
 	specCheck ,productName,productNameSecond,
 	specCheckPage,
 	sitecoreEmbedID="50245",
 	pageTitle="SpecCheck_TestAutomation |  CASE";
 	
	
	//byLocators
 	public By
 	byVerifyIframeControlProperties =By.xpath("//iframe[@id='scContentIframeId1']"),
 	byVerifyEditorialSelectSpecCheck =By.xpath("//span[normalize-space()='Spec Check']"),
 	byVerifyProduct=By.xpath("//a[text()='Front Loaders']"),
 	byVerifySpecCheck=By.xpath("//p[contains(text(),'Spec')]"),	  
 	byVerifyCompare=By.xpath("//a[@class='scl-button scl-button-compare']"),
 	byVerifySpecificationTable=By.xpath("//table"), 	
 	byVerifyEmbedId=By.xpath("//div[text()='Embed Id:']"),	
 	byVerifyDeleteItem=By.xpath("//td[normalize-space()='Delete']"),
 	byVerifyModel=By.xpath("//section[@class='specCheck__container']//li"),
 	byVerifyExcelButton=By.xpath("//a[text()='Export to Excel']"),
 	byVerifyPDFButton=By.xpath("//a[text()='Export to PDF']"),
 	byVerifyCompareSecond=By.xpath("//a[@class='scl-button scl-button-compare']"),
 	byVerifyModelNH=By.xpath("//a[text()='Balers']"),
 	byVerifyModelTwoNH=By.xpath("//a[text()='Small Square Balers']"),
 	byVerifyBackButton=By.xpath("//a[@class='scl-button scl-back-alt']"),
 	byVerifyDropdownList=By.xpath("//select[@id='attributeSelect']//option"),
 	byVerifyCompareSelection=By.xpath("//a[@class='scl-button scl-machine-selection']");
 	
 	//local
 		String 
 		verifyspecCheckText="Spec Check data missing",
 		verifyspecificationTable="SpecificationTable",
 	    frontEndValues,
 	    frontEndUrl;
 	
 	
 		public void initializeLocalVariables() throws Exception {
 			specCheckPage="specCheck_TestAutomation";
 			frontEndUrl=getFrontEndUrlPrefix()+specCheckPage;
 			specCheck ="Spec Check";
 			
 		}
	public SpecCheckService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
		   
	
	public ResponseFromPage insertSpecCheckIntoPage() throws Exception {
		ResponseFromPage responseFromPage;
		By byPage = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+specCheckPage+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = recreatePage(specCheckPage);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openInExperienceEditor("Spec Check page",byPage);
		if(!responseFromPage.isTrue()) return responseFromPage;
//		responseFromPage = LockAndEditInExperienceEditor("Spec Check");
//		if(!responseFromPage.isTrue()) return responseFromPage;
//		Thread.sleep(1000);
		responseFromPage = quickInsertBelowInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering(specCheck,byVerifyEditorialSelectSpecCheck);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		// save and approve
		responseFromPage = saveAndApproveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(7000);
		responseFromPage=isElementVisible(verifyspecCheckText, byVerifySpecCheck);
        if(!responseFromPage.isTrue()) return responseFromPage;		
		Thread.sleep(6000);
        switchToOriginalWindow();		   
		return new ResponseFromPage(true,verifyspecCheckText +" text is Verified "+"<br/>"+"<br/>"+
		 "Spec Check component is added on page successfully");		   	
	}
	
	
	
	public ResponseFromPage editSpecCheck()  throws Exception{
		boolean isSwitchFrame;
		By byPage = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+specCheckPage+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = LockAndEdit(specCheckPage,byPage);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		WebElement presentation=isVisible(By.xpath("//div[@class='scRibbonNavigatorButtonsGroupButtons']//a[text()='Presentation']"));
		if(presentation!=null) {
			Thread.sleep(500);
			click(presentation);
		}
// 	    responseFromPage = clickButton("Presentation", By.xpath("//div[@class='scRibbonNavigatorButtonsGroupButtons']//a[text()='Presentation']"));
//		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		responseFromPage = clickButton("Details", By.xpath("//span[text()='Details']"));
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"adding spec check failed: cannot switch to child iframe");
		Thread.sleep(3000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"adding spec check failed: cannot switch to child iframe");
		Thread.sleep(8000);
		responseFromPage = clickButton("Final Layout", By.xpath("//span[text()='Final Layout']"));
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		responseFromPage = clickButton("Spec Check", By.xpath("//div[text()='Spec Check']"));
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		returnToDefaultContent();
		Thread.sleep(3000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"adding spec check failed: cannot switch to child iframe");
		Thread.sleep(3000);
		isSwitchFrame=switchToFrameBy(byVerifyIframeControlProperties);
		if(!isSwitchFrame) return new ResponseFromPage(false,"adding spec check failed: cannot switch to child iframe");
		Thread.sleep(3000);
		WebElement embedId=getRelativeNear(byVerifyEmbedId,"input");
		if(embedId!=null) {
		responseFromPage=enterDetails(sitecoreEmbedID,"Embed ID",embedId);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);		}
		responseFromPage=clickButton("OK",By.xpath("//input[@value='OK']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		Thread.sleep(1000);	
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"saving spec check failed: cannot switch to child iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"saving spec check failed: cannot switch to child iframe");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("OK",By.xpath("//button[@id='OK']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"save and approval for the item  cannot switch to default content");
		Thread.sleep(1000);		
		responseFromPage = saveAndApprove("Spec Check");
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		return new ResponseFromPage(true,"Embed ID : " + sitecoreEmbedID + " added on page successfully");
	}
	
	
	
	public ResponseFromPage verifyElementsOnFrontEndCASEIH()throws Exception
	{   
		 responseFromPage=clickRandom(byVerifyModel);
		 if (!responseFromPage.isTrue())return responseFromPage;
	     Thread.sleep(10000);
	      
	     responseFromPage=clickRandom(byVerifyModel);
		 if (!responseFromPage.isTrue())return responseFromPage;
	     Thread.sleep(10000);
	      
	     responseFromPage=clickRandom(byVerifyModel);
		 if (!responseFromPage.isTrue())return responseFromPage;
	     Thread.sleep(10000);
		  
		 responseFromPage=clickRandom(byVerifyModel);
		 if (!responseFromPage.isTrue())return responseFromPage;
	     Thread.sleep(6000);
	  
		     scrollUp();
		    
		     Thread.sleep(2000);
	  	     responseFromPage=clickButton("Compare",byVerifyCompare);
	  	     if (!responseFromPage.isTrue())return responseFromPage;
	  	     Thread.sleep(2000);
	          
	  	     responseFromPage=isElementVisible("Specification Table", byVerifySpecificationTable);
	         if(!responseFromPage.isTrue()) return responseFromPage;
	         Thread.sleep(2000);
	           
	  	     responseFromPage=clickButton("Export To PDF",byVerifyPDFButton);
	  	     if (!responseFromPage.isTrue())return responseFromPage;
	  	     Thread.sleep(3000);
	  	      
	  	    responseFromPage=clickButton("Back ",byVerifyBackButton);
	  	    if (!responseFromPage.isTrue())return responseFromPage;
	  	    Thread.sleep(3000);
	  	    
	  	    responseFromPage=clickRandom(byVerifyDropdownList);
	  	    if (!responseFromPage.isTrue())return responseFromPage;
	  	    Thread.sleep(3000);
	  	    
	  	    switchToOriginalWindow();
	 		refresh();
	    
            return new ResponseFromPage(true,"Models are clicked for comparision"+"<br/>"+ "<br/>"+
        		"Compare Button is clicked" + "<br/>"+ "<br/>"+
         		"Export To PDF Button clicked and file Downloaded" + "<br/>"+ "<br/>"+
        		"Specification table is Present "+ "<br/>"+ "<br/>"+ "Back button clicked"+"<br/>"+ "<br/>"+
         		"Dropdown clicked and verified");
        		
 			
	}
	
	
	public ResponseFromPage verifyElementsOnFrontEndNH()throws Exception
	{   
	
		   responseFromPage=clickButton("click Model",byVerifyModelNH);
	       if (!responseFromPage.isTrue())return responseFromPage;
	       Thread.sleep(2000);  
		
	       responseFromPage=clickButton("click Model two",byVerifyModelTwoNH);
	       if (!responseFromPage.isTrue())return responseFromPage;
	       Thread.sleep(2000);  
			      
		    responseFromPage=clickButton("Compare Button",byVerifyCompare);
		    if (!responseFromPage.isTrue())return responseFromPage;
		    Thread.sleep(5000);
		    
		    responseFromPage=clickRandom(byVerifyModel);
			if (!responseFromPage.isTrue())return responseFromPage;
		    Thread.sleep(7000);	
	  
		    scrollUp();
		   
		    responseFromPage=clickButton("Compare second Button ",byVerifyCompareSecond);
		    if (!responseFromPage.isTrue())return responseFromPage;
		    Thread.sleep(5000);
		    
		    
	  	    responseFromPage=isElementVisible("Specification Table", byVerifySpecificationTable);
	        if(!responseFromPage.isTrue()) return responseFromPage;
	        Thread.sleep(2000);
	        
	        
	        responseFromPage=clickButton("Export To Excel",byVerifyExcelButton);
	  	    if (!responseFromPage.isTrue())return responseFromPage;
	  	    Thread.sleep(3000);
	        
	  	    responseFromPage=clickButton("Export To PDF",byVerifyPDFButton);
	  	    if (!responseFromPage.isTrue())return responseFromPage;
	  	    Thread.sleep(3000);
	  	    
	  	    responseFromPage=clickButton("Back ",byVerifyBackButton);
	  	    if (!responseFromPage.isTrue())return responseFromPage;
	  	    Thread.sleep(3000);
	  	    
	  	    responseFromPage=clickRandom(byVerifyDropdownList);
	  	    if (!responseFromPage.isTrue())return responseFromPage;
	  	    Thread.sleep(3000);
	        switchToOriginalWindow(); 
	 		refresh();
	 		
	 		return new ResponseFromPage(true,"Models are clicked for comparision " 
	 		    + "<br/>"+ "<br/>"+"Compare Button clicked" + "<br/>"+ "<br/>"
	 				+"Export To Excel Button clicked and file Downloaded" + "<br/>"+ "<br/>"+
	         		"Export To PDF Button clicked and file Downloaded" + "<br/>"+ "<br/>"+
	        		"Specification table is Present "+ "<br/>"+ "<br/>"+ "Back button clicked"+"<br/>"+ "<br/>"+
	         		"Dropdown clicked and verified");
	}
	
	 
	public ResponseFromPage verifySpecCheckOnFrontEnd() throws Exception {
		ResponseFromPage responseFromPage = new ResponseFromPage(false, "cannot open frontend.");
		switch (getBrandName()) {
		case (Constants.BRANDNAME_CASE_CE):	
		    responseFromPage = verifyElementsOnFrontEndCaceCE();
			if (!responseFromPage.isTrue())return responseFromPage;
			break;
		case (Constants.BRANDNAME_CASE_IH):
		    responseFromPage = verifyElementsOnFrontEndCASEIH();
			if (!responseFromPage.isTrue())return responseFromPage;
			break;
		case (Constants.BRANDNAME_NEW_HOLLAND):
		    responseFromPage = verifyElementsOnFrontEndNH();
			if (!responseFromPage.isTrue())return responseFromPage;
			break;
		case (Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION):
		    responseFromPage = verifyElementsOnFrontEndNHCE();
			if (!responseFromPage.isTrue())return responseFromPage;
			break;
		
		}
		return responseFromPage;
	}
	
	
	public ResponseFromPage verifyElementsOnFrontEndCaceCE()throws Exception
	{  
		  
		   responseFromPage=clickRandom(byVerifyModel);
	       if (!responseFromPage.isTrue())return responseFromPage;
	       Thread.sleep(5000); 	
          
	       responseFromPage=clickRandom(byVerifyModel);
	       if (!responseFromPage.isTrue())return responseFromPage;
	       Thread.sleep(5000); 
	           		    
		    scrollUp();
	  	    responseFromPage=clickButton("Compare",byVerifyCompare);
	  	    if (!responseFromPage.isTrue())return responseFromPage;
	  	    Thread.sleep(3000);
	          
	  	    responseFromPage=isElementVisible("Specification Table", byVerifySpecificationTable);
	        if(!responseFromPage.isTrue()) return responseFromPage;
	        Thread.sleep(2000);
	  	    
	        scrollUp();
	        responseFromPage=clickButton("Export To Excel",byVerifyExcelButton);
	  	    if (!responseFromPage.isTrue())return responseFromPage;
	  	    Thread.sleep(3000);
	        
	  	    responseFromPage=clickButton("Export To PDF",byVerifyPDFButton);
	  	    if (!responseFromPage.isTrue())return responseFromPage;
	  	    Thread.sleep(3000);
	  	    
	  	    
	  	    responseFromPage=clickButton("Back ",byVerifyBackButton);
	  	    if (!responseFromPage.isTrue())return responseFromPage;
	  	    Thread.sleep(3000);
	  	    
	  	    responseFromPage=clickRandom(byVerifyDropdownList);
	  	    if (!responseFromPage.isTrue())return responseFromPage;
	  	    Thread.sleep(3000);
	  	    
	  	    switchToOriginalWindow();
	 		refresh();
            return new ResponseFromPage(true,"Models are clicked for comparision " + "<br/>"+ "<br/>"+
     		"Compare Button is clicked" + "<br/>"+ "<br/>"+"Export To Excel Button clicked and file Downloaded" + "<br/>"+ "<br/>"+
     		"Export To PDF Button clicked and file Downloaded" + "<br/>"+ "<br/>"+
     		"Specification table is Present "+ "<br/>"+ "<br/>"+ "Back button clicked"+"<br/>"+ "<br/>"+
     		"Dropdown clicked and verified");
     		
	}
	
	public ResponseFromPage verifyElementsOnFrontEndNHCE()throws Exception
	{  
		 responseFromPage=clickButton("Compare",byVerifyCompareSelection);
  	     if (!responseFromPage.isTrue())return responseFromPage;
  	     Thread.sleep(2000);
		
  	     responseFromPage=clickRandom(byVerifyModel);
		 if (!responseFromPage.isTrue())return responseFromPage;
		 Thread.sleep(8000);

		 responseFromPage=clickRandom(byVerifyModel);
	     if (!responseFromPage.isTrue())return responseFromPage;
		 Thread.sleep(8000);	
		 
		 
		 scrollUp();
		 Thread.sleep(2000);	
		 scrollUp();
		 Thread.sleep(2000);	
  	     responseFromPage=clickButton("Compare",byVerifyCompare);
  	     if (!responseFromPage.isTrue())return responseFromPage;
  	     Thread.sleep(2000);
          
  	   
  	    Thread.sleep(2000);
  	    responseFromPage=isElementVisible("Specification Table", byVerifySpecificationTable);
        if(!responseFromPage.isTrue()) return responseFromPage;
        Thread.sleep(2000);
  	    
       
        responseFromPage=clickButton("Export To Excel",byVerifyExcelButton);
  	    if (!responseFromPage.isTrue())return responseFromPage;
  	    Thread.sleep(3000);
        
  	    responseFromPage=clickButton("Export To PDF",byVerifyPDFButton);
  	    if (!responseFromPage.isTrue())return responseFromPage;
  	    Thread.sleep(3000);
  	    
  	    responseFromPage=clickButton("Back ",byVerifyBackButton);
	    if (!responseFromPage.isTrue())return responseFromPage;
	    Thread.sleep(3000);
	    
	    responseFromPage=clickRandom(byVerifyDropdownList);
	    if (!responseFromPage.isTrue())return responseFromPage;
	    Thread.sleep(3000);
        
  	    switchToOriginalWindow(); 
		refresh();
        return new ResponseFromPage(true,"Models are selected for comparision" + "<br/>"+ "<br/>"+
 		"Compare Button is clicked" + "<br/>"+ "<br/>"+"Export To Excel Button clicked and file Downloaded" + "<br/>"+ "<br/>"+
 		"Export To PDF Button clicked and file Downloaded" + "<br/>"+ "<br/>"+
 		"specification table is Present "+ "<br/>"+ "<br/>"+ "Back button clicked"+"<br/>"+ "<br/>"+
 		"dropdown clicked and verified");

 			
	}
	
	
	public ResponseFromPage clickRandom(By by) throws Exception{
		List<WebElement> modellist = arePresent(by);
		if(modellist!=null)
		{
			int randomNumber;
			randomNumber=getRandomNo(modellist.size());
		    click(modellist.get(randomNumber-1));
		    
		  }
		else {
			return new ResponseFromPage(false,"cannot find product");
		}
	return	responseFromPage;
}
	
	
	
	
	public ResponseFromPage  deleteItem(String key,By by)throws Exception {
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		WebElement page = isClickable(by);
		if(page!=null) {
			contextClick(page);
		}
		else {
			return new ResponseFromPage(false,"cannot click button");
		}
		responseFromPage = clickButton("Delete",byVerifyDeleteItem);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"approval for the item "+"Keep in touch"+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"approval for the item "+"Keep in touch"+" failed: cannot switch to child iframe");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("OK",By.xpath("//button[@id='OK']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		return new ResponseFromPage(true,key+" : is deleted");
	}	

	
	public ResponseFromPage  verifyValues(String key,By by)throws Exception {
		WebElement element = isVisible(by);
		if(element!=null){
			frontEndValues=getText(element);
			if(frontEndValues.equals(key))
			{
			return new ResponseFromPage(true,key+" : " +frontEndValues+ " is same as backend");}
			else {
				return new ResponseFromPage(false,key+" : " +frontEndValues+ " is not same as backend");
			}
				
		}
		else {
			return new ResponseFromPage(false,key+" cannot be validated");
		}
	}
	
	
	public ResponseFromPage clickOnAddNewComponent(String key, By by) throws Exception {
		boolean isSwitch=false;
		isSwitch=switchToFrameBy(By.id("scWebEditRibbon"));
		System.out.println("Focus is on Parent iframe");
		Thread.sleep(2000);
		if(isSwitch==true){
			WebElement element = isVisible(by);
			if(element!=null) {
				click(element);
				Thread.sleep(2000);
				return new ResponseFromPage(true,key+" button is clicked");
			}
			else {
				return new ResponseFromPage(false,key+" button cannot be clicked");
			}
		}
		else {
			return new ResponseFromPage(false,"Unable to switch to iframe");
		}
	}
	
	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		return responseFromPage;
	}

}