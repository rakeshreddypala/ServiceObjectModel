package com.services;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SampleService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	
	public SampleService(WebDriver driver) throws Exception{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	


}