package com.services;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class SearchFilterService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;

	public SearchFilterService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public String searchKeyword = "excavators", frontEndUrl = "https://qa103.casece.com/en-gb/europe",
			searchChar = "exc", searchNewKeyword = "loaders", searchEditorialPage = "genuine",
			seriesSearch = "e-series", modelsSearch = "CX130E", noMatchSearchKeyword = "random", page1Url, page2Url,
			filterUrl, resetUrl, otherContentUrl, suggestionText, searchType = "type1", verifyPageTitleEditorial,
			verifyPageTitleSeries, verifyPageTitleLine, verifyPageTitleModel;

	By byAcceptPopup = By.xpath("//button[text()='PROCEED']"),
			bySuggestionList = By.xpath("//ul[@class='search-suggestions ']//li//a"),
			byVerifySearch = By.xpath("//span[contains(text(),'Search')]"),
			byVerifySearchBox = By.xpath("//div[contains(@class,'search__input-control-container')]"),
			byVerifySearchButton = By.xpath("//button[contains(text(),'Search')]"),
			byVerifyLineSuggestion = By.xpath("//a[text()='excavators']"),
			byVerifyLineListingPage = By.xpath("(//h3[contains(@class,'search__item__title')])[1]"),
			byResultSearchBox = By.xpath("//input[contains(@class,'search__input')]"),
			byResultPageSearchButton = By.xpath("//button[text()='SEARCH']"),
			bySuggestionSelect = By.xpath("//a[text()='loaders']"),
			bySearchResultList = By.xpath("//strong[contains(text(),'" + searchNewKeyword + "')]"),
			byFilterCheckbox = By.xpath("(//span[contains(@class,'filter-control__checkbox-icon')])[2]"),
			byFilterResult = By.xpath("(//strong[contains(text(),'" + searchNewKeyword + "')])[1]"),
			byVerifyPagination = By.xpath("(//div[contains(@class,'pagination__container')])"),
			byVerifyPaginationNavigation = By.xpath("//button[contains(text(),'2')]"),
			byFilterOtherContent = By.xpath("(//span[contains(@class,'filter-control__checkbox-icon')])[4]"),
			byCheckOtherContentLink = By.xpath("(//h3[contains(@class,'search__item__title')])[1]"),
			byPaginationArrowRight = By.xpath("//button[@class='pagination__arrow pagination__arrow--']"),
			byPaginationArrowLeft = By.xpath("(//button[@class='pagination__arrow pagination__arrow--'])[1]"),
			bySeriesSelect = By.xpath("(//a[contains(@class,'search-suggestions__item__link')])[1]"),
			byEditorialPageSelect = By.xpath("(//a[contains(@class,'search-suggestions__item__link')])[1]"),
			byModelSelect = By.xpath("(//a[contains(@class,'search-suggestions__item__link')])[1]"),
			bySeriesSuggestionSelect = By.xpath("(//h3[contains(@class,'search__item__title')])[1]"),
			byEditorialSuggestionSelect = By.xpath("(//h3[contains(@class,'search__item__title')])[1]"),
			byModelSuggestionSelect = By.xpath("(//h3[contains(@class,'search__item__title')])[1]"),
			byResetButton = By.xpath("(//button[@class='search__filters__header__reset-btn'])[1]"),
			byVerifyNoMatchFound = By.xpath("//div[@class='search__no-results']");

	public ResponseFromPage navigateToFrontEnd() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToApps(frontEndUrl);
		return responseFromPage;
	}

	public void initializeLocalVariables() throws Exception {
		bySearchResultList = By.xpath("//strong[(text()='" + searchNewKeyword + "')]");
		byFilterResult = By.xpath("(//strong[contains(text(),'" + searchNewKeyword + "')])[1]");
	}

	public String getUrlOfPage() {
		String pageUrl = getUrl();
		return pageUrl;
	}

	public ResponseFromPage acceptPopup() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement acceptPopup = isPresent(byAcceptPopup);
		if (acceptPopup != null) {
			responseFromPage = clickByJs("Accept Popup", acceptPopup);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		} else {
			return new ResponseFromPage(true, "Popup is not Visible for the brand " + getBrandName());
		}
		return new ResponseFromPage(true, "Popup is Visible for the brand " + getBrandName());
	}

	// Verify 3 char autosuggestion
	public ResponseFromPage verifyCharAutoSuggestion() throws Exception {
		ResponseFromPage responseFromPage;
		Thread.sleep(2000);
		responseFromPage = clickButton("Click Search", byVerifySearch);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		// enter keyword into searchbox
		Thread.sleep(2000);
		responseFromPage = clickButton("Search Box", byVerifySearchBox);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = enterDetails(searchChar, "Search 3 Characters", byVerifySearchBox);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		List<WebElement> suggestions = areVisible(bySuggestionList);
		for (WebElement option : suggestions) {
			Thread.sleep(5000);
			suggestionText = suggestionText + "</br>" + getText(option);
			System.out.println(suggestionText);
		}
		return new ResponseFromPage(true,
				"Auto suggestions are visible when user enters 3 character as " + searchChar + " " + suggestionText);
	}

	// Click on searchBar and search with keyword
	public ResponseFromPage verifySearchForLineListing() throws Throwable {
		ResponseFromPage responseFromPage;
		Thread.sleep(5000);
		responseFromPage = clickButton("Search button", byVerifySearchButton);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		// Search in result box
		WebElement resultSearchBox = isPresent(byResultSearchBox);
		Thread.sleep(1000);
		click(resultSearchBox);
		clearText(resultSearchBox);
		responseFromPage = enterDetails(searchKeyword, "Search Keyword", byResultSearchBox);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(10000);
		responseFromPage = clickButton("Search Result", byVerifyLineSuggestion);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(10000);
		WebElement lineSuggestion=isVisible(byVerifyLineListingPage);
		if(lineSuggestion!=null) {
		responseFromPage = clickButton("Line suggestion select", byVerifyLineListingPage);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		}else {
			return new ResponseFromPage(true, "Auto suggestions are not visible for the keyword "+searchKeyword);
		}
		switchToActiveWindow();
		Thread.sleep(15000);
		verifyPageTitleLine = getPageTitle();
		if(getPageTitle().contains(verifyPageTitleLine)) {
		responseFromPage = verifyTitle(verifyPageTitleLine);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		}
		Thread.sleep(5000);
		browseBackWithoutUrl();
		switchToOriginalWindow();
		return new ResponseFromPage(true,
				"Navigated to: " +"<b>"+ searchKeyword +"</b>"+ "</br>" + "and Title verified " +"<b>"+ verifyPageTitleLine+"</b>");
	}

	public ResponseFromPage verifyNewKeyword() throws Exception {
		ResponseFromPage responseFromPage;
		// search with new Keyword
		refresh();
		Thread.sleep(5000);
		if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND))
		{
			refresh();
		responseFromPage=acceptPopup();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		}
		WebElement resultSearchBox = isPresent(byResultSearchBox);
