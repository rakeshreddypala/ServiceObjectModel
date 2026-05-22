package com.services;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class ProductFilterService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	ResponseFromPage responseFromPage;
	int listSize,listSizeSeries;
	String productName, listText ,bredCrumbTextDropDown, tTextDropDown;
	public String series;
	public String optionList;
	//config
	public  String frontEndUrl ="https://qa103.caseih.com/en/automationsite/products/",
			pageTitle = "All Products - Farming Equipment | Case IH";


	//byLocators
	public By byVerifyLineListing=By.xpath("//a[@class='product-line-listing__line-item']"),
			byVerifyProductsButton=By.xpath("(//li[@class='product-card-filters__block null'])[1]"),
			byVerifySeriescards=By.xpath("//a[@class='product-card']"),
			byVerifySeriesButton=By.xpath("(//li[@class='product-card-filters__block null'])[2]"),
			byVerifyProductsDropDown=By.xpath("//li[@class='product-card-filters__dropdown-element']//a"),
			byVerifyBreadcrumText=By.xpath("//li[@class='nav-bar__item  nav-bar__item--last  nav-bar__item-text--White']"),
			byVerifySeriesDropDown=By.xpath("//li[@class='product-card-filters__dropdown-element']//span"),
			byVerifySeriesBreadcrumText=By.xpath("(//ul[@class='nav-bar__breadcrumb']//li)[3]"),
			byVerifySeriescard=By.xpath("(//p[text()='Combines'])[1]"),
			byVerifyCloseSurvey=By.xpath("//div[@class='gtm-survey-gizmo-container gtm-survey-left active']"),
			//cookie popup
			byAcceptAllCookies=By.xpath("//button[@id='onetrust-accept-btn-handler']");

	public ProductFilterService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void handleCookiePopup(By by) throws Exception {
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

	public ResponseFromPage verifyProductFilter() throws Exception {
		ResponseFromPage responseFromPage = new ResponseFromPage(false, "cannot open Footer.");
		switch (getBrandName()) {	
		case (Constants.BRANDNAME_CASE_IH):
			responseFromPage = productFilterCaseIH();
		if (!responseFromPage.isTrue())	return responseFromPage;
		break;
		case (Constants.BRANDNAME_STEYR):
			responseFromPage = productFilterSteyr();
		if (!responseFromPage.isTrue())	return responseFromPage;
		break;
		}
		return responseFromPage;
	}

	public ResponseFromPage productFilterCaseIH() throws Exception{
		Thread.sleep(4000);
		//		handleCookiePopup(byAcceptAllCookies);
		responseFromPage=verifyTitle(pageTitle);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(5000);
		//scrollDown();
		responseFromPage=clickRandom(byVerifyLineListing);
		if (!responseFromPage.isTrue())return responseFromPage;
		productName = responseFromPage.getExtentMessage();
		Thread.sleep(15000);
		System.out.println(productName);
		//		clickOnRejectAllIfPresent();
		WebElement element=isPresent(byVerifyBreadcrumText);
		String bredCrumbText= element.getText();
		System.out.println(bredCrumbText);
		responseFromPage = clickButton("click Dropdown", byVerifyProductsButton);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(5000);
		//		clickOnRejectAllIfPresent();
		responseFromPage=clickFliterDropDown(byVerifyProductsDropDown);
		if (!responseFromPage.isTrue())return responseFromPage;
		productName = responseFromPage.getExtentMessage();
		Thread.sleep(13000);
		//		clickOnRejectAllIfPresent();
		WebElement elementDropDown=isPresent(byVerifyBreadcrumText);
		String textDropDown= elementDropDown.getText();
		System.out.println(textDropDown);
		//		clickOnRejectAllIfPresent();
		responseFromPage = clickButton("click Dropdown", byVerifySeriesButton);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(5000);
		//		clickOnRejectAllIfPresent();
		responseFromPage=clickSubDropdown(byVerifySeriesDropDown);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(10000);
		WebElement subElementDropDown=isPresent(byVerifySeriesButton);
		tTextDropDown= subElementDropDown.getText();
		System.out.println(tTextDropDown);
		scrollDown();  
		Thread.sleep(5000);
		//		clickOnRejectAllIfPresent();
		responseFromPage =verifySeriescardPage(tTextDropDown);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);
		return new ResponseFromPage(true,	        		
		"title : " + "<B>" +  pageTitle +"</B>"+ " is verified " +"<br/>"+"<br/>"+
		"randomly clicked product : " + "<B>" + bredCrumbText +"</B>"+"<br/>"+"<br/>" +
		"product selected from dropdown :" + "<B> "+ textDropDown +"</B>"+"<br/>"+"<br/>"+
		"series selected from dropdown :"+"<B>"+tTextDropDown+"</B>"+"<br/>"+"<br/>"+
		"series cards are present for the series : "+"<B>"+series+"</B>");

	}

	public ResponseFromPage productFilterSteyr() throws Exception{


		responseFromPage=verifyTitle(pageTitle);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(5000);

		responseFromPage=clickRandom(byVerifyLineListing);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(10000);

		WebElement element=isPresent(byVerifyBreadcrumText);
		String bredCrumbTextsteyr= element.getText();

		//scrollDown();
		responseFromPage = clickButton("click Dropdown", byVerifyProductsButton);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(8000);

		responseFromPage=clickFliterDropDown(byVerifyProductsDropDown);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(9000);

		WebElement elementDropDown=isPresent(byVerifyBreadcrumText);
		tTextDropDown= elementDropDown.getText();
		System.out.println(tTextDropDown);

		scrollDown();
		Thread.sleep(5000);
		responseFromPage =verifySeriescardPageSteyr();
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);


		return new ResponseFromPage(true,"title : " + "<B>"+   pageTitle +"</B>"+ " is verified " +"<br/>"+"<br/>"+
				"randomly clicked  product : " + "<B>" +bredCrumbTextsteyr +"</B>" +"<br/>"+"<br/>" +
				"product  selected from dropdown : " + "<B>"+ tTextDropDown  +"</B>"+"<br/>"+"<br/>" +
				"Series cards are present"+"<B>"+optionList+"</B>");	
	}

	//private methods
	public ResponseFromPage clickRandom(By by) throws Exception{
		List<WebElement> productlist = arePresent(by);
		if(productlist!=null)
		{
			int randomNumber;
			randomNumber=getRandomNo(productlist.size());
			productName=getText(productlist.get(randomNumber-1));
			click(productlist.get(1));
			String seriesPageTitle = getPageTitle();
			if (seriesPageTitle.equals(pageTitle)) {
				responseFromPage = new ResponseFromPage(true, "Expected title " + seriesPageTitle + " has appeared", productName);
			}

		}
		else {
			return new ResponseFromPage(false,"cannot find product");
		}
		return responseFromPage;
	}
	public ResponseFromPage clickFliterDropDown(By by) throws Exception{
		List<WebElement> productlist = arePresent(by);
		if(productlist!=null)
		{
			click(productlist.get(1));
		}
		else {
			return new ResponseFromPage(false,"cannot find product");
		}
		return responseFromPage;
	}

	//	private void clickOnRejectAllIfPresent()throws Exception{
	//		WebElement rejectAll = isVisible(byVerifyCloseSurvey);
	//		if(rejectAll!=null) {
	//			click(rejectAll);
	//		}
	//	}

	public ResponseFromPage clickSubDropdown(By by) throws Exception{
		List<WebElement> productlist = arePresent(by);
		if(productlist!=null)
		{
			if((productlist.get(1).getText().equals("Other")))
			{
				responseFromPage = clickButton("click Dropdown", byVerifyProductsButton);
				if (!responseFromPage.isTrue())	return responseFromPage;
				Thread.sleep(2000);
				responseFromPage=clickFliterDropDown(byVerifyProductsDropDown);
				if (!responseFromPage.isTrue())return responseFromPage;
			}
			else {
				click(productlist.get(1));
			}

		}
		else {
			return new ResponseFromPage(false,"cannot find product");
		}
		return responseFromPage;
	}
	
	
	
	public ResponseFromPage verifySeriescardPage(String value) throws Exception{
		ResponseFromPage responseFromPage = new ResponseFromPage(false,"List not available");
		WebElement element = isPresent(By.xpath("(//p[text()='"+value+"'])[1]"));
		if(element!=null) {
			series=element.getText();
			System.out.println(series);
			System.out.println(tTextDropDown);
			if(series.equalsIgnoreCase(tTextDropDown))
			{															
				return new ResponseFromPage (true,"series cards are present for the series : "+"<B>"+series+"</B>");
			}
			else {
				return new ResponseFromPage (false,"series cards are not present");
			}

		}
		return responseFromPage;	
	}
	

	public ResponseFromPage verifySeriescardPageSteyr() throws Exception {
		List<WebElement> options=arePresent(By.tagName("h2"));
		if(options!=null) {
			optionList=getOptionList(By.tagName("h2"));
			System.out.println(optionList);
			return new ResponseFromPage(true,"Series cards are present"+"<B>"+optionList+"</B>");
		}
		else {
			return new ResponseFromPage(false,"Series cards are not present");
		}	
	}
	
	private String getOptionList(By by) throws Exception {
		List<WebElement> content = areVisible(by);
		String accumulated = "";
		if (content != null) {
			for (int i=0;i<content.size();i++) {
				String text = getText(content.get(i));
				accumulated = accumulated+"</br>"+(i+1)+": "+text;
			}
		}
		return accumulated;
	}
	
	public String getUrl(String brandName) {
		String url=null;
		switch (brandName) {
		case Constants.BRANDNAME_STEYR:url=frontEndUrl;	
		break;
		case Constants.BRANDNAME_CASE_IH:url=frontEndUrl;	
		break;
		}
		return url;		
	}
	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToApps(frontEndUrl);
		return responseFromPage;
	}
}
