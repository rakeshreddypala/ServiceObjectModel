package com.services;

import java.awt.Color;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.controls.SeleniumControls;
import com.data.ExcelAccess;
import com.utils.Constants;
import com.utils.ResponseFromPage;
import com.utils.SitecoreCredentials;
import com.utils.specificationTableUtility.Specs;

public class ServiceTemplate extends SeleniumControls {
	WebDriver driver;
	String brandName;
	String sitecoreAutomationSite;
	String sitecoreAccountType;
	boolean signInStatus;
	public  static boolean caseCESignIn;
	public  static boolean caseIHSignIn;
	public  static boolean SteyrSignIn;
	public  static boolean NHSignIn;
	public  static boolean NHCESignIn;
	public String userType;
	public String initialStylePane1;
	public String initialStylePane2;
	public String initialStylePane3;
	public Set<Cookie> s;
	public int noOfWindowsInitial;
	public ServiceTemplate(WebDriver driver) {
		super(driver);
		this.driver = driver;
	}
	//Title
	public ResponseFromPage verifyTitle(String title) {	
		if(verifyPageTitle(title)==true) {
			System.out.println(title);
			return new ResponseFromPage(true,"Title verified: "+title);
		}
		else {
			return new ResponseFromPage(false,"Title doesnot match Expected title: "+title+" Actual title: "+getPageTitle());
		}
	}
	public ResponseFromPage verifyPartOfTitle(String title) {
		String pageTitle = getPageTitle();
		if(pageTitle!=null&&pageTitle.contains(title)) {
			return new ResponseFromPage(true,"Title verified: "+title);
		}
		else {
			return new ResponseFromPage(false,"Wrong title: "+title);
		}
	}
	public ResponseFromPage getTitle() {
		if(getPageTitle()!=null) {
			return new ResponseFromPage(true,"Page title is "+getPageTitle());
		}
		else {
			return new ResponseFromPage(false,"title doesnot exist");
		}
	}
	
