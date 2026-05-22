package com.controls;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.logs.Logger;
import com.utils.Constants;

public class SeleniumControls extends Logger {
	 WebDriver driver;
	 WebDriverWait  wait;
	 //Wait<WebDriver> wait;
	 JavascriptExecutor js;
	 Actions action;
	 Alert alert;
	 
	public SeleniumControls(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT));
//		wait = new FluentWait<WebDriver>(driver)
//				.withTimeout(Duration.ofSeconds(Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT))
//				.pollingEvery(Duration.ofMillis(100))
//				.ignoring(NoSuchElementException.class,StaleElementReferenceException.class);
		js = (JavascriptExecutor) driver;
		action = new Actions(driver);
		super.driver = driver;
	}
	
	//Url
	protected void navigateToApp(String url) {
		driver.get(url);
	}
	protected void navigateToAppInNewTab(String url) {
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get(url);
	}
	protected boolean isUrl(String url) {
		boolean isMatch = false;
		try {
			isMatch = wait.until(ExpectedConditions.urlToBe(url));
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return isMatch;
	}
	protected String getUrl(){
		String url=driver.getCurrentUrl();
		return url;
		}
	//Title
	protected boolean verifyPageTitle(String title) {
		String message = "Waiting for title to be  " + title
		+ "will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
		boolean isMatch = false;
		try {
			System.out.println(message);
			isMatch = wait.until(ExpectedConditions.titleIs(title));
		} catch (Exception e) {
			log(e.getMessage());
			capture("title doesnot match");
		}
		System.out.println(isMatch?driver.getTitle():"wrong title: "+driver.getTitle());
		return isMatch;
	}
	protected String getPageTitle(){
		String pgTitle = " ";
		try {
			pgTitle=driver.getTitle();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			pgTitle = " ";
		}
		return pgTitle;
	}
	//Select function
	protected boolean selectFromDropdown(WebElement element,String selectByString) throws Exception{
		boolean isSelectionSuccess = false;
		Select select=new Select(element);
		try {
			select.selectByVisibleText(selectByString);
			isSelectionSuccess = true;
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return isSelectionSuccess;
	}
	protected void selectFromDropdownByIndex(WebElement element,int index){
		Select select=new Select(element);
		select.selectByIndex(index);	
	}
	//Windows Actions
	protected void switchToActiveWindow()throws Exception {
	     ArrayList<String> windowHandles = new ArrayList<String>(driver.getWindowHandles());
	     System.out.println("window handles is "+windowHandles.size());
	     driver.switchTo().window(windowHandles.get(windowHandles.size()-1));
	}
	protected void switchToPreviousWindow() {
	     ArrayList<String> windowHandles = new ArrayList<String>(driver.getWindowHandles());
	     if(windowHandles.size()-2>=0)
	     driver.switchTo().window(windowHandles.get(windowHandles.size()-2));
	}
	protected void switchToOriginalWindow() {
	     ArrayList<String> windowHandles = new ArrayList<String>(driver.getWindowHandles());
	     driver.switchTo().window(windowHandles.get(0));
	}
	protected void switchToWindow(int windowNumber) {
	     ArrayList<String> windowHandles = new ArrayList<String>(driver.getWindowHandles());
	     if(windowNumber<windowHandles.size())
	    	 driver.switchTo().window(windowHandles.get(windowNumber));
	}
	protected int getNoOfWindows() {
		ArrayList<String> windowHandles = new ArrayList<String>(driver.getWindowHandles());
		return windowHandles.size();
	}
	protected void browseBack() {
	     driver.navigate().back();
	}
	protected void refresh() {
		driver.navigate().refresh();
	}
	protected void closeCurrentWindow() {
		driver.close();
	}
	//
	public  boolean scroll_Page(By by, int scrollPoints)
	{
	    try
	    {               
	        Actions dragger = new Actions(driver);
	        // drag downwards
	        int numberOfPixelsToDragTheScrollbarDown = 20;
	        for (int i = 10; i < scrollPoints; i = i + numberOfPixelsToDragTheScrollbarDown)
	        {
	        	WebElement webelement = isPresent(by);
	        	if(webelement!=null) {
		            dragger.moveToElement(webelement).clickAndHold().moveByOffset(0, numberOfPixelsToDragTheScrollbarDown).release(webelement).build().perform();
		            Thread.sleep(2000);
	        	}
	        }
	        Thread.sleep(500);
	        return true;
	    }
	    catch (Exception e)
	    {
	       System.out.println("has an exception while dragging "+e.getMessage());
	        return false;
	    }
	}
	//
	//Click 
	protected void click(WebElement element) throws Exception {
		element.click();	
	}
	protected void clickHasStyle(WebElement element) throws Exception {		
			highLightElementHasStyle(element);
			element.click();	
	}
	protected boolean clickJs(WebElement element) throws Exception {
		boolean isExecutionSuccess = false;
		try {
			js.executeScript("arguments[0].click();", element);
			isExecutionSuccess = true;
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return isExecutionSuccess;
	}
	// author : Veer
	protected void doubleClick(WebElement element) throws Exception {
		try {
			//highLightElementHasStyle(element);
			action.doubleClick(element).build().perform();
		} catch (Exception e) {
			log(e.getMessage());
			capture("Double click");
		}
	}	
	//get element related 
	protected String getText(WebElement element) throws Exception {
		String text = "";
		if(element!=null) {
			text=element.getText();
		}
		//highLightElementHasStyle(element);
		return text;		
	}	
	protected String getAttribute(WebElement element, String attribute) throws Exception {
		//highLightElementHasStyle(element);
		String val="";
		if (attribute != null&&element!=null) {
			val = element.getAttribute(attribute);	
		}
		return val;	
	}
	protected void setAttribute(WebElement element, String attribute,String value) {
		String script = "arguments[0].setAttribute('"+attribute+"','"+value+";');";
			//js.executeScript("arguments[0].setAttribute('style','border: 2px solid red;');", element);
			js.executeScript(script, element);
	}
	protected void clearText(WebElement element) throws Exception {
		//highLightElement(element);
		if(element!=null) {
			element.clear();
		}
	}
	//Actions
	protected void contextClick(WebElement element) throws Exception {
		if(driver.toString().contains("firefox")) {
			try {
				String script = "var element = arguments[0];\n" +
				                "var event = new MouseEvent('contextmenu', {\n" +
				                "    view: window,\n" +
				                "    bubbles: true,\n" +
				                "    cancelable: true,\n" +
				                "    clientX: element.getBoundingClientRect().left,\n" +
				                "    clientY: element.getBoundingClientRect().top\n" +
				                "});\n" +
				                "element.dispatchEvent(event);";
				js.executeScript(script, element);
				Thread.sleep(2000);
				System.out.println("element right click is successfull in firefox");
			} catch (Exception e) {
				System.out.println("some exception in right clicking the element");
			}
		}
		else {
			//highLightElementHasStyle(element);
			action.contextClick(element).build().perform();
		}

	}
	protected void moveToElement(WebElement element) throws Exception {
		System.out.println("hi driver name "+driver);
		if(driver.toString().contains("firefox")) {
			System.err.println("iam firefox");
			try {
				js.executeScript("arguments[0].scrollIntoView()", element);
				System.out.println("scrolling done");
				Thread.sleep(1000);
				action.moveToElement(element).build().perform();
				System.out.println("move to element in firefox done");
				//js.executeScript("arguments[0].mouseover()",element);
			} catch (Exception e) {
				System.out.println("some exception in moving to element");
			}
		}
		else {
			action.moveToElement(element).build().perform();
		}					
		//		"arguments[0].click();"		
		//js.executeScript("document.getElementById("myelementid").onmouseover()");
		
		//highLightElementHasStyle(element);
	}
	protected void moveWithoutScrollToElement(WebElement element) throws Exception {
		action.moveToElement(element).build().perform();		
	}
	protected void scrollToElement(WebElement element) throws Exception {
		System.out.println("hi driver name "+driver);
		if(driver.toString().contains("firefox")) {
			System.err.println("iam firefox");
			try {
				js.executeScript("arguments[0].scrollIntoView()", element);
				System.out.println("scrolling done");
				Thread.sleep(1000);
				//action.moveToElement(element).build().perform();
				System.out.println("move to element in firefox done");
				//js.executeScript("arguments[0].mouseover()",element);
			} catch (Exception e) {
				System.out.println("some exception in moving to element");
			}
		}
		else {
			action.scrollToElement(element).build().perform();
		}
		
		//highLightElementHasStyle(element);
	}
	protected void scrollDown() {
		action.sendKeys(Keys.PAGE_DOWN).build().perform();
	}
//	protected void scrollDown() {
//		System.out.println("hi driver name "+driver);
//		if(driver.toString().contains("firefox")) {
//			System.err.println("iam firefox");
//			if(!isScrollReachedEnd()) {
//				try {
//					js.executeScript("window.scrollBy(0,350)", "");
//				} catch (Exception e) {
//					System.out.println("some exception in scrolling down");
//				}
//			}	
//		}
//		else {
//			System.err.println("iam not firefox");
//			action.sendKeys(Keys.PAGE_DOWN).build().perform();
//		}
//		
//	}
	protected void scrollBottom() {
		action.sendKeys(Keys.END).build().perform();
	}
	protected void scrollUp() {
		action.sendKeys(Keys.PAGE_UP).build().perform();
	}
	protected void scrollTop() {
		action.sendKeys(Keys.HOME).build().perform();
	}
	protected void pressEsc() {
		action.sendKeys(Keys.ESCAPE).build().perform();
	}
	protected void arrowLeft() {
		action.sendKeys(Keys.ARROW_LEFT).build().perform();
	}
	protected void arrowRight() {
		action.sendKeys(Keys.ARROW_RIGHT).build().perform();
	}
	protected void arrowUp() {
		action.sendKeys(Keys.ARROW_UP).build().perform();
	}
	protected void arrowDown() {
		action.sendKeys(Keys.ARROW_DOWN).build().perform();
	}
	public void clickControlAndChar(char key){
		action.keyDown( Keys.CONTROL ).sendKeys( String. valueOf(key) ).keyUp( Keys.CONTROL ).build().perform();
	}
	protected void sendKeys(String keys){
		action.sendKeys( keys ).build().perform();
	}
	protected void pressDel() {
		action.sendKeys(Keys.DELETE).build().perform();
	}
	protected void actionClick(WebElement element) throws Exception {
		//highLightElementHasStyle(element);
		action.moveToElement(element).click().build().perform();
	}
	protected  void  controlAndClick(WebElement element)throws Exception{
		if(driver.toString().contains("firefox")) {
			Thread.sleep(2000);
		}
		//highLightElementHasStyle(element);
		action.keyDown(Keys.LEFT_CONTROL).click(element).keyUp(Keys.LEFT_CONTROL).build().perform();
	}
	//Prepare element or check element
	protected WebElement isElementClickable(WebElement elementOrg) {
		String name = elementOrg.toString();
		String message = "Searching element " + name
		+ " for presence and clickability, will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
		WebElement element=null;
		try {
			System.out.println(message);
			element = wait.until(ExpectedConditions.elementToBeClickable(elementOrg));
		} catch (Exception e) {
			log(e.getMessage());
			capture("element_not_clickable");			
		}
		return  element;
	}	
	protected WebElement isVisible(By by) {
		String name = by.toString();
		String message = "Searching element " + name
		+ " for presence , will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
		WebElement element=null;
		try {
			System.out.println(message);
			element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		} catch (Exception e) {
			log(e.getMessage());
			capture("element_not_present");			
		}
		return  element;
	}
	protected WebElement isVisible(By by,int waitTime) {
		String name = by.toString();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitTime));
		String message = "Searching element " + name
		+ " for presence , will wait by " + waitTime
		+ " seconds";
		WebElement element=null;
		try {
			System.out.println(message);
			element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		} catch (Exception e) {
			log(e.getMessage());
			capture("element_not_visible");			
		}
		return  element;
	}
	protected List<WebElement> arePresent(By by) {
		String name = by.toString();
		String message = "Searching elements " + name
		+ " for presence, will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
		List<WebElement> elements=null;
		try {
			System.out.println(message);
			elements = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(by));
		} catch (Exception e) {
			log(e.getMessage());
			capture("element_not_clickable");			
		}
		return  elements;
	}
	protected List<WebElement> areVisible(By by) {
		String name = by.toString();
		String message = "Searching elements list " + name
		+ ", will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
	
		List<WebElement> elementList = null;
		try {
			System.out.println(message);
			elementList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(by));
		} catch (Exception e) {
			elementList = null;
			log(e.getMessage());
			capture("no elements  "+name);
		}
		return elementList;
	}
	protected List<WebElement> areVisible(By by,int waitTime) {
		String name = by.toString();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitTime));
		String message = "Searching elements list " + name
		+ ", will wait by " + waitTime
		+ " seconds";
	
		List<WebElement> elementList = null;
		try {
			System.out.println(message);
			elementList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(by));
		} catch (Exception e) {
			elementList = null;
			log(e.getMessage());
			capture("no elements  "+name);
		}
		return elementList;
	}
	protected WebElement isElementVisibleBy(By by) {
		String name = by.toString();
		String message = "Searching element " + name
		+ " for presence , will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
		WebElement element=null;
		try {
			System.out.println(message);
			element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		} catch (Exception e) {
			log(e.getMessage());
			capture("element_not_present");			
		}
		return  element;
	}	
	protected boolean isInVisible(WebElement element) {
		String name = element.toString();
		String message = "Searching element " + name
		+ " for invisibility , will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
		boolean isInvisible=false;
		try {
			System.out.println(message);
			isInvisible = wait.until(ExpectedConditions.invisibilityOf(element));
		} catch (Exception e) {
			log(e.getMessage());
			capture("element_not_present");			
		}
		return  isInvisible;
	}
	protected boolean isInVisibleBy(By by) {
		String name = by.toString();
		String message = "Searching element " + name
		+ " for invisibility , will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
		WebElement element = isPresent(by);
		boolean isInvisible=false;
		if (element==null) return isInvisible;
		try {
			System.out.println(message);
			isInvisible = wait.until(ExpectedConditions.invisibilityOf(element));
		} catch (Exception e) {
			log(e.getMessage());
			capture("element_not_present");			
		}
		return  isInvisible;
	}
	protected WebElement isPresent(By by) {
		String name = by.toString();
		String message = "Searching element " + name
		+ " for presence, will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
		WebElement element=null;
		try {
			System.out.println(message);
			element = wait.until(ExpectedConditions.presenceOfElementLocated(by));
		} catch (Exception e) {
			log(e.getMessage());
			capture("element_not_clickable");			
		}
		return  element;
	}
	protected WebElement isPresent(By by,int waitTime) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitTime));
		String name = by.toString();
		String message = "Searching element " + name
		+ " for presence, will wait by " + waitTime
		+ " seconds";
		WebElement element=null;
		try {
			System.out.println(message);
			element = wait.until(ExpectedConditions.presenceOfElementLocated(by));
		} catch (Exception e) {
			log(e.getMessage());
			capture("element_not_clickable");			
		}
		return  element;
	}
	protected WebElement isClickable(By by) {
		String name = by.toString();
		String message = "Searching element " + name
		+ " for presence and clickability, will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
		WebElement element=null;
		try {
			System.out.println(message);
			element = wait.until(ExpectedConditions.elementToBeClickable(by));
		} catch (Exception e) {
			log(e.getMessage());
			capture("element_not_clickable");			
		}
		return  element;
	}
	protected WebElement isClickable(WebElement elementFrom) {
		String name = elementFrom.toString();
		String message = "Searching element " + name
		+ " for presence and clickability, will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
		WebElement element=null;
		try {
			System.out.println(message);
			element = wait.until(ExpectedConditions.elementToBeClickable(elementFrom));
		} catch (Exception e) {
			log(e.getMessage());
			capture("element_not_clickable");			
		}
		return  element;
	}
	protected List<WebElement> verifyNumberOfElementsToBe(By by, int number) {
		String name = by.toString();
		String message = "Searching elements list " + name
		+ " to be equal to "+number+", will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
	
		List<WebElement> elementList = null;
		try {
			System.out.println(message);
			elementList = wait.until(ExpectedConditions.numberOfElementsToBe(by,number));
		} catch (Exception e) {
			elementList = null;
			log(e.getMessage());
			capture("no element  "+name);
		}
		return elementList;
	}
	//Relative Element
	protected WebElement getRelativeAbove(By by, String tagName)throws Exception{
		String name = by.toString();
		String message = "Searching element relative to" + name
		+ " for presence, will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
		WebElement element = null;
		WebElement elementRelative = null;
		try {
			System.out.println(message);
			elementRelative = isPresent(by);
			element = wait.until(ExpectedConditions.presenceOfElementLocated(RelativeLocator.with(By.tagName(tagName)).above(elementRelative)));
		} catch (Exception e) {
			log(e.getMessage());
		}
		return element;
	}
	protected WebElement getRelativeBelow(By by,String tagName)throws Exception{
		String name = by.toString();
		String message = "Searching element relative to" + name
		+ " for presence, will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
		WebElement element = null;
		try {
			System.out.println(message);
			element = wait.until(ExpectedConditions.presenceOfElementLocated(RelativeLocator.with(By.tagName(tagName)).below(by)));
		} catch (Exception e) {
			log(e.getMessage());
		}
		return element;
	}
	protected WebElement getRelativeLeft(By by, String tagName)throws Exception{
		String name = by.toString();
		String message = "Searching element relative to" + name
		+ " for presence, will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
		WebElement element = null;
		WebElement elementRelative = null;
		try {
			System.out.println(message);
			elementRelative = isPresent(by);
			element = wait.until(ExpectedConditions.presenceOfElementLocated(RelativeLocator.with(By.tagName(tagName)).toLeftOf(elementRelative)));
		} catch (Exception e) {
			log(e.getMessage());
		}
		return element;
	}

	protected WebElement getRelativeLeft(WebElement elementInput, String tagName)throws Exception{
		String name = elementInput.toString();
		String message = "Searching element relative to" + name
		+ " for presence, will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
		WebElement element = null;
		try {
			System.out.println(message);
			element = wait.until(ExpectedConditions.presenceOfElementLocated(RelativeLocator.with(By.tagName(tagName)).toLeftOf(elementInput)));
		} catch (Exception e) {
			log(e.getMessage());
		}
		return element;
	}	
	protected WebElement getRelativeRight(By by, String tagName)throws Exception{
		String name = by.toString();
		String message = "Searching element relative to" + name
		+ " for presence, will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
		WebElement element = null;
		WebElement elementRelative = null;
		try {
			System.out.println(message);
			elementRelative = isPresent(by);
			element = wait.until(ExpectedConditions.presenceOfElementLocated(RelativeLocator.with(By.tagName(tagName)).toRightOf(elementRelative)));
		} catch (Exception e) {
			log(e.getMessage());
		}
		return element;
	}
	protected WebElement getRelativeRight(WebElement elementFrom, String tagName)throws Exception{
		String name = elementFrom.toString();
		String message = "Searching element relative to" + name
		+ " for presence, will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
		WebElement element = null;
		try {
			System.out.println(message);
			element = wait.until(ExpectedConditions.presenceOfElementLocated(RelativeLocator.with(By.tagName(tagName)).toRightOf(elementFrom)));
		} catch (Exception e) {
			log(e.getMessage());
		}
		return element;
	}
	protected WebElement getRelativeNear(By by, String tagName)throws Exception{
		String name = by.toString();
		String message = "Searching element relative to" + name
		+ " for presence, will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
		WebElement element = null;
		try {
			System.out.println(message);
			element = wait.until(ExpectedConditions.presenceOfElementLocated(RelativeLocator.with(By.tagName(tagName)).near(by)));
		} catch (Exception e) {
			log("#########its due to near"+e.getMessage());
		}
		return element;
	}
	//When element not in viewport
	protected List<WebElement> scrollAndFindElementsArePresent(By by)throws Exception {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(1));
		JavascriptExecutor j = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);
		Boolean isEnd = false;
		List<WebElement> elements = null;
		while(!isEnd) {
			try {
				elements = w.until(ExpectedConditions.presenceOfAllElementsLocatedBy(by));
			} catch (Exception e) {
				
			}
			if(elements!=null) 
				break;
			a.sendKeys(Keys.PAGE_DOWN).build().perform();
			isEnd = (Boolean)j.executeScript("if((window.innerHeight+window.scrollY)>=document.body.offsetHeight){return true;} else { return false; }");
			System.out.println("isEnd "+isEnd);
		}
		if(isEnd==true) {
			System.out.println("reached end");
			return elements;	
		}
		else {
			System.out.println("found element");
			return elements;
		}		
	}
	protected List<WebElement> scrollAndFindElementsAreVisible(By by)throws Exception {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(1));
		JavascriptExecutor j = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);
		Boolean isEnd = false;
		List<WebElement> elements = null;
		while(!isEnd) {
			try {
				elements = w.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(by));
			} catch (Exception e) {
				
			}
			if(elements!=null) 
				break;
			a.sendKeys(Keys.PAGE_DOWN).build().perform();
			isEnd = (Boolean)j.executeScript("if((window.innerHeight+window.scrollY)>=document.body.offsetHeight){return true;} else { return false; }");
			System.out.println("isEnd "+isEnd);
		}
		if(isEnd==true) {
			System.out.println("reached end");
			return elements;	
		}
		else {
			System.out.println("found element");
			return elements;
		}		
	}
	protected WebElement scrollAndFindElementsIsPresent(By by)throws Exception {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(1));
		JavascriptExecutor j = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);
		Boolean isEnd = false;
		WebElement element = null;
		while(!isEnd) {
			try {
				element = w.until(ExpectedConditions.presenceOfElementLocated(by));
			} catch (Exception e) {
				
			}
			if(element!=null) 
				break;
			a.sendKeys(Keys.PAGE_DOWN).build().perform();
			isEnd = (Boolean)j.executeScript("if((window.innerHeight+window.scrollY)>=document.body.offsetHeight){return true;} else { return false; }");
			System.out.println("isEnd "+isEnd);
		}
		if(isEnd==true) {
			System.out.println("reached end");
			return element;	
		}
		else {
			System.out.println("found element");
			return element;
		}		
	}
	protected WebElement scrollAndFindElementsIsVisible(By by)throws Exception {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(5));
		JavascriptExecutor j = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);
		Boolean isEnd = false;
		WebElement element = null;
		while(!isEnd) {
			try {
				element = w.until(ExpectedConditions.visibilityOfElementLocated(by));
			} catch (Exception e) {
				
			}
			if(element!=null) 
				break;
			a.sendKeys(Keys.DOWN).build().perform();
			isEnd = (Boolean)j.executeScript("if((window.innerHeight+window.scrollY)>=document.body.offsetHeight){return true;} else { return false; }");
			System.out.println("isEnd "+isEnd);
		}
		if(isEnd==true) {
			System.out.println("reached end");
			return element;	
		}
		else {
			System.out.println("found element");
			return element;
		}		
	}
	protected boolean isScrollReachedEnd() {
		Boolean isEnd = false;
		JavascriptExecutor j = (JavascriptExecutor) driver;
		
	try {
		isEnd =	(Boolean)j.executeScript("if((window.innerHeight+window.scrollY)>=document.body.offsetHeight){return true;} else { return false; }");
	} catch (Exception e) {
		System.out.println("exception finding boundary");
	}
	return isEnd;
	}
	//Alerts
	protected boolean isAlertPresent() throws Exception {
		String message = "waiting for alert "
		+ " will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
		+ " seconds";
		Alert alert = null;
		boolean isPresent = false;
		try {
			System.out.println(message);
			alert= wait.until(ExpectedConditions.alertIsPresent());
			if (alert!=null)
				isPresent=true;
		} catch (Exception e) {
			log(e.getMessage());
			capture("element_not_clickable");
		}
		return isPresent;
	}
	protected boolean isAlertPresent(int waitTime) throws Exception {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitTime));
		String message = "waiting for alert "
		+ " will wait by " + waitTime
		+ " seconds";
		Alert alert = null;
		boolean isPresent = false;
		try {
			System.out.println(message);
			alert= wait.until(ExpectedConditions.alertIsPresent());
			if (alert!=null)
				isPresent=true;
		} catch (Exception e) {
			log(e.getMessage());
			capture("element_not_clickable");
		}
		return isPresent;
	}
	
	protected void switchToAlert() {
		alert = driver.switchTo().alert();		
	}
	protected String getAlertText() {
		return alert.getText();
	}
	protected void acceptAlert() {
		alert.accept();
	}
	protected void dismissAlert() {
		alert.dismiss();
	}	
	protected void sendKeysAlert(String keys) {
		alert.sendKeys(keys);
	}
	//Frames
	protected boolean switchToFrameBy(By by){
		String message = "Waiting to switch to frame"
				+ ", will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
				+ " seconds";
		boolean isSwitched = false; 
		try {
			System.out.println(message);
			Thread.sleep(2000);
			this.driver = wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(by));
			System.out.println(currntIframe());
			isSwitched = true;
		} catch (Exception e) {
			log(e.getMessage());
			capture("frameSwitch");
		}
		return isSwitched;
	}
	protected boolean switchToFrame(WebElement element){
		String message = "Waiting to switch to frame"
				+ ", will wait by " + Constants.MAX_WAIT_TIME_TO_FIND_ELEMENT
				+ " seconds";
		boolean isSwitched = false; 
		try {
			System.out.println(message);
			Thread.sleep(2000);
			this.driver = wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(element));
			isSwitched = true;
		} catch (Exception e) {
			log(e.getMessage());
			capture("frameSwitch");
		}
		return isSwitched;
	}	
	protected boolean returnFromFrame(){
		boolean isSwitched = false;
		try {
			this.driver = driver.switchTo().parentFrame();
			Thread.sleep(2000);
			System.out.println(currntIframe());
			isSwitched = true;
		} catch (Exception e) {
			log(e.getMessage());
			capture("SwitchParentFrame");
		}
		return isSwitched;	
	}
	protected boolean returnToDefaultContent(){
		boolean isSwitched = false;
		try {
			this.driver = driver.switchTo().defaultContent();
			Thread.sleep(2000);
			System.out.println(currntIframe());
			isSwitched = true;
		} catch (Exception e) {
			log(e.getMessage());
			capture("SwitchParentFrame");
		}
		return isSwitched;	
	}
	protected String currntIframe() {
		JavascriptExecutor jsExecutor = (JavascriptExecutor)driver;
		return "current iframe is "+(String)jsExecutor.executeScript("return self.name");
	}
	//Local methods
	protected void highLightElement(WebElement element) throws InterruptedException{
		js.executeScript("arguments[0].setAttribute('style','border: 2px solid red;');", element);
		Thread.sleep(150);
		js.executeScript("arguments[0].style.border=''", element, "");
	}
	private void highLightElementHasStyle(WebElement element) throws InterruptedException{
		String originalStyle = (String)js.executeScript("return arguments[0].getAttribute('style');", element);
		String modifiedStyle = originalStyle+" border-color: red;";
		js.executeScript("arguments[0].setAttribute('style',arguments[1]);", element,modifiedStyle);
		Thread.sleep(150);
		js.executeScript("arguments[0].setAttribute('style',arguments[1]);", element,originalStyle);
	}
	
}
