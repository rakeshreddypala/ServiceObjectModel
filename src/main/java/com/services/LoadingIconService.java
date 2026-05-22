package com.services;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class LoadingIconService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	// Configuration
	public String verifyUrl = "https://qa.casece.com/en-gb/europe", verifySearchKeyword = "Excavators";
	// byLocators
	public By bySearchIcon = By.xpath("//span[text()='Search']"), bySearchBox = By.xpath("//input[@name='Search']"),
			bySearchButton = By.xpath("//button[text()='Search']"),
			byproceedOrAcceptButton = By.xpath("//button[text()='PROCEED']"), // Only for CaseCE
			byFindDealer = By.xpath("//div[text()='Find a Dealer']"),
			byMoveToEquipment = By.xpath("//span[@title='Equipment']"), // only for New Holland
			byEquipment = By.xpath("//button/div[text()='Equipment']"),
			bySubEquipmentSelect = By.xpath(
					"//div[@class='navigation-link navigation-link--primary navigation-link--has-secondary']//a"),
			byLoaderIcon = By.xpath("//div[@class='loader loader--show']"),
			byReturnEquipment = By.xpath("//ul[@class='nav-bar__breadcrumb']/li/a[text()='Products']"),
			byServiceSolution = By.xpath("//div[text()='Services & Solutions']"),
			bySelectServiceSolution = By.xpath(
					"//div[@class='navigation__custom-column'][2]//a[@class='navigation-link navigation-link--primary']"),
			byFooterLinks = By.xpath(
					"//div[@class='footer__container']//div[@class='footer-accordion'][1]//a[@class='footer-accordion__link']");

	// Local
	String pageTitle, textFindDealer, textEquipment, textProduct, textReturnToProduct, textServiceAndSolution,
			textSelectServiceAndSolution, textFooterLink;

	public LoadingIconService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public String getTitleOfPage() {
		String pageTitle = getPageTitle();
		return pageTitle;
	}

	public ResponseFromPage navigateToFrontendApplication() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToApps(verifyUrl);
		return responseFromPage;
	}

	public ResponseFromPage acceptPopup() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement acceptPopup = isPresent(byproceedOrAcceptButton);
		if (acceptPopup != null) {
			responseFromPage = clickByJs("Accept Popup", acceptPopup);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		} else {
			return new ResponseFromPage(true, "Popup is not Visible for the brand " + getBrandName());
		}
		return new ResponseFromPage(true, "Popup is Visible for the brand " + getBrandName());
	}

	public ResponseFromPage verifyLoadingIconVisible() throws Throwable {
		ResponseFromPage responseFromPage;
		// Find Dealer
		Thread.sleep(8000);
		WebElement elementFindDealer = isVisible(byFindDealer);
		textFindDealer = getText(elementFindDealer);
		responseFromPage = clickByJs("Find a Dealer", elementFindDealer);
		if (!responseFromPage.isTrue())
			return responseFromPage;

		responseFromPage = verifyVisibilityOfLoadingIcon();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		// Select Equipment
		Thread.sleep(8000);
		browseBack();
		switchToActiveWindow();
		Thread.sleep(5000);
		if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			WebElement equipment = isPresent(byMoveToEquipment);
			Thread.sleep(2000);
			moveToElement(equipment);
		
		}
		Thread.sleep(2000);
		WebElement elementEquipment = isPresent(byEquipment);
		textEquipment = getText(elementEquipment);
		if(elementEquipment!=null) {
		if (getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			Thread.sleep(2000);
			moveToElement(elementEquipment);
		
		}else {
		Thread.sleep(8000);
		textEquipment = getText(elementEquipment);
		responseFromPage = moveAndClickJs("Equipment", byEquipment);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		System.out.println("Clicked on " + textEquipment);
		}}
		
		
		// subproduct
		WebElement elementSubProduct = isPresent(bySubEquipmentSelect);
		textProduct = getText(elementSubProduct);
		System.out.println("Product is " + textProduct);
		Thread.sleep(5000);

		responseFromPage = moveAndClickJs("Sub Equipment", bySubEquipmentSelect);
		if (!responseFromPage.isTrue())
			return responseFromPage;

		responseFromPage = verifyVisibilityOfLoadingIcon();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		// Return to Equipment
		// switchToOriginalWindow();
		Thread.sleep(5000);
		WebElement elementReturnToProduct = isPresent(byReturnEquipment);
		textReturnToProduct = getText(elementReturnToProduct);
		System.out.println(textReturnToProduct);
		responseFromPage = moveAndClickJs("Product", byReturnEquipment);
		if (!responseFromPage.isTrue())
			return responseFromPage;

		responseFromPage = verifyVisibilityOfLoadingIcon();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(2000);
		WebElement elementServiceAndSolution = isVisible(byServiceSolution);
		if(elementServiceAndSolution!=null) {
		textServiceAndSolution = getText(elementServiceAndSolution);
		if (getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)||getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			Thread.sleep(5000);
				System.out.println("element is not null");
				moveToElement(elementServiceAndSolution);
			}
		else {
		Thread.sleep(5000);
		responseFromPage = clickByJs("Service and Solution", byServiceSolution);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		}
		WebElement elementSelectServiceAndSolution = isVisible(bySelectServiceSolution);
		textSelectServiceAndSolution = getText(elementSelectServiceAndSolution);
		Thread.sleep(8000);
		responseFromPage = clickByJs("Select Service and Solution", elementSelectServiceAndSolution);
		if (!responseFromPage.isTrue())
			return responseFromPage;

		responseFromPage = verifyVisibilityOfLoadingIcon();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		// Footer
		Thread.sleep(8000);
		WebElement footerLink = isPresent(byFooterLinks);
		scrollToElement(footerLink);
		textFooterLink = getText(footerLink);
		responseFromPage = clickByJs("Footer Link", footerLink);
		if (!responseFromPage.isTrue())
			return responseFromPage;

		responseFromPage = verifyVisibilityOfLoadingIcon();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		}
		return new ResponseFromPage(true,
				"Loading Icon is Visible and Verified for:<br/> " + "Clicked on: " + "<b>" + textFindDealer + "</b>"
						+ "<br/>" + "Clicked on: " + "<b>" + textEquipment + "</b>" + ">" + "<b>" + textProduct + "</b>"
						+ "<br/>" + "Clicked on Breadcrumb text: " + "<b>" + textReturnToProduct + "</b>" + "<br/>"
						+ "Clicked on: " + "<b>" + textServiceAndSolution + "</b>" + ">" + "<b>"
						+ textSelectServiceAndSolution + "</b>" + "<br/>" + "Clicked on FooterLink: " + "<b>"
						+ textFooterLink + "</b>");
	}

	public ResponseFromPage verifyLoadingIconNotVisible() throws Throwable {
		ResponseFromPage responseFromPage;
		// Search Icon
		refresh();
		scrollTop();
		Thread.sleep(8000);
		responseFromPage = clickButton("Search Icon", bySearchIcon);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = enterDetails(verifySearchKeyword, "Search Box", bySearchBox);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = clickButton("Search Button", bySearchButton);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		responseFromPage = verifyInVisibilityOfLoadingIcon();
		if (!responseFromPage.isTrue())
			return responseFromPage;
		return new ResponseFromPage(true, "Loading Icon is not Visible for Search Bar");
	}

	// Loading icon visibility
	public ResponseFromPage verifyVisibilityOfLoadingIcon() throws Exception {
		WebElement afterLoadingIcon = isElementVisibleBy(byLoaderIcon);
		if (afterLoadingIcon != null) {
			return new ResponseFromPage(true, "Loading Icon is Visible");
		} else {
			return new ResponseFromPage(false, "Loading Icon is not Visible");
		}

	}

	public ResponseFromPage verifyInVisibilityOfLoadingIcon() throws Exception {
		WebElement afterLoadingIcon = isElementVisibleBy(byLoaderIcon);
		if (afterLoadingIcon == null) {
			return new ResponseFromPage(true, "Loading Icon is not Visible");
		} else {
			return new ResponseFromPage(false, "Loading Icon is Visible");
		}

	}
}