	public ResponseFromPage verifyTitleOfActiveWindow(String title)throws Exception {
		switchToActiveWindow();
		Thread.sleep(1000);
		if(verifyPageTitle(title)==true) {
			return new ResponseFromPage(true,"Title verified: "+title);
		}
		else {
			return new ResponseFromPage(false,"Wrong title: "+title);
		}
	}
	//Windows Actions
	public ResponseFromPage browseBack(String previousPageUrl) throws Exception {
		browseBack();
		Thread.sleep(2000);
		boolean isUrl = isUrl(previousPageUrl);
		if(isUrl==true) {
			return new ResponseFromPage(true,"Successfully switched back to: "+previousPageUrl);
		}
		else {
			return new ResponseFromPage(false,"Unable to switch  back to: "+previousPageUrl);
		}
	}
	public ResponseFromPage browseBackWithoutUrl() throws Exception {
		browseBack();
		Thread.sleep(2000);
		boolean isUrl = true;
		if(isUrl==true) {
			return new ResponseFromPage(true,"Successfully switched back ");
		}
		else {
			return new ResponseFromPage(false,"Unable to switch  back to: ");
		}
	}
	public ResponseFromPage refreshPage(String title)throws Exception {
		refresh();
		Thread.sleep(1000);
		if(verifyPageTitle(title)==true) {
			return new ResponseFromPage(true,"Page refreshed and Title verified: "+title);
		}
		else {
			return new ResponseFromPage(false,"Page cannot be refreshed Wrong title: "+title);
		}
	}
	public ResponseFromPage verifyTitleOfOriginalWindow(String title)throws Exception {
		switchToOriginalWindow();
		Thread.sleep(1000);
		if(verifyPageTitle(title)==true) {
			return new ResponseFromPage(true,"Title verified: "+title);
		}
		else {
			return new ResponseFromPage(false,"Wrong title: "+title);
		}
	}
	public ResponseFromPage navigateToApps(String url) {
		boolean isUrl = false;
		try {
			navigateToApp(url);
			isUrl = isUrl(url);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		if(isUrl==true) {
			return new ResponseFromPage(true,"url: "+"<a href=\""+url+"\">"+url+"</a>"+ " is available");
		}
		else {
			return new ResponseFromPage(false,"url: "+"<a href=\""+url+"\">"+url+"</a>"+ " is not valid");
		}
	}
	public ResponseFromPage navigateToAppsInNewTab(String url) {
		boolean isUrl = false;
		try {
			navigateToAppInNewTab(url);
			isUrl = isUrl(url);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		if(isUrl==true) {
			return new ResponseFromPage(true,"url: "+"<a href=\""+url+"\">"+url+"</a>"+ " is available");
		}
		else {
			return new ResponseFromPage(false,"url: "+"<a href=\""+url+"\">"+url+"</a>"+ " is not valid");
		}
	}
	//Send Keys
	public ResponseFromPage  enterDetails(String details,String key,By by)throws Exception {
		WebElement element = isClickable(by);
		if(element!=null){
			if(driver.toString().contains("firefox")) {
				click(element);
				Thread.sleep(2000);
				clickControlAndChar('a');
			}
			else {
				click(element);
				clickControlAndChar('a');
			}
			sendKeys(details);
			return new ResponseFromPage(true,key+":"+details+" is entered");
		}
		else {
			return new ResponseFromPage(false,key+" cannot be clicked");
		}
	}
	public ResponseFromPage  enterDetails(String details,String key,WebElement element)throws Exception {
		if(element!=null){
			if(driver.toString().contains("firefox")) {
				click(element);
				Thread.sleep(2000);
				clickControlAndChar('a');				
			}
			else {
				click(element);
				clickControlAndChar('a');
			}
			sendKeys(details);
			return new ResponseFromPage(true,key+":"+details+" is entered");
		}
		else {
			return new ResponseFromPage(false,key+" cannot be clicked");
		}
	}
	//Click Button
	public ResponseFromPage clickButton(String key,By by) throws Exception {
		WebElement element = isClickable(by);
		if(element!=null){
			try {
				click(element);
				return new ResponseFromPage(true,key+" button is clicked");
			} catch (Exception e) {	
				if(clickByJs(key,element).isTrue()) {
					return new ResponseFromPage(true,key+" button is clicked");
				}
				else {
					return new ResponseFromPage(false,key+" button cannot be clicked because of following exception: "+(e.getMessage().contains("intercepted")?"intercept":e.getMessage().replaceAll("<", " ")));
				}			
			}
			
		}
		else {
			return new ResponseFromPage(false,key+" button cannot be clicked");
		}			
	}
	public ResponseFromPage clickButton(String key,WebElement elementFrom) throws Exception {
		WebElement element = isClickable(elementFrom);
		if(element!=null){
			try {
				click(element);
				return new ResponseFromPage(true,key+" button is clicked");
			} catch (Exception e) {
				if(clickByJs(key,elementFrom).isTrue()) {
					return new ResponseFromPage(true,key+" button is clicked");
				}
				else {
					return new ResponseFromPage(false,key+" button cannot be clicked because of following exception: "+(e.getMessage().contains("intercepted")?"intercept":e.getMessage().replaceAll("<", " ")));
				}
				
			}
		}
		else {
			return new ResponseFromPage(false,key+" button cannot be clicked");
		}			
	}
	protected ResponseFromPage clickByJs(String key,WebElement element) throws Exception {
		boolean isExecutionSuccess;
		isExecutionSuccess=clickJs(element);
		if(isExecutionSuccess) {
			return new ResponseFromPage(true,key+" button is clicked");
		}
		else {
			return new ResponseFromPage(false,key+" button cannot be clicked");
		}
	}
	public ResponseFromPage clickByJs(String key,By by) throws Exception {
		boolean isExecutionSuccess;
		WebElement element = isPresent(by);
		if(element==null)
			return new ResponseFromPage(false,key+" button cannot be clicked because the button is not present");
		isExecutionSuccess=clickJs(element);
		if(isExecutionSuccess) {
			return new ResponseFromPage(true,key+" button is clicked");
		}
		else {
			return new ResponseFromPage(false,key+" button cannot be clicked");
		}
	}
	//To be deleted
	public ResponseFromPage clickDropDown(String key,By by) throws Exception {
		if(key.isBlank()||key.isEmpty())
		{
			return new ResponseFromPage(true,key+" empty is selected");
		}
		WebElement element = isClickable(by);
		if(element!=null){
			click(element);
			return new ResponseFromPage(true,key+" is selected");
		}
		else {
			return new ResponseFromPage(false,key+" cannot be selected");
		}			
	}
	//To be deleted
	public ResponseFromPage isElementVisible(String key,By by) throws Exception {
		WebElement element = isClickable(by);
		if(element!=null){

			return new ResponseFromPage(true,key+" button is visible");
		}
		else {
			return new ResponseFromPage(false,key+" button cannot be visible");
		}			
	}
	//Select
	public ResponseFromPage selectFromDropdownList(String key,By by,String option ) throws Exception {
		boolean isSelectionSuccess = false;
		WebElement element = isPresent(by);
		if(element==null){
			return new ResponseFromPage(false,key+" select dropdown is not available");
		}
		isSelectionSuccess = selectFromDropdown(element,option);
		if(isSelectionSuccess) {
			return new ResponseFromPage(true,option+" is selected successfully");
		}
		else {
			return new ResponseFromPage(false,option+" cannot be selected");
		}
	}

	public ResponseFromPage moveToTop() {
		scrollTop();
		return new ResponseFromPage(true,"Scolling to top");
	}
	//Move to element and click on it
	public ResponseFromPage moveAndClick(String key,By by) throws Exception {
		WebElement element = isClickable(by);
		if(element!=null){
			moveToElement(element);
			click(element);
			return new ResponseFromPage(true,key+" button is clicked");
		}
		else {
			return new ResponseFromPage(false,key+" button cannot be clicked");
		}			
		}
	public ResponseFromPage moveAndClickJs(String key,By by) throws Exception {
		WebElement element = isClickable(by);
		if(element!=null){
			moveToElement(element);
			clickJs(element);
			return new ResponseFromPage(true,key+" button is clicked");
		}
		else {
			return new ResponseFromPage(false,key+" button cannot be clicked");
		}			
		}
	public ResponseFromPage moveAndClickHasStyle(String key,By by) throws Exception {
		WebElement element = isClickable(by);
		if(element!=null){
			moveToElement(element);
			clickHasStyle(element);
			
			return new ResponseFromPage(true,key+" button is clicked");
		}
		else {
			return new ResponseFromPage(false,key+" button cannot be clicked");
		}			
		}
	//Scroll
	public ResponseFromPage scrollDownPage()throws Exception {
		scrollDown();
		return new ResponseFromPage(true,"page scrolled down");
	}
	public ResponseFromPage scrollToTop()throws Exception {
		scrollTop();
		return new ResponseFromPage(true,"page scrolled to top");
	}
	//Configuration related
	public synchronized  void getConfiguration(String path,String sheet,Class<?> className,Object instance) throws Exception{	
		Map<String,String> configVariables = new HashMap<>();
		ExcelAccess xlutil=new ExcelAccess(path);
		int totalrows=xlutil.getRowCount(sheet);	
		for(int i=1;i<=totalrows;i++) { //1
			configVariables.put(xlutil.getCellData(sheet, i, 0),xlutil.getCellData(sheet, i, getBrandNumber()));
		}
		Field[] fields = className.getDeclaredFields();
		for(int i=0;i<fields.length;i++) {
			fields[i].setAccessible(true);
			if (configVariables.containsKey(fields[i].getName())) {
				fields[i].set(instance,configVariables.get(fields[i].getName()));
			}		
		}
	}
	// set the variables to static inorder to copy all the fields from service class to excel sheet
	public void setConfiguration(String path,String sheet,Class<?> className) throws Exception{
		ExcelAccess xlutil=new ExcelAccess(path);	
		Field[] fields = className.getFields();
		for(int i=0;i<fields.length;i++) {
			xlutil.setCellData(sheet, i+1, 0,fields[i].getName());
			fields[i].setAccessible(true);
			xlutil.setCellData(sheet, i+1, 1,(String)fields[i].get(null));		
		}
	}
	//By Locators related
	public synchronized void getByLocators(String path,String sheet,Class<?> className,Object instance) throws Exception{	
		Map<String,String> configVariables = new HashMap<>();
		ExcelAccess xlutil=new ExcelAccess(path);
		int totalrows=xlutil.getRowCount(sheet);	
		for(int i=1;i<=totalrows;i++) { //1
			configVariables.put(xlutil.getCellData(sheet, i, 0),xlutil.getCellData(sheet, i, getBrandNumber()));
		}
		Field[] fields = className.getDeclaredFields();
		for(int i=0;i<fields.length;i++) {
			fields[i].setAccessible(true);
			if (configVariables.containsKey(fields[i].getName())) {
				fields[i].set(instance,By.xpath(configVariables.get(fields[i].getName())));
			}		
		}
	}
	/* set the variables to static in order to copy all the fields from service class to excel sheet 
	 * also make other non required fields to private
	 * now in excel replace By.xpath: with empty string*/
	public void setByLocators(String path,String sheet,Class<?> className) throws Exception{
		ExcelAccess xlutil=new ExcelAccess(path);	
		Field[] fields = className.getFields();
		for(int i=0;i<fields.length;i++) {
			xlutil.setCellData(sheet, i+1, 0,fields[i].getName());
			fields[i].setAccessible(true);
			xlutil.setCellData(sheet, i+1, 1,fields[i].get(null).toString());	// By.xpath("	")
		}
	}
	//Sitecore related
	public ResponseFromPage enableBackend() throws Exception {
		ResponseFromPage responseFromPage;
		switchToWindow(Constants.SITECORE_WINDOW_FOR_BACKEND);
		if(!isBackend()) {
			responseFromPage=navigateToSitecore();
			if (!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage=loginToSitecoreBackend(brandName);
			if (!responseFromPage.isTrue()) return responseFromPage;
		}
		if(isBackend()&&getPageTitle().equals(Constants.SITECORE_HOME_PAGE_TITLE)) {
			responseFromPage=clickButton("Content Editor",Constants.BY_SITECORE_CONTENT_EDITOR_BUTTON);
			if (!responseFromPage.isTrue()) return responseFromPage;
		}	
		String url = Constants.SITECORE_URL;
		if(driver.toString().contains("firefox")) {
			saveInitialContentPaneValues();
			expandContentPane();
		}
		responseFromPage =  closeAnyNode("Content");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = new ResponseFromPage(true,"sitecore content editor is opened successfully with the following url: \r\n"+"<a href=\""+url+"\">"+url+"</a>");
		Thread.sleep(1000);
		return responseFromPage;
	}
	public void saveInitialContentPaneValues() throws Exception{
		WebElement element = isPresent(By.xpath("//div[contains(@class,'splitter-bar splitter-bar-vertical ui-state-default')]"));
		System.out.println("#######initialStylePane1");
		initialStylePane1 = getAttribute(element,"style");
		System.out.println(initialStylePane1);
		//
		element = isPresent(By.xpath("(//div[contains(@class,'splitter-pane')])[1]"));
		System.out.println("#######nitialStylePane2");
		initialStylePane2 = getAttribute(element,"style");
		System.out.println(initialStylePane2);
		//
		element = isPresent(By.xpath("(//div[contains(@class,'splitter-pane')])[2]"));
		System.out.println("#######initialStylePane3");
		initialStylePane3 = getAttribute(element,"style");
		System.out.println(initialStylePane3);
	}
	public void expandContentPane() throws Exception{
		WebElement element = isPresent(By.xpath("//div[contains(@class,'splitter-bar splitter-bar-vertical ui-state-default')]"));
		String value = initialStylePane1.replace("left: 200px;", "left: 429px;");
		//"position: absolute; user-select: none; z-index: 100; cursor: e-resize; left: 200px; height: 737px;"
		setAttribute(element, "style", value);
		System.out.println("#######initialStylePane1 style after expand");
		System.out.println(getAttribute(element,"style"));
		//####
		element = isPresent(By.xpath("(//div[contains(@class,'splitter-pane')])[1]"));
		value = initialStylePane2.replace("width: 200px;", "width: 429px;");
		//"position: absolute; z-index: 1; left: 0px; width: 200px; height: 737px;"
		setAttribute(element, "style", value);
		System.out.println("#######initialStylePane2 style after expand");
		System.out.println(getAttribute(element,"style"));
		//##
		element = isPresent(By.xpath("(//div[contains(@class,'splitter-pane')])[2]"));
		value = initialStylePane3.replace("left: 203px;", "left: 432px;").replace("width: 1715px;","width: 1478px;");
		//position: absolute; z-index: 1; left: 203px; width: 1715px; height: 737px;
		setAttribute(element, "style", value);
		System.out.println("#######initialStylePane3 style after expand");
		System.out.println(getAttribute(element,"style"));
	}
	public void contractContentPane() throws Exception{
		WebElement element = isPresent(By.xpath("//div[contains(@class,'splitter-bar splitter-bar-vertical ui-state-default')]"));
		setAttribute(element, "style", initialStylePane1);
		System.out.println("#######initialStylePane1 style after contract");
		System.out.println(getAttribute(element,"style"));
		//
		element = isPresent(By.xpath("(//div[contains(@class,'splitter-pane')])[1]"));
		setAttribute(element, "style", initialStylePane2);
		System.out.println("#######initialStylePane2 style after contract");
		System.out.println(getAttribute(element,"style"));
		//
		element = isPresent(By.xpath("(//div[contains(@class,'splitter-pane')])[2]"));
		setAttribute(element, "style", initialStylePane3);
		System.out.println("#######initialStylePane3 style after contract");
		System.out.println(getAttribute(element,"style"));
	}
	public ResponseFromPage logOutSitecoreBackend()throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = new ResponseFromPage(false,"failed to logout sitecore");
		responseFromPage=clickButton("Log Out",Constants.BY_SITECORE_LOGOUT_BUTTON);
		if (!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Sitecore logout is successfull");
	}
	public  ResponseFromPage logOutSitecoreBackendAtEnd()throws Exception {
		ResponseFromPage responseFromPage;
		switchToOriginalWindow();
		responseFromPage = new ResponseFromPage(false,"failed to logout sitecore");
		if(isBackend()) {
			responseFromPage=clickButton("Log Out",Constants.BY_SITECORE_LOGOUT_BUTTON);
			if (!responseFromPage.isTrue()) return responseFromPage;
		}
		return new ResponseFromPage(true,"Sitecore logout is successfull");
	}
	public ResponseFromPage reachAutomationSite() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage =  openAnyNode("Content");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =  openBrandNode();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =  openAnyNode(sitecoreAutomationSite);
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Automation site folder is opened successfully"); 
	}
	public ResponseFromPage reachAutomationSite(String site) throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage =  openAnyNode("Content");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =  openBrandNode();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =  openAnyNode(site);
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Automation site folder is opened successfully"); 
	}	
	public ResponseFromPage loginContentHub() throws Exception {
		ResponseFromPage responseFromPage;
		navigateToAppInNewTab(Constants.CONTENT_HUB_LOGIN_URL);
		responseFromPage = verifyTitle(Constants.SITECORE_CONTENTEHUB_PAGE_TITLE);
		if(!responseFromPage.isTrue()) {
		responseFromPage = verifyTitle(Constants.SITECORE_CONTENTEHUB_PAGE_TITLE_BEFORE_LOGIN);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = enterDetails(Constants.CONTENT_HUB_LOGIN_USERNAME,
										"Content hub login username",
										Constants.BY_SITECORE_CONTENTHUB_USERNAME);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = enterDetails(Constants.CONTENT_HUB_LOGIN_PASSWORD,
										"Content hub login password",
										Constants.BY_SITECORE_CONTENTHUB_PASSWORD);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = clickButton("content hub sign in",Constants.BY_SITECORE_CONTENTHUB_SIGNIN);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = verifyTitle(Constants.SITECORE_CONTENTEHUB_PAGE_TITLE);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		}
		closeCurrentWindow();
		switchToWindow(Constants.SITECORE_WINDOW_FOR_BACKEND);
		if(!isBackend()) return new ResponseFromPage(false, "cannot switch to backend");
		return new ResponseFromPage(true,"logged  into content hub successfully");
	}
	public ResponseFromPage loginContentHubFirefox() throws Exception {
		boolean isSwitchFrame;
		ResponseFromPage responseFromPage;
		//int noOfWindowsInitial = getNoOfWindows();
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to parent iframe");
		responseFromPage = clickButton("Maximise Dam",Constants.BY_DAM_MAXIMIZE);
		if (!responseFromPage.isTrue())return responseFromPage;
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to child iframe");
		Thread.sleep(5000);
		WebElement e = isPresent(Constants.BY_SITECORE_ENTER_NEW_ITEM_DAM_IFRAME);
		String s = getAttribute(e, "src");
		System.out.println("url is "+s);
		Thread.sleep(10000);
		System.out.println("no of initial windows are "+noOfWindowsInitial);
		System.out.println("no of windows are "+ getNoOfWindows());
//		int noOfRetries = 0;
//		while(true) {
//			if(getNoOfWindows()>noOfWindowsInitial||noOfRetries>3) {
//				break;
//			}
//			else {
//				//returnToDefaultContent();
//				isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
//				//if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to parent iframe");
//				//responseFromPage = clickButton("Maximise Dam",Constants.BY_DAM_MAXIMIZE);
//				//if (!responseFromPage.isTrue())return responseFromPage;
//				isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
//				//if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to child iframe");
//				Thread.sleep(5000);
//				noOfRetries++;
//			}
//			
//		}
//		if(noOfRetries>3) {
//			System.out.println("tried for content hub login window for 3 times but not found");
//		}
		if(getNoOfWindows()>noOfWindowsInitial) {
			switchToActiveWindow();
			System.out.println("url after is "+getUrl());
				responseFromPage = enterDetails(Constants.CONTENT_HUB_LOGIN_USERNAME,"Content hub login username",Constants.BY_SITECORE_CONTENTHUB_USERNAME);
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage = enterDetails(Constants.CONTENT_HUB_LOGIN_PASSWORD,"Content hub login password",Constants.BY_SITECORE_CONTENTHUB_PASSWORD);
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage = clickButton("content hub sign in",Constants.BY_SITECORE_CONTENTHUB_SIGNIN);
				if(!responseFromPage.isTrue()) return responseFromPage;	
		}
		Thread.sleep(5000);
		returnToDefaultContent();
		Thread.sleep(1000);
		switchToOriginalWindow();
		Thread.sleep(1000);
		System.out.println("yaha tak tik hey");
		return responseFromPage;
	}
	//Nodes
	public ResponseFromPage openAnyNode(String nodeName)throws Exception  {
		WebElement relativeElement = getRelativeLeft(By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+nodeName+
															  Constants.SITECORE_TREE_NODE_SUFFIX),"img");
		if (relativeElement== null)
			return new ResponseFromPage(false,nodeName+" tree node is not found");
		WebElement element = isElementClickable(relativeElement);
		if(element!=null){
			if(getAttribute(element,"src").contains("collapsed"))
				click(element);
			Thread.sleep(1000);
			return new ResponseFromPage(true,"<b>"+nodeName+"</b>"+" tree node button is clicked");
		}
		else {
			return new ResponseFromPage(false,"<b>"+nodeName+"</b>"+" tree node button cannot be clicked");
		}
	}
	public ResponseFromPage openAnyNode(By by,String nodeName)throws Exception  {
		WebElement relativeElement = getRelativeLeft(by,"img");
		if (relativeElement== null)
			return new ResponseFromPage(false,nodeName+" tree node is not found");
		WebElement element = isElementClickable(relativeElement);
		if(element!=null){
			if(getAttribute(element,"src").contains("collapsed"))
				click(element);
			Thread.sleep(1000);
			return new ResponseFromPage(true,nodeName+" tree node button is clicked");
		}
		else {
			return new ResponseFromPage(false,nodeName+" tree node button cannot be clicked");
		}
	}
	public ResponseFromPage closeAnyNode(String nodeName)throws Exception  {
		WebElement relativeElement = getRelativeLeft(By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+nodeName+
															  Constants.SITECORE_TREE_NODE_SUFFIX),"img");
		if (relativeElement== null)
			return new ResponseFromPage(false,nodeName+" tree node is not found");
		WebElement element = isElementClickable(relativeElement);
		if(element!=null){
			if(getAttribute(element,"src").contains("expanded"))
				click(element);
			Thread.sleep(1000);
			return new ResponseFromPage(true,nodeName+" tree node button is clicked");
		}
		else {
			return new ResponseFromPage(false,nodeName+" tree node button cannot be clicked");
		}
	}	
	public ResponseFromPage closeAnyNode(By by,String nodeName)throws Exception  {
		WebElement relativeElement = getRelativeLeft(by,"img");
		if (relativeElement== null)
			return new ResponseFromPage(false,nodeName+" tree node is not found");
		WebElement element = isElementClickable(relativeElement);
		if(element!=null){
			if(getAttribute(element,"src").contains("expanded"))
				click(element);
			Thread.sleep(1000);
			return new ResponseFromPage(true,nodeName+" tree node button is clicked");
		}
		else {
			return new ResponseFromPage(false,nodeName+" tree node button cannot be clicked");
		}
	}
	public ResponseFromPage openAnyNestedNode(String nodeName)throws Exception  {
		WebElement relativeElement = getRelativeLeft(By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+nodeName+
															  Constants.SITECORE_TREE_NODE_SUFFIX),"img");
		if (relativeElement== null)
			return new ResponseFromPage(false,nodeName+" near  node is not found");
		WebElement relativeElementNested = getRelativeLeft(relativeElement,"img");
		if (relativeElementNested== null)
			return new ResponseFromPage(false,nodeName+" tree node is not found");		
		WebElement element = isElementClickable(relativeElementNested);
		if(element!=null){
			if(getAttribute(element,"src").contains("collapsed"))
				click(element);
			Thread.sleep(1000);
			return new ResponseFromPage(true,nodeName+" tree node button is clicked");
		}
		else {
			return new ResponseFromPage(false,nodeName+" tree node button cannot be clicked");
		}
	}
	public ResponseFromPage openAnyNestedNode(By by,String nodeName)throws Exception  {
		WebElement relativeElement = getRelativeLeft(by,"img");
		if (relativeElement== null)
			return new ResponseFromPage(false,nodeName+" near  node is not found");
		WebElement relativeElementNested = getRelativeLeft(relativeElement,"img");
		if (relativeElementNested== null)
			return new ResponseFromPage(false,nodeName+" tree node is not found");		
		WebElement element = isElementClickable(relativeElementNested);
		if(element!=null){
			if(getAttribute(element,"src").contains("collapsed"))
				click(element);
			Thread.sleep(1000);
			return new ResponseFromPage(true,nodeName+" tree node button is clicked");
		}
		else {
			return new ResponseFromPage(false,nodeName+" tree node button cannot be clicked");
		}
	}
	public ResponseFromPage closeAnyNestedNode(By by,String nodeName)throws Exception  {
		WebElement relativeElement = getRelativeLeft(by,"img");
		if (relativeElement== null)
			return new ResponseFromPage(false,nodeName+" near  node is not found");
		WebElement relativeElementNested = getRelativeLeft(relativeElement,"img");
		if (relativeElementNested== null)
			return new ResponseFromPage(false,nodeName+" tree node is not found");		
		WebElement element = isElementClickable(relativeElementNested);
		if(element!=null){
			if(getAttribute(element,"src").contains("expanded"))
				click(element);
			Thread.sleep(1000);
			return new ResponseFromPage(true,nodeName+" tree node button is clicked");
		}
		else {
			return new ResponseFromPage(false,nodeName+" tree node button cannot be clicked");
		}
	}
	public ResponseFromPage openBrandNode()throws Exception  {
		By by = Constants.BY_SITECORE_CASE_CE_TREE_NODE;
		switch(brandName) {
		case Constants.BRANDNAME_CASE_CE:
			by = Constants.BY_SITECORE_CASE_CE_TREE_NODE;
			break;
		case Constants.BRANDNAME_CASE_IH:
			by = Constants.BY_SITECORE_CASE_IH_TREE_NODE;
			break;
		case Constants.BRANDNAME_STEYR:
			by = Constants.BY_SITECORE_STEYER_TREE_NODE;
			break;
		case Constants.BRANDNAME_NEW_HOLLAND:
			by = Constants.BY_SITECORE_NEW_HOLLAND_TREE_NODE;
			break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:
			by = Constants.BY_SITECORE_NEW_HOLLAND_CONSTRUCTION_TREE_NODE;
			break;	
		}
		WebElement relativeElement = getRelativeLeft(by,"img");
		if (relativeElement== null)
			return new ResponseFromPage(false,brandName+" tree node is not found");
		WebElement element = isElementClickable(relativeElement);
		if(element!=null){
			if(getAttribute(element,"src").contains("collapsed"))
				click(element);
			Thread.sleep(1000);
			return new ResponseFromPage(true,brandName+" tree node button is clicked");
		}
		else {
			return new ResponseFromPage(false,brandName+" tree node button cannot be clicked");
		}
	}
	public ResponseFromPage isRelativeNode(String nodeName)throws Exception {
		WebElement relativeElement = getRelativeLeft(By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+nodeName+
				  											  Constants.SITECORE_TREE_NODE_SUFFIX),"img");
		if (relativeElement== null) {
			return new ResponseFromPage(false,nodeName+" tree node is doesnot exist");
		}
		else {					
			if(getAttribute(relativeElement,"src").contains("noexpand"))
				return new ResponseFromPage(false,nodeName+" tree node is not found");				
			return new ResponseFromPage(true,nodeName+" tree node is found");
		}			
	}
	//brand names
	public void setBrandName(String brandName) {
		this.brandName = brandName;
		setSiteCoreAutomationSite(this.brandName);
		setSitecoreAccountType(this.brandName);
		getSignInStatus(this.brandName);
	}
	public String getBrandName() {
		return brandName;
	}
	public int getBrandNumber() {
		int brandNo = 1;
		switch(brandName) {
		case Constants.BRANDNAME_CASE_CE:
			brandNo=1;
			break;
		case Constants.BRANDNAME_CASE_IH:
			brandNo=2;
			break;
		case Constants.BRANDNAME_STEYR:
			brandNo=3;
			break;
		case Constants.BRANDNAME_NEW_HOLLAND:
			brandNo=4;
			break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:
			brandNo=5;
			break;	
		}
		return brandNo;
	}
	public void setSiteCoreAutomationSite(String brandName) {
		sitecoreAutomationSite = Constants.SITECORE_AUTOMATION_SITE;
		switch(brandName) {
		case Constants.BRANDNAME_CASE_CE:
			sitecoreAutomationSite = Constants.SITECORE_AUTOMATION_SITE_CASE_CE;
			break;
		case Constants.BRANDNAME_CASE_IH:
			sitecoreAutomationSite = Constants.SITECORE_AUTOMATION_SITE_CASE_IH;
			break;
		case Constants.BRANDNAME_STEYR:
			sitecoreAutomationSite = Constants.SITECORE_AUTOMATION_SITE_STEYR;
			break;
		case Constants.BRANDNAME_NEW_HOLLAND:
			sitecoreAutomationSite = Constants.SITECORE_AUTOMATION_SITE_NEW_HOLLAND;
			break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:
			sitecoreAutomationSite = Constants.SITECORE_AUTOMATION_SITE_NEW_HOLLAND_CONSTRUCTION;
			break;	
		}		
	}
	public String getSiteCoreAutomationSite() {
		return sitecoreAutomationSite;		
	}
	public void setSitecoreAccountType(String brandName) {
		sitecoreAccountType = Constants.SITECORE_ACCOUNT_TYPE_CASE_CE;
		switch(brandName) {
		case Constants.BRANDNAME_CASE_CE:
			sitecoreAccountType = Constants.SITECORE_ACCOUNT_TYPE_CASE_CE;
			break;
		case Constants.BRANDNAME_CASE_IH:
			sitecoreAccountType = Constants.SITECORE_ACCOUNT_TYPE_CASE_IH;
			break;
		case Constants.BRANDNAME_STEYR:
			sitecoreAccountType = Constants.SITECORE_ACCOUNT_TYPE_STEYR;
			break;
		case Constants.BRANDNAME_NEW_HOLLAND:
			sitecoreAccountType = Constants.SITECORE_ACCOUNT_TYPE_NEW_HOLLAND;
			break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:
			sitecoreAccountType = Constants.SITECORE_ACCOUNT_TYPE_NEW_HOLLAND_CONSTRUCTION;
			break;	
		}		
	}
	public String getSitecoreAccountType() {
		return sitecoreAccountType;		
	}
	public void getSignInStatus(String brandName) {
		signInStatus = false;
		switch(brandName) {
		case Constants.BRANDNAME_CASE_CE:
			signInStatus = caseCESignIn;
			break;
		case Constants.BRANDNAME_CASE_IH:
			signInStatus = caseIHSignIn;
			break;
		case Constants.BRANDNAME_STEYR:
			signInStatus = SteyrSignIn;
			break;
		case Constants.BRANDNAME_NEW_HOLLAND:
			signInStatus = NHSignIn;
			break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:
			signInStatus = NHCESignIn;
			break;	
		}
	}
	public void setSignInStatus(String brandName) {
		switch(brandName) {
		case Constants.BRANDNAME_CASE_CE:
			caseCESignIn = signInStatus;
			break;
		case Constants.BRANDNAME_CASE_IH:
			caseIHSignIn = signInStatus;
			break;
		case Constants.BRANDNAME_STEYR:
			SteyrSignIn = signInStatus;
			break;
		case Constants.BRANDNAME_NEW_HOLLAND:
			NHSignIn = signInStatus;
			break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:
			NHCESignIn = signInStatus;
			break;	
		}
	}
	//parameters
	public ResponseFromPage enterNameForNewItem(String details,String key) throws Exception {	
		boolean isSwitchFrame;
		ResponseFromPage responseFromPage;
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"entering name for new item "+key+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"entering name for new item "+key+" failed: cannot switch to child iframe");
		responseFromPage=enterDetails(details,key,Constants.BY_SITECORE_ENTER_NEW_ITEM_TEXTBOX);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton(key,Constants.BY_SITECORE_ENTER_NEW_ITEM_OK_BUTTON);
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"entering name for new item "+key+" failed: cannot switch to default content");
		return new ResponseFromPage(true,"entering name for new item: "+ key + "is success");
	}
	public ResponseFromPage editBreadcrumbTitle(String key,By by)throws Exception{
		Thread.sleep(1000);
		ResponseFromPage responseFromPage;
		responseFromPage = clickButton(key,by);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		WebElement LockAndEdit = isVisible(Constants.BY_SITECORE_LOCK_AND_EDIT);
		if(LockAndEdit!=null) {
			responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,LockAndEdit);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		Thread.sleep(1000);
		String details = "Breadcrumb Title of "+key+" for brand "+getBrandName();
		WebElement relativeElement = getRelativeNear(Constants.BY_SITECORE_BREADCRUMB_TITLE,"input");
		responseFromPage=enterDetails(details,details,relativeElement);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		saveAndApprove(details);
		Thread.sleep(1000);
		return new ResponseFromPage(true,details+" is edited successfully");
	}
	public ResponseFromPage editBodyText(String text,String key, By byShowEditor)throws Exception{
		ResponseFromPage responseFromPage ;
		boolean isSwitchFrame;
		responseFromPage = clickButton("Show editor",byShowEditor);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);		
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the body text for the item "+key+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the body text for the item "+key+" failed: cannot switch to child iframe");
		Thread.sleep(1000);
		WebElement elementAddText = isClickable(Constants.BY_SITECORE_RICHTEXT);
		responseFromPage = clickButton("Rich Text",elementAddText);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = enterDetails(text, "Body Text", elementAddText);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Rich text Accept",Constants.BY_SITECORE_RICHTEXT_ACCEPT);
		if (!responseFromPage.isTrue())return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the body text for  the item "+key+" failed: cannot switch to default content");
		return new ResponseFromPage(true,"edititng the body text for  the item "+key+" is  successfull");
	}
	public ResponseFromPage editCTA(String url,String key,String ctaName, By byCTA)throws Exception{
		ResponseFromPage responseFromPage ;
		boolean isSwitchFrame;
		responseFromPage = clickButton("Insert external Link", byCTA);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);		
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the "+ ctaName+" cta for the item "+key+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the "+ ctaName+" cta for the item "+key+" failed: cannot switch to child iframe");
		Thread.sleep(1000);
		responseFromPage = enterDetails(ctaName+" CTA description", ctaName+" CTA description", Constants.BY_SITECORE_EXTERNAL_LINK_DESCRIPTION);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = enterDetails(url, ctaName+" url", Constants.BY_SITECORE_EXTERNAL_LINK_URL);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Insert "+ctaName+" CTA",Constants.BY_SITECORE_EXTERNAL_LINK_INSERT);
		if (!responseFromPage.isTrue())return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the "+ ctaName+" cta for the item "+key+" failed: cannot switch to default content");
		return new ResponseFromPage(true,"edititng the "+ ctaName+" cta for the item "+key+" is  successfull");
	}
	//verify parameters
	public ResponseFromPage verifyDetail(String verifyWith, String name,  By by) throws Exception {
		ResponseFromPage responseFromPage = new ResponseFromPage(true,name + " matches the text "+verifyWith);
		WebElement verifyDetail = isVisible(by);
		if(verifyDetail!=null) {
			String text = getText(verifyDetail);
			System.out.println(text);
			if(!text.equalsIgnoreCase(verifyWith)) {			
				return new ResponseFromPage(false,name+" text doesnot match "+verifyWith);
			}
		}
		else{			
			return new ResponseFromPage(false,"cannot find the element "+name);
		}
		return responseFromPage ;
	}
	public ResponseFromPage verifyCTA(String title,String key,String ctaName, By byCTA)throws Exception{
		ResponseFromPage responseFromPage = new ResponseFromPage(true,key+" "+ctaName+" cta link is verified successfully");
		int windowsBefore;
		int windowsAfter;
		windowsBefore = getNoOfWindows();
		responseFromPage = clickByJs(key+" "+ctaName+" cta",byCTA);
		if (!responseFromPage.isTrue())return responseFromPage;
		windowsAfter = getNoOfWindows();
		if(windowsAfter>windowsBefore) {
			responseFromPage = verifyTitleOfActiveWindow(title);
			if (!responseFromPage.isTrue())return responseFromPage;
		}
		else{
			responseFromPage = verifyTitle(title);
			if (!responseFromPage.isTrue())return responseFromPage;
		}
		return responseFromPage ;
	}
	public ResponseFromPage verifyBackgroundColor(String verifyWith, String name,  By by) throws Exception {
		ResponseFromPage responseFromPage = new ResponseFromPage(true,name + " matches the color "+verifyWith);
		WebElement verifyDetail = isVisible(by);
		Color actualColor;
		Color expectedColor;
		if(verifyDetail!=null) {
			String cssValue = verifyDetail.getCssValue("background-color");
			actualColor = parseColor(cssValue);
			expectedColor = parseColor(verifyWith.strip());
			System.out.println(cssValue);
			System.out.println(actualColor);
			System.out.println(verifyWith);
			System.out.println(expectedColor);
			if(!actualColor.equals(expectedColor)) {			
				return new ResponseFromPage(false,name+" color doesnot match "+verifyWith);
			}
		}
		else{			
			return new ResponseFromPage(false,"cannot find the element "+name);
		}
		return responseFromPage ;
	}
	public ResponseFromPage verifyTextColor(String verifyWith, String name,  By by) throws Exception {
		ResponseFromPage responseFromPage = new ResponseFromPage(true,name + " matches the color "+verifyWith);
		WebElement verifyDetail = isVisible(by);
		Color actualColor;
		Color expectedColor;
		if(verifyDetail!=null) {
			String cssValue = verifyDetail.getCssValue("color");
			actualColor = parseColor(cssValue);
			expectedColor = parseColor(verifyWith);
			System.out.println(cssValue);
			if(!actualColor.equals(expectedColor)) {			
				return new ResponseFromPage(false,name+" color doesnot match "+verifyWith);
			}
		}
		else{			
			return new ResponseFromPage(false,"cannot find the element "+name);
		}
		return responseFromPage ;
	}
	public ResponseFromPage verifyAlignment(String verifyWith, String name,  By by) throws Exception {
		ResponseFromPage responseFromPage = new ResponseFromPage(true,name + " matches the alignment "+verifyWith);
		WebElement verifyDetail = isVisible(by);
		String actualAlignment;
		String expectedAlignment;
		if(verifyDetail!=null) {
			actualAlignment = verifyDetail.getCssValue("text-align");			
			expectedAlignment = verifyWith.toLowerCase();
			if(!actualAlignment.equals(expectedAlignment)) {			
				return new ResponseFromPage(false,name+" alignment doesnot match "+verifyWith);
			}
		}
		else{			
			return new ResponseFromPage(false,"cannot find the element "+name);
		}
		return responseFromPage ;
	}
	public   Color parseColor(String input) {
	    Pattern patternRGB = Pattern.compile("rgb *\\( *([0-9]+), *([0-9]+), *([0-9]+) *\\)");
	    Pattern patternRGBA = Pattern.compile("rgba *\\( *([0-9]+), *([0-9]+), *([0-9]+), *([0-9]+) *\\)");
	    Matcher matcherRGB = patternRGB.matcher(input);
	    Matcher matcherRGBA = patternRGBA.matcher(input);

	    if (matcherRGB.matches()) {
	        return new Color(Integer.valueOf(matcherRGB.group(1)),  // r
	                         Integer.valueOf(matcherRGB.group(2)),  // g
	                         Integer.valueOf(matcherRGB.group(3))); // b 
	    }
	    if (matcherRGBA.matches()) {
	        return new Color(Integer.valueOf(matcherRGBA.group(1)),  // r
	                         Integer.valueOf(matcherRGBA.group(2)),  // g
	                         Integer.valueOf(matcherRGBA.group(3))); // b 
	    }
	    return null;  
	}
	public String getNameOrColor(String input,String parameter) {
		int index =0;
		String color ="";
		String name ="";
		String output ="";
		char[] inputCharList = input.toCharArray();
		for (int i=0;i<input.length();i++) {
			if(inputCharList[i]=='_') {
				index = i;
				break;
			}				
		}
		name = input.substring(0, index);
		color = input.substring(index+1);
		switch(parameter) {
		case "color":
			output = color.replaceAll(";", ",");
			break;
		case "name":
			output = name;
			break;	
		}
		return output;
	}
	public String getMobileDimensions(String input, String parameter) {
		int index = 0;
		String name= "";
		String wh= "";
		String width= "";
		String height= "";
		String output="";
		char[] inputCharList = input.toCharArray();
		for (int i = 0; i < input.length(); i++) {
			if (inputCharList[i] == '_') {
				index = i;
				break;
			}
		}
		name = input.substring(0, index);
		wh= input.substring(index + 1);
		//wh(123;456)
		inputCharList = wh.toCharArray();
		for (int i = 0; i < input.length(); i++) {
			if (inputCharList[i] == ';') {
				index = i;
				break;
			}
		}
		width = wh.substring(3, index);
		height = wh.substring(index+1, wh.length()-1);
		switch (parameter) {
		case "name":
			output = name;
			break;
		case "width":
			output = width;
			break;
		case "height":
			output = height;
			break;	
		}
		return output;
	}
	public String getFrontEndUrlPrefix() throws Exception {
		String frontEndUrlPrefix = Constants.SITECORE_FRONTEND_URL_PREFIX_CASE_CE+
				  sitecoreAutomationSite.replaceAll(" ", "").toLowerCase()+
				  "/";
		switch(brandName) {
		case Constants.BRANDNAME_CASE_CE:
			frontEndUrlPrefix = Constants.SITECORE_FRONTEND_URL_PREFIX_CASE_CE+
			  sitecoreAutomationSite.replaceAll(" ", "").toLowerCase()+
			  "/";
			break;
		case Constants.BRANDNAME_CASE_IH:
			frontEndUrlPrefix = Constants.SITECORE_FRONTEND_URL_PREFIX_CASE_IH+
			  sitecoreAutomationSite.replaceAll(" ", "").toLowerCase()+
		      "/";
			break;
		case Constants.BRANDNAME_STEYR:
			frontEndUrlPrefix = Constants.SITECORE_FRONTEND_URL_PREFIX_STEYR+
		  	  sitecoreAutomationSite.replaceAll(" ", "").toLowerCase()+
		  	  "/"+Constants.SITECORE_FRONTEND_URL_PREFIX_STEYR_AGRICULTURE+
	          "/";
			break;
		case Constants.BRANDNAME_NEW_HOLLAND:
			frontEndUrlPrefix = Constants.SITECORE_FRONTEND_URL_PREFIX_NEW_HOLLAND+
		  	  sitecoreAutomationSite.replaceAll(" ", "").toLowerCase()+
	          "/";
			break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:
			frontEndUrlPrefix = Constants.SITECORE_FRONTEND_URL_PREFIX_NEW_HOLLAND_CONSTRUCTION+
		  	  sitecoreAutomationSite.replaceAll(" ", "").toLowerCase()+
	          "/";
			break;	
		}
		return frontEndUrlPrefix;
	}

	//pages
	public ResponseFromPage createPage(String pageName) throws Exception{
		ResponseFromPage responseFromPage;
		By byNode;
		By byPage = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+pageName+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = reachAutomationSite();
		if(!responseFromPage.isTrue()) return responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			byNode = Constants.BY_SITECORE_AGRICULTURE_NODE;
			responseFromPage =  openAnyNode(Constants.SITECORE_AUTOMATION_AGRICULTURE_NODE);
		}
		else {
			byNode = Constants.BY_SITECORE_HOME_NODE;
			responseFromPage =  openAnyNode(Constants.SITECORE_AUTOMATION_HOME_NODE);
		}
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement page = isVisible(byPage);
		if(page!=null) {
			responseFromPage = 	approveIfNotApproved(pageName, byPage);
			if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true,pageName+" Page already exists");
			}
		responseFromPage = insertPage(byNode,pageName);
		if(!responseFromPage.isTrue()) return responseFromPage;
		return responseFromPage;
	
	}
	public ResponseFromPage recreatePage(String pageName) throws Exception{
		ResponseFromPage responseFromPage;
		By byNode;
		By byPage = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+pageName+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = reachAutomationSite();
		if(!responseFromPage.isTrue()) return responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			byNode = Constants.BY_SITECORE_AGRICULTURE_NODE;
			responseFromPage =  openAnyNode(Constants.SITECORE_AUTOMATION_AGRICULTURE_NODE);
		}
		else {
			byNode = Constants.BY_SITECORE_HOME_NODE;
			responseFromPage =  openAnyNode(Constants.SITECORE_AUTOMATION_HOME_NODE);
		}
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement page = isVisible(byPage);
		if(page!=null) {
			if(getSitecoreAccountType().equals("admin")) {
				responseFromPage = 	approveIfNotApproved(pageName, byPage);
				if(!responseFromPage.isTrue()) return responseFromPage;				
			}
//			responseFromPage = 	approveIfNotApproved(pageName, byPage);
//			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage = deletePage(byPage,pageName);
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage = insertPage(byNode,pageName);
			if(!responseFromPage.isTrue()) return responseFromPage;			
			}
		else {
			responseFromPage = insertPage(byNode,pageName);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		return new ResponseFromPage(true,pageName+" page is recreated successfully");
	
	}
	public ResponseFromPage insertPage(By byHomeNode,String pageName)throws Exception{
		ResponseFromPage responseFromPage;
		WebElement elementHome = isClickable(byHomeNode);
		if(elementHome==null) return new ResponseFromPage(false,"cannot click home/agriculture button");
		contextClick(elementHome);
		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Page",Constants.BY_SITECORE_PAGE);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = enterNameForNewItem(pageName,"Page");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = clickButton("click if collapsed",By.xpath("//div[contains(text(),'Workflow') and@class='scEditorSectionCaptionCollapsed']"));
		//knowingly not logging fail
		WebElement State = isVisible(By.xpath("//div[normalize-space()='State:']/..//table//input"));
		if(State!=null) {
			State.sendKeys("Workflows/CNHI Workflow/Awaiting Approval");
		}
		else {
			return new ResponseFromPage(false,"cannot change approval state");	 
		}		
//		responseFromPage = saveAndApprove("Page");
//		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,pageName+" Page created successfully");
	}
	public ResponseFromPage deletePage(By byPage,String pageName)throws Exception{
		ResponseFromPage responseFromPage;
		WebElement elementPage = isClickable(byPage);
		if(elementPage==null) return new ResponseFromPage(false,"cannot click home/agriculture button");
		contextClick(elementPage);
		responseFromPage = clickButton("delete",Constants.BY_SITECORE_DELETE);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = conformOk("Page");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,pageName+" Page deleted successfully");
	}
	public int countSelfModules(String moduleClass,String selfClass,int currentCount)throws Exception{	
		if(moduleClass.contains(selfClass)) currentCount ++;
		return currentCount;
	}	
	public ResponseFromPage deleteModule(WebElement element)throws Exception {
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		responseFromPage = clickButton("other module",element);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = clickButton("remove button",Constants.BY_SITECORE_EXPERIENCE_EDITOR_REMOVE_COMPONENT_IN_A_PAGE);
		if (!responseFromPage.isTrue())return responseFromPage;
		isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_EXPERIENCE_EDITOR_IFRAME_HOME_RIBBON);
		if(!isSwitchFrame) return new ResponseFromPage(false,"cannot switch to  home ribbon iframe");
		responseFromPage = saveInExperienceEditor();
		if (!responseFromPage.isTrue())return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"cannot switch to default content");
		return new ResponseFromPage(true,"successfully deleted Module");		
	}
	//editorial related
	public ResponseFromPage selectEditorialRendering(String render,By by)throws Exception{
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"reaching editorial frame "+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"reaching editorial frame "+" failed: cannot switch to child iframe");
		responseFromPage = clickButton("Editorial",By.xpath("//span[text()='Editorial']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton(render,by);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("select",Constants.BY_SITECORE_EDITORIAL_SELECT );
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		isSwitchFrame = returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false," failed: cannot switch to  default content");
		Thread.sleep(1000);
		return new ResponseFromPage(true,render+" is selected in editorial frame");		
	}
	public ResponseFromPage selectAssociatedComponent(String component,By by) throws Exception{
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"selecting associtated component "+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"selecting associtated component "+" failed: cannot switch to child iframe");
		responseFromPage = clickButton(component,by);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Ok",Constants.BY_SITECORE_EDITORIAL_OK);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(10000);
		isSwitchFrame = returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false," failed: cannot switch to  default content");
		return new ResponseFromPage(true,component+" is selected in associated frame");
	}
	//generic popup
	public ResponseFromPage createGenericPopup()throws Exception{
		ResponseFromPage responseFromPage;
//		responseFromPage = LockAndEditInExperienceEditor("Generic popup");
//		if(!responseFromPage.isTrue()) return responseFromPage;
//		Thread.sleep(1000);
		responseFromPage = insertGenericPopup();
		return responseFromPage;				
	}
	private ResponseFromPage insertGenericPopup()throws Exception{
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		Thread.sleep(5000);
		responseFromPage = clickByJs("generic popup placeholder",Constants.BY_GENERICPOPUP_PLACEHOLDER);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(5000);
		responseFromPage = clickByJs("Add here",Constants.BY_GENERICPOPUP_ADD_HERE);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"adding the item "+"generic popup"+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"adding the item "+"split module"+" failed: cannot switch to child iframe");
		responseFromPage = clickButton("Generic PopUp",Constants.BY_GENERICPOPUP_OPTION);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = clickButton("select",Constants.BY_GENERICPOPUP_SELECT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		isSwitchFrame = returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false," failed: cannot switch to  default content");
		Thread.sleep(1000);
