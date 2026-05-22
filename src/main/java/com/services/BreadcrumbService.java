package com.services;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class BreadcrumbService extends ServiceTemplate {

	WebDriver driver;
	WebDriverWait wait;
	String browser;

	public BreadcrumbService(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Configuration
	public String sitecoreTextColor = "White_rgb(255;255;255)", sitecoreColorChange = "Yes",
			frontendUrlCasece = "https://qa103.casece.com/en/automationsite/products",
			frontendUrlCaseIH = "https://qa103.caseih.com/en/automationsite/products",
			frontendUrlNH = "https://qa103.newholland.com/en/automationsite/products",
			frontendUrlNHCE = "https://qa103-ce.newholland.com/en/automationsite/products",
			frontendUrlSteyr = "https://qa103.steyr-traktoren.com/en/trainingsite/agriculture/products",
			breadcrumbType = "type1", verifyDevice = "iPhoneProMax_wh(430;932)";
	// Backend bylocator
	public By bySitecoreProduct = By.xpath("//span[text()='excavators']"),
			bySitecorePresentation = By
					.xpath("//div[@class='scRibbonNavigatorButtonsGroupButtons']//a[text()='Presentation']"),
			bySitecoreDetails = By.xpath("//span[text()='Details']"),
			bySitecoreFinalLayout = By.xpath("//span[text()='Final Layout']"),
			bySitecoreBreadCrumbBar = By.xpath("//div[@class='scTabPage'][2]//div[text()='Breadcrumb Bar']"),
			bySitecoreColorDropdown = By
					.xpath("(//div[@class='scEditor']//select[@class='scContentControl scCombobox'])[1]");
	// Frontend Locators
	public By byVerifyEquipment = By.xpath("//h3[text()='Excavators']"),
			byCloseWarning=By.xpath("//span[@class='icon-wrapper warning alert-message__close']"),
			byVerifySubEquipment = By.xpath("(//h2[@class='product-card__title'])[1]"),
			byBackToProduct = By.xpath("//a[text()='Products Line']"),
			byMobileProduct = By.xpath("(//h3[@class='dashboard-card__title'])"),
			byMobileSubProduct = By.xpath("(//h2[@class='product-card__title'])"),
			byVerifyBreadcrumbMobile = By.xpath("//span[text()='Products Line']"),
			byVerifyColor = By.xpath("//li[contains(@class,'nav-bar__item nav-bar__item--last')]"),
			byVerifyBreadCrumb = By.xpath("//ul[contains(@class,'nav-bar__breadcrumb')]");

	// Local
	public String color, name, elementbreadCrumbText, elementEquipment, elementSubEquipment, elementProductSelect,
			productLineText, productMobileText, subProductMobileText;
	
	public ResponseFromPage closeWarningMessage() throws Exception {
		WebElement closeWarning = isPresent(byCloseWarning);
		if (closeWarning != null) {
			clickJs(closeWarning);
			
		} else {
			return new ResponseFromPage(true, "Warning message is not Visible for the brand " + getBrandName());
		}
		return new ResponseFromPage(true, "Warning message is Visible for the brand " + getBrandName());
	}

	public ResponseFromPage applyColorChanges() throws Exception {
		ResponseFromPage responseFromPage;
		String url = Constants.SITECORE_URL;
		if (sitecoreColorChange.equals("Yes")) {
//			responseFromPage = enableBackend();
//			if (!responseFromPage.isTrue())
//				return responseFromPage;
			responseFromPage = reachAutomationSite();
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = openAnyNode("Home");
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = openAnyNode("products");
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = selectproductFromBackend();
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = selectColorFromDropDown();
			if (!responseFromPage.isTrue())
				return responseFromPage;
			return new ResponseFromPage(true,
					"sitecore content editor is opened successfully with the following url: \r\n"+ "</br>" + "<a href=\"" + url
							+ "\">" + url + "</a>" + "</br>" + "Color change is applied successfully ");
		} else {
			return new ResponseFromPage(true, "Color change is not applicable for this brand " + getBrandName());
		}
	}

	private ResponseFromPage selectproductFromBackend() throws Exception {
		ResponseFromPage responseFromPage;
		if (sitecoreColorChange.equals("Yes")) {
			WebElement selectProduct = isVisible(bySitecoreProduct);
			if (selectProduct != null) {
				responseFromPage = clickButton("Product", selectProduct);
				if (!responseFromPage.isTrue())
					return responseFromPage;
			}
			responseFromPage = approveIfNotApproved("product", bySitecoreProduct);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = clickButton("Lock and Edit", Constants.BY_SITECORE_LOCK_AND_EDIT);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			return new ResponseFromPage(true, "Subproduct is selected for this brand." + getBrandName());
		} else {
			return new ResponseFromPage(true,
					"Subproduct selection is not applicable for this brand " + getBrandName());
		}

	}

	// Select Color From DropDown
	private ResponseFromPage selectColorFromDropDown() throws Exception {
		String key = "BreadCrumb";
		if (sitecoreColorChange.equals("Yes")) {
			String name;
			ResponseFromPage responseFromPage;
			boolean isSwitchFrame;
			responseFromPage = clickButton("Presentation", bySitecorePresentation);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			Thread.sleep(1000);
			responseFromPage = clickButton("Details", bySitecoreDetails);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			Thread.sleep(1000);
			isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
			if (!isSwitchFrame)
				return new ResponseFromPage(false,
						"save and approval for the item " + key + " failed: cannot switch to parent iframe");
			isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
			if (!isSwitchFrame)
				return new ResponseFromPage(false,
						"save and approval for the item " + key + " failed: cannot switch to child iframe");
			responseFromPage = clickButton("Final Layout", bySitecoreFinalLayout);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = clickButton("Select BreadCrumb Bar", bySitecoreBreadCrumbBar);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			returnToDefaultContent();
			Thread.sleep(1000);
			isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
			if (!isSwitchFrame)
				return new ResponseFromPage(false,
						"save and approval for the item " + key + " failed: cannot switch to parent iframe");
			isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_CONTROL_PROPERTIES_IFRAME);
			if (!isSwitchFrame)
				return new ResponseFromPage(false,
						"save and approval for the item " + key + " failed: cannot switch to parent iframe");
			System.out.println("******Focus is in Control Properties frame******");
			Thread.sleep(1000);
			// Text color selection from backend
			name = getNameOrColor(sitecoreTextColor, "name");
			responseFromPage = selectFromDropdownList("text color", bySitecoreColorDropdown, name);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			responseFromPage = clickButton("OK", By.xpath("//input[@value='OK']"));
			if (!responseFromPage.isTrue())
				return responseFromPage;
			returnToDefaultContent();
			Thread.sleep(1000);
			isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
			if (!isSwitchFrame)
				return new ResponseFromPage(false,
						"save and approval for the item " + key + " failed: cannot switch to parent iframe");
			isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
			if (!isSwitchFrame)
				return new ResponseFromPage(false,
						"save and approval for the item " + key + " failed: cannot switch to child iframe");
			responseFromPage = clickButton("OK", By.xpath("//button[@id='OK']"));
			if (!responseFromPage.isTrue())
				return responseFromPage;
			returnToDefaultContent();
			responseFromPage = saveAndApprove("BreadCrumb Bar");
			if (!responseFromPage.isTrue())
				return responseFromPage;
			if (!isSwitchFrame)
				return new ResponseFromPage(false,
						"save and approval for the item " + key + " failed: cannot switch to default content");
			return new ResponseFromPage(true,
					"Color " + sitecoreTextColor + " is Selected from backend for component " + key + " successfully");
		} else {
			return new ResponseFromPage(true, "Color change not applicable for this brand " + getBrandName());
		}

	}

	///////////////////////// Frontend
	public String getUrl(String brandName) {
		String url = null;
		switch (brandName) {
		case Constants.BRANDNAME_CASE_CE:
			url = frontendUrlCasece;
			break;
		case Constants.BRANDNAME_CASE_IH:
			url = frontendUrlCaseIH;
			break;
		case Constants.BRANDNAME_NEW_HOLLAND:
			url = frontendUrlNH;
			break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:
			url = frontendUrlNHCE;
			break;
		case Constants.BRANDNAME_STEYR:
			url = frontendUrlSteyr;
			break;
		}
		return url;
	}

	public ResponseFromPage navigateToFrontendApplication(String Url) throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToAppsInNewTab(Url);
		return responseFromPage;
	}

	public ResponseFromPage verifyBreadcrumb() throws Throwable {
		ResponseFromPage responseFromPage;
		Thread.sleep(5000);
		// Equipment
		if (breadcrumbType.equals("type1")) {// Color Validation
			WebElement equipment = isPresent(byVerifyEquipment);
			responseFromPage = clickButton("Equipment", equipment);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			elementEquipment = equipment.getText();
			responseFromPage = getColorTextFromFrontEnd();
			if (!responseFromPage.isTrue())
				return responseFromPage;
			Thread.sleep(5000);
			// SubEquipment
			WebElement subEquipment = isPresent(byVerifySubEquipment);
			responseFromPage = clickButton("sub equipment", byVerifySubEquipment);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			elementSubEquipment = subEquipment.getText();
			Thread.sleep(10000);
			WebElement breadCrumbBar = isPresent(byVerifyBreadCrumb);
			if (breadCrumbBar != null) {
				elementbreadCrumbText = breadCrumbBar.getText();
				System.out.println(elementbreadCrumbText + " ********BreadCrumb Present in FrontEnd********");
			} else {
				return new ResponseFromPage(true,
						"Color verification is not applicable for this brand " + getBrandName());
			}
			// Back to product pages
			scrollToTop();
			Thread.sleep(7000);
			WebElement backToProduct = isVisible(byBackToProduct);
			productLineText = getText(backToProduct);
			Thread.sleep(7000);
			responseFromPage = clickButton("Back to Product", byBackToProduct);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			return new ResponseFromPage(true, "Clicked on Product: " +"<b>"+ elementEquipment +"</b>"+ "</br>"
					+ "And Color is present: " +"<b>"+ sitecoreTextColor +"</b>"+ "</br>" + "Clicked on SubProduct: "
					+"<b>"+ elementSubEquipment + "</b>"+"<br/>" + " And BreadCrumb is present: "+"<b>" + elementbreadCrumbText +"</b>"+ "</br>"
					+ "Clicked on Product Line: " +"<b>"+ productLineText + "</b>"+"</br>" + " and Navigated Back to Product pages");
		}
		if (breadcrumbType.equals("type2")) {// No Color Validation
			Thread.sleep(7000);
			WebElement equipment = isPresent(byVerifyEquipment);
			Thread.sleep(7000);
			responseFromPage = clickButton("Equipment", equipment);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			elementEquipment = equipment.getText();
			Thread.sleep(5000);
			// SubEquipment
			WebElement subEquipment = isPresent(byVerifySubEquipment);
			Thread.sleep(7000);
			responseFromPage = clickButton("sub equipment", byVerifySubEquipment);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			elementSubEquipment = subEquipment.getText();
			Thread.sleep(10000);
			WebElement breadCrumbBar = isPresent(byVerifyBreadCrumb);
			if (breadCrumbBar != null) {
				elementbreadCrumbText = breadCrumbBar.getText();
				System.out.println(elementbreadCrumbText + " ********BreadCrumb Present in FrontEnd********");
			}
			scrollToTop();
			Thread.sleep(7000);
			WebElement backToProduct = isVisible(byBackToProduct);
			productLineText = getText(backToProduct);
			Thread.sleep(7000);
			responseFromPage = clickButton("Back to Product", byBackToProduct);
			if (!responseFromPage.isTrue())
				return responseFromPage;
			return new ResponseFromPage(true,
					"Clicked on Product: " +"<b>"+ elementEquipment +"</b>"+ "</br>"
							+ "Color Validation is Not Applicable for this brand " + "</br>" + "Clicked on SubProduct: "
							+"<b>"+ elementSubEquipment +"</b>"+ "<br/>" + " And BreadCrumb is present: " + "<b>"+elementbreadCrumbText
							+ "</b>"+"</br>" + " and Navigated Back to Product pages");
		}
		return new ResponseFromPage(true,
				"Clicked on Product: " +"<b>"+ elementEquipment +"</b>"+ "</br>" + "And Color is present: " +"<b>"+ sitecoreTextColor+"</b>"
						+ "</br>" + "Clicked on SubProduct: "+"<b>" + elementSubEquipment + "</b>"+"<br/>"
						+ " And BreadCrumb is present: " +"<b>"+ elementbreadCrumbText +"</b>"+ "</br>" + "Clicked on Product Line: "
						+ "<b>"+productLineText +"</b>"+ "</br>" + " and Navigated Back to Product pages");

	}

	public ResponseFromPage getColorTextFromFrontEnd() throws Exception {
		ResponseFromPage responseFromPage;
		// Text color
		Thread.sleep(1000);
		color = getNameOrColor(sitecoreTextColor, "color");
		responseFromPage = verifyTextColor(color, "text color", byVerifyColor);
		if (!responseFromPage.isTrue())
			return responseFromPage;
		return responseFromPage;
	}


	public void changeViewToMobileDeviceChrome() {
		Map<String, Object> deviceMetrics = new HashMap<>();
		deviceMetrics.put("width", Integer.parseInt(getMobileDimensions(verifyDevice, "width")));
		deviceMetrics.put("height", Integer.parseInt(getMobileDimensions(verifyDevice, "height")));
		deviceMetrics.put("deviceScaleFactor", 0);
		deviceMetrics.put("mobile", true);
		((ChromeDriver) driver).executeCdpCommand("Emulation.setDeviceMetricsOverride", deviceMetrics);
	}
	public void changeViewToMobileDeviceEdge() {
		Map<String, Object> deviceMetrics = new HashMap<>();
		deviceMetrics.put("width", Integer.parseInt(getMobileDimensions(verifyDevice, "width")));
		deviceMetrics.put("height", Integer.parseInt(getMobileDimensions(verifyDevice, "height")));
		deviceMetrics.put("deviceScaleFactor", 0);
		deviceMetrics.put("mobile", true);
		((EdgeDriver) driver).executeCdpCommand("Emulation.setDeviceMetricsOverride", deviceMetrics);
	}
	public void getDimension() throws Exception {
		if(getBrowser().equals("edge")) {
			Thread.sleep(2000);
			changeViewToMobileDeviceEdge();
		}else{
			Thread.sleep(2000);
			changeViewToMobileDeviceChrome();
		}
	}
	
		public String getBrowser() {
		return browser;
	}
	public void setBrowser(String browser) {
		this.browser = browser;
	}

	public ResponseFromPage verifyBreadcrumbInMobileView() throws Throwable {
		if (breadcrumbType.equals("type1")) {
			WebElement productMobile = isVisible(byMobileProduct);
			Thread.sleep(7000);
			clickByJs("Product", productMobile);
			productMobileText = getText(productMobile);
			Thread.sleep(7000);
			WebElement subProductMobile = isVisible(byMobileSubProduct);
			clickByJs("Sub Product", subProductMobile);
			subProductMobileText = getText(subProductMobile);
			Thread.sleep(5000);
			WebElement elementProductLine = isPresent(byVerifyBreadcrumbMobile);
			if (elementProductLine != null) {
				scrollToTop();
				productLineText = getText(elementProductLine);
				return new ResponseFromPage(true,
						"Clicked on product: " +"<b>"+ productMobileText+"</b>" + "</br>" + "Clicked on Subproduct: "
								+"<b>"+ subProductMobileText +"</b>"+ "</br>"
								+ "BreadCrumb in MobileView contains one navigation link as: " +"<b>"+ productLineText+"</b>");
			} else {
				return new ResponseFromPage(true, "BreadCrumb is not present for this brand " + getBrandName());
			}
		}
		if (breadcrumbType.equals("type2")) {
			Thread.sleep(2000);

			WebElement subProductMobile = isVisible(byMobileSubProduct);
			scrollToElement(subProductMobile);
			Thread.sleep(7000);
			clickByJs("Sub Product", subProductMobile);
			subProductMobileText = getText(subProductMobile);
			Thread.sleep(2000);
			WebElement elementProductLine = isVisible(byVerifyBreadcrumbMobile);
			if (elementProductLine != null) {
				scrollToTop();
				Thread.sleep(1000);
				productLineText = getText(elementProductLine);
				return new ResponseFromPage(true, "Clicked on Subproduct: " +"<b>"+ subProductMobileText +"</b>"+ "</br>"
						+ "BreadCrumb in MobileView contains one navigation link as: " +"<b>"+ productLineText+"</b>");
			} else {
				return new ResponseFromPage(true, "BreadCrumb is not present for this brand " + getBrandName());
			}

		}
		return new ResponseFromPage(true,
				"Clicked on product: " +"<b>"+ productMobileText+"</b>" + "</br>" + "Clicked on Subproduct: " + "<b>"+subProductMobileText+"</b>"
						+ "</br>" + "BreadCrumb in MobileView contains one navigation link as: " + "<b>"+productLineText+"</b>");

	}

}
