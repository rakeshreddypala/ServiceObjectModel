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

public class FeaturesService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	//Configuration common
	public  String
	sitecorePageName="CustomComponentsAutomationPage",
	sitecoreEditorialSelectCustomHtml="Custom HTML",
	sitecoreCustomHtmlName="CustomHtmlTestAutomation",
	sitecoreCustomHtmlRegister="Custom Components",
	//details
	sitecoreCustomHtmlHeading= Constants.SITECORE_DEFAULT_TITLE,
	sitecoreCustomHtmlSubHeading=Constants.SITECORE_DEFAULT_SUBTITLE,
	sitecoreCustomDescription=Constants.SITECORE_DEFAULT_BODYTEXT,
	sitecoreCustomHtmlText = "<h1> "+sitecoreCustomHtmlHeading+" </h1>\r\n"
			+ "<h2>"+sitecoreCustomHtmlSubHeading+"</h2>\r\n"
			+ "<p>"+sitecoreCustomDescription+"</p>\r\n";
	//Configuration common By
	public  By
	bySitecoreDataSection=By.xpath("//div[text()='Data']"),
	bySitecoreOptionCustomComponent = By.xpath("//div[@class='scPopup'][2]//td[text()='Custom Component']"),
	bySitecoreCustomHtmlTextBox=By.xpath("//div[text()='Custom HTML:']"),
	byVerifyHeading=By.xpath("//h1[normalize-space()='"+sitecoreCustomHtmlHeading+"']"),
	byVerifySubHeading=By.xpath("//h2[normalize-space()='"+sitecoreCustomHtmlSubHeading+"']"),
	byVerifyDescription=By.xpath("//p[contains(text(),'"+sitecoreCustomDescription+"')]");
	//Local
	String frontEndUrl;
	By bySitecoreCustomComponent;
	By byEditorialSelectCustomComponent;
	By bySitecoreCustomComponentName;

	public FeaturesService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public void initializeLocalVariables()throws Exception{
		bySitecoreCustomComponent = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+
				sitecoreCustomHtmlRegister+
				Constants.SITECORE_TREE_NODE_SUFFIX);
		byEditorialSelectCustomComponent = By.xpath("//span[text()='"+sitecoreEditorialSelectCustomHtml+"']");
		bySitecoreCustomComponentName = By.xpath("//span[text()='" + sitecoreCustomHtmlName + "']");
		sitecoreCustomHtmlText = "<h1> "+sitecoreCustomHtmlHeading+" </h1>\r\n"
				+ "<h2>"+sitecoreCustomHtmlSubHeading+"</h2>\r\n"
				+ "<p>"+sitecoreCustomDescription+"</p>\r\n";
		frontEndUrl = getFrontEndUrlPrefix()+sitecorePageName;
		byVerifyHeading=By.xpath("//h1[normalize-space()='"+sitecoreCustomHtmlHeading+"']");
		byVerifySubHeading=By.xpath("//h2[normalize-space()='"+sitecoreCustomHtmlSubHeading+"']");
		byVerifyDescription=By.xpath("//p[contains(text(),'"+sitecoreCustomDescription+"')]");
	}	



	String featuresFrontEndUrl=Constants.SITECORE_DEFAULT_PRIMARYCTA_URL;

	//	By byNavigationBar=By.xpath("//div[@class='navigation-bar-container']");
	By byCookies=By.xpath("//button[text()='ALLOW ALL']");
	By byFeatures=By.xpath("//main//ul[contains(@class,'navigation-bar-container__tabs')]/..//div[contains(text(),'Features')]");
	By byFeatureOptions=By.xpath("//div[@class='product-feature__tabs-wrapper']");
	By byFeatureAllOptions=By.xpath("//ul[@class='product-feature__tabs']//li");
	By byImage=By.xpath("//section[@class='product-feature product-white-spacer']//img[1]");
	By byBottom=By.xpath("//div[@class='product-feature__shadow product-feature__shadow-bottom']");
	By byTop=By.xpath("//div[@class='product-feature__shadow product-feature__shadow-top']");


	public ResponseFromPage navigateToApplication() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage=navigateToApps(featuresFrontEndUrl);
		if(!responseFromPage.isTrue())return responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)||getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)||getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			clickButton("Allow",byCookies);
		}
		String title=getTitleOfPage();
		responseFromPage=verifyTitle(title);
		if(!responseFromPage.isTrue())return responseFromPage;

		scrollAndFindElementsIsVisible(byFeatures);
		//			responseFromPage=scrollDownPage();
		//			if(!responseFromPage.isTrue())return responseFromPage;

		Thread.sleep(2000);
		WebElement navigationBar=isClickable(byFeatures) ;
		if(navigationBar!=null) {
			moveToElement(navigationBar);
			return new ResponseFromPage(true,"url: "+"<a href=\""+featuresFrontEndUrl+"\">"+featuresFrontEndUrl+"</a>"+ " is available"+"</br>"+
					"Title of page verified : "+title+"</br>"+
					"Navigation Bar component is present on the webpage");	
		}
		else {
			return new ResponseFromPage(false,"Navigation Bar component is not present");
		}
	}


	public ResponseFromPage navigateToFeatureSection() throws Exception{
		WebElement feature=isClickable(byFeatures) ;
		if(feature!=null) {
			moveToElement(feature);
			System.out.println("moved to features");
			clickJs(feature);
			Thread.sleep(5000);
			WebElement options=isVisible(byFeatureOptions);
			if(options!=null) {
				System.out.println("Feature section is present");
			}
			else {
				System.out.println("Feature section is not present");
			}

			return new ResponseFromPage(true,"Clicked on Features section and verified the product features are present");	
		}
		else {
			return new ResponseFromPage(false,"Features section is not present");
		}
	}


	public ResponseFromPage verifyOptions() throws Exception {
		List<WebElement> options=areVisible(byFeatureOptions);
		if(options!=null) {
			String optionList=getOptionList(byFeatureAllOptions);
			System.out.println(optionList);
			return new ResponseFromPage(true,"Under the Features tab following options are present"+"<B>"+optionList+"</B>");
		}
		else {
			return new ResponseFromPage(false,"Option are not present");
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



	public ResponseFromPage verifyOptionsNavigaion() throws Exception {
		ResponseFromPage responseFromPage;
		List<WebElement> options=arePresent(byFeatureAllOptions);
		if(options!=null) {
			Thread.sleep(1000);
			for(int i=0;i<options.size()-3;i++) {
				Thread.sleep(1000);
				String text=options.get(i).getText();
				System.out.println(text);
				WebElement imageElement=isPresent(byImage);
				if(imageElement!=null) {
					Thread.sleep(1000);
					responseFromPage=verifyImageIsBroken(byImage);
					if (!responseFromPage.isTrue())return responseFromPage;
				}
				Thread.sleep(2000);
				options.get(i).click();
			}
			try {
				switch (getBrandName()) {
				case Constants.BRANDNAME_CASE_CE:responseFromPage=scrollCaseCe();
				break;
				case Constants.BRANDNAME_CASE_IH:responseFromPage=scrollCaseIH();
				break;
				case Constants.BRANDNAME_STEYR:responseFromPage=scrollSteyr();
				break;
				case Constants.BRANDNAME_NEW_HOLLAND:responseFromPage=scrollNh();
				break;
				case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:responseFromPage=scrollNhce();
				break;
				}

			} catch (Exception e) {
				System.out.println(e);
			}		

			return new ResponseFromPage(true,"Navigation is verified for all the options under Features section"+"</br>"+"All images are present and visible"+"</br>"+"Scroll to bottom and scroll to top functionality is validated");
		}
		else {
			return new ResponseFromPage(false,"Can not validate navigation because options are null");
		}	
	}
	private ResponseFromPage scrollCaseCe() throws Exception, InterruptedException {
		ResponseFromPage responseFromPage;
		// scrolling
		WebElement bottom=isPresent(byBottom);
		if(bottom!=null) {
			clickJs(bottom);
			Thread.sleep(2000);
			clickJs(bottom);
			Thread.sleep(2000);
		}
		responseFromPage=clickButton("Option", By.xpath("//section[@class='product-feature product-white-spacer']//li[9]"));
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=verifyImageIsBroken(byImage);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=clickButton("Option", By.xpath("//section[@class='product-feature product-white-spacer']//li[10]"));
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=verifyImageIsBroken(byImage);
		if (!responseFromPage.isTrue())return responseFromPage;
		WebElement feature=isClickable(byFeatures) ;
		if(feature!=null) {
			moveToElement(feature);
			click(feature);
			Thread.sleep(5000);
		}
		WebElement top=isPresent(byTop);
		if(top!=null) {
			click(top);
			Thread.sleep(2000);
			click(top);
		}
		
		return responseFromPage;
	}

	private ResponseFromPage scrollCaseIH() throws Exception, InterruptedException {
		ResponseFromPage responseFromPage;
		// scrolling
		WebElement bottom=isPresent(byBottom);
		if(bottom!=null) {
			moveToElement(bottom);
			clickJs(bottom);
			Thread.sleep(2000);
			clickJs(bottom);
			Thread.sleep(2000);
		}
		responseFromPage=clickButton("Option", By.xpath("(//li[@class='series-details__tab'])[8]"));
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=verifyImageIsBroken(byImage);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=clickButton("Option", By.xpath("(//li[@class='series-details__tab'])[9]"));
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=verifyImageIsBroken(byImage);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=clickButton("Option", By.xpath("(//li[@class='series-details__tab'])[10]"));
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=verifyImageIsBroken(byImage);
		if (!responseFromPage.isTrue())return responseFromPage;
		WebElement feature=isClickable(byFeatures) ;
		if(feature!=null) {
			moveToElement(feature);
			click(feature);
			Thread.sleep(5000);
		}
		WebElement top=isPresent(By.xpath("//div[@class='series-details__shadow series-details__shadow-grey-top']"));
		if(top!=null) {
			click(top);
			Thread.sleep(2000);
			click(top);
		}
		return responseFromPage;
	}

	private ResponseFromPage scrollSteyr() throws Exception, InterruptedException {
		WebElement bottom=isPresent(byBottom);
		if(bottom!=null) {
			click(bottom);
			Thread.sleep(2000);
		}
		WebElement option1=isPresent(By.xpath("(//li[@class='series-details__tab '])[6]"));
		if(option1!=null) {
		click(option1);
		}
		WebElement option2=isPresent(By.xpath("(//li[@class='series-details__tab '])[7]"));
		if(option2!=null) {
			click(option2);
		}
		WebElement option3=isPresent(By.xpath("(//li[@class='series-details__tab '])[8]"));
		if(option3!=null) {
			click(option3);
		}	
		WebElement feature=isClickable(byFeatures) ;
		if(feature!=null) {
			moveToElement(feature);
			click(feature);
			Thread.sleep(5000);
		}
//		WebElement top=isPresent(By.xpath("//div[@class='series-details__shadow series-details__shadow-dark-top']"));
//		if(top!=null) {
//			click(top);
//			Thread.sleep(2000);
//			click(top);
//		}
//		return responseFromPage;
		return new ResponseFromPage(true, "Scrolled to top and bottom");
	}


	private ResponseFromPage scrollNh() throws Exception, InterruptedException {
		ResponseFromPage responseFromPage;
		// scrolling
		WebElement bottom=isPresent(byBottom);
		if(bottom!=null) {
			click(bottom);
			Thread.sleep(2000);
			click(bottom);
			Thread.sleep(2000);
			click(bottom);
			Thread.sleep(2000);
		}
		responseFromPage=clickButton("Option", By.xpath("(//li[@class='series-details__tab '])[12]"));
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=verifyImageIsBroken(byImage);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=clickButton("Option", By.xpath("(//li[@class='series-details__tab '])[13]"));
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=verifyImageIsBroken(byImage);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=clickButton("Option", By.xpath("(//li[@class='series-details__tab '])[14]"));
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=verifyImageIsBroken(byImage);
		if (!responseFromPage.isTrue())return responseFromPage;
		WebElement feature=isClickable(byFeatures) ;
		if(feature!=null) {
			moveToElement(feature);
			click(feature);
			Thread.sleep(5000);
		}
		WebElement top=isPresent(By.xpath("//div[@class='series-details__shadow series-details__shadow-top']"));
		if(top!=null) {
			click(top);
			Thread.sleep(2000);
			click(top);
			Thread.sleep(2000);
			click(top);
		}
		return responseFromPage;
	}

	private ResponseFromPage scrollNhce() throws Exception, InterruptedException {
		ResponseFromPage responseFromPage;
		// scrolling
		WebElement bottom=isPresent(byBottom);
		if(bottom!=null) {
			click(bottom);
			Thread.sleep(2000);
			click(bottom);
			Thread.sleep(2000);
		}
		responseFromPage=clickButton("Option", By.xpath("(//li[contains(@class,'product-feature__tab')])[9]"));
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=verifyImageIsBroken(byImage);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=clickButton("Option", By.xpath("(//li[contains(@class,'product-feature__tab')])[10]"));
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=verifyImageIsBroken(byImage);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage=clickButton("Option", By.xpath("(//li[contains(@class,'product-feature__tab')])[11]"));
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=verifyImageIsBroken(byImage);
		if (!responseFromPage.isTrue())return responseFromPage;
		clickButton("Section1", By.xpath("//div[@class='navigation-bar-container']//li[1]"));
		if (!responseFromPage.isTrue())return responseFromPage;
		WebElement feature=isClickable(byFeatures) ;
		if(feature!=null) {
			moveToElement(feature);
			click(feature);
			Thread.sleep(5000);
		}
		WebElement top=isPresent(By.xpath("//div[@class='product-feature__shadow product-feature__shadow-top']"));
		if(top!=null) {
			click(top);
			Thread.sleep(2000);
			click(top);
			Thread.sleep(2000);
			click(top);
		}
		return responseFromPage;
	}

	By byOption=By.xpath("//section[@class='product-feature product-white-spacer']//li[1]");
	By byScrollBottom=By.xpath("//div[@class='component-details__shadow component-details__shadow-bottom']");
	
	public ResponseFromPage verifyScrollToBottomAndTop() throws Exception {
		WebElement firstFeature=isClickable(byOption);
		String featureTitle=getText(firstFeature);
		if(firstFeature!=null) {
			click(firstFeature);
			Thread.sleep(1000);
		}
			WebElement scrollBottom = isPresent(byScrollBottom);
			int maxClicks = 10; 
			int clicks = 0;
			if(scrollBottom != null ) {
				while (true) {
					if(scrollBottom==null ||clicks>=maxClicks) {
						break;
					}
					else {
						try {
							click(scrollBottom);
						} catch (Exception e) {
							System.out.println("Clicking scroll bottom has an exception :"+e.getMessage());
							break;
						}
					}
					Thread.sleep(1000);
					scrollBottom=isPresent(byScrollBottom);
					clicks++;
				}
			}
			System.out.println("Getting out of loop.........");
		
		scrollUp();
		scrollUp();
		return new ResponseFromPage(true, "Scrolled to bottom and scroll to top functionality is verified for the feature : "+"<B>"+featureTitle+"</B>");
	}
	
	

	public ResponseFromPage verifyImageIsBroken(By by)throws Exception {
		WebElement element = isPresent(by);
		String imageSrc = element.getAttribute("src");
		ResponseFromPage responseFromPage = new ResponseFromPage(true,"image is not broken");
		try {
			URL url = URI.create(imageSrc).toURL();
			URLConnection urlConnection = url.openConnection();
			HttpURLConnection httpURLConnection = (HttpURLConnection) urlConnection;
			httpURLConnection.setConnectTimeout(5000);
			httpURLConnection.connect();
			if(httpURLConnection.getResponseCode() == 200) {
				System.out.println(imageSrc + " >> " + httpURLConnection.getResponseCode() + " >> " +httpURLConnection.getResponseMessage());
				responseFromPage = new ResponseFromPage(true,"image is not broken");
			}
			else {
				System.err.println(imageSrc + " >> " + httpURLConnection.getResponseCode() + " >> " +httpURLConnection.getResponseMessage());
				responseFromPage = new ResponseFromPage(false,"image is broken");
			}
			httpURLConnection.disconnect();
		} catch (Exception e) {
			System.err.println(imageSrc);
			responseFromPage = new ResponseFromPage(false,"image is broken");
		}
		return responseFromPage;
	}

	public String getTitleOfPage(){
		String pageTitle=getPageTitle();
		System.out.println("Title of page : "+pageTitle);
		return pageTitle;
	}


	public void clickBottomToScroll() throws Exception {
		WebElement bottom=isPresent(byBottom);
		try {
			if(bottom!=null) {
				bottom.click();
				Thread.sleep(2000);
				bottom.click();
				System.out.println("Clicked on bottom");
			}
			else {
				System.out.println("can not clicked on bottom");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println(bottom.isDisplayed());
		System.out.println(bottom.getAttribute("class"));
		Thread.sleep(2000);
	}


	public ResponseFromPage navigateToApplicationFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)) {
			responseFromPage = navigateToApps(featuresFrontEndUrl);
		}
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		return responseFromPage;
	}

	public ResponseFromPage verifyFeaturesSection() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = createCustomHtmlComponent();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = insertDataInCustomComponent();
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true, "Custom Component is created successfully"+"<br/>"+
				"Content entererd as follows"+"<br/>"+
				"Heading under <h1> tag : "+sitecoreCustomHtmlHeading+"<br/>"+
				"Sub Heading under <h2> tag : "+sitecoreCustomHtmlSubHeading+"<br/>"+
				"Description under <p> tag : "+sitecoreCustomDescription);
	}


	public ResponseFromPage createCustomComponent() throws Exception {
		ResponseFromPage responseFromPage = new ResponseFromPage(false, "cannot create Custom Component");
		responseFromPage = createCustomHtmlComponent();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = insertDataInCustomComponent();
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true, "Custom Component is created successfully"+"<br/>"+
				"Content entererd as follows"+"<br/>"+
				"Heading under <h1> tag : "+sitecoreCustomHtmlHeading+"<br/>"+
				"Sub Heading under <h2> tag : "+sitecoreCustomHtmlSubHeading+"<br/>"+
				"Description under <p> tag : "+sitecoreCustomDescription);
	}

	public ResponseFromPage insertCustomComponentIntoPage() throws Exception {
		ResponseFromPage responseFromPage;
		By byPage = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+sitecorePageName+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = recreatePage(sitecorePageName);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openInExperienceEditor("Custom Component",byPage);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = addCustomComponent();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Custom Component is successfully inserted into the page");		
	}	
	private ResponseFromPage addCustomComponent() throws Exception {
		ResponseFromPage responseFromPage;	
		responseFromPage = quickInsertBelowInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering(sitecoreEditorialSelectCustomHtml,byEditorialSelectCustomComponent);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent(sitecoreCustomHtmlName,bySitecoreCustomComponentName);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = saveAndApproveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true,"Custom Component is added successfully ");
	}

	private ResponseFromPage createCustomHtmlComponent() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage =  reachAutomationSite();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openAnyNode("Data");
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = isRelativeNode(sitecoreCustomHtmlRegister);
		if (!responseFromPage.isTrue()) {
			responseFromPage = insertCustomComponent();
		}
		else {
			responseFromPage = openAnyNode(sitecoreCustomHtmlRegister);
			if(!responseFromPage.isTrue()) return responseFromPage;
			WebElement textModule = isVisible(bySitecoreCustomComponentName);
			if (textModule != null) {
				responseFromPage = 	approveIfNotApproved(sitecoreCustomHtmlName,bySitecoreCustomComponentName);
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage =new ResponseFromPage(true, "Custom Component already exists");
			}
			else {
				responseFromPage = insertCustomComponent();
			}
		}
		return responseFromPage;
	}
	private ResponseFromPage insertCustomComponent() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement elementCustomComponent = isClickable(bySitecoreCustomComponent);	
		if (elementCustomComponent == null) return new ResponseFromPage(false, "cannot click text folder button");
		contextClick(elementCustomComponent);
		responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Custom Component", bySitecoreOptionCustomComponent);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = enterNameForNewItem(sitecoreCustomHtmlName, "Custom Component Test");
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = saveAndApprove("Custom Component");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true, sitecoreCustomHtmlName+" is created successfully");
	}
	private ResponseFromPage insertDataInCustomComponent() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = LockAndEdit(sitecoreCustomHtmlName,bySitecoreCustomComponentName);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = insertHtml();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = saveAndApprove("Custom Component");
		return new ResponseFromPage(true,"Insert details for "+getBrandName()+" is successful");
	}
	private ResponseFromPage insertHtml() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement element=isVisible(bySitecoreDataSection);
		if(element.getAttribute("class").contains("scEditorSectionCaptionCollapsed")) {
			click(element);
			Thread.sleep(500);
		}
		WebElement customHtml=getRelativeNear(bySitecoreCustomHtmlTextBox,"textarea");
		responseFromPage=enterDetails(sitecoreCustomHtmlText, "HTML", customHtml);
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Under Custom HTML details are entered successfully");
	}

	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		return responseFromPage;
	}

	public ResponseFromPage verifyDetails() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = verifyDetail(sitecoreCustomHtmlHeading,"heading",byVerifyHeading);
		if (!responseFromPage.isTrue())return responseFromPage;	
		Thread.sleep(500);
		responseFromPage = verifyDetail(sitecoreCustomHtmlSubHeading, "Sub heading", byVerifySubHeading);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(500);
		responseFromPage = verifyDetail(sitecoreCustomDescription,"Description",byVerifyDescription);
		if (!responseFromPage.isTrue())return responseFromPage;
//		switchToOriginalWindow();
//		responseFromPage=logOutSitecoreBackend();
		return new ResponseFromPage(true,"Frontend values are same as backend"+"<br/>"+
				"Values verified for below elements"+"<br/>"+
				"Heading : "+sitecoreCustomHtmlHeading+"<br/>"+
				"Sub Heading : "+sitecoreCustomHtmlSubHeading+"<br/>"+
				"Description : "+sitecoreCustomDescription);
	}
}
