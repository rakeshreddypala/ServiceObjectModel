package com.services;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.ResponseFromPage;

public class RedirectionFromEditorialPageService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	ResponseFromPage responseFromPage;
    public String 
    editorialPageUrl= "https://qa.casece.com/en/trainingsite/test-team/news/newsmainpage",
    editorialPageUrl404 = "https://qa.casece.com/en/trainingsite/test-team/news/newsmainpage/default404",
    editorialPageTitle = "NewsMainPageTest | CASE",
    editorialPageTitle404 = "404 | CASE";  
	public RedirectionFromEditorialPageService(WebDriver driver) throws Exception{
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
