package com.services;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.utils.Constants;
import com.utils.ResponseFromPage;

public class LoginService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	String pageTitle ;
	String userEmail;
	String userName;
	String userNameOriginalWindow;

	public LoginService(WebDriver driver) throws Exception{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	//config
	public String 
	emailAddress=Constants.SITECORE_DEFAULT_LOGIN_EMAIL_ID_,
	password=Constants.SITECORE_DEFAULT_LOGIN_PASSWORD_,
	loginPageUrl=Constants.SITECORE_DEFAULT_LOGIN_PAGE_URL;
	//common 
	public By
	byLoginButton=By.xpath("(//span[@class='navigation__menu-item__trigger__content navigation__menu-item__trigger__content--with-icon'])[3]"),
//	byProceedButton=By.xpath("(//button[contains(text(),'Proceed')])[1]"),
	byUserName=By.xpath("//input[@id='userNameInput']"),
	byPassword=By.xpath("//input[@id='passwordInput']"),
	bySubmitButton=By.xpath("//span[@id='submitButton']"),
	byAcountIcon=By.xpath("//span[@class='account-circle header-desktop']"),
	byUserEmailId=By.xpath("//div[@class='email']"),
	byAccountUserName=By.xpath("//div[@class='name']"),
	byAccountIconOriginalWindow=By.xpath("//span[@class='navigation__menu-item__trigger__content navigation__menu-item__trigger__content--with-circle']"),
	byUserNameOriginalWindow=By.xpath("//p[@class='user-details__name']"),
	byLogin=By.xpath("//div[@class='img-box']//a[@class='button login-button'][normalize-space()='Login']");
	
	// cookies popup
//	By byAcceptAllCookiesOffline=By.xpath("(//button[text()='Accept All'])[1]");
//	By byAcceptAllCookiesDevops=By.xpath("(//button[text()='ACCEPT ALL'])[1]");
	// with id
	By byAcceptAllCookiesOffline=By.xpath("//button[@id='onetrust-accept-btn-handler']");
	By byAcceptAllCookiesDevops=By.xpath("//button[@id='onetrust-accept-btn-handler']");
	
	//button[@id='onetrust-accept-btn-handler']

	public String getUrl(String brandName) {
		String url=null;
		switch (brandName) {
		case Constants.BRANDNAME_NEW_HOLLAND : url=loginPageUrl;	
		break;
		case Constants.BRANDNAME_CASE_IH : url=loginPageUrl;	
		break;
		}
		return url;		
	}

	public String getTitleOfPage() {
		String pageTitle=getPageTitle();
		return pageTitle;	
	}
	
	public ResponseFromPage verifyApplicableBrands(String brandName) throws Exception{
		if(getBrandName().equals(Constants.BRANDNAME_CASE_IH)||getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			return new ResponseFromPage(true,"For brand "+getBrandName()+" ,Login component is applicable");
		}
		else {
			return new ResponseFromPage(false,"For brand "+getBrandName()+" ,Login component is not applicable");	
		}		
	}

	public ResponseFromPage verifyPageTitleInNewTab() throws Exception {
		switchToActiveWindow();
		System.out.println("*******Focus is on active window*******");
		Thread.sleep(2000);
		if(Constants.MODE_OF_EXECUTION.equals("offline")) {
			handleCookiePopup(byAcceptAllCookiesOffline);
		}
		else {
			handleCookiePopup(byAcceptAllCookiesDevops);
		}
		
		return new ResponseFromPage(true,"navigated to login page ");	
	}

	private void handleCookiePopup(By by) throws Exception {
		WebElement element=isClickable(by);
		if(element!=null) {
			String elementName=element.getText().toString();
			Thread.sleep(1000);
			click(element);
			Thread.sleep(1000);
			System.out.println(elementName+" is clicked");
		}
		else {
			System.out.println("Element is not present");
		}
	}

	public ResponseFromPage navigateToLogin() throws Exception{
		if(Constants.MODE_OF_EXECUTION.equals("offline")) {
			handleCookiePopup(byAcceptAllCookiesOffline);
		}
		else {
			handleCookiePopup(byAcceptAllCookiesDevops);
		}
		ResponseFromPage responseFromPage;
		responseFromPage =  clickButton("Login",byLoginButton);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=verifyPageTitleInNewTab();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"For brand "+getBrandName()+" ,Page title is verified in login window");		
	}

	public ResponseFromPage loginWithCredentials() throws Exception{
		ResponseFromPage responseFromPage;
		refresh();
		Thread.sleep(2000);
		System.out.println(getPageTitle());
		responseFromPage =  clickButton("Login",byLogin);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=verifyTitle(getTitleOfPage());	
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=enterDetails(emailAddress,"Email Id", byUserName);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=enterDetails(password,"Password", byPassword);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =  clickButton("Login button",bySubmitButton);
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"For brand "+getBrandName()+" , Login is successful with valid credentials");		

	}

	public ResponseFromPage verifyLogin() throws Exception{
		ResponseFromPage responseFromPage;
		if(Constants.MODE_OF_EXECUTION.equals("offline")) {
			handleCookiePopup(byAcceptAllCookiesOffline);
		}
		else {
			handleCookiePopup(byAcceptAllCookiesDevops);
		}
		pageTitle = getTitleOfPage();
		responseFromPage=verifyTitle(pageTitle);	
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement acountIcon=isClickable(byAcountIcon);
		Thread.sleep(2000);
		if(acountIcon!=null) {
			responseFromPage =  clickButton("Acount Icon",byAcountIcon);
		}
		WebElement emailId=isVisible(byUserEmailId);
		if(emailId!=null) {
			userEmail=emailId.getText();
			System.out.println(userEmail);
		}
		WebElement accountUser=isVisible(byAccountUserName);
		if(accountUser!=null && userEmail.equals(emailAddress)) {
			userName=accountUser.getText();
			System.out.println(userName);
		}
		switchToOriginalWindow();
		System.out.println("*******Focus is on original window*******");
		Thread.sleep(2000);
		WebElement accountUserIcon=isVisible(byAccountIconOriginalWindow);
		if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			moveToElement(accountUserIcon);
			Thread.sleep(4000);
		}
		else {
			responseFromPage =  clickButton("Acount Icon",byAccountIconOriginalWindow);
			Thread.sleep(4000);
		}
		WebElement userIconName=isVisible(byUserNameOriginalWindow);
		if(userIconName!=null) {
			userNameOriginalWindow=userIconName.getText();
			System.out.println(userNameOriginalWindow);
		}	
		return new ResponseFromPage(true,"For brand "+getBrandName()+"<br />"
				+"Page title is verified : "+"<B>"+pageTitle+"</B>"+"<br />"
				+"User name is verified on original window : "+"<B>"+userNameOriginalWindow+"</B>");
	}


	

}