//		responseFromPage = saveAndApproveInExperienceEditor();
		responseFromPage = saveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Generic popup is created successfully");		
	}
	public ResponseFromPage addHeroBannerIntoGenericPopup() throws Exception {
		ResponseFromPage responseFromPage; 
		WebElement genericPopup = null;
		WebElement genericPopupPlaceHolder = null;
		WebElement genericPopupAddHere = null;
		int action=0;
//		responseFromPage = LockAndEditInExperienceEditor("Generic popup");
//		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		while(true) {
			try {
				genericPopup = isVisible(Constants.BY_GENERICPOPUP,5);
			} catch (Exception e) {
				System.out.println("generic popup visibility has an exception");
			}
			if(genericPopup!=null) {
				Thread.sleep(2000);
				scrollToElement(genericPopup);
				break;
			}
			if(genericPopup==null) {
				arrowDown();
			}
			if(action>10) {
				return new ResponseFromPage(false,"generic popup is not visible");
			}
			action++;		
		}
		action=0;
		while(true) {
			Thread.sleep(2000);
			try {
				genericPopup = isVisible(Constants.BY_GENERICPOPUP,5);
				controlAndClick(genericPopup);
				genericPopupPlaceHolder = isVisible(Constants.BY_GENERICPOPUP_PLACEHOLDER, 5);
				if(genericPopupPlaceHolder==null) {
					WebElement closeButton = isVisible(Constants.BY_GENERICPOPUP_PLACEHOLDER_CLOSE,5);
					if(closeButton!=null)
						controlAndClick(closeButton);
				}
			} catch (Exception e) {
				System.out.println("exception in generic popup control click or close button control and click");
			}
			if(genericPopupPlaceHolder!=null){
				break;
			}
			if(action>3) {
				return new ResponseFromPage(false, "generic popup placehoder is not visible");
			}
			action++;	
		}
