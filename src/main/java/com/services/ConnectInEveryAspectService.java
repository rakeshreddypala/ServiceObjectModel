package com.services;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class ConnectInEveryAspectService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;

	public ConnectInEveryAspectService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Configuration
	public String frontEndUrl = "https://qa103.steyr-traktoren.com/en/agriculture/products/tractors/terrus-cvt",
			contentOriginal = null, contentRight = null;
	// byLocators
	public By byAcceptAll = By.xpath("//div[@class='banner-actions-container']//button[text()='ACCEPT ALL']"),
			byVerifyComponent = By.xpath("//h2[@class='heading__title card-column-layout__text-color-brightwhite']"),
			byVerifyComman = By.xpath(
					"(//div[@class='slick-slide slick-active slick-current'])[2]//article[contains(@class,'card-column--carousel-card')]"),
			byVerifyRightArrow = By.xpath(
					"//div[@class='card-column-layout__carousel-arrows']//span[@aria-label='arrow-chevron-steyr-right']"),
			byVerifyLeftArrow = By.xpath(
					"//div[@class='card-column-layout__carousel-arrows']//span[@aria-label='arrow-chevron-steyr-left']");

	// Frontend
	public ResponseFromPage navigateToFrontendApplication() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToApps(frontEndUrl);
		refresh();
		return responseFromPage;
	}

	public ResponseFromPage verifySlides() throws Throwable {
		ResponseFromPage responseFromPage;
		if (getBrandName().contains(Constants.BRANDNAME_STEYR)) {
			responseFromPage = clickButton("Accept all", byAcceptAll);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			Thread.sleep(2000);
			// First slide Validation
			WebElement component = isVisible(byVerifyComponent);
			moveToElement(component);
			contentOriginal = getContentText(byVerifyComman);
			return new ResponseFromPage(true, contentOriginal + "</br>" + " is Visible under Component. ");
		}
		else {
			return new ResponseFromPage(false,"not applicable brand");
		}

		
	}

	public ResponseFromPage verifyRightArrowData() throws Exception {
		ResponseFromPage responseFromPage;
		String contentRight = null;
		WebElement rightArrow = isElementVisibleBy(byVerifyRightArrow);
		if (rightArrow != null) {
			scrollToElement(rightArrow);
			scrollDown();
			Thread.sleep(5000);
			responseFromPage = clickByJs("Right Arrow", rightArrow);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			// Second slide Validation
			contentRight = getContentText(byVerifyComman);
			if (contentRight != contentOriginal) {
				return new ResponseFromPage(true, "After Clicking on Right Arrow below is the data " + "<br>"
						+ contentRight + "</br>" + " is Visible under Component.");
			}
		} else {
			return new ResponseFromPage(false, "Right arrow is not visible.");
		}
		return responseFromPage;

	}

	public ResponseFromPage verifyLeftArrowData() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement leftArrow = isElementVisibleBy(byVerifyLeftArrow);
		if (leftArrow != null) {
			scrollToElement(leftArrow);
			Thread.sleep(5000);
			responseFromPage = clickByJs("Left Arrow", leftArrow);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			// first slide Validation
			contentOriginal = getContentText(byVerifyComman);
			if (contentOriginal != contentRight) {
				return new ResponseFromPage(true, "After Clicking on Left Arrow below is the data " + "<br>"
						+ contentOriginal + "</br>" + " is Visible under Component.");
			}
		} else {
			return new ResponseFromPage(false, "Left arrow is not visible.");
		}
		return responseFromPage;

	}

	public String getContentText(By by) throws Exception {
		List<WebElement> content = areVisible(by);
		String accumulated = "";
		if (content != null) {
			for (int i = 0; i < content.size(); i++) {
				String text = getText(content.get(i));
				accumulated = accumulated + "</br>" + (i + 1) + ": " + text;
			}
		}
		return accumulated;
	}

}
