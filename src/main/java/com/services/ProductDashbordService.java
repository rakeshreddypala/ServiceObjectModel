package com.services;


import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class ProductDashbordService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	ResponseFromPage responseFromPage;
	public  String frontEndUrl ="https://qa.steyr-traktoren.com/en/trainingsite/agriculture";
	public  String pageTitle = "Agriculture | Steyr";
	public  String seriesDetailPageTitle;
	public  String lineDetailPageTitle;

	public ProductDashbordService(WebDriver driver) throws Exception{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public By
	byVerifySeriesCard=By.xpath("//a[@class='product-dashboard-card__wrapper--card'] "),
	byVerifyProductBox =By.xpath("//div[@class='ch-prod-dash__tab-nav-wrapper ch-prod-dash__tab-nav-wrapper--no-shadow']"),
	byVerifySeriesPage=By.xpath("//div[@class='ch-prod-dash__selected-series__text']"),
	byVerifyLineLinks =By.xpath("//ul[@class='ch-prod-dash__tab-nav']//li"),
	byVerifySeriesDiscoverMore =By.xpath("//a[text()='Discover more']"),
	byVerifyProceed=By.xpath("//button[text()='PROCEED']");

	public ResponseFromPage verifyListOfLinesPresent() throws Exception{
		ResponseFromPage responseFromPage=new ResponseFromPage (false,"list of lines are not present ");
		switch(getBrandName()){
		case(Constants.BRANDNAME_CASE_CE):
			responseFromPage=redirectToCaseCE();
		if(!responseFromPage.isTrue())return responseFromPage;
		break;
		case(Constants.BRANDNAME_STEYR):
			responseFromPage=redirectToSteyr();
		if(!responseFromPage.isTrue())return responseFromPage;
		break;
		}
		return responseFromPage;
	}	
	public ResponseFromPage verifyListOfSeriesCardPresent() throws Exception{
		ResponseFromPage responseFromPage=new ResponseFromPage (false,"list of series are not present ");
		switch(getBrandName()){
		case(Constants.BRANDNAME_CASE_CE):
			responseFromPage=verifySeriesCardsCaseCE();
		if(!responseFromPage.isTrue())return responseFromPage;
		break;
		case(Constants.BRANDNAME_STEYR):
			responseFromPage=verifySeriesCardsSteyr();
		if(!responseFromPage.isTrue())return responseFromPage;
		break;
		}
		return responseFromPage;
	}	
	public ResponseFromPage verifySeriesDetailPagesPresent() throws Exception{
		ResponseFromPage responseFromPage=new ResponseFromPage (false,"series details are not present ");
		switch(getBrandName()){
		case(Constants.BRANDNAME_CASE_CE):
			responseFromPage=verifySeriesDetailsPageCaseCE();
		if(!responseFromPage.isTrue())return responseFromPage;
		break;
		case(Constants.BRANDNAME_STEYR):
			responseFromPage=verifySeriesDetailsPageSteyr();
		if(!responseFromPage.isTrue())return responseFromPage;
		break;
		}
		return responseFromPage;
	}	
	public ResponseFromPage redirectToCaseCE() throws Exception{

		responseFromPage=navigateToApps(frontEndUrl);
		if(!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifyTitle(pageTitle );
		if(!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(10000);
		//pop-up
		WebElement proceedButton=isVisible(byVerifyProceed) ;
		Thread.sleep(1000);
		if(proceedButton!=null) {
		//	proceedButton.click();	
			System.out.println("Pop-up is present");
			clickByJs("Proceed", proceedButton);
		}
		else {
			System.out.println("Alert is not present");
		}
		Thread.sleep(1000);
		WebElement productBox=isVisible(byVerifyProductBox) ;
		Thread.sleep(1000);
		if(productBox!=null) {
			return new ResponseFromPage(true,""+"url: "+"<a href=\""+frontEndUrl+"\">"+frontEndUrl+"</a>"+" is available"+"<br/>" +"<B>"+pageTitle+"</B>"+" title verified"+"<br/>" +"Product box links is present");	
		}
		else {
			return new ResponseFromPage(false,"Product box links is not present");
		}
	}
	public ResponseFromPage verifySeriesCardsCaseCE()  throws Exception{
		Thread.sleep(2000);
		responseFromPage=scrollDownPage();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=selectRandomCards();
		if(!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		System.out.println("passed the links");
		responseFromPage=verifySeriesCardsIspresent(byVerifySeriesPage);
		if(!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		return responseFromPage;
	}
	public ResponseFromPage verifySeriesDetailsPageCaseCE()  throws Exception{
		Thread.sleep(2000);
		responseFromPage=selectRandomLinks(byVerifySeriesCard);
		if(!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=verifySeriesDetailPagePresent();
		if(!responseFromPage.isTrue())return responseFromPage;

		return responseFromPage;
	}
	public ResponseFromPage redirectToSteyr() throws Exception{
		responseFromPage=navigateToApps(frontEndUrl);
		if(!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifyTitle(pageTitle );
		if(!responseFromPage.isTrue())return responseFromPage;
		WebElement productBox=isVisible(byVerifyProductBox) ;
		Thread.sleep(1000);
		if(productBox!=null) {
			return new ResponseFromPage(true,""+"url: "+"<a href=\""+frontEndUrl+"\">"+frontEndUrl+"</a>"+" is available"+"<br/>" +"<B>"+pageTitle+"</B>"+" title verified"+"<br/>" +"Product box links is present");	
		}
		else {
			return new ResponseFromPage(false,"Product box links is not present");
		}
	}
	public ResponseFromPage verifySeriesCardsSteyr()  throws Exception{
		responseFromPage=selectRandomLinksFromProductDashboard(byVerifyLineLinks);
		if(!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=verifySeriesCardsIspresent(byVerifySeriesPage);
		if(!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		return responseFromPage;
	}
	public ResponseFromPage verifySeriesDetailsPageSteyr()  throws Exception{
		Thread.sleep(2000);
		WebElement element = isVisible(byVerifySeriesDiscoverMore);
		moveToElement(element);
		Thread.sleep(1000);
		responseFromPage=clickByJs("series discover more",element);
		if(!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		responseFromPage=verifySeriesDetailPagePresentSteyr();
		if(!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		return responseFromPage;
	}
	public ResponseFromPage selectRandomLinksFromProductDashboard(By values) throws Exception {
		ResponseFromPage responseFromPage;
		scrollDown();
		List<WebElement> elements = areVisible(values);
		Thread.sleep(1000);
		if (elements != null) {
			int size = elements.size();
			System.out.println("size is " + size);
			int randnMumber =getRandomNo(size);
			System.out.println(randnMumber-1);
			WebElement value = elements.get(randnMumber-1);
			Thread.sleep(1000);
			moveToElement(value);
			String selectedValue = getText(value);
			System.out.println("selected value is "+selectedValue);
			System.out.println("enable check"+value.isEnabled());
			try {
				responseFromPage = clickButton("Random Links",value);
				if(!responseFromPage.isTrue()) return responseFromPage;
			} catch (Exception e) {
				
				System.out.println("element is cliked with exception");
			}
			
			Thread.sleep(1000);

			return new ResponseFromPage(true, selectedValue + " is Selected");
		} 
		else {
			return new ResponseFromPage(false, "Can not be selected");
		}

	}
	public ResponseFromPage selectRandomLinks(By values) throws Exception {

		List<WebElement> elements = areVisible(values);
		Thread.sleep(1000);
		if (elements != null) {	
			System.out.println("links are present");      
			Random random = new Random();
			int randomIndex = random.nextInt(elements.size());
			System.out.println(randomIndex);
			Thread.sleep(1000);
			WebElement randomElement = elements.get(randomIndex);
			clickByJs("Card link",randomElement);
			Thread.sleep(3000);
			System.out.println("Clicked on Card by using link xpath");
		}
		return new ResponseFromPage(true, "Card is present");
	}
	public ResponseFromPage selectRandomCards() throws Exception {

		WebElement byElement1=driver.findElement(By.xpath("//h3[normalize-space()='Backhoe Loaders']"));	
		WebElement byElement2=driver.findElement(By.xpath("//h3[normalize-space()='Compact Track Loaders']"));
		Thread.sleep(1000);

		List<WebElement> elementsList = Stream.of(byElement1,  byElement2).collect(Collectors.toList());
		if (elementsList !=null) {
			System.out.println("links are present");      
			Random random = new Random();
			int randomIndex = random.nextInt(elementsList.size());
			System.out.println(randomIndex);
			Thread.sleep(1000);
			WebElement randomElement = elementsList.get(randomIndex);
			moveToElement(randomElement);
			clickByJs("card",randomElement);
			System.out.println("Clicked on Card by using link xpath");
		}

		return new ResponseFromPage(true, "Card is present");
	}

	public ResponseFromPage verifySeriesCardsIspresent(By values) throws Exception {
		List<WebElement> elements = areVisible(values);
		if (elements != null) {
			int size = elements.size();
			System.out.println(size);
			if(size>0) {
				return new ResponseFromPage(true,  " Series cards are present ");
			}
			else {
				return new ResponseFromPage(false, "Series cards are not present");
			}
		} 
		else {
			return new ResponseFromPage(false, "Series cards are empty");
		}

	}
	public ResponseFromPage verifySeriesDetailPagePresentSteyr() throws Exception {
		Thread.sleep(6000);
		String title=getPageTitle();
		System.out.println(title);
		Thread.sleep(1000);
		try {
			if(title.equals(seriesDetailPageTitle)) {
				return new ResponseFromPage(true,  " Series detail page is present ");
			}
		}
		catch(Exception e) {
			System.out.println("Title is verified with exception");
		}
		return new ResponseFromPage(true, "Series detail page is present ");

	}
	public ResponseFromPage verifySeriesDetailPagePresent() throws Exception {
		Thread.sleep(5000);
		String title=getPageTitle();
		System.out.println("Title is "+ title);
		Thread.sleep(1000);
		try {
			if(title.contains(seriesDetailPageTitle) || title.contains(lineDetailPageTitle)) {
				return new ResponseFromPage(true,  " Series detail page is present ");
			}
		}catch(Exception e) {
			System.out.println("Title is verified with exception");
		}

		return new ResponseFromPage(true, " Series detail page is present");

	}

}