//		controlAndClick(genericPopup);
//		genericPopupPlaceHolder = isVisible(Constants.BY_GENERICPOPUP_PLACEHOLDER);
//		if(genericPopupPlaceHolder==null) {
//			return new ResponseFromPage(false, "generic popup placehoder is not visible");
//		}
		action=0;
		while(true) {
			clickByJs("generic poppup placeholder",genericPopupPlaceHolder);
			genericPopupAddHere = isVisible(Constants.BY_GENERICPOPUP_ADD_HERE,5);
			if(genericPopupAddHere!=null) {
				break;
			}
			if(action>3) {
				return new ResponseFromPage(false, "generic popup add here button is not visible");
			}
			action++;
			
		}
//		responseFromPage = clickByJs("generic popup placeholder",genericPopupPlaceHolder);
//		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = clickByJs("generic popup Add here",genericPopupAddHere);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering("hero banner",Constants.BY_SITECORE_EDITORIAL_SELECT_HEROBANNER);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent(Constants.SITECORE_HEROBANNER_ITEM_NAME,Constants.BY_SITECORE_HEROBANNER_ITEM_NAME);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = saveInExperienceEditor();
//		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true,"hero banner is added successfully into generic popup");	
	}	
	public ResponseFromPage verifyGenericPopup() throws Exception {
		ResponseFromPage responseFromPage;
		Thread.sleep(2000);
		By byGenericPopupFrontEnd = By.xpath("//a[text()='Generic Pop Up']");
		By byGenericPopupClose = By.xpath("//button[contains(@class,'modal-dialog__close-button')]");
		if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND))
			byGenericPopupClose = By.xpath("(//button[contains(@class,'modal-dialog__close-button')])[2]");
		responseFromPage = clickButton("Generic popup",byGenericPopupFrontEnd);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		try {
			responseFromPage = clickButton("Generic popup close",byGenericPopupClose);
		} catch (Exception e) {
			System.out.println("issue in closting generic popup button "+e.getMessage());
		}
		refresh();
		//if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"generic pop is verified successfully");
	}
	//save approve publish
	public ResponseFromPage save(String key) throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage =  clickButton("Save",By.xpath("//span[text()='Save']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true,"saved and approved the edited component "+key+" successfully");
	}
	public ResponseFromPage conformOk(String key) throws Exception {
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"conform for the item "+key+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"conform for the item "+key+" failed: cannot switch to child iframe");
		responseFromPage=clickButton("OK",Constants.BY_SITECORE_CONFORM_OK);
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"conform for the item "+key+" failed: cannot switch to default content");
		Thread.sleep(1000);
		return new ResponseFromPage(true,"conformed the edited component "+key+" successfully");
	}	
	public ResponseFromPage saveAndApprove(String key) throws Exception {
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		if(driver.toString().contains("firefox")) {
			responseFromPage =  clickByJs("Save",Constants.BY_SITECORE_ENTER_NEW_ITEM_SAVE);
			System.out.println("firefox save is clicked");
			Thread.sleep(15000);
		}
		else {
			responseFromPage =  clickButton("Save",Constants.BY_SITECORE_ENTER_NEW_ITEM_SAVE);
		}
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage =  clickButton("Review",Constants.BY_SITECORE_ENTER_NEW_ITEM_REVIEW);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		if(getSitecoreAccountType().equals("admin")) {
			if(isVisible(Constants.BY_SITECORE_ENTER_NEW_ITEM_APPROVE,10)==null) {
				responseFromPage =	publishItemFromRibbon(key);
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(1000);
				responseFromPage = checkInIfNotCheckedIn(key);
				if(!responseFromPage.isTrue()) return responseFromPage;
				return new ResponseFromPage(true,"saved and approved the edited component "+key+" successfully");
			}				
		}
		responseFromPage =  clickButton("Approve",Constants.BY_SITECORE_ENTER_NEW_ITEM_APPROVE);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"save and approval for the item "+key+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"save and approval for the item "+key+" failed: cannot switch to child iframe");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("OK",By.xpath("//input[@value='OK']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"save and approval for the item "+key+" failed: cannot switch to default content");
		Thread.sleep(1000);
		return new ResponseFromPage(true,"saved and approved the edited component "+key+" successfully");
	}
	public ResponseFromPage approveIfNotApproved(String key, By by) throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = clickButton(key,by);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		if(isVisible(Constants.BY_SITECORE_LOCK_AND_EDIT)==null) {		
			responseFromPage = approve(key);			
		}
		return responseFromPage;
	}	
	public ResponseFromPage approve(String key) throws Exception {
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		responseFromPage =  clickButton("Review",Constants.BY_SITECORE_ENTER_NEW_ITEM_REVIEW);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		if(getSitecoreAccountType().equals("admin")) {
			if(isVisible(Constants.BY_SITECORE_ENTER_NEW_ITEM_APPROVE)==null) {
//				responseFromPage =	publishItemFromRibbon(key);
//				if(!responseFromPage.isTrue()) return responseFromPage;
//				Thread.sleep(1000);
				responseFromPage = checkInIfNotCheckedIn(key);
				if(!responseFromPage.isTrue()) return responseFromPage;
				return new ResponseFromPage(true,"approved the edited component "+key+" successfully");
			}		
		}
		responseFromPage =  clickButton("Approve",Constants.BY_SITECORE_ENTER_NEW_ITEM_APPROVE);
		if(!responseFromPage.isTrue()) return responseFromPage;			
		Thread.sleep(1000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"approval for the item "+key+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"approval for the item "+key+" failed: cannot switch to child iframe");
		responseFromPage=clickButton("OK",By.xpath("//input[@value='OK']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"approval for the item "+key+" failed: cannot switch to default content");
		Thread.sleep(1000);
		return new ResponseFromPage(true,"approved the edited component "+key+" successfully");
	}
	public ResponseFromPage approveInExperienceEditor()throws Exception{
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		if(driver.toString().contains("firefox")) {
			Thread.sleep(20000);
		}
		isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_EXPERIENCE_EDITOR_IFRAME_HOME_RIBBON);
		if(!isSwitchFrame) return new ResponseFromPage(false," approve failed: cannot switch to  iframe");
		Thread.sleep(1000);
		responseFromPage = clickButton("Approve",Constants.BY_SITECORE_EXPERINCE_EDITOR_APPROVE);
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame = returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false," failed: cannot switch to  default content");
		Thread.sleep(1000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"approve failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"approve failed: cannot switch to child iframe");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = clickButton("Ok",Constants.BY_SITECORE_EXPERIENCE_EDITOR_OK);
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame = returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false," failed: cannot switch to  default content");
		Thread.sleep(1000);
		return new ResponseFromPage(true,"approved the edited component in experience editor successfully");
	}
	public ResponseFromPage saveInExperienceEditor() throws Exception {
//		boolean isSwitchFrame;
		WebElement progressIndicator;
		boolean isProgressIndicator;
		ResponseFromPage responseFromPage = new ResponseFromPage(true,"save button is clicked successfully");
		int retryCount=0;
		WebElement element;
		String saveDisable="nothing";
		Thread.sleep(2000);
		//Retry save
		while(true) {
			clickControlAndChar('s');
			Thread.sleep(3000);
			//handling progress indicator
			progressIndicator = isVisible(By.xpath("//div[@class='sc-progressindicator-inner']"));
			if(progressIndicator!=null) {
				isProgressIndicator=isInVisible(progressIndicator);
				if(isProgressIndicator)
				 System.out.println("progress indicator is not visible");
			}
			//check disability of save button
			Thread.sleep(3000);
			try {
				switchToFrameBy(Constants.BY_SITECORE_EXPERIENCE_EDITOR_IFRAME_HOME_RIBBON);
				element = isPresent(By.xpath("//a[@data-sc-id='QuickSave']"));
				saveDisable = getAttribute(element, "class");
				System.out.println(getBrandName()+"## saveDisable string "+saveDisable);
				returnToDefaultContent();
			} catch (Exception e) {
				System.out.println("exception in searching the save button for disability "+e.getMessage());
			}
			if(!saveDisable.contains("disabled")||saveDisable==null) {
				try {
					clickOkInExperienceEditor();
				} catch (Exception e) {
					System.out.println("exception in clicking ok button in exp editor save action"+ e.getMessage());
				}
				returnToDefaultContent();
			}
			if(saveDisable.contains("disabled")||retryCount>3) {
				break;
			}
			retryCount++;
		}

		
//		WebElement saveButton;
//		isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_EXPERIENCE_EDITOR_IFRAME_HOME_RIBBON);
//		if(!isSwitchFrame) return new ResponseFromPage(false," failed: cannot switch to  iframe");
//		Thread.sleep(1000);
//		saveButton = isClickable(Constants.BY_SITCORE_EXPERIENCE_EDITOR_SAVE);
//		if(saveButton!=null) {
//			click(saveButton);
//		}	
//		isSwitchFrame = returnToDefaultContent();
//		if(!isSwitchFrame) return new ResponseFromPage(false," failed: cannot switch to  default content");
		if(retryCount>3) {
			responseFromPage = new ResponseFromPage(false, "save button cannot be clicked after retry");
		}
		return responseFromPage;
	}
	public void retryActionUntilVisibility() {
		while(true) {
			//action
			clickControlAndChar('s');
		}
		
	}
	public ResponseFromPage saveAndApproveInExperienceEditor() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = saveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = approveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"save button is clicked successfully");
	}
	public ResponseFromPage clickOkInExperienceEditor() throws Exception{
		boolean isSwitchFrame;
		ResponseFromPage responseFromPage = new ResponseFromPage(true,"save button is clicked successfully");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"approve failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"approve failed: cannot switch to child iframe");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = clickButton("Ok",By.xpath("//span[text()='OK']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame = returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false," failed: cannot switch to  default content");
		return responseFromPage;
	}
	public ResponseFromPage quickInsertBelowInExperienceEditor()throws Exception {
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		List<WebElement> addHereList;
		By byAddHere = Constants.BY_SITECORE_EXPERIENCE_EDITOR_ADD_HERE_BELOW;
		isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_EXPERIENCE_EDITOR_IFRAME_HOME_RIBBON);
		if(!isSwitchFrame) return new ResponseFromPage(false,"inserting  module into page for "+getBrandName()+" failed: cannot switch to  iframe");
		int actionCount=0;
		//Thread.sleep(5000);
		responseFromPage = clickByJs("add new component",Constants.BY_SITECORE_EXPERIENCE_EDITOR_QUICK_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		while(true){
			isSwitchFrame = returnToDefaultContent();
			if(!isSwitchFrame) return new ResponseFromPage(false," failed: cannot switch to  default content");
			Thread.sleep(3000);
			addHereList = areVisible(By.xpath(Constants.SITECORE_ADD_HERE));
			if(addHereList==null) {
				refresh();
				Thread.sleep(3000);
				isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_EXPERIENCE_EDITOR_IFRAME_HOME_RIBBON);
				if(!isSwitchFrame) return new ResponseFromPage(false,"inserting  module into page for "+getBrandName()+" failed: cannot switch to  iframe");
				responseFromPage = clickByJs("add new component",Constants.BY_SITECORE_EXPERIENCE_EDITOR_QUICK_INSERT);
				if(!responseFromPage.isTrue()) return responseFromPage;
				actionCount++;
			}
			else {
				break;
			}
			if(actionCount>3) {
				break;
			}
		}
		//Thread.sleep(5000);
		byAddHere = By.xpath(Constants.SITECORE_ADD_HERE_PREFIX+"["+addHereList.size()+"]");
		responseFromPage = clickButton("Add here (below)",byAddHere);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true,"inserting component initiated successfully");
	}
	public ResponseFromPage publishItem(String key, By by) throws Exception {
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		WebElement element;
		element = isClickable(by);
		if(element==null) return new ResponseFromPage(false,key+" cannot be clicked");
		contextClick(element);
		Thread.sleep(1000);
		responseFromPage =  clickButton("publish item",Constants.BY_SITECORE_ENTER_NEW_ITEM_PUBLISH_ITEM);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);		
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"publishing the item "+key+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"publishing the item "+key+" failed: cannot switch to child iframe");
		responseFromPage=clickButton("Publish",Constants.BY_SITECORE_ENTER_NEW_ITEM_PUBLISH_BUTTON);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("Close",Constants.BY_SITECORE_ENTER_NEW_ITEM_CLOSE_BUTTON);
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"publishing the item "+key+" failed: cannot switch to default content");
		Thread.sleep(1000);
		return new ResponseFromPage(true,"published the item "+key+" successfully");
	}
	public ResponseFromPage publishItemFromRibbon(String key) throws Exception {
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		responseFromPage =  clickButton("Ribbon Publish",Constants.BY_SITECORE_ENTER_NEW_ITEM_RIBBON_PUBLISH);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =  clickButton("Publish dropdown",Constants.BY_SITECORE_ENTER_NEW_ITEM_PUBLISH);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage =  clickButton("publish item",Constants.BY_SITECORE_ENTER_NEW_ITEM_RIBBON_PUBLISH_ITEM);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);		
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"publishing the item "+key+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"publishing the item "+key+" failed: cannot switch to child iframe");
		responseFromPage=clickButton("Publish",Constants.BY_SITECORE_ENTER_NEW_ITEM_PUBLISH_BUTTON);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("Close",Constants.BY_SITECORE_ENTER_NEW_ITEM_CLOSE_BUTTON);
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"publishing the item "+key+" failed: cannot switch to default content");
		Thread.sleep(1000);
		return new ResponseFromPage(true,"published the item "+key+" successfully");
	}
	public ResponseFromPage checkInIfNotCheckedIn(String key, By by) throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = clickButton(key,by);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = new ResponseFromPage(true, "already checked in the current item "+key);
		if(isVisible(Constants.BY_SITECORE_LOCK_AND_EDIT)==null) {		
			responseFromPage = checkIn(key);			
		}
		return responseFromPage;
	}
	//for admin account
	public ResponseFromPage checkInIfNotCheckedIn(String key) throws Exception{
		ResponseFromPage responseFromPage = new ResponseFromPage(true, "already checked in the current item "+key);
		responseFromPage =  clickButton("Review",Constants.BY_SITECORE_ENTER_NEW_ITEM_REVIEW);
		if(!responseFromPage.isTrue()) return responseFromPage;
		if(isVisible(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHECKIN)!=null) {		
			responseFromPage = checkIn(key);			
		}
		return responseFromPage;
	}
	public ResponseFromPage checkIn(String key) throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage =  clickButton("Review",Constants.BY_SITECORE_ENTER_NEW_ITEM_REVIEW);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage =  clickButton("Check In",Constants.BY_SITECORE_ENTER_NEW_ITEM_CHECKIN);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true,"Checked in the edited component "+key+" successfully");
	}
	public boolean isLockAndEditVisible() throws Exception{
		boolean isVisible = false;
		if(isVisible(Constants.BY_SITECORE_LOCK_AND_EDIT)!=null)
			isVisible = true;
		return isVisible;
		
	}
	public ResponseFromPage LockAndEdit(String key,By by)throws Exception{
		ResponseFromPage responseFromPage ;
		if(driver.toString().contains("firefox")) {
//			responseFromPage = LockAndEditFirefox(key,by);
			Thread.sleep(5000);
//			return responseFromPage;
		}
		WebElement LockAndEdit = null;
		responseFromPage = clickButton(key,by);
		if(!responseFromPage.isTrue()) return responseFromPage;
		if(getSitecoreAccountType().equals("admin")) {
			responseFromPage =  clickButton("Review",Constants.BY_SITECORE_ENTER_NEW_ITEM_REVIEW);
			if(!responseFromPage.isTrue()) return responseFromPage;
			LockAndEdit = isVisible(Constants.BY_SITECORE_RIBBON_LOCK_AND_EDIT);
			if(LockAndEdit!=null) {
				responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,LockAndEdit);
				if(!responseFromPage.isTrue()) return responseFromPage;
			}
		}
		else {
			LockAndEdit = isVisible(Constants.BY_SITECORE_LOCK_AND_EDIT);
			if(LockAndEdit!=null) {
				if(driver.toString().contains("firefox")) {
					Thread.sleep(5000);
				}
				responseFromPage = retryClickUntilExpectedInVisiblity(Constants.SITECORE_LOCK_AND_EDIT,
																	  Constants.BY_SITECORE_LOCK_AND_EDIT,
																	  Constants.BY_SITECORE_LOCK_AND_EDIT);
				if(!responseFromPage.isTrue()) {
					responseFromPage = LockAndEditFirefox(Constants.SITECORE_LOCK_AND_EDIT,Constants.BY_SITECORE_LOCK_AND_EDIT);
				}
				if(!responseFromPage.isTrue()) return responseFromPage;
			}			
		}

		return new ResponseFromPage(true,"it is locked and ready for edit");
	}
	public ResponseFromPage LockAndEditFirefox(String key,By by)throws Exception{
		ResponseFromPage responseFromPage ;
		WebElement LockAndEdit = null;
		//WebElement element = isClickable(by);
		responseFromPage = clickButton(key,by);
		if(!responseFromPage.isTrue()) return responseFromPage;
		if(getSitecoreAccountType().equals("admin")) {
			responseFromPage =  clickButton("Review",Constants.BY_SITECORE_ENTER_NEW_ITEM_REVIEW);
			if(!responseFromPage.isTrue()) return responseFromPage;
			LockAndEdit = isVisible(Constants.BY_SITECORE_RIBBON_LOCK_AND_EDIT);
			if(LockAndEdit!=null) {
				responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,LockAndEdit);
				if(!responseFromPage.isTrue()) return responseFromPage;
			}
		}
		else {
			LockAndEdit = isVisible(Constants.BY_SITECORE_LOCK_AND_EDIT);
			if(LockAndEdit!=null) {
				responseFromPage =  clickByJs("Review",Constants.BY_SITECORE_ENTER_NEW_ITEM_REVIEW);
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(5000);
				responseFromPage =  clickByJs("Review",Constants.BY_SITECORE_ENTER_NEW_ITEM_REVIEW);
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(5000);
				responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT,By.xpath("(//a[@class='scRibbonToolbarSmallButton'])[1]"));
				if(!responseFromPage.isTrue()) return responseFromPage;
				Thread.sleep(2000);
			}			
		}

		return new ResponseFromPage(true,"it is locked and ready for edit");
	}	
	public ResponseFromPage LockAndEditInExperienceEditor(String key)throws Exception{
//		ResponseFromPage responseFromPage;
//		boolean isSwitchFrame;
//		isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_EXPERIENCE_EDITOR_IFRAME_HOME_RIBBON);
//		if(!isSwitchFrame) return new ResponseFromPage(false,"Lock and Edit is not possible for "+key+" failed: cannot switch to  home ribbon iframe");
//		Thread.sleep(1000);
//		responseFromPage = clickButton("Home",Constants.BY_SITECORE_EXPERIENCE_EDITOR_HOME);
//		if(!responseFromPage.isTrue()) return responseFromPage;
//		Thread.sleep(1000);
//		if(isVisible(Constants.BY_SITECORE_EXPERIENCE_EDITOR_LOCK)!=null) {
//			responseFromPage = clickButton("lock and edit",Constants.BY_SITECORE_EXPERIENCE_EDITOR_LOCK_AND_EDIT);
//			if(!responseFromPage.isTrue()) return responseFromPage;
//		}
//		Thread.sleep(4000);
//		isSwitchFrame=returnToDefaultContent();
//		if(!isSwitchFrame) return new ResponseFromPage(false,"Lock and Edit is not possible for "+key+" failed: cannot switch to default content");
		return new ResponseFromPage(true,"it is locked and ready for edit");
	}
	//Random No
	public  Integer getRandomNo(Integer range) {
		int random;
		random = new Random().nextInt(1, range + 1);
		return random;
	}
	public synchronized ResponseFromPage openInExperienceEditor(String key ,By by) throws Exception {
		int noOfRetries = 0;		
			WebElement progressIndicator;
			boolean isProgressIndicator;
			ResponseFromPage responseFromPage;
			WebElement elementPage = isClickable(by);
			if(elementPage==null)return new ResponseFromPage(false,"cannot click the Page "+key); 
			contextClick(elementPage);
			responseFromPage = clickButton("Experience editor",Constants.BY_SITECORE_EXPERIENCE_EDITOR);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
			switchToActiveWindow();
			Thread.sleep(20000);
			while(true) {
			progressIndicator = isVisible(By.xpath("//div[@class='sc-progressindicator-inner']"));
			if(progressIndicator!=null) {
				isProgressIndicator=isInVisible(progressIndicator);
				if(isProgressIndicator||noOfRetries>2) {
					System.out.println("progress indicator is not visible");
					break;	
				}
				else {
					noOfRetries++;
				}
			}
			else {
				break;
			}		
		}
		if(noOfRetries>4) {
			System.out.println("experience editor is taking longer than usual");
			return new ResponseFromPage(false, "experience editor is taking longer than usual after retry");
		}
		return new ResponseFromPage(true,"given page"+ key+" is opened successfully in experience editor");
	}
	//Browse Image 
	public ResponseFromPage editImageBrowse(By byImageBroswe,By byBrowseSampleImage)throws Exception{
		System.out.println("iam at image");
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		responseFromPage = clickButton("Browse", byImageBroswe);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);		
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to child iframe");
		Thread.sleep(1000);
		responseFromPage = clickButton("Tree Content", Constants.BY_BROWSE_CARD_TREEBTN);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = clickButton("Image Select", byBrowseSampleImage);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		responseFromPage = clickButton("Select",Constants.BY_BROWSE_SELECET);
		if (!responseFromPage.isTrue())return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to default content");
		return new ResponseFromPage(true, "Image Selected for split module of "+getBrandName());		
	}	
	//Dam Image
	public ResponseFromPage editImageDAM(By byImageBrowseDAM,By byDamImageLink)throws Exception{
		if(driver.toString().contains("firefox")) {
			return editImageDAMFirefox(byImageBrowseDAM, byDamImageLink);
		}
		System.out.println("iam at image");
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		String image; 
		responseFromPage = loginContentHub();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		responseFromPage = clickButton("Browse Dam", byImageBrowseDAM);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to parent iframe");
		responseFromPage = clickButton("Maximise Dam",Constants.BY_DAM_MAXIMIZE);
		if (!responseFromPage.isTrue())return responseFromPage;
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to child iframe");
		Thread.sleep(5000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_DAM_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to DAM iframe");
		Thread.sleep(1000);
		responseFromPage = clickButton("brand select", getFilterByBrand());
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		responseFromPage=enterDetails("images","search text",Constants.BY_DAM_SEARCH);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=clickButton("search",Constants.BY_DAM_SEARCH_BUTTON);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = chooseImageFromFiltered();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		responseFromPage = clickButton("Select",By.xpath("(//span[text()='Select'])[1]"));
		if (!responseFromPage.isTrue())return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to default content");
		Thread.sleep(5000);
		WebElement imageLink = isVisible(byDamImageLink);
		if (imageLink!=null) {
			 image = getAttribute(imageLink,"value");
			 System.out.println("image is "+image);
		}
		else {
			return new ResponseFromPage(false,"cannot copy the image link");
		}
		return new ResponseFromPage(true, "Image Selected for split module of "+getBrandName(),image);		
	}
	public ResponseFromPage editImageDAMFirefox(By byImageBrowseDAM,By byDamImageLink)throws Exception{
		System.out.println("iam at image firefox");
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		String image;
		Thread.sleep(5000);
		noOfWindowsInitial = getNoOfWindows();
		responseFromPage = clickButton("Browse Dam", byImageBrowseDAM);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		responseFromPage = loginContentHubFirefox();
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to child iframe");
		Thread.sleep(5000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_DAM_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to DAM iframe");
		Thread.sleep(1000);
		responseFromPage = clickButton("brand select", getFilterByBrand());
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		responseFromPage=enterDetails("images","search text",Constants.BY_DAM_SEARCH);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=clickButton("search",Constants.BY_DAM_SEARCH_BUTTON);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = chooseImageFromFiltered();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		responseFromPage = clickButton("Select",By.xpath("(//span[text()='Select'])[1]"));
		if (!responseFromPage.isTrue())return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to default content");
		Thread.sleep(5000);
		WebElement imageLink = isVisible(byDamImageLink);
		if (imageLink!=null) {
			 image = getAttribute(imageLink,"value");
			 System.out.println("image is "+image);
		}
		else {
			return new ResponseFromPage(false,"cannot copy the image link");
		}
		return new ResponseFromPage(true, "Image Selected for split module of "+getBrandName(),image);		
	}
	//Dam Image with image no
	public ResponseFromPage editImageDAM(By byImageBrowseDAM,By byDamImageLink,int imageIndex)throws Exception{
		if(driver.toString().contains("firefox")) {
			return editImageDAMFirefox(byImageBrowseDAM,byDamImageLink,imageIndex);
		}
		System.out.println("iam at image");
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		String image; 
		responseFromPage = loginContentHub();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = clickButton("Browse Dam", byImageBrowseDAM);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);		
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to parent iframe");
		responseFromPage = clickButton("Maximise Dam",Constants.BY_DAM_MAXIMIZE);
		if (!responseFromPage.isTrue())return responseFromPage;
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to child iframe");
		Thread.sleep(5000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_DAM_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to DAM iframe");
		Thread.sleep(1000);
		responseFromPage = clickButton("brand select", getFilterByBrand());
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		responseFromPage=enterDetails("images","search text",Constants.BY_DAM_SEARCH);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=clickButton("search",Constants.BY_DAM_SEARCH_BUTTON);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = chooseImageFromFiltered(imageIndex);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		responseFromPage = clickButton("Select",By.xpath("(//span[text()='Select'])[1]"));
		if (!responseFromPage.isTrue())return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to default content");
		Thread.sleep(2000);
		WebElement imageLink = isVisible(byDamImageLink);
		if (imageLink!=null) {
			 image = getAttribute(imageLink,"value");
			 System.out.println("image is "+image);
		}
		else {
			return new ResponseFromPage(false,"cannot copy the image link");
		}
		return new ResponseFromPage(true, "Image Selected for split module of "+getBrandName(),image);		
	}
	public ResponseFromPage editImageDAMFirefox(By byImageBrowseDAM,By byDamImageLink,int imageIndex)throws Exception{
		System.out.println("iam at image firefox");
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		String image;
		Thread.sleep(5000);
		noOfWindowsInitial = getNoOfWindows();
		responseFromPage = clickButton("Browse Dam", byImageBrowseDAM);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		responseFromPage = loginContentHubFirefox();
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to child iframe");
		Thread.sleep(5000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_DAM_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to DAM iframe");
		Thread.sleep(1000);
		responseFromPage = clickButton("brand select", getFilterByBrand());
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		responseFromPage=enterDetails("images","search text",Constants.BY_DAM_SEARCH);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage=clickButton("search",Constants.BY_DAM_SEARCH_BUTTON);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = chooseImageFromFiltered(imageIndex);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		responseFromPage = clickButton("Select",By.xpath("(//span[text()='Select'])[1]"));
		if (!responseFromPage.isTrue())return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to default content");
		Thread.sleep(5000);
		WebElement imageLink = isVisible(byDamImageLink);
		if (imageLink!=null) {
			 image = getAttribute(imageLink,"value");
			 System.out.println("image is "+image);
		}
		else {
			return new ResponseFromPage(false,"cannot copy the image link");
		}
		return new ResponseFromPage(true, "Image Selected for split module of "+getBrandName(),image);		
	}
	//Dam Brochure
	public ResponseFromPage editBrochureDAM(By byImageBrowseDAM,By byDamImageLink,int imageIndex)throws Exception{
		if(driver.toString().contains("firefox")) {
			return editBrochureDAMFirefox(byImageBrowseDAM,byDamImageLink,imageIndex);
		}
		System.out.println("iam at brochure");
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		String image; 
		responseFromPage = loginContentHub();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = clickButton("Browse Dam", byImageBrowseDAM);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);		
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to parent iframe");
		responseFromPage = clickButton("Maximise Dam",Constants.BY_DAM_MAXIMIZE);
		if (!responseFromPage.isTrue())return responseFromPage;
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to child iframe");
		Thread.sleep(5000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_DAM_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to DAM iframe");
		Thread.sleep(1000);
		responseFromPage = clickButton("brand select", getFilterByBrand());
		//responseFromPage = clickButton("brand select", Constants.BY_DAM_SELECT_CASEIH);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		JavascriptExecutor jsExecutor = (JavascriptExecutor)driver;
		jsExecutor.executeScript("arguments[0].scrollIntoView();",isVisible(Constants.BY_DAM_SELECT_BROCHURE));
		responseFromPage = clickByJs("Brochure select", Constants.BY_DAM_SELECT_BROCHURE);
		//responseFromPage=enterDetails("Brochure","search text",Constants.BY_DAM_SEARCH);
		Thread.sleep(2000);
		if (!responseFromPage.isTrue())return responseFromPage;
		//clickEnter();
		responseFromPage=clickButton("search",Constants.BY_DAM_SEARCH_BUTTON);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = chooseBrochureFromFiltered(imageIndex);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		responseFromPage = clickByJs("Select",By.xpath("(//span[text()='Select'])[1]"));
		if (!responseFromPage.isTrue())return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to default content");
		Thread.sleep(2000);
		WebElement imageLink = isVisible(byDamImageLink);
		if (imageLink!=null) {
			 image = getAttribute(imageLink,"value");
			 System.out.println("image is "+image);
		}
		else {
			return new ResponseFromPage(false,"cannot copy the image link");
		}
		return new ResponseFromPage(true, "Image Selected for split module of "+getBrandName(),image);		
	}
	public ResponseFromPage editBrochureDAMFirefox(By byImageBrowseDAM,By byDamImageLink,int imageIndex)throws Exception{
		System.out.println("iam at brochure");
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		String image;
		noOfWindowsInitial = getNoOfWindows();
		responseFromPage = clickButton("Browse Dam", byImageBrowseDAM);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		responseFromPage = loginContentHubFirefox();
		if (!responseFromPage.isTrue())return responseFromPage;
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to child iframe");
		Thread.sleep(5000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_DAM_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to DAM iframe");
		Thread.sleep(1000);
		responseFromPage = clickButton("brand select", getFilterByBrand());
		//responseFromPage = clickButton("brand select", Constants.BY_DAM_SELECT_CASEIH);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);
		JavascriptExecutor jsExecutor = (JavascriptExecutor)driver;
		jsExecutor.executeScript("arguments[0].scrollIntoView();",isVisible(Constants.BY_DAM_SELECT_BROCHURE));
		responseFromPage = clickByJs("Brochure select", Constants.BY_DAM_SELECT_BROCHURE);
		//responseFromPage=enterDetails("Brochure","search text",Constants.BY_DAM_SEARCH);
		Thread.sleep(2000);
		if (!responseFromPage.isTrue())return responseFromPage;
		//clickEnter();
		responseFromPage=clickButton("search",Constants.BY_DAM_SEARCH_BUTTON);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = chooseBrochureFromFiltered(imageIndex);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		responseFromPage = clickByJs("Select",By.xpath("(//span[text()='Select'])[1]"));
		if (!responseFromPage.isTrue())return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to default content");
		Thread.sleep(2000);
		WebElement imageLink = isVisible(byDamImageLink);
		if (imageLink!=null) {
			 image = getAttribute(imageLink,"value");
			 System.out.println("image is "+image);
		}
		else {
			return new ResponseFromPage(false,"cannot copy the image link");
		}
		return new ResponseFromPage(true, "Image Selected for split module of "+getBrandName(),image);		
		
	}
	private ResponseFromPage chooseBrochureFromFiltered(int imageNo) throws Exception {
		ResponseFromPage responseFromPage;
		List<WebElement> availableImages;
		WebElement randomImage;
		availableImages = arePresent(Constants.BY_DAM_PUBLIC_BROCHURE);
		if(availableImages.size()>0) {
			System.out.println("size is "+availableImages.size());
				randomImage = availableImages.get(imageNo-1);
				try {
					WebElement element = isClickable(randomImage);
					clickJs(element);
					Thread.sleep(5000);
					return new ResponseFromPage(true,imageNo+"th Brochure is selected");
				
				} catch (Exception e) {
					System.out.println(e.getMessage());	
				}

			responseFromPage = new ResponseFromPage(false,"cannot select Brochure"+imageNo);
		}
		else {
			responseFromPage = new ResponseFromPage(false,"Brochure are not present in dam");
		}
		return responseFromPage;
	}
	public ResponseFromPage verifyVideoScrollDown(By byPlay, By byIframe,By byVerifyCurrentTime)throws Exception {
		refresh();
		ResponseFromPage responseFromPage;
		String currentTimeBefore="0:00";
		String currentTimeAfter;
		double difference;
		Thread.sleep(3000);
		WebElement iFrame;
		WebElement elementPlay = isPresent(byPlay);
		if(elementPlay==null) {
			return new ResponseFromPage(false,"play button is not found");
		}
		scrollToElement(elementPlay);
		Thread.sleep(1000);
		responseFromPage = clickButton("Video Play",byPlay);
		if (!responseFromPage.isTrue())return responseFromPage;
		int action;
		action= 0;
		while(true) {
			 iFrame = isPresent(byIframe,5);		
			if(iFrame==null&&action==0) {
				scrollDown();
			}
			if(iFrame==null&&action==1) {
				scrollUp();
				scrollUp();
			}
			if(iFrame!=null) {
				moveToElement(iFrame);
				break;
			}
			if(action>1) {
				responseFromPage = new ResponseFromPage(false,"cannot see the video is playing");
				break;
			}		
			action++;
		}
		if (!responseFromPage.isTrue())return responseFromPage;
		System.out.println("video is getting played");
		responseFromPage = getCurrentTime(byVerifyCurrentTime,byIframe);
		if (!responseFromPage.isTrue())return responseFromPage;
		currentTimeBefore = responseFromPage.getMessage();
		scrollBottom();
		Thread.sleep(5000);
		System.out.println("current time before "+currentTimeBefore);	
		action= 0;
		while(true) {
			 iFrame = isPresent(byIframe,5);		
			if(iFrame==null&&action==0) {
				scrollUp();
			}
			if(iFrame==null&&action==1) {
				scrollUp();
			}
			if(iFrame!=null) {
				moveToElement(iFrame);
				break;
			}
			if(action>1) {
				responseFromPage = new ResponseFromPage(false,"cannot see the video is playing");
				break;
			}		
			action++;
		}
		if (!responseFromPage.isTrue())return responseFromPage;
		System.out.println("video is getting played");	
		responseFromPage = getCurrentTime(byVerifyCurrentTime,byIframe);
		if (!responseFromPage.isTrue())return responseFromPage;
		currentTimeAfter = responseFromPage.getMessage();
		System.out.println("current time after: "+currentTimeAfter);
		difference = getTimeDifference(currentTimeBefore, currentTimeAfter);
		System.out.println("difference is "+difference);
		if(difference>4) return new ResponseFromPage(false,"video dint pause when navigated down");
		Thread.sleep(1000);
		return new ResponseFromPage(true,"video is verified successfully in frontend");
	}
	private ResponseFromPage getCurrentTime(By byCurrentTime,By byIframe) throws Exception{
		WebElement element;
		String currentTime;
		boolean isSwitchFrame;
		isSwitchFrame=switchToFrameBy(byIframe);
		if(!isSwitchFrame) return new ResponseFromPage(false,"verifying the video in news module of "+getBrandName()+" failed: cannot switch to parent iframe");
		element = isPresent(byCurrentTime);
		if(element!=null) {
			currentTime=getText(element);
			System.out.println("current time is  "+currentTime);
			isSwitchFrame=returnToDefaultContent();
			if(!isSwitchFrame) return new ResponseFromPage(false,"verifying the video in news module of "+getBrandName()+" failed: cannot switch to default content");
			return new ResponseFromPage(true,currentTime);
		}
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"verifying the video in news module of "+getBrandName()+" failed: cannot switch to default content");
		return new ResponseFromPage(false,"current time cannot be extracted");
	}
	private double getTimeDifference(String beforeTime, String afterTime) throws Exception{
		 DateFormat formatter = new SimpleDateFormat("mm:ss");
		 Date dateBefore = (Date)formatter.parse(beforeTime);
		 Date dateAfter = (Date)formatter.parse(afterTime);
		 double difference = (double)(dateAfter.getTime()-dateBefore.getTime())/1000.0;
		 return difference;
		  
	}
	private By getFilterByBrand() {
		By by = Constants.BY_DAM_SELECT_CASECE;
		switch (brandName) {
		case Constants.BRANDNAME_CASE_CE:
			by = Constants.BY_DAM_SELECT_CASECE;
			break;
		case Constants.BRANDNAME_CASE_IH:
			by = Constants.BY_DAM_SELECT_CASEIH;
			break;
		case Constants.BRANDNAME_STEYR:
			by = Constants.BY_DAM_SELECT_STEYR;
			break;
		case Constants.BRANDNAME_NEW_HOLLAND:
			by = Constants.BY_DAM_SELECT_NHAG;
			break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:
			by = Constants.BY_DAM_SELECT_NHCE;
			break;	
		}
		return by;
	}
	private ResponseFromPage chooseImageFromFiltered() throws Exception {
		ResponseFromPage responseFromPage;
		List<WebElement> availableImages;
		WebElement randomImage;
		availableImages = arePresent(Constants.BY_DAM_IMAGES);
		By byImage = By.xpath(Constants.DAM_DYNAMIC_IMAGE_PREFIX +"default"+Constants.DAM_DYNAMIC_IMAGE_SUFFIX );
		if(availableImages.size()>0) {
			System.out.println("size is "+availableImages.size());
			for(int i=0; i<availableImages.size();i++) {
				randomImage = availableImages.get(i);
				try {
					String imageText = getText(randomImage);
					System.out.println("text is "+imageText);
					byImage = By.xpath(Constants.DAM_DYNAMIC_IMAGE_PREFIX +imageText+Constants.DAM_DYNAMIC_IMAGE_SUFFIX);
					WebElement element = isClickable(byImage);
					click(element);
					return new ResponseFromPage(true,imageText+" is selected");
				
				} catch (Exception e) {
					System.out.println(e.getMessage());	
				}
			}
			responseFromPage = new ResponseFromPage(false,"cannot select image from the list");
		}
		else {
			responseFromPage = new ResponseFromPage(false,"images are not present in dam");
		}
		return responseFromPage;
	}
	private ResponseFromPage chooseImageFromFiltered(int imageNo) throws Exception {
		ResponseFromPage responseFromPage;
		List<WebElement> availableImages;
		WebElement randomImage;
		availableImages = arePresent(Constants.BY_DAM_IMAGES);
		By byImage = By.xpath(Constants.DAM_DYNAMIC_IMAGE_PREFIX +"default"+Constants.DAM_DYNAMIC_IMAGE_SUFFIX );
		if(availableImages.size()>0) {
			System.out.println("size is "+availableImages.size());
				randomImage = availableImages.get(imageNo);
				try {
					String imageText = getText(randomImage);
					System.out.println("text is "+imageText);
					byImage = By.xpath(Constants.DAM_DYNAMIC_IMAGE_PREFIX +imageText+Constants.DAM_DYNAMIC_IMAGE_SUFFIX);
					WebElement element = isClickable(byImage);
					click(element);
					return new ResponseFromPage(true,imageText+" is selected");
				
				} catch (Exception e) {
					System.out.println(e.getMessage());	
				}

			responseFromPage = new ResponseFromPage(false,"cannot select image"+imageNo);
		}
		else {
			responseFromPage = new ResponseFromPage(false,"images are not present in dam");
		}
		return responseFromPage;
	}	
	//verify image is broken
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
	//edit video
	public ResponseFromPage editVideo(By bySplitCardInsertExternalLink,String videoUrl,By byCheckVideo)throws Exception{
		System.out.println("iam at video");
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		responseFromPage = clickButton("Browse",bySplitCardInsertExternalLink );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);		
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to child iframe");
		Thread.sleep(1000);
		responseFromPage = enterDetails("External Link Description", "External Link Description", Constants.BY_SITECORE_EXTERNAL_LINK_DESCRIPTION);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = enterDetails(videoUrl, "url", Constants.BY_SITECORE_EXTERNAL_LINK_URL);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Insert External link",Constants.BY_SITECORE_EXTERNAL_LINK_INSERT);
		if (!responseFromPage.isTrue())return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"edititng the image for split module of "+getBrandName()+" failed: cannot switch to default content");
		WebElement checkVideo = isClickable(byCheckVideo);
		if(checkVideo==null) return new ResponseFromPage(false,"check video is not clickable");
		if(getAttribute(checkVideo,"checked")==null) 
			click(checkVideo);
		return new ResponseFromPage(true, "Video is successfully selected for split module of "+getBrandName(),videoUrl);		
	}
	//convert to table
	public String getExtentTable(List<Specs> specs,String columnHeader1, String columnHeader2) {
		String message;
		String[][] extentTable = new String[specs.size() + 1][2];
		extentTable[0][0] = columnHeader1;
		extentTable[0][1] = columnHeader2;
		for (int i = 0; i < specs.size(); i++) {
			extentTable[i + 1][0] = specs.get(i).getName();
			extentTable[i + 1][1] = specs.get(i).getStatus();
		}
		Markup m = MarkupHelper.createTable(extentTable);
		message = m.getMarkup();
		return message;
	}
	//spec table comparison methods
	//1
	public int getNoOfRows(By by) {
		int noOfRows=0;
		List<WebElement> rows = arePresent(by);
		if(rows!=null)
			noOfRows= rows.size();
		return noOfRows;
	}
	//2
	public int getNoOfColumns(By by) throws Exception {
		int noOfColumns=0;
		List<WebElement> columns = arePresent(by);
		if(columns!=null)
			noOfColumns=columns.size();	
		return noOfColumns;
	}
	//3
	public String getColumnHeader(By by) throws Exception{
		List<WebElement> columns = arePresent(by);
		String columnHeader = "";
		if(columns!=null) {
			for(int i=0;i<columns.size();i++) {
				columnHeader = columnHeader + getText(columns.get(i));
				Thread.sleep(500);
				System.out.println(columnHeader);
				columns = arePresent(by);
			}
		}
		System.out.println(columnHeader);
		return columnHeader;
	}
	//4
	public String getRowValue(By by,String xpath,String attribute,String specNameClass,int colCount) throws Exception{
		WebElement element = isPresent(by);
		String attributeValue = "";
		String rowValue = "";
		if(element!=null) {
			attributeValue = getAttribute(element,attribute);
			if(attributeValue.equals(specNameClass)) {
				WebElement specification = isPresent(By.xpath("("+xpath+"//span)[2]"));
				rowValue = getText(specification);	
			}
			else {
				WebElement rowName = isPresent(By.xpath(xpath+"//div[contains(@extraclassname,'rich-text')]"));
				rowValue = getText(rowName);
				for(int i=1;i<colCount;i++) {
					WebElement rowContent = isPresent(By.xpath("("+xpath+"//div[contains(@class,'rich-text')])["+(i)+"]"));
					rowValue = rowValue+getText(rowContent);
				}
			
			}
		}
		System.out.println(rowValue);
		return rowValue;
	}
	//5
	public List<String> getSpecTableFromDom() throws Exception{
		List<String> rows = new ArrayList<String>();
		By byNoOfRows = By.xpath("//table[@class='model-detail-specification-table__table-tag']//tr");
		//By byNoOfColumns = By.xpath("//table[@class='model-detail-specification-table__table-tag']//td");
		By byColHeader = By.xpath("(//table[@class='model-detail-specification-table__table-tag']//tr)[1]//th//div[@class='model-detail-specification-table__col-heading ']");
		int noOfRows = getNoOfRows(byNoOfRows);
		int noOfColumns = getNoOfColumns(byColHeader);
		String specification = "model-detail-specification-table__spec-category-row";
		String xpath = "(//table[@class='model-detail-specification-table__table-tag']//tr)[";
		rows.add(0, getColumnHeader(byColHeader));
		for(int i=0;i<noOfRows-1;i++) {
			rows.add(i+1,getRowValue(
					By.xpath("(//table[@class='model-detail-specification-table__table-tag']//tr)["+(2+i)+"]"),
					xpath+(2+i)+"]","class",specification,noOfColumns
					));
		}
		System.out.println("####### unit");
		System.out.println(rows);
		return rows;
	}
	//6
	public List<String> getSpecTableFromExcel(String filepath) throws Exception{
		By byColHeader = By.xpath("(//table[@class='model-detail-specification-table__table-tag']//tr)[1]//th//div[@class='model-detail-specification-table__col-heading ']");
		int noOfColumns = getNoOfColumns(byColHeader);
		ExcelAccess xlutil = new ExcelAccess(filepath);
		int totalrows = xlutil.getRowCount("Sheet1");
		String val;
		List<String> rows = new ArrayList<String>();
		if(totalrows!=0&&noOfColumns!=0) {
			for(int i=1;i<totalrows+1;i++) {
				val="";
				for(int j=0;j<noOfColumns;j++) {
					if(!(i==1&&j==0)) {
						val = val + xlutil.getCellData("Sheet1", i, j).strip();
					}	
				}
				rows.add(i-1,val);
				System.out.println("####### unit");
				System.out.println(rows);
			}
		}
		return rows;
	}
	public boolean downloadExcel(By by,String filepath) throws Exception {
		WebElement element = isVisible(by);
		boolean isDownload = false;
		String url = " ";
		Files.deleteIfExists(Paths.get(filepath));
		if(element!=null) {
			url = getAttribute(element,"href");
			downloadFile(url,filepath);
			isDownload = true;
		}
		return isDownload;
	}
	 public void downloadFile(String url, String filePath) throws Exception{
	    URL downloadUrl = (new URI(url)).toURL();
	    HttpURLConnection connection = (HttpURLConnection) downloadUrl.openConnection();
	    InputStream inputStream = connection.getInputStream();
	    FileOutputStream fileOutputStream = new FileOutputStream(filePath);
	    byte[] buffer = new byte[1048576];
	    int bytesRead;
	    while ((bytesRead = inputStream.read(buffer)) != -1) {
	    	fileOutputStream.write(buffer, 0, bytesRead);
	    }
	    fileOutputStream.close();
	    inputStream.close();
	    }

	public ResponseFromPage checkForApplicableBrands(String brandCode) {
		if(brandCode.contains(Integer.toString(getBrandNumber())))
			return new ResponseFromPage(true,"This component is applicable for the brand: "+getBrandName());
		return new ResponseFromPage(false,"This component is not applicable for the brand: "+getBrandName());		
	}
	public String wrapUrlAsLink(String url) {
		return "<a href=\""+url+"\">"+url+"</a>";
	}
	public ResponseFromPage kickOffUsers() throws Exception{
		ResponseFromPage responseFromPage;
		int kickOffUsersHoldLimit = Integer.parseInt(Constants.KICK_OFF_USERS_HOLD_LIMIT);
			responseFromPage = logInForKickOffUser();
			if (!responseFromPage.isTrue()) return responseFromPage;			
			Thread.sleep(12000);
			if(isPresent(Constants.BY_SITECORE_KICK_OFF_USER_BUTTON,10)!=null) {
				clickButton("kick off user button", Constants.BY_SITECORE_KICK_OFF_USER_BUTTON);
			}
			Thread.sleep(12000);
				scroll_Page(Constants.BY_SITECORE_KICK_OFF_DRAGGER,100);
				Thread.sleep(5000);
			List<WebElement> userListActual = arePresent(Constants.BY_SITECORE_KICK_OFF_USER_NAME);
			System.out.println("userList"+userListActual.size());
			refresh();
			////
			Thread.sleep(5000);
			List<WebElement> userListHidden = arePresent(Constants.BY_SITECORE_KICK_OFF_USER_NAME);
			System.out.println("userList after refresh"+userListHidden.size());
			////
			if(userListActual==null||userListActual.size()<=kickOffUsersHoldLimit) {
				responseFromPage = clickButton("log out", Constants.BY_SITECORE_KICK_OFF_LOGOUT_BUTTON);
				if (!responseFromPage.isTrue()) return responseFromPage;
				return new ResponseFromPage(false," it seems no of users logged in are less than 10");
			}
			responseFromPage = clickButton("first user on stack", userListHidden.get(0));
			if (!responseFromPage.isTrue())return responseFromPage;
			WebElement kickOffUser = isPresent(Constants.BY_SITECORE_KICK_OFF_USER_BUTTON_AT_END);
			String disabled = getAttribute(kickOffUser, "disabled");
			if(disabled==null||!(disabled.equals("disabled"))){
				responseFromPage = clickButton("kick Off", Constants.BY_SITECORE_KICK_OFF_USER_BUTTON_AT_END);
				if (!responseFromPage.isTrue())return responseFromPage;
			}
			else {
				responseFromPage = clickButton("log out", Constants.BY_SITECORE_KICK_OFF_LOGOUT_BUTTON);
				if (!responseFromPage.isTrue()) return responseFromPage;
				return new ResponseFromPage(true,"Kick off user button is stil visible",Integer.toString(userListActual.size()));
			}
			responseFromPage = clickButton("log out", Constants.BY_SITECORE_KICK_OFF_LOGOUT_BUTTON);
			if (!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true, "one user logged off",Integer.toString(userListActual.size()));
	}
	public  ResponseFromPage signInGamil() throws Exception {
		ResponseFromPage responseFromPage;
			navigateToApp("https://accounts.google.com");
			LocalDate today = LocalDate.now();
			LocalDate tomorrow = today.plusDays(1);
			Date d = Date.from(tomorrow.atStartOfDay(ZoneId.systemDefault()).toInstant());
			//if (!responseFromPage.isTrue()) return responseFromPage;
			driver.manage().addCookie(new Cookie("OTZ",
												 "7906116_34_34__34_",
												 "accounts.google.com",
												 "/",d));
			driver.manage().addCookie(new Cookie("ACCOUNT_CHOOSER",
					 "AFx_qI7v69pOz89VEkImlvE_LVNyk0gNAAfgr6BN_t3kfuB7vE8Pa8hgIX9acy219rkVNrEiXGo07jYadjWHFKExvkuBtZIOkE2lJcXzRCD4d3wljw_juc4TKvtuvk2wjmfhD1t4xRT63rlpry505D074vcUOgqzOA",
					 "accounts.google.com",
					 "/",d));
			driver.manage().addCookie(new Cookie("__Host-GAPS",
					 "1:hVK3OuCSB4CmQgBBVkC6jtwh0qVRYuyq0WD0HfLtGxPn05ON8aJAsHfQzEI2U0dL9pdFWhPjGNimfRTUyRbOU3tzgBqHwQ:RXPMfvhnteiUQwmu",
					 "accounts.google.com",
					 "/",d));
			driver.manage().addCookie(new Cookie("LSID",
					"o.myaccount.google.com|s.IN|s.youtube:g.a000sQiWlALS6T--b-reuIseMVlJFRJJ8KcwgNTjJOTpsXTg5fsLFODJuLhnEkE9tzqnrrJ0AgACgYKAZISARQSFQHGX2MiTg1vrzsGGT7sW_ytpFHIuBoVAUF8yKoUnhpzo0BK2_5Dvj0lrcXH0076",
					"accounts.google.com",
					"/",d));
			driver.manage().addCookie(new Cookie("__Host-1PLSID",
					 "o.myaccount.google.com|s.IN|s.youtube:g.a000sQiWlALS6T--b-reuIseMVlJFRJJ8KcwgNTjJOTpsXTg5fsLPxVuQCQ7nNmPtb3-LO1kPwACgYKAZ8SARQSFQHGX2MiUwctUEuACGGAaZNaJIQWBRoVAUF8yKrYWRHJr2ppAiVpZbJUEJm_0076",
					 "accounts.google.com",
					 "/",d));
			driver.manage().addCookie(new Cookie("__Host-3PLSID",
					"o.myaccount.google.com|s.IN|s.youtube:g.a000sQiWlALS6T--b-reuIseMVlJFRJJ8KcwgNTjJOTpsXTg5fsLU2HCKvq8NiZcw3f00EJlOQACgYKAXESARQSFQHGX2Mi6ADZVq_XAsZakjtinE1qxhoVAUF8yKpR4W_8BRKmDmtxbMlISBVD0076",
					"accounts.google.com",
					"/",d));
			driver.manage().addCookie(new Cookie("NID",
					"520=hfJ7Q8zpoFaFKwg-0MonQiGoCfHH186ZQxX5DLxf9uGOS_UFgmUTPdoz5ZDLJEfidl8nNzD8d-TvhvZ2sAV9IvMN6WbGXLs4V-n34jE8S_huHHNyOagEgkn5o8eHWX36H_ZUkT3Pd33In-kiREPuQcEixjpGnDN_zoT7p4NcuqsHlAJaZyUy8rlmzvNcHnnwX1I",
					".google.com",
					"/",d));
			System.out.println(new Date());
			//navigateToApp("https://accounts.google.com");
			
			
			Thread.sleep(5000);
			responseFromPage=enterDetails("palarakeshreddy", "email", By.xpath("//input[@aria-label='Email or phone']"));
			if (!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage=clickButton("Next", By.xpath("//span[text()='Next']"));
			if (!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage=enterDetails("Gi9650037449Gi", "password", By.xpath("//input[@type='password']"));
			if (!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage=clickButton("Next", By.xpath("//span[text()='Next']"));
			if (!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage=isElementVisible("welcome text", By.xpath("//h1[text()='Welcome, Rakesh Reddy Pala']"));
			if (!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true,"sign in success");
	}
	public ResponseFromPage signOutGmail() throws Exception {
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		responseFromPage=clickButton("account icon", By.xpath("//a[contains(@aria-label,'Rakesh Reddy Pala')]"));
		if (!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame=switchToFrameBy(By.xpath("//iframe[@name='account']"));
		if (!isSwitchFrame) return new ResponseFromPage(false, "frame not available");
		responseFromPage=clickButton("Sign Out", By.xpath("//div[text()='Sign out']"));
		if (!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("Remove an account",By.xpath("//div[text()='Remove an account']"));
		if (!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("minus button",By.xpath("//div[@class='AEtdoc']"));
		if (!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("confirm yes remove", By.xpath("//span[text()='Yes, remove']"));
		if (!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"sign out success");
	}
	private ResponseFromPage logInForKickOffUser() throws Exception{
		ResponseFromPage responseFromPage;
		navigateToApp(Constants.SITECORE_KICK_OFF_USER_URL);
		responseFromPage=clickButton("Azure AD",Constants.BY_SITECORE_AZURE_AD_BUTTON);
		if (!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=enterDetails(Constants.SITECORE_ADMIN_LOGIN_EMAIL_ID,"Email Id",Constants.BY_SITECORE_EMAIL_TEXT_BOX);
		if (!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("Next",Constants.BY_SITECORE_NEXT_BUTTON);
		if (!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=enterDetails(Constants.SITECORE_ADMIN_LOGIN_PASSWORD,"Password",Constants.BY_SITECORE_PASSWORD_TEXT_BOX);
		if (!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("Sign In",Constants.BY_SITECORE_SIGN_IN_BUTTON);
		if (!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("No",Constants.BY_SITECORE_NO_BUTTON);
		if (!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true, "Log in Kick off is success full");
	}
	//Local Methods
	private ResponseFromPage navigateToSitecore() {
		boolean isNavigationSuccess = false;
		navigateToApp(Constants.SITECORE_URL);
		isNavigationSuccess = verifyPageTitle("Sitecore Identity");
		if(isNavigationSuccess) {
			return new ResponseFromPage(true,"navigating to sitecore url is success");
		}
		else {
			return new ResponseFromPage(false,"navigating to sitecore url is failed");
		}	
	}
	private ResponseFromPage loginToSitecoreBackend(String brandname)throws Exception {
		ResponseFromPage responseFromPage;
		getUserType(brandName);
		if (userType.equals("external")){
			responseFromPage = loginToSitecoreBackendExternalUser(brandname);
			return responseFromPage;
		}
		if((driver.toString().contains("Edge"))&&Constants.MODE_OF_EXECUTION.equals("offline")) {
//		if((driver.toString().contains("Edge")||driver.toString().contains("firefox"))&&Constants.MODE_OF_EXECUTION.equals("offline")) {
			responseFromPage=retryClickUntilExpectedVisiblity("Azure AD",Constants.BY_SITECORE_AZURE_AD_BUTTON,By.xpath("//div[@id='otherTile']//div[@class='table-row']"));
			if (!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage=retryClickUntilExpectedVisiblity("Use another account",By.xpath("//div[@id='otherTile']//div[@class='table-row']"),Constants.BY_SITECORE_EMAIL_TEXT_BOX);
			if (!responseFromPage.isTrue()) return responseFromPage; 
		}
		else {
			responseFromPage=retryClickUntilExpectedVisiblity("Azure AD",Constants.BY_SITECORE_AZURE_AD_BUTTON,Constants.BY_SITECORE_EMAIL_TEXT_BOX);
			if (!responseFromPage.isTrue()) return responseFromPage;
		}	
		//retryElementVisibility(Constants.BY_SITECORE_EMAIL_TEXT_BOX);
		responseFromPage=enterDetails(getCredentials(brandname).getEmailId(),"Email Id",Constants.BY_SITECORE_EMAIL_TEXT_BOX);
		if (!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("Next",Constants.BY_SITECORE_NEXT_BUTTON);
		if (!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=enterDetails(getCredentials(brandname).getPassword(),"Password",Constants.BY_SITECORE_PASSWORD_TEXT_BOX);
		if (!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("Sign In",Constants.BY_SITECORE_SIGN_IN_BUTTON);
		if (!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("No",Constants.BY_SITECORE_NO_BUTTON);
		if (!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(5000);
		responseFromPage=verifyTitle("Sitecore Launchpad");
		if (!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=new ResponseFromPage(true,"Sitecore login is successfull");
		return responseFromPage;
	}
	private ResponseFromPage loginToSitecoreBackendExternalUser(String brandname)throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage=enterDetails(getCredentials(brandname).getEmailId(),"User Name",Constants.BY_SITECORE_USERNAME_TEXT_BOX_EXTERNAL_USER);
		if (!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=enterDetails(getCredentials(brandname).getPassword(),"Password",Constants.BY_SITECORE_PASSWORD_TEXT_BOX_EXTERNAL_USER);
		if (!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("Log in",Constants.BY_SITECORE_LOG_IN_BUTTON_EXTERNAL_USER);
		if (!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(5000);
		responseFromPage=verifyTitle("Sitecore Launchpad");
		if (!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=new ResponseFromPage(true,"Sitecore login is successfull");
		return responseFromPage;
	}
	public WebElement retryElementVisibility(By by) {
		WebElement element = null;
		int retries = 0;
		while(true) {
			element = isVisible(by);
			if(element!=null||retries>=3) {
				break;
			}
			else {
				retries++;
			}
		}
		return element;
	}
	public WebElement retryElementPresence(By by) {
		WebElement element = null;
		int retries = 0;
		while(true) {
			element = isPresent(by);
			if(element!=null||retries>=3) {
				break;
			}
			else {
				retries++;
			}
		}
		return element;
	}
	public ResponseFromPage retryClickUntilExpectedVisiblity(String key,By by, By byVisible) throws Exception{
		int retries = 0;
		ResponseFromPage responseFromPage = new ResponseFromPage(false,key+" button cannot be clicked after retry");
		while(true) {
			try {
				responseFromPage = clickByJs(key,by);
			} catch (Exception e) {
				System.out.println(e.getMessage());
			}
			if(isVisible(byVisible,5)!=null||retries>=3) {
				break;
			}
			else {
				retries++;
			}
		}
		return responseFromPage;
	}
	public ResponseFromPage retryClickUntilExpectedInVisiblity(String key,By by, By byVisible) throws Exception{
		int retries = 0;
		ResponseFromPage responseFromPage = new ResponseFromPage(false,key+" button cannot be clicked after retry");
		while(true) {
			try {
				responseFromPage = clickButton(key,by);
			} catch (Exception e) {
				System.out.println("retry click until invisibility "+e.getMessage());
			}
			if(isVisible(byVisible,5)==null||retries>=6) {
				break;
			}
			else {
				retries++;
			}
		}
//		if(retries<6) {
//			return new ResponseFromPage(true, key+" button clicked successfully after retry");
//		}
		return responseFromPage;
	}
//	private ResponseFromPage loginToSitecoreBackend(String brandname)throws Exception {
//		ResponseFromPage responseFromPage;
//		responseFromPage=clickButton("Azure AD",Constants.BY_SITECORE_AZURE_AD_BUTTON);
//		if (!responseFromPage.isTrue()) return responseFromPage;	
//		responseFromPage=enterDetails(getCredentials(brandname).getEmailId(),"Email Id",Constants.BY_SITECORE_EMAIL_TEXT_BOX);
//		if (!responseFromPage.isTrue()) return responseFromPage;
//		responseFromPage=clickButton("Next",Constants.BY_SITECORE_NEXT_BUTTON);
//		if (!responseFromPage.isTrue()) return responseFromPage;
//		responseFromPage=enterDetails(getCredentials(brandname).getPassword(),"Password",Constants.BY_SITECORE_PASSWORD_TEXT_BOX);
//		if (!responseFromPage.isTrue()) return responseFromPage;
//		responseFromPage=clickButton("Sign In",Constants.BY_SITECORE_SIGN_IN_BUTTON);
//		if (!responseFromPage.isTrue()) return responseFromPage;
//		responseFromPage=clickButton("No",Constants.BY_SITECORE_NO_BUTTON);
//		if (!responseFromPage.isTrue()) return responseFromPage;
//		responseFromPage=verifyTitle("Sitecore Launchpad");
//		if(!responseFromPage.isTrue()) {
//			System.out.println("i am at kick off logic");
//			responseFromPage=kickOffUser();
//			if (!responseFromPage.isTrue()) return responseFromPage;
//			responseFromPage=verifyTitle(Constants.SITECORE_HOME_PAGE_TITLE);
//			if (!responseFromPage.isTrue()) return responseFromPage;
//			responseFromPage=clickButton("Content Editor",Constants.BY_SITECORE_CONTENT_EDITOR_BUTTON);
//			if (!responseFromPage.isTrue()) return responseFromPage;
//		}
//		responseFromPage=new ResponseFromPage(true,"Sitecore login is successfull");
//		return responseFromPage;
//	}
	private void getUserType(String brandName) {
		userType = "azure";
		switch(brandName) {
		case Constants.BRANDNAME_CASE_CE:
			userType = Constants.SITECORE_USER_TYPE_CASE_CE;							  
			break;
		case Constants.BRANDNAME_CASE_IH:
			userType = Constants.SITECORE_USER_TYPE_CASE_IH;
			break;
		case Constants.BRANDNAME_STEYR:
			userType = Constants.SITECORE_USER_TYPE_STEYR;
			break;
		case Constants.BRANDNAME_NEW_HOLLAND:
			userType = Constants.SITECORE_USER_TYPE_NEW_HOLLAND;
			break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:
			userType = Constants.SITECORE_USER_TYPE_NEW_HOLLAND_CONSTRUCTION;
			break;
		}		
	}
	private SitecoreCredentials getCredentials(String brandName) {
		SitecoreCredentials credentials = new SitecoreCredentials(Constants.SITECORE_DEFAULT_LOGIN_EMAIL_ID,
																  Constants.SITECORE_DEFAULT_LOGIN_PASSWORD);
		switch(brandName) {
		case Constants.BRANDNAME_CASE_CE:
			credentials = new SitecoreCredentials(Constants.SITECORE_CASE_CE_LOGIN_EMAIL_ID,
												  Constants.SITECORE_CASE_CE_LOGIN_PASSWORD);
			break;
		case Constants.BRANDNAME_CASE_IH:
			credentials = new SitecoreCredentials(Constants.SITECORE_CASE_IH_LOGIN_EMAIL_ID,
												  Constants.SITECORE_CASE_IH_LOGIN_PASSWORD);
			break;
		case Constants.BRANDNAME_STEYR:
			credentials = new SitecoreCredentials(Constants.SITECORE_STEYR_LOGIN_EMAIL_ID,
												  Constants.SITECORE_STEYR_LOGIN_PASSWORD);
			break;
		case Constants.BRANDNAME_NEW_HOLLAND:
			credentials = new SitecoreCredentials(Constants.SITECORE_NEW_HOLLAND_LOGIN_EMAIL_ID,
												  Constants.SITECORE_NEW_HOLLAND_LOGIN_PASSWORD);
			break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:
			credentials = new SitecoreCredentials(Constants.SITECORE_NEW_HOLLAND_CONSTRUCTION_LOGIN_EMAIL_ID,
												  Constants.SITECORE_NEW_HOLLAND_CONSTRUCTION_LOGIN_PASSWORD);
			break;
		}		
		return credentials;
	}
	private boolean isBackend() {
		String pageTitle = getPageTitle();
		boolean isBackend = false;
		if((pageTitle.equals(Constants.SITECORE_HOME_PAGE_TITLE))||(pageTitle.equals(Constants.SITECORE_CONTENTEDITOR_PAGE_TITLE))){
			isBackend = true;
		}
		return isBackend;
	}
//	private ResponseFromPage kickOffUser() throws Exception{
//		ResponseFromPage responseFromPage;
//		responseFromPage =clickButton("Kick Off User", Constants.BY_SITECORE_KICK_OFF_USER_BUTTON);
//		if (!responseFromPage.isTrue()) return responseFromPage;
//		responseFromPage =clickButton("User Name",Constants.BY_SITECORE_KICK_OFF_USER_NAME);
//		if (!responseFromPage.isTrue()) return responseFromPage;
//		responseFromPage =clickButton("Kick off",Constants.BY_SITECORE_KICK_OFF_USER_BUTTON_AT_END);
//		if (!responseFromPage.isTrue()) return responseFromPage;
//		return new ResponseFromPage(true,"kicked off the user successfully");
//	}
	
}
