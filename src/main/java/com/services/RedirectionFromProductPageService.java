package com.services;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.ResponseFromPage;

public class RedirectionFromProductPageService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	ResponseFromPage responseFromPage;
	 public  String 
	 productPageUrl= "https://qa.casece.com/en/automationsite/products",
	 productPageUrl404 = "https://qa.casece.com/en/automationsite/products/default404",
	 productPageTitle = "Products Line | CASE",
	 productPageTitle404 = "404 | CASE";    
	public RedirectionFromProductPageService(WebDriver driver) throws Exception{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	 public ResponseFromPage verifyTitlePage(String title) {
			if(verifyPageTitle(title)==true) {
				return new ResponseFromPage(true,"Title verified: "+"<B>"+title+"</B>");
			}
			else {
				return new ResponseFromPage(false,"Wrong title: "+title);
			}
		}
}