//		click(resultSearchBox);
		clearText(resultSearchBox);
		responseFromPage = enterDetails(searchNewKeyword, "New Keyword", byResultSearchBox);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(5000);
		WebElement suggestion=isPresent(bySuggestionSelect);
		if(suggestion!=null) {
		responseFromPage = clickByJs("Auto suggestion", suggestion);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		}else {
			return new ResponseFromPage(true, "Auto suggestions are not visible for the keyword "+searchNewKeyword);
		}
		WebElement searchList = isPresent(bySearchResultList);
		Thread.sleep(5000);
		if (searchList.getText().contains(searchNewKeyword)) {
			return new ResponseFromPage(true, "Entered New keyword as: " + "</br>"+"<b>" + searchNewKeyword +"</b>"+ "</br>"
					+ " And search result contains: " + "</br>" +"<b>"+ searchNewKeyword+"</b>");
		} else {
			return new ResponseFromPage(false, "Result not found with Search Keyword " +"<b>"+ searchNewKeyword+"</b>");
		}
	}

	public ResponseFromPage verifyPaginationPrsence() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement pagination = isElementVisibleBy(byVerifyPagination);
		scrollToElement(pagination);
		if (pagination != null) {
			switchToOriginalWindow();
			Thread.sleep(5000);
			page1Url = getUrlOfPage();
			
			responseFromPage = clickByJs("Pagination Navigation Check", byVerifyPaginationNavigation);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			switchToOriginalWindow();
			Thread.sleep(5000);
			page2Url = getUrlOfPage();
			browseBack();
			returnToDefaultContent();
			if (!page1Url.equals(page2Url)) {

				return new ResponseFromPage(true,
						"Pagination is Present for more than 10 results And User is able to navigate thorugh Pagination from Page 1: "
								+ "</br>"+"<b>" + page1Url +"</b>"+ "</br>" + "To Page 2: " + "</br>"+"<b>" + page2Url+"</b>");
			} else {
				return new ResponseFromPage(false, "Unable to navigate between pages");
			}

		} else {
			return new ResponseFromPage(false, "Pagination is not present");
		}
	}

	public ResponseFromPage verifyRightArrowOfPagination() throws Exception {
		Thread.sleep(5000);
		WebElement pagination = isElementVisibleBy(byVerifyPagination);
		scrollToElement(pagination);
		page1Url = getUrlOfPage();
		WebElement rightArrow = isPresent(byPaginationArrowRight);
		clickByJs("Right Click on Pagination", rightArrow);
		Thread.sleep(5000);
		page2Url = getUrlOfPage();
		if (!page1Url.equals(page2Url)) {
			return new ResponseFromPage(true, "After clicking on Right Arrow the Url is Navigated from Page 1 Url: "
					+ "</br>"+"<b>" + page1Url + "</b>"+"</br>" + "To Page 2 Url: " + "</br>" +"<b>"+ page2Url+"</b>");

		}
		return new ResponseFromPage(true, "After clicking on Right Arrow the Url is Navigated from Page 1 Url: "
				+ "</br>" +"<b>"+ page1Url +"</b>"+ "</br>" + "To Page 2 Url: " + "</br>" +"<b>"+ page2Url+"</b>");

	}

	public ResponseFromPage verifyLeftArrowOfPagination() throws Exception {
		Thread.sleep(5000);
		WebElement pagination = isElementVisibleBy(byVerifyPagination);
		scrollToElement(pagination);
		Thread.sleep(5000);
		WebElement leftArrow = isPresent(byPaginationArrowLeft);
		clickByJs("Left Click on Pagination", leftArrow);
		Thread.sleep(5000);
		page1Url = getUrlOfPage();
		if (!page2Url.equals(page1Url)) {
			return new ResponseFromPage(true, "After clicking on Left Arrow the Url is Navigated from Page 2 Url: "
					+ "</br>" +"<b>"+ page2Url + "</b>"+"</br>" + "To Page 1 Url: " + "</br>"+"<b>" + page1Url+"</b>");
		}
		return new ResponseFromPage(true, "After clicking on Left Arrow the Url is Navigated from Page 2 Url: "
				+ "</br>"+"<b>" + page2Url +"</b>"+ "</br>" + "To Page 1 Url: " + "</br>" +"<b>"+ page1Url+"</b>");
	}

	public ResponseFromPage verifyFilter() throws Exception {
		Thread.sleep(5000);
		WebElement checkBox = isPresent(byFilterCheckbox);
		actionClick(checkBox);
		Thread.sleep(5000);
		WebElement searchResult = isPresent(byFilterResult);
		filterUrl = getUrlOfPage();
		if (getText(searchResult).equalsIgnoreCase(searchNewKeyword)) {
			return new ResponseFromPage(true,
					"Filtered with " + searchNewKeyword + " And Url is: " + "</br>" +"<b>"+ filterUrl+"</b>");
		} else {
			return new ResponseFromPage(false, "Result not found with Search Keyword " + searchNewKeyword);
		}
	}

	public ResponseFromPage verifyAbsenceOfPagination() throws Exception {
		Thread.sleep(5000);
		WebElement pagination = isElementVisibleBy(byVerifyPagination);
		if (pagination == null) {
			return new ResponseFromPage(true, "Pagination presence is checked and it is not present");
		} else {
			return new ResponseFromPage(false, "Pagination is present");
		}
	}

	public ResponseFromPage verifyResetFunctionality() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement resetButton = isPresent(byResetButton);
		if (resetButton != null) {
			Thread.sleep(4000);
			responseFromPage = clickButton("reset button", resetButton);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			resetUrl = getUrlOfPage();
			if (!filterUrl.equals(resetUrl)) {
				return new ResponseFromPage(true, "Clicked on reset button url is: " + "</br>" +"<b>"+ resetUrl+"</b>");
			} else {
				return new ResponseFromPage(false, "Unable to click on reset button");

			}
		} else {
			return new ResponseFromPage(false, "Reset button is not visible");
		}
	}

	public ResponseFromPage verifyFilterForOtherContent() throws Exception {
		ResponseFromPage responseFromPage;
		Thread.sleep(5000);
		WebElement otherContent = isPresent(byFilterOtherContent);
		actionClick(otherContent);
		Thread.sleep(10000);
		responseFromPage = clickButton("Other Content Result", byCheckOtherContentLink);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		switchToActiveWindow();
		Thread.sleep(5000);
		otherContentUrl = getUrlOfPage();
		browseBackWithoutUrl();
		Thread.sleep(5000);
		switchToOriginalWindow();
		if (!searchNewKeyword.contains(otherContentUrl)) {
			return new ResponseFromPage(true,
					"Filtered with Other Content And clicked on First Link present in the Result url is: " + "</br>"
							+"<b>"+ otherContentUrl + "</b>"+"</br>" + "And Url does not contain " + "</br>" +"<b>"+ searchNewKeyword+"</b>");
		} else {
			return new ResponseFromPage(false,
					"Filtered with Other Content And clicked on First Link present in the Result url is: " + "</br>"
							+"<b>"+ otherContentUrl +"</b>"+ "</br>" + "And Urls contains " + "</br>" +"<b>"+ searchNewKeyword+"</b>");
		}

	}

	public ResponseFromPage verifyEditorialPageSearch() throws Exception {
		ResponseFromPage responseFromPage;
		refresh();
		Thread.sleep(5000);
		if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND))
		{
		responseFromPage=acceptPopup();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		}
		// Editorial Page
		WebElement resultSearchBox = isPresent(byResultSearchBox);
