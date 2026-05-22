package com.services;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.utils.Constants;
import com.utils.ResponseFromPage;

public class GenericPopUpService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	//Configuration common
	public String
	sitecorePageName = "Default page name",
	sitecoreEditorialComponent  = "Default component",
	sitecoreComponentDatasource = "Default data source",
	sitecoreGenericPopupComponent = "Default generic popup",
	sitecoreGenericPopupComponentDatasource = "Default generic popup data source";	
	public By
	byGenericPopupFrontEndHeroBanner = By.xpath("(//a[text()='Generic Pop Up'])[2]"),
	byGenericPopupFrontEnd = By.xpath("//a[text()='Generic Pop Up']"),
	byGenericPopupClose = By.xpath("//button[contains(@class,'modal-dialog__close-button')]"),
	byGenericPopupCloseNh = By.xpath("(//button[contains(@class,'modal-dialog__close-button')])[2]");
	//Local
	String frontEndUrl;
	// By locator
	By bySelectEditorial;
	By bySitecoreComponentName;
	By bySitecoreGenericPopupSelect;
	By bySitecoreGenericPopupName;

	public GenericPopUpService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

//----------------------------------------------------------------Back End---------------------------------------------------------------------------
	
	public void initializeLocalVariables()throws Exception{
		frontEndUrl = getFrontEndUrlPrefix()+sitecorePageName;
		bySelectEditorial = By.xpath("//span[text()='"+sitecoreEditorialComponent+"']");
		bySitecoreComponentName = By.xpath("//span[text()='" + sitecoreComponentDatasource + "']");
		bySitecoreGenericPopupSelect = By.xpath("//span[text()='"+sitecoreGenericPopupComponent+"']");
		bySitecoreGenericPopupName = By.xpath("//span[text()='"+sitecoreGenericPopupComponentDatasource+"']");
	}

	public ResponseFromPage insertComponentIntoPage() throws Exception {
		ResponseFromPage responseFromPage;
//		initializeLocalVariables();
		By byPage = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+sitecorePageName+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = recreatePage(sitecorePageName);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openInExperienceEditor("Generic Popup",byPage);
		if(!responseFromPage.isTrue()) return responseFromPage;
//		responseFromPage = LockAndEditInExperienceEditor("Generic Popup");
//		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = addEditorialComponent();
		return responseFromPage;	
	}

	private ResponseFromPage addEditorialComponent() throws Exception {
		ResponseFromPage responseFromPage;	
		responseFromPage = quickInsertBelowInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering(sitecoreEditorialComponent,bySelectEditorial);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent(sitecoreComponentDatasource,bySitecoreComponentName);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		return new ResponseFromPage(true,"Page is created : "+"<B>"+sitecorePageName+"</B>"+"<br/>"+"<B>"+
		sitecoreEditorialComponent+"</B>"+" component is added successfully on page");
	}

	public ResponseFromPage addComponentIntoGenericPopup() throws Exception {
		ResponseFromPage responseFromPage; 
		WebElement genericPopup;
		responseFromPage = LockAndEditInExperienceEditor("Generic popup");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		genericPopup = isVisible(Constants.BY_GENERICPOPUP);
		controlAndClick(genericPopup);
		responseFromPage = clickButton("generic popup placeholder",Constants.BY_GENERICPOPUP_PLACEHOLDER);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = clickButton("generic popup Add here",Constants.BY_GENERICPOPUP_ADD_HERE);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering("Blog News",bySitecoreGenericPopupSelect);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent(sitecoreGenericPopupComponentDatasource,bySitecoreGenericPopupName);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = saveAndApproveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true,"Inside component : "+"<B>"+sitecoreEditorialComponent+"</B>"+"<br/>"+"<B>"+
		sitecoreGenericPopupComponent+"</B>"+" is added successfully into generic popup");	
	}	
//----------------------------------------------------------------Front End---------------------------------------------------------------------------
	
	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(10000);
		return responseFromPage;
	}
	
	public ResponseFromPage verifyGenericPopup() throws Exception {
		ResponseFromPage responseFromPage;
		Thread.sleep(5000);
		if(sitecoreComponentDatasource.contains("HeroBanner")) {
			WebElement element=isClickable(byGenericPopupFrontEndHeroBanner);
			if(element!=null) {
				clickJs(element);
				Thread.sleep(5000);
			}
		}
		else {
			responseFromPage = clickButton("Generic popup",byGenericPopupFrontEnd);
//			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
		}
		if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			responseFromPage = clickButton("Generic popup close",byGenericPopupCloseNh);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		else {
			responseFromPage = clickButton("Generic popup close",byGenericPopupClose);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		switchToOriginalWindow();
//		responseFromPage=logOutSitecoreBackend();
		return new ResponseFromPage(true,"<B>"+sitecoreGenericPopupComponent+"</B>"+" component in generic pop is verified successfully");
	}
}
