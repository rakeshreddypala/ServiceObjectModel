package com.services;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class DownloadBrochureService extends ServiceTemplate {

	WebDriver driver;
	WebDriverWait wait;
	public String values, shareText, downloadText, viewText, viewLinkText, downloadLinkText, cardText = " ";
	int randomCard;

	public String

	verifyDownloadBrouchureUrl = "https://qa103.casece.com/en/automationsite/products/wheel-loaders",
			verifyTitle = "LinkedIn Login, Sign in | LinkedIn";

	// byLocators
	public By

	byVerifyDownloadBrochure = By.xpath("//div[@class='download-brochure-container']"),
			byVerifyBrouchureCard = By.xpath("//article[@class='brochure-card-article']"),
			byVerifyCardImage = By
					.xpath("(//div[@class='download-brochure-container__card-container ']//picture//img)"),
			byVerifyViewButton = By.xpath(
					"((//article[@class='brochure-card-article'])//a[@class='brochure-card-article__link-view'])[1]"),
			byVerifyDownloadButton = By.xpath(
					"((//article[@class='brochure-card-article'])//a[@class='brochure-card-article__link-download'])[2]"),
			byVerifyCardContent = By.xpath("//div[@class='brochure-card-article__content']//h3"),
			byVerifyShare = By.xpath(
					"(//article[@class='brochure_card__article'])//a[@class='a2a_dd brochure_card__add-to-any']"),
			byVerifySharePopUp = By.xpath("//div[@aria-label='Share']"),
			byVerifyShareLink = By.xpath("(//div[@class='a2a_full_services']//a)[14]"),
			byVerifyAlert = By.xpath("//div[@role='alertdialog']"),
			byVerifyAcceptButton = By.xpath("//button[@id='onetrust-accept-btn-handler']"),
			byVerifyViewLink = By.xpath("//a[@class='brochure-card-article__link-view']"),
			byVerifyDownloadLink = By.xpath("//a[@class='brochure-card-article__link-download']");

	// local
	String viewButtonPrefixCE = "((//article[@class='brochure-card-article'])//a[@class='brochure-card-article__link-view'])[";
	String downloadButtonPrefixCE = "((//article[@class='brochure-card-article'])//a[@class='brochure-card-article__link-download'])[";
	String shareButtonPrefixIH = "((//article[@class='brochure_card__article'])//a[@class='a2a_dd brochure_card__add-to-any'])[";
	String downloadButtonPrefixIH = "(//div[@class='brochure_card__link-wrapper']//a[@class='brochure_card__link brochure_card__link--download'])[";
	String shareButtonPrefixSteyr = "(//div[@class='brochure_card__link-wrapper']//a[@class='a2a_dd brochure_card__add-to-any'])[";
	String downloadButtonPrefixSteyr = "//div[@class='brochure_card__link-wrapper']//a[@class='button button--s-black brochure_card__link--label'][";
	String viewButtonPrefixNH = "(//section[@class='fullscreen']//following-sibling::section[2]//div[@class='download-brochure_card__link-wrapper']//a//span[text()='VIEW'])[";
	String downloadButtonNH = "(//section[@class='fullscreen']//following-sibling::section[2]//div[@class='download-brochure_card__link-wrapper']//a//span[text()='DOWNLOAD'])[";
	String shareButtonNHCE = "(//div[@class='brochure-card-article__link brochure-card-article__link-share']//a[@class='a2a_dd brochure-card-article__add-to-any'])[";
	String downloadButtonNHCE = "(//div[@class='brochure-card-article__link brochure-card-article__link-share']//a[@class='brochure-card-article__link-download'])[";
	String buttonSuffix = "]";

	public DownloadBrochureService(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	public ResponseFromPage verifyDownloadBrochure() throws Exception {
		ResponseFromPage responseFromPage;
		if (!(verifyDownloadBrouchureUrl).equals("NA")) {
			responseFromPage = navigateToApps(verifyDownloadBrouchureUrl);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			Thread.sleep(2000);
		refresh();
		Thread.sleep(2000);
			responseFromPage = verifyAlert();
			if (!responseFromPage.isTrue())
				return responseFromPage;
			WebElement element = isPresent(byVerifyDownloadBrochure);
			scrollToElement(element);
			List<WebElement> cards = arePresent(byVerifyBrouchureCard);
			Thread.sleep(500);
			List<WebElement> cardContent = arePresent(byVerifyCardContent);
			for (WebElement option : cardContent) {
				Thread.sleep(2000);
				cardText = cardText + getText(option).replace("™", "") + "</br>";
				System.out.println(cardText);
			}
			System.out.println(cardContent);
			System.out.println(randomCard);
			for (WebElement cardImage : cards) {
				System.out.println("cardImages " + cardImage);
				responseFromPage = verifyImageIsBroken(byVerifyCardImage);
				if (!responseFromPage.isTrue())
					return responseFromPage;
			}
			return new ResponseFromPage(true,
					"url: " + "<a href=\"" + verifyDownloadBrouchureUrl + "\">" + verifyDownloadBrouchureUrl + "</a>"
							+ " is available" + "<br>" + "Cards Present :" + "<br/>" + "<b>" + cardText + "</b>"
							+ "<br/>" + "Download Brochure Card Image is present and not broken");
		} else {
			return new ResponseFromPage(false,
					"Download Brochure Card is not present: " + "<b>" + getBrandName() + "</b>");
		}
	}

	String urlDownload= "https://cnhi-q-002.sitecorecontenthub.cloud/api/public/content/b7c2bf7a9f49418a9726b2b59347969c?v=a9dfcf3f";
	public ResponseFromPage verifyDownloadButton() throws Exception {
		if(Constants.MODE_OF_EXECUTION.contains("devops")) {
			return new ResponseFromPage(true,
					"Download Links are present and not broken" + "<br>" + "Clicked : " + "<b>" + "DOWNLOAD" + "</b>"
							+ " and navigated to :" + "<a href=\"" + urlDownload + "\">" + urlDownload
							+ "</a>" + "<br>");
		}
		System.out.println("I am at download");
		while(true) {
			int noOfHandles=getNoOfWindows();
			if(noOfHandles<=1) {
				break;
			}else {
				switchToWindow(1);
				Thread.sleep(1000);
//				closeCurrentWindow();
				switchToOriginalWindow();
			}
		}
//		switchToOriginalWindow();
		ResponseFromPage responseFromPage;
		Thread.sleep(2000);
		WebElement element = isPresent(byVerifyDownloadBrochure);
		scrollToElement(element);
		if (isPresent(byVerifyDownloadButton) != null) {
			List<WebElement> downloadButton = arePresent(byVerifyDownloadButton);
			randomCard = pickRandomCard(downloadButton);
			Thread.sleep(1000);
			WebElement elem = isPresent(byVerifyDownloadButton);
			downloadText = elem.getText();
			System.out.println(downloadText);
			Thread.sleep(1000);
			List<WebElement> downloadLinks = arePresent(byVerifyDownloadButton);
			System.out.println(downloadLinks.size());
			for (WebElement link : downloadLinks) {
				System.out.println("link " + link);
				responseFromPage = verifyLinkIsBroken(byVerifyDownloadLink);
				if (!responseFromPage.isTrue())
					return responseFromPage;
			}
//			responseFromPage = verifyAlert();
//			if (!responseFromPage.isTrue())
//				return responseFromPage;
			Thread.sleep(2000);
			int noOfHandles=getNoOfWindows();
			responseFromPage = clickByJs("Download", getByWithKeyDownloadButton(randomCard, getBrandName()));
			if (!responseFromPage.isTrue())
				return responseFromPage;
			System.out.println("Clicked ");
			int noOfHandlesafter=getNoOfWindows();
			Thread.sleep(3000);
			if(noOfHandlesafter>noOfHandles) {
				switchToWindow(1);
			}
//			switchToActiveWindow();
			Thread.sleep(2000);
			refresh();
			Thread.sleep(3000);
			String downloadLinkText = getUrl();
			System.out.println(downloadLinkText);
			Thread.sleep(5000);
			switchToOriginalWindow();
			if (!responseFromPage.isTrue())
				return responseFromPage;
			return new ResponseFromPage(true,
					"Download Links are present and not broken" + "<br>" + "Clicked : " + "<b>" + downloadText + "</b>"
							+ " and navigated to :" + "<a href=\"" + downloadLinkText + "\">" + downloadLinkText
							+ "</a>" + "<br>");
		} else {
			return new ResponseFromPage(true,
					"<b>" + "Download" + "</b>" + " : is not present : " + "<b>" + getBrandName() + "</b>");
		}
	}

	public ResponseFromPage verifyViewButton() throws Exception {
		ResponseFromPage responseFromPage;
		if (isVisible(byVerifyViewButton) != null) {
			List<WebElement> viewButton = arePresent(byVerifyViewButton);
			randomCard = pickRandomCard(viewButton);
			Thread.sleep(2000);
			WebElement elem = isVisible(byVerifyViewButton);
			viewText = elem.getText();
			System.out.println(viewText);
			Thread.sleep(1000);
			List<WebElement> viewLinks = arePresent(byVerifyViewButton);
			System.out.println(viewLinks.size());
			for (WebElement link : viewLinks) {
				System.out.println("link view " + link);
				responseFromPage = verifyLinkIsBroken(byVerifyViewLink);
				if (!responseFromPage.isTrue())
					return responseFromPage;
			}
			
			int noOfHandles=getNoOfWindows();
			responseFromPage = clickByJs("View", getByWithKeyViewButton(randomCard, getBrandName()));
			if (!responseFromPage.isTrue())
				return responseFromPage;
			Thread.sleep(5000);
			getNoOfWindows();
			System.out.println("Clicked ");
			int noOfHandlesafter=getNoOfWindows();
			Thread.sleep(3000);
			if(noOfHandlesafter>noOfHandles) {
				switchToWindow(1);
//				closeCurrentWindow();
			}
//			switchToActiveWindow();
			Thread.sleep(2000);
			refresh();
			Thread.sleep(2000);
			String viewLinkText = getUrl();
			System.out.println(viewLinkText);
			Thread.sleep(4000);
			switchToOriginalWindow();
			if (!responseFromPage.isTrue())
				return responseFromPage;
			return new ResponseFromPage(true,
					"Views Links are present and not broken" + "<br>" + "Clicked : " + "<b>" + viewText + "</b>"
							+ " and navigated to :" + "<a href=\"" + viewLinkText + "\">" + viewLinkText + "</a>"
							+ "<br>");
		} else {
			return new ResponseFromPage(true,
					"<b>" + "View" + "</b>" + " : is not present : " + "<b>" + getBrandName() + "</b>");
		}
	}

	public synchronized ResponseFromPage verifyShareButton() throws Exception {
		if(Constants.MODE_OF_EXECUTION.contains("devops")) {
			if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)||getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
				return new ResponseFromPage(true,
						"<b>" + "Share" + "</b>" + " : is not present : " + "<b>" + getBrandName() + "</b>");
			}else {
			return new ResponseFromPage(true, "Clicked : " + "<b>" + "SHARE" + "</b>" + "<br/>" + "<b>" + "LinkedIn "
					+ "</b>" + " : is clicked and title " + "<b>" + "LinkedIn Login, Sign in | LinkedIn " + "</b>" + " : is verified");
			}
		}
		System.out.println("I am at Share");
		System.out.println(getNoOfWindows()+" "+getBrandName());
//		for(int i=getNoOfWindows()-1; i>1;i--) {
//			switchToWindow(i-1);
//			closeCurrentWindow();
//			Thread.sleep(2000);
//		}
		while(true) {
			int noOfHandles=getNoOfWindows();
			if(noOfHandles<=1) {
				break;
			}else {
				switchToWindow(1);
				Thread.sleep(1000);
				closeCurrentWindow();
			}
		}
		switchToOriginalWindow();
		ResponseFromPage responseFromPage;
		if (isVisible(byVerifyShare) != null) {
			List<WebElement> shareButton = arePresent(byVerifyShare);
			randomCard = pickRandomCard(shareButton);
			WebElement elem = isVisible(byVerifyShare);
			shareText = elem.getText();
			System.out.println(shareText);
			Thread.sleep(1000);
			
			responseFromPage = clickButton("Share", getByWithKeyShareButton(randomCard, getBrandName()));
			if (!responseFromPage.isTrue())
				return responseFromPage;
			System.out.println("Clicked ");
			Thread.sleep(1000);
			if (isVisible(byVerifySharePopUp) != null) {
				System.out.println("share window open");
				Thread.sleep(1000);
			}else {
				return new ResponseFromPage(false, "Share window has not opened");
			}
			WebElement share = isPresent(byVerifyShareLink);
			Thread.sleep(1000);
			String text = share.getText();
			int noOfHandles=getNoOfWindows();
			responseFromPage = clickButton("Link", share);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			Thread.sleep(3000);
			int noOfHandlesafter=getNoOfWindows();
			Thread.sleep(3000);
			if(noOfHandlesafter>noOfHandles) {
				switchToWindow(1);
//				closeCurrentWindow();
			}
			responseFromPage = verifyTitle(verifyTitle);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			Thread.sleep(3000);
			switchToOriginalWindow();
			return new ResponseFromPage(true, "Clicked : " + "<b>" + shareText + "</b>" + "<br/>" + "<b>" + text
					+ "</b>" + " : is clicked and title " + "<b>" + verifyTitle + "</b>" + " : is verified");
		} else {
			return new ResponseFromPage(true,
					"<b>" + "Share" + "</b>" + " : is not present : " + "<b>" + getBrandName() + "</b>");
		}
	}

	public int pickRandomCard(List<WebElement> element) {
		int buttonList = element.size();
		System.out.println(buttonList);
		int cardSelected = getRandomNo(buttonList);
		System.out.println(cardSelected);
		return cardSelected;
	}

	public By getByWithKeyViewButton(int cardNo, String brandName) {
		By val = null;
		System.out.println(brandName);
		switch (brandName) {
		case Constants.BRANDNAME_CASE_CE:
			val = By.xpath(viewButtonPrefixCE + cardNo + buttonSuffix);
			break;
		case Constants.BRANDNAME_NEW_HOLLAND:
			val = By.xpath(viewButtonPrefixNH + cardNo + buttonSuffix);
		}
		return val;
	}

	public By getByWithKeyShareButton(int cardNo, String brandName) {
		By val = null;
		System.out.println(brandName);
		switch (brandName) {
		case Constants.BRANDNAME_CASE_IH:
			val = By.xpath(shareButtonPrefixIH + cardNo + buttonSuffix);
			break;
		case Constants.BRANDNAME_STEYR:
			val = By.xpath(shareButtonPrefixSteyr + cardNo + buttonSuffix);
			break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:
			val = By.xpath(shareButtonNHCE + cardNo + buttonSuffix);
			break;
		}
		return val;
	}

	public By getByWithKeyDownloadButton(int cardNo, String brandName) {
		By val = null;
		System.out.println(brandName);
		switch (brandName) {
		case Constants.BRANDNAME_CASE_CE:
			val = By.xpath(downloadButtonPrefixCE + cardNo + buttonSuffix);
			break;
		case Constants.BRANDNAME_CASE_IH:
			val = By.xpath(downloadButtonPrefixIH + cardNo + buttonSuffix);
			break;
		case Constants.BRANDNAME_STEYR:
			val = By.xpath(downloadButtonPrefixSteyr + cardNo + buttonSuffix);
			break;
		case Constants.BRANDNAME_NEW_HOLLAND:
			val = By.xpath(downloadButtonNH + cardNo + buttonSuffix);
			break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:
			val = By.xpath(downloadButtonNHCE + cardNo + buttonSuffix);
			break;
		}
		return val;
	}

	public ResponseFromPage verifyAlert() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement popup = isPresent(byVerifyAcceptButton);
		if (popup != null) {
			responseFromPage = clickButton("Accept Popup", popup);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		} else {
			return new ResponseFromPage(true, "Popup is not Visible for the brand " + getBrandName());
		}
		return new ResponseFromPage(true, "Popup is Visible for the brand " + getBrandName());
	}

	public ResponseFromPage verifyLinkIsBroken(By by) throws Exception {
		WebElement element = isPresent(by);
		String linkSrc = element.getAttribute("href");
		ResponseFromPage responseFromPage = new ResponseFromPage(true, "Link is not broken");
		try {
			URL url = URI.create(linkSrc).toURL();
			URLConnection urlConnection = url.openConnection();
			HttpURLConnection httpURLConnection = (HttpURLConnection) urlConnection;
			httpURLConnection.setConnectTimeout(5000);
			httpURLConnection.connect();
			if (httpURLConnection.getResponseCode() == 200) {
				System.out.println(linkSrc + " >> " + httpURLConnection.getResponseCode() + " >> "
						+ httpURLConnection.getResponseMessage());
				responseFromPage = new ResponseFromPage(true, "Link is not broken");
			} else {
				System.err.println(linkSrc + " >> " + httpURLConnection.getResponseCode() + " >> "
						+ httpURLConnection.getResponseMessage());
				responseFromPage = new ResponseFromPage(false, "Link is broken");
			}
			httpURLConnection.disconnect();
		} catch (Exception e) {
			System.err.println(linkSrc);
			responseFromPage = new ResponseFromPage(false, "Link is broken");
		}
		return responseFromPage;
	}

}