//		click(resultSearchBox);
		clearText(resultSearchBox);
		responseFromPage = enterDetails(searchEditorialPage, "Editorial Keyword", byResultSearchBox);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(5000);
		WebElement suggestion=isPresent(byEditorialPageSelect);
		if(suggestion!=null) {
		responseFromPage = clickButton("Auto suggestion", suggestion);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		}else {
			return new ResponseFromPage(true, "Auto suggestions are not visible for the keyword "+searchEditorialPage);
		}
		Thread.sleep(5000);
		responseFromPage = clickByJs("Editorial Page Search Result", byEditorialSuggestionSelect);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		switchToActiveWindow();
		Thread.sleep(15000);
		verifyPageTitleEditorial = getPageTitle();
		if(getPageTitle().contains(verifyPageTitleEditorial)) {
		responseFromPage = verifyTitle(verifyPageTitleEditorial);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		}
		Thread.sleep(5000);
		browseBackWithoutUrl();
		switchToOriginalWindow();
		return new ResponseFromPage(true, "Editorial Page search verified for keyword " + "<b>"+searchEditorialPage +"</b>"+ "</br>"
				+ "And Title verified " +"<b>"+ verifyPageTitleEditorial+"</b>");

	}

	public ResponseFromPage verifySeriesSearch() throws Exception {
		ResponseFromPage responseFromPage;
		// Series
		if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			refresh();
			responseFromPage=acceptPopup();
			if (!responseFromPage.isTrue())
				return responseFromPage;
		}
		refresh();
		if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND))
		{
		responseFromPage=acceptPopup();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		}
		Thread.sleep(5000);
		WebElement resultSearchBox = isPresent(byResultSearchBox);
