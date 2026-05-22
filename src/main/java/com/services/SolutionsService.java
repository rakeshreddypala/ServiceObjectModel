package com.services;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.ResponseFromPage;

public class SolutionsService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	//Configuration common
	public  String
	verifySolutionsURL = "https://qa103.casece.com/en-gb/europe/products/excavators/e-series-crawler-excavators";
	//Configuration common By
	public  By
	byVerifySolutions = By.xpath("//div[@class='solutions']"),
	byVerifySolutionsHeading = By.xpath("//div[@class='solutions']//h3"),
	byVerifySolutionsCTALinks = By.xpath("//div[@class='solutions']//a[@class='button s-black ']");

	//Local



	public SolutionsService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void initializeLocalVariables()throws Exception{

	}
	public ResponseFromPage navigateToFrontEnd()throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToAppsInNewTab(verifySolutionsURL);
		if(!responseFromPage.isTrue()) return responseFromPage;
		return responseFromPage;		
	}
	public ResponseFromPage verifySolutionsSection() throws Exception{
		ResponseFromPage responseFromPage;
		WebElement element;
		element = scrollAndFindElementsIsVisible(byVerifySolutions);
		if(element!=null) {
			element = isVisible(byVerifySolutions);
			moveToElement(element);
			responseFromPage = new ResponseFromPage(true, "<B> Solutions section is Visible </B>");
		}
		else {
			responseFromPage = new ResponseFromPage(false, "<B> Solutions section is not Visible </B>");
		}
		return responseFromPage;
	}
	public ResponseFromPage verifySolutionsCards() throws Exception{
		List<WebElement> elements;
		String message;
		boolean isPass;
		elements = areVisible(byVerifySolutionsHeading);
		if(elements!=null&&elements.size()>0) {
			message = "no of cards present in solutions section are: "+Integer.toString(elements.size());
			isPass = true;
			int size = elements.size();
			for(int i=0;i<size;i++) {
				message = message +"<br />"+ "<B> "+getText(elements.get(i))+" </B>"+"<br />";
				Thread.sleep(1000);
				elements = areVisible(byVerifySolutionsHeading);
			}
			
		}
		else {
			isPass = false;
			message = "there are no cards visible in the solutions section";
		}
		return new ResponseFromPage(isPass, message);
	}
	public ResponseFromPage verifSolutionsyLinks()throws Exception{
//		ResponseFromPage responseFromPage;
		String message = "Links verified: ";
		String attribute="";
		List<String> attributes;
		List<WebElement> icons;
		String pageTitle = getPageTitle();
		boolean isSame=false;
		icons = areVisible(byVerifySolutionsCTALinks);
		if(icons==null) {
			return new ResponseFromPage(false, "links are not visible");
		}
		int size = icons.size();
		attributes = new ArrayList<String>();
		for(int i=0;i<size;i++) {
			attributes.add(getAttribute(icons.get(i),"href"));
			Thread.sleep(1000);
			icons = areVisible(byVerifySolutionsCTALinks);
			}
		for(int i=0;i<size;i++) {
			attribute = attributes.get(i);
			navigateToApp(attribute);
//			if(!responseFromPage.isTrue()) return responseFromPage;	
				isSame = pageTitle.equals(getPageTitle());
				if(isSame)
					return new ResponseFromPage(false,"solutions link has some error in reaching the site "+attribute);
				browseBack();	
			message = message + "<br />" + wrapUrlAsLink(attribute) + "<br />" ;
		}
		return new ResponseFromPage(true, message);
	}
}
