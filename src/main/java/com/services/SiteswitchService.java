package com.services;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class SiteswitchService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;	
	ResponseFromPage responseFromPage;
	//Configuration 
		public String
		siteSwitchUrl="https://qa.steyr-traktoren.com/en/trainingsite/specialforces",
		verifyAgricultureTitle=Constants.VERIFY_DEFAULT_PAGE_TITLE,
		verifySpecialForcesTitle=Constants.VERIFY_DEFAULT_PAGE_TITLE,
		verifyAgricultureRGB=Constants.VERIFY_DEFAULT_RGB,
		verifySpecialForcesRGB=Constants.VERIFY_DEFAULT_RGB,
		verifyAgricultureText=Constants.VERIFY_DEFAULT_PAGE_TITLE,
		verifySpecialForcesText=Constants.VERIFY_DEFAULT_PAGE_TITLE;
		
		
	//By Locators
		By byAgricultureTab=By.xpath("//*[text()='Agriculture']");
		By bySpecialForcesTab=By.xpath("//*[text()='Special Forces']");
		By byContactUsButton =By.xpath("//*[text()='Contact us' and @class='button button--p-red ']");
		
	//Local
	
	
	

	public SiteswitchService(WebDriver driver)throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	public ResponseFromPage switchtoAgriculture() throws Exception {
		System.out.println("switching to"+verifyAgricultureText+ "tab");
		if (getPageTitle().equalsIgnoreCase(verifyAgricultureTitle)) {
			return new ResponseFromPage(true,"application switched to "+"<b>"+verifyAgricultureText+"</b>"+" site ");
		}
		else {	
		responseFromPage=clickButton(verifyAgricultureText,byAgricultureTab);
		if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true,"application switched to "+"<b>"+verifyAgricultureText+"</b>"+" site ");
		}
		
	}
	public ResponseFromPage verifyAgriculturePagetitle() throws Exception {
		responseFromPage=verifyTitle(verifyAgricultureTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Title Verified "+"<b>"+verifyAgricultureTitle+"</b>");
	}

	public ResponseFromPage switchtoSpecialForces() throws Exception {
		System.out.println("switching to"+verifySpecialForcesText+"tab");
		if (getPageTitle().equalsIgnoreCase(verifySpecialForcesTitle)) {
			return new ResponseFromPage(true,"application switched to "+"<b>"+verifySpecialForcesText+"</b"+" site ");
		}
		else {
		responseFromPage=clickButton(verifySpecialForcesText,bySpecialForcesTab);
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"application switched to "+"<b>"+verifySpecialForcesText+"</b"+" site ");
		}
		}
	
	public ResponseFromPage verifySpecialForcesPagetitle() throws Exception {
		responseFromPage=verifyTitle(verifySpecialForcesTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Title Verified "+"<b>"+verifySpecialForcesTitle+"</b>");
		}
	
	public ResponseFromPage verifyAgriculturePageUrl() throws Exception {
		if (driver.getCurrentUrl().contains(verifyAgricultureText))
		{
			return new ResponseFromPage (true,"Agriculture URL verified <br/>"+"<a href=\""+getUrl()+"\">"+getUrl()+"</a>");
		}
		else
		{
			return new ResponseFromPage(false,"Url doesn't contain Agriculture text <br/>"+"<a href=\""+getUrl()+"\">"+getUrl()+"</a>");
		}
		}	
		
		public ResponseFromPage verifySpecialForcesPageUrl() throws Exception {
			if (driver.getCurrentUrl().contains(verifySpecialForcesText))
			{
				return new ResponseFromPage (true,"Special Forces URL verified <br/>"+"<a href=\""+getUrl()+"\">"+getUrl()+"</a>");
			}
			else
			{
				return new ResponseFromPage(false,"Url doesn't contain Special forces text <br/>"+"<a href=\""+getUrl()+"\">"+getUrl()+"</a>");
			}	
		
			}
		
		public ResponseFromPage verifyAgricultureColourTheme() throws Exception {
			Thread.sleep(5000);
			String colour="";
			List<WebElement> ColorInstances=arePresent(byContactUsButton);
			ColorInstances.size();
			for (WebElement element :ColorInstances) {
				JavascriptExecutor jsExecutor = (JavascriptExecutor)driver;
				jsExecutor.executeScript("arguments[0].scrollIntoView();", element);
				colour=element.getCssValue("background-color");
				System.out.println(colour);
				//(colour.contains("rgba(226, 0, 38, 1)"))||(colour.equals("rgb(226, 0, 38)"))
				if(getRvalueFromRGB(colour).equals(getRvalueFromRGB(verifyAgricultureRGB)) && 
					getGvalueFromRGB(colour).equals(getGvalueFromRGB(verifyAgricultureRGB)) && 
					getBvalueFromRGB(colour).equals(getBvalueFromRGB(verifyAgricultureRGB)))
				{
					
				}
				else 
				{
					return new ResponseFromPage(false,"Back ground color not updated to Red i.e. expected is "+"<b>"+verifyAgricultureRGB+"</b>"+"But found"+"<b>"+colour+"</b>");
				}
			}
			return new ResponseFromPage(true,"Back ground color successfully updated to Red i.e."+"<b>"+verifyAgricultureRGB+"</b>");
		}
			
			
		public ResponseFromPage verifySpecialForcesColorTheme() throws Exception {
			Thread.sleep(5000);
			String colour="";
			List<WebElement> ColorInstances=arePresent(byContactUsButton);
			ColorInstances.size();
			for (WebElement element :ColorInstances) {
				JavascriptExecutor jsExecutor = (JavascriptExecutor)driver;
				jsExecutor.executeScript("arguments[0].scrollIntoView();", element);
				colour=element.getCssValue("background-color");
				System.out.println(colour);
				//(colour.equals("rgba(238, 128, 39, 1)"))||(colour.equals("rgb(238, 128, 39)"))
				if(getRvalueFromRGB(colour).equals(getRvalueFromRGB(verifySpecialForcesRGB)) && 
						getGvalueFromRGB(colour).equals(getGvalueFromRGB(verifySpecialForcesRGB)) && 
						getBvalueFromRGB(colour).equals(getBvalueFromRGB(verifySpecialForcesRGB)))
				{
					
				}
				else {
					return new ResponseFromPage(false,"Back ground color not updated to Orange i.e. expected is "+"<b>"+verifySpecialForcesRGB+"</b>"+"But found"+"<b>"+colour+"</b>");
				}
			}
			return new ResponseFromPage(true,"Back ground color successfully updated to Orange i.e. "+"<b>"+verifySpecialForcesRGB+"</b>");
		}
		
		public String getRvalueFromRGB(String color) {
			 return color.substring(color.indexOf("(")+1,color.indexOf(",")).trim();
		}
		
		public String getGvalueFromRGB(String color) {
			 return (color.substring(color.indexOf(",")+1,color.indexOf(",",color.indexOf(",")+1))).trim();
		}
		
		public String getBvalueFromRGB(String color) {
			 if(color.contains("rgba(")) {
			return ((color.substring((color.indexOf(",",color.indexOf(",")+1)+1), color.lastIndexOf(","))).trim());}
			 else  {
			return ((color.substring(color.lastIndexOf(",")+1,color.lastIndexOf(")"))).trim());}
			 
				}
		
		
	
}


