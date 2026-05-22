package com.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class SuperSeriesService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;	
	ResponseFromPage responseFromPage;
	List<WebElement> seriesCardElements;
	List<WebElement> compareSpecLinks;
	List<WebElement> viewOfferLinks;
	List<String> cardsNotDisplayed= new ArrayList<String>();
	int noOfSeriesCards;
	int randomNumber;
	
	//Configuration
	public String 
	superSeriesUrl="https://qa.caseih.com/en/automationsite/products/tractors/farmall-series",
	verifyCompareSpecsTitle=Constants.VERIFY_DEFAULT_PAGE_TITLE,
	verifyViewOffersTitle=Constants.VERIFY_DEFAULT_PAGE_TITLE;
	
	//Bylocators
	By bySeriesCards=By.xpath("//*[@class='product-card']");
	By byNavigationBar=By.xpath("//*[@class='nav-bar nav-bar__hero-banner']");
	By compareSpecsLink=By.xpath("//*[@class='cta cta-button cta-button--red product-card__button']");
	By viewOffersLink=By.xpath("//*[@href='/en/automationsite/en-us/unitedstates/tools-resources/special-offers']");
	
	//Local
	
	public SuperSeriesService(WebDriver driver)throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	public ResponseFromPage verifySeriesCardsinSuperSeriesPage() throws Exception
	{
		seriesCardElements=arePresent(bySeriesCards);
		noOfSeriesCards=seriesCardElements.size();


		for (WebElement element :seriesCardElements)
		{
			if ((element.isDisplayed()))
			{
				//System.out.println("series card"+element.getText() +"is displayed");		
			}
			else
			{
				cardsNotDisplayed.add(getText(element));
			}
		}
		if (cardsNotDisplayed.isEmpty()) 
		{
			return new ResponseFromPage(true,"series cards are displayed in super series page");
		}
		else {
			return new ResponseFromPage(false,cardsNotDisplayed.toString()+"---------> series cards are not displayed in page");
		}
	}

	public ResponseFromPage verifyCardRedirectionToDetailUponClick() throws Exception {
		seriesCardElements=arePresent(bySeriesCards);
		noOfSeriesCards=seriesCardElements.size();
		System.out.println("number of series cards available are---------------->"+noOfSeriesCards);
		//Generating any random number below number of card available
		randomNumber = new Random().nextInt(noOfSeriesCards);
		System.out.println("random no generated "+randomNumber);
		WebElement element=seriesCardElements.get(randomNumber);
		//scrolling down to card and clicking the series card
		JavascriptExecutor jsExecutor = (JavascriptExecutor)driver;
		jsExecutor.executeScript("arguments[0].scrollIntoView();", element);
		isElementClickable(element);
		//Navigating to series details page by clicking series card
		click(element);
		Thread.sleep(10000);
		WebElement navigationBarElement=isVisible(byNavigationBar);
		System.out.println("_______________________________________________________________________________________________");
		if(navigationBarElement.isDisplayed()) {
			return new 	ResponseFromPage(true,"Application succesfully redirected to below series details page upon clicking series card <br/> "+"<a href=\""+getUrl()+"\">"+getUrl()+"</a>");
		}
		else {
			return new 	ResponseFromPage(false,"Application not redirected to series details page upon clikcing series card  <br/> "+"<a href=\""+getUrl()+"\">"+getUrl()+"</a>");	
		}
	}


	public ResponseFromPage verifyCompareSpecsLinkclick() throws Exception {
		Thread.sleep(10000);
		compareSpecLinks=arePresent(compareSpecsLink);
		JavascriptExecutor jsExecutor = (JavascriptExecutor)driver;
		jsExecutor.executeScript("arguments[0].scrollIntoView();", compareSpecLinks.get(randomNumber));
		jsExecutor.executeScript("arguments[0].click();",compareSpecLinks.get(randomNumber));
		Thread.sleep(10000);
		System.out.println(getPageTitle());
		if((getPageTitle().equalsIgnoreCase(verifyCompareSpecsTitle))) {
			return new 	ResponseFromPage(true,"Application succesfully redirected to below Compare specifications page <br/>"+"<a href=\""+getUrl()+"\">"+getUrl()+"</a>");
			
		}
		else {
			return new 	ResponseFromPage(false,"Page Title expected is "+"<b>"+verifyCompareSpecsTitle+"</b>"+" but found "+"<b>"+getPageTitle()+"</b>");	
		}
	
	}
 
	public ResponseFromPage verifyViewOfferLinkclick() throws Exception {
		Thread.sleep(10000);
		viewOfferLinks=arePresent(viewOffersLink);
		JavascriptExecutor jsExecutor = (JavascriptExecutor)driver;
		jsExecutor.executeScript("arguments[0].scrollIntoView();", viewOfferLinks.get(randomNumber));
		jsExecutor.executeScript("arguments[0].click();", viewOfferLinks.get(randomNumber));
		Thread.sleep(10000);
		System.out.println(getPageTitle());
		if(getPageTitle().equalsIgnoreCase(verifyViewOffersTitle)) {
			return new 	ResponseFromPage(true,"Application succesfully redirected to below view offers page <br/> "+"<a href=\""+getUrl()+"\">"+getUrl()+"</a>");
			
		}
		else {
			return new 	ResponseFromPage(false,"Page Title expected is "+"<b>"+verifyViewOffersTitle+"</b>"+" but found "+"<b>"+getPageTitle()+"</b>");	
		}
	}
	
}
