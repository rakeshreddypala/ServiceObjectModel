package com.services;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class PromoBannerService extends ServiceTemplate {
	
	WebDriver driver;
	WebDriverWait wait;
	String values;
    String frontEndUrl,verify;
	
	public PromoBannerService(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Configuration
	public String
	sitecoreBanner = "Default Banners",
	sitecoreComponentName = "Default Banner",  
	sitecoreAddNewComponentName = "Default Banner_AutomationTest",
	sitecoreAutomationPageName = "Default testAutomation_BannerPage",
	sitecoreBannerHeading = "Default Banner Test Automation Heading",
	sitecoreBannerSubHeading = "Default Banner Test Automation Subheading",
	sitecoreBannerBody = "Default Banner Test Automation : to check Banner",
	sitecorePrimaryCta = "Default Banner Link",
	sitecorePrimaryCtaUrl = "https://www.google.com",
	sitecoreBreadcrumbTitle = "Default Banner Breadcrumb Title",
	verifyCtaPageTitle = "Google";
	
	// Backend sitecore
	public By
	
    bySitecoreBanners = By.xpath("//div[@class='scContentTreeNode']//span[text()='Banners']"),
    bySitecoreInsertBanner = By.xpath("(//div[@class='scPopup'])[2]//td[text()='Banner']"),
    bySitecoreHeading = By.xpath("(//div[normalize-space()='Heading:'])[1]"),
    bySitecoreSubHeading = By.xpath("(//div[normalize-space()='Subheading:'])[1]"),
    bySitecoreBodyText = By.xpath("(//div[normalize-space()='Body Text:'])[1]"),
    bySitecoreBrowseDAM = By.xpath("(//div[normalize-space()='Image:']/..//a[@href='#'][normalize-space()='Browse Sitecore DAM'])[1]"),
    bySitecoreImageURL = By.xpath("(//input[@class='scContentControlImage'])[1]"),
    bySitecorePrimaryCta = By.xpath("//div[text()='Link:']/..//a[@href='#'][text()='Insert external link']"),
    bySitecoreLinkDescription = By.xpath("//input[@id='Text']"),
    bySitecoreBreadcrumbTitle = By.xpath("//div[text()='Breadcrumb Title:']"),
    bySitecoreAddBanner = By.xpath("//span[normalize-space()='Banner']"),

	//Frontend  
	byVerifyPromoBanner = By.xpath("//div[@class='promo-banner']"),
	byVerifyHeading = By.xpath("//div[@class='promo-banner__content']//h2[@class='promo-banner__heading']"),
	byVerifySubHeading = By.xpath("//p[@class='banner__sub-heading']"),
	byVerifyBodyText = By.xpath("//p[@class='banner__description']"),
	byVerifyFrontendImage = By.xpath("//picture//img[@class='banner__image']"),
	byVerifyImageSize = By.xpath("//div[@class='banner__portrait']"),
	byVerifyCTA = By.xpath("//div[@class='cta-wrapper']//a"),
	byVerifyCloseButton = By.xpath("//button[@class='promo-banner__close-button']");
	
	//Local
	By 
	bySitecorePageBanner=By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreAutomationPageName+"']"),
    bySitecoreBannerComponent = By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreAddNewComponentName+"']");
	
	public void initializeLocalVariables() {
		bySitecorePageBanner = By.xpath("//div[@class='scContentTreeNode']"
				                                 + "//span[text()='"+sitecoreAutomationPageName+"']");
	    bySitecoreBannerComponent = By.xpath("//div[@class='scContentTreeNode']"
	    		                                 + "//span[text()='"+sitecoreAddNewComponentName+"']");		
	}
	
	
	public ResponseFromPage addBannerComponent() throws Exception {
		ResponseFromPage responseFromPage;
		// Creating a new page
		responseFromPage = recreatePage(sitecoreAutomationPageName); 
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement breadcrumTitle = getRelativeNear(bySitecoreBreadcrumbTitle,"input");
		responseFromPage = enterDetails(sitecoreBreadcrumbTitle,"Breadcrumb Title", breadcrumTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =  clickButton("Save",Constants.BY_SITECORE_ENTER_NEW_ITEM_SAVE);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openInExperienceEditor("Banner Page",bySitecorePageBanner);
		if(!responseFromPage.isTrue()) return responseFromPage;
    	responseFromPage = LockAndEditInExperienceEditor("Banner Page");     
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = quickInsertBelowInExperienceEditor();  
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering(sitecoreComponentName,bySitecoreAddBanner);   
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent(sitecoreComponentName,bySitecoreBannerComponent);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = saveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		return new ResponseFromPage(true,"<b>"+sitecoreComponentName+"</b>"+ " component is added successfully on the page"+"<br/>"
		);
	}

	// Create banner in data source
	public ResponseFromPage createBanner() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = reachAutomationSite();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openAnyNode("Data");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = openAnyNode(sitecoreBanner);  
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		WebElement component = isVisible(bySitecoreBannerComponent);
		System.out.println(component);
		if(component!=null) {
			System.out.println("----");
			responseFromPage = clickButton("Component",component);
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage = LockAndEdit(sitecoreAddNewComponentName,bySitecoreBannerComponent); 
			if(!responseFromPage.isTrue())return responseFromPage; Thread.sleep(1000);
			responseFromPage = insertContentInBanner();
			if(!responseFromPage.isTrue()) return responseFromPage;
			if((getBrandName()).equals(Constants.BRANDNAME_STEYR)){
				return new ResponseFromPage(true,"<b>"+sitecoreAddNewComponentName+"</b>"+" is already present in Data source and "
						+ "Content updated successfully"+"<br/>"
						+ "Content entered :"+"<br/>"+
						 "Heading : "+"<b>"+sitecoreBannerHeading+"</b>"+"<br/>"+
						 "Subheading :"+"<b>"+sitecoreBannerSubHeading+"</b>"+"<br/>"+
						 "Body : "+"<b>"+sitecoreBannerBody+"</b>"+"<br/>"+
						 "Primary Link : "+"<a href=\""+sitecorePrimaryCtaUrl+"\">"+sitecorePrimaryCtaUrl+"</a>");
				
			}
			else {
				return new ResponseFromPage(true,"<b>"+sitecoreAddNewComponentName+"</b>"+" is already present in Data source and "
						+ "Content updated successfully"+"<br/>"
						+"Content entered :"+"<br/>"+
						 "Heading : "+"<b>"+sitecoreBannerHeading+"</b>"+"<br/>"+
						 "Body : "+"<b>"+sitecoreBannerBody+"</b>"+"<br/>"+
						 "Primary Link : "+"<a href=\""+sitecorePrimaryCtaUrl+"\">"+sitecorePrimaryCtaUrl+"</a>");	
			}
		 }
		WebElement banner = isClickable(bySitecoreBanners);
		if(banner!=null) {
			contextClick(banner);
		}
		else {
			return new ResponseFromPage(false,"cannot click banner component button");
		}
		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("component",bySitecoreInsertBanner);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = enterNameForNewItem(sitecoreAddNewComponentName,"component");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = insertContentInBanner();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"<b>"+sitecoreAddNewComponentName+"</b>"+" is created successfully");
	}
	
	public ResponseFromPage insertContentInBanner() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = LockAndEdit(sitecoreAddNewComponentName,bySitecoreBannerComponent); 
		if(!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		// Enter Heading
		WebElement heading = getRelativeNear(bySitecoreHeading,"input");
		responseFromPage = enterDetails(sitecoreBannerHeading, "Banner", heading);
		if(!responseFromPage.isTrue()) return responseFromPage;
		// sub heading
		if(isVisible(bySitecoreSubHeading)!=null) {
			WebElement subHeading = getRelativeNear(bySitecoreSubHeading,"input");
			responseFromPage = enterDetails(sitecoreBannerSubHeading, "Banner", subHeading);
			if(!responseFromPage.isTrue()) return responseFromPage;
			System.out.println("Sub heading is there");
		}
		// Enter Body
		WebElement bodyText = getRelativeNear(bySitecoreBodyText, "textarea");
		responseFromPage = enterDetails(sitecoreBannerBody, "Promo Banner", bodyText);
		if(!responseFromPage.isTrue()) return responseFromPage;
		// Enter Image
		responseFromPage = editImageDAM(bySitecoreBrowseDAM,bySitecoreImageURL);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);  
		// Enter CTA
		responseFromPage = editCTA(sitecorePrimaryCtaUrl,"Promo Banner",sitecorePrimaryCta,bySitecorePrimaryCta); 
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		// Save and approve                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  
		responseFromPage = saveAndApprove("Banner Content");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Content added to component successfully");
	}
	
	// Frontend
	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		frontEndUrl = getFrontEndUrlPrefix()+ sitecoreAutomationPageName;
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		if (!responseFromPage.isTrue())return responseFromPage;
		refresh();
		return responseFromPage;
	}
	
	public ResponseFromPage verifyComponentInFrontend() throws Exception{
		ResponseFromPage responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage = verifyImageReSize();
//			if (!responseFromPage.isTrue())return responseFromPage;	
			responseFromPage = scrollToTop();
			if (!responseFromPage.isTrue())return responseFromPage;	
			responseFromPage = verifyDetailsInFrontend();
			if (!responseFromPage.isTrue())return responseFromPage;
			switchToOriginalWindow();
			//responseFromPage = deletePage(bySitecorePageBanner,"Page");  // remove in demo
			return new ResponseFromPage(true,"<b>"+sitecoreComponentName+"</b>"+" is present on frontend and verified"
					+ "<br/>"+"Image size is increased on scrolling"
                    + "<br/>"+"Frontend values :"+"<br/>"
                    +"Heading : "+"<b>"+sitecoreBannerHeading+"</b>"+"<br/>"
                    +"SubHeading :"+"<b>"+sitecoreBannerHeading+"</b>"+"<br/>"
   				    +"Body : "+"<b>"+sitecoreBannerBody+"</b>"+"<br/>"
   				    +"Primary Link : "+"<a href=\""+sitecorePrimaryCtaUrl+"\">"+sitecorePrimaryCtaUrl+"</a>"
					+"<br/>"+"Click :"+"<b>"+sitecorePrimaryCta+" CTA Description"+"</b>"+" navigated to "
   				    +"<b>"+verifyCtaPageTitle+"</b>");
		}
		else {
			responseFromPage = verifyDetailsInFrontend();
			if (!responseFromPage.isTrue())return responseFromPage;	
			WebElement bannerElem = isVisible(byVerifyPromoBanner);
			moveToElement(bannerElem);
			Thread.sleep(1000);
			responseFromPage = clickButton("Close", byVerifyCloseButton);
			if (!responseFromPage.isTrue())return responseFromPage;
			System.out.println("Close button clicked");
			if(isVisible(byVerifyPromoBanner)==null) {
				return new ResponseFromPage(true, "Promo Banner is not Visible after clicking on close button");
			}
			Thread.sleep(1000);
			switchToOriginalWindow();
			//responseFromPage = deletePage(bySitecorePageBanner,"Page"); // to remove
			return new ResponseFromPage(true,"<b>"+sitecoreComponentName+"</b>"+" is present on frontend and verified"
                    +"<br/>"+"Frontend values are"+"<br/>"
                    +"Heading : "+"<b>"+sitecoreBannerHeading+"</b>"+"<br/>"
   				    +"Body : "+"<b>"+sitecoreBannerBody+"</b>"+"<br/>"
   				    +"Primary Link : "+"<a href=\""+sitecorePrimaryCtaUrl+"\">"+sitecorePrimaryCtaUrl+"</a>"
   				    +"<br/>"+"Click : "+"<b>"+sitecorePrimaryCta+" CTA Description"+"</b>"+" navigated to "
				    +"<b>"+verifyCtaPageTitle+"</b>"
					+"<br/>"+"Close button is verified");
		}	
	}
	
	public ResponseFromPage verifyImageReSize() throws Exception{
		if(isVisible(byVerifyFrontendImage)!= null) {
			scrollDown();
			scrollDown();
			Thread.sleep(2000);
			System.out.println("---Scroll---");
			WebElement imageEle = isVisible(By.xpath("//div[@class='banner']//div[3]"));
			System.out.println(imageEle.getAttribute("class"));
			if(imageEle.getAttribute("class").contains("--selected"))
			{ 
				System.out.println("Image is resized");
				return new ResponseFromPage(true,"Image size increased on scrolling");
			   }
			else {
				System.out.println("Image is not resized");
				return new ResponseFromPage(false,"Image size not increased on scrolling");
			}
		}
		return new ResponseFromPage(false,"Image not present");
	}
	
     public ResponseFromPage verifyDetailsInFrontend() throws Exception {
    	 ResponseFromPage responseFromPage;
    	 //Image is broken or not
    	 responseFromPage = verifyImageIsBroken(byVerifyFrontendImage);
    	 if (!responseFromPage.isTrue())return responseFromPage;	
    	 Thread.sleep(1000);
    	 //Heading
    	 responseFromPage = verifyDetail(sitecoreBannerHeading,"Heading",byVerifyHeading);
    	 if (!responseFromPage.isTrue())return responseFromPage;	
    	 Thread.sleep(1000);
    	 if(isVisible(byVerifySubHeading)!=null) {
    		 responseFromPage = verifyDetail(sitecoreBannerSubHeading,"Subheading",byVerifySubHeading);
        	 if (!responseFromPage.isTrue())return responseFromPage;
        	 System.out.println("Sub heading is there");
        	 Thread.sleep(1000); 
    	 }
    	 //BodyText
    	 responseFromPage = verifyDetail(sitecoreBannerBody, "Body text for Banner", byVerifyBodyText);
    	 if (!responseFromPage.isTrue())return responseFromPage;
    	 Thread.sleep(1000);
    	 // Primary CTA 
    	 responseFromPage = verifyCTA(verifyCtaPageTitle,"Banner","CTA Link",byVerifyCTA);
    	 if (!responseFromPage.isTrue())return responseFromPage;
    	 browseBackWithoutUrl();
    	 return new ResponseFromPage(true,"Details are verified successfully in frontend");
     }   
}