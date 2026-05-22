package com.services;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.ResponseFromPage;

public class SocialMediaService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	//Configuration common
	public  String
	verifyTitle1 = "CASE Construction Equipment | Facebook",
	verifyTitle2 = "www.tiktok.com",
	verifyTitle3 = "Log in to X / X",
	verifyTitle4 = "(2493) CASE Construction Equipment - YouTube",
	verifyTitle5 = "CASE Construction Equipment | Facebook",
	verifyTitle6 = "www.tiktok.com",
	verifyTitle7 = "Log in to X / X",
	verifyTitle8 = "(2493) CASE Construction Equipment - YouTube";
	//Configuration common By
	public  By
	byVerifySocialMediaBar = By.xpath("//div[contains(@class,'social-media__links-wrapper')]"),
	byVerifySocialMediaIcon = By.xpath("//span[contains(@class,'social-media__social-icon')]");
	//Local
	List<String> verifyTitles;
	List<String> skipTitleVerification;
	String frontEndUrl = "https://qa.casece.com/en/trainingsite/";

	public SocialMediaService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public void initializeLocalVariables() throws Exception{
		verifyTitles = new ArrayList<String>(List.of(verifyTitle1, verifyTitle2, verifyTitle3, 
													 verifyTitle4,verifyTitle5, verifyTitle6, 
													 verifyTitle7, verifyTitle8));
		skipTitleVerification = new ArrayList<String>(List.of("spotify","someotherdummy"));
	}
	public ResponseFromPage navigateToFrontEnd()throws Exception {
		ResponseFromPage responseFromPage;
		frontEndUrl = getFrontEndUrlPrefix();
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		if(!responseFromPage.isTrue()) return responseFromPage;
		return responseFromPage;		
	}
	public ResponseFromPage findAndReachSocialMedia()throws Exception{
		int action;
		List<WebElement> socialMediaElement;
		action= 0;
		while(true) {
			socialMediaElement = areVisible(byVerifySocialMediaIcon,5);		
			if(socialMediaElement==null) {
				System.err.println("calling scroll down");
				scrollDown();
			}
			if(socialMediaElement!=null) {
				moveToElement(socialMediaElement.get(0));
				break;
			}
			if(action>3) {
			return new ResponseFromPage(false,"cannot see the social media bar");
			}		
			action++;
		}
		return new ResponseFromPage(true, "social media bar is  visible in the current page");
	}
	public ResponseFromPage verifyLinks()throws Exception{
//		ResponseFromPage responseFromPage;
		boolean isSkip;
		String message = "Links verified: ";
		String attribute="";
		List<WebElement> icons;
		String pageTitle = getPageTitle();
		boolean isSame=false;
		icons = areVisible(byVerifySocialMediaIcon);
		if(icons==null) {
			return new ResponseFromPage(false, "links are not visible");
		}
		int size = icons.size();
		for(int i=0;i<size;i++) {
			attribute = getAttribute(icons.get(i),"href");
			//System.out.println();
			isSkip = skipVerifyTitle(attribute);
			navigateToAppInNewTab(attribute);
//			responseFromPage = clickByJs("Media icon "+(i+1),icons.get(i));
//			if(!responseFromPage.isTrue()) return responseFromPage;
			switchToActiveWindow();
			if(isSkip) {
				isSame = pageTitle.equals(getPageTitle());
				if(isSame)
					return new ResponseFromPage(false,"social media link has some error in reaching the site "+attribute);
//				responseFromPage = verifyTitle(verifyTitles.get(i));
//				if(!responseFromPage.isTrue()) return responseFromPage;
			}
			closeCurrentWindow();
			switchToActiveWindow();
			message = message + "<br />" + wrapUrlAsLink(attribute) + "<br />" ;
			Thread.sleep(1000);
			icons = areVisible(byVerifySocialMediaIcon);
		}
		return new ResponseFromPage(true, message);
	}
	private boolean skipVerifyTitle(String attribute) {
		boolean isTrue = true;
		for(int i=0;i<skipTitleVerification.size();i++) {
			System.out.println(attribute);
			if(attribute.contains(skipTitleVerification.get(i))) {
				isTrue = false;
				break;
			}			
		}
		System.out.println(isTrue);
		return isTrue;
	}
}