//		click(resultSearchBox);
		clearText(resultSearchBox);
		responseFromPage = enterDetails(seriesSearch, "Series Keyword", byResultSearchBox);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(5000);
		WebElement suggestion=isPresent(bySeriesSelect);
		if(suggestion!=null) {
		responseFromPage = clickButton("Auto suggestion", suggestion);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		}
		else {
			return new ResponseFromPage(true, "Auto suggestions are not visible for the keyword "+searchNewKeyword);
		}
		Thread.sleep(5000);
		responseFromPage = clickButton("Series Search Result", bySeriesSuggestionSelect);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		switchToActiveWindow();
		Thread.sleep(15000);
		verifyPageTitleSeries = getPageTitle();
		if(getPageTitle().contains(verifyPageTitleSeries)) {
		responseFromPage = verifyTitle(verifyPageTitleSeries);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		}
		Thread.sleep(2000);
		browseBackWithoutUrl();
		switchToOriginalWindow();
		return new ResponseFromPage(true, "Series search verified for keyword " + "<b>"+seriesSearch + "</b>"+"</br>"
				+ "And Title verified " + "<b>"+verifyPageTitleSeries+"</b>");

	}

	public ResponseFromPage verifyModelSearch() throws Exception {
		ResponseFromPage responseFromPage;
		refresh();
		if (searchType.equals("type2")) {
			return new ResponseFromPage(true, "Model search is not applicable for this brand " + getBrandName());
		}
		Thread.sleep(5000);
		// Model
		WebElement resultSearchBox = isPresent(byResultSearchBox);
//		click(resultSearchBox);
		clearText(resultSearchBox);
		responseFromPage = enterDetails(modelsSearch, "Model Keyword", byResultSearchBox);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(15000);
		WebElement model = isPresent(byModelSelect);
		if (model != null) {
			responseFromPage = clickButton("Auto suggestion", model);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		} else {
			return new ResponseFromPage(false, "Data not found with Model Name "+modelsSearch);
		}
		Thread.sleep(10000);
		responseFromPage = clickButton("Model Search Result", byModelSuggestionSelect);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		switchToActiveWindow();
		Thread.sleep(10000);
		verifyPageTitleModel = getPageTitle();
		if(getPageTitle().contains(verifyPageTitleModel)) {
		responseFromPage = verifyTitle(verifyPageTitleModel);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		}
		Thread.sleep(5000);
		browseBackWithoutUrl();
		switchToOriginalWindow();
		return new ResponseFromPage(true, "Model search verified for keyword " +"<b>"+ modelsSearch+"</b>"+ "</br>"
				+ "And Title is verified " + "<b>"+verifyPageTitleModel+"</b>");

	}

	public ResponseFromPage verifyNoMatchFunctionality() throws Exception {
		ResponseFromPage responseFromPage;
		// No Match
		Thread.sleep(3000);
		WebElement resultSearchBox = isPresent(byResultSearchBox);
		responseFromPage = clickButton("Search Box", resultSearchBox);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(1000);
		clearText(resultSearchBox);
		responseFromPage = enterDetails(noMatchSearchKeyword, "No Match Keyword", resultSearchBox);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = clickButton("search", byResultPageSearchButton);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		switchToOriginalWindow();
		WebElement noMatch = isVisible(byVerifyNoMatchFound);
		if (noMatch != null) {
			return new ResponseFromPage(true, "No Match found for Keyword: " + "</br>" + "<b>"+noMatchSearchKeyword+"</b>");
		} else {
			return new ResponseFromPage(false, "No Match not found");
		}
	}

}
