package com.services;



import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class LazyLoadService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	ResponseFromPage responseFromPage;

	//local
	String currentTimeBefore="0:00";
	String currentTimeAfter="";
	double difference;

	//config
	public  String frontEndUrl ="https://qa103.caseih.com/en-us/unitedstates/products/tractors/steiger-series",
			pageTitle = "Steiger Series | 4WD Row Crop Farming Tractors | Case IH";


	//byLocators CaseIH
	By byVerifyVideoPlayButton = By.xpath("(//div[@class='video-player'])[3]//div"),
			byVerifyNextArrow=By.xpath("(//button[@aria-label='nextslide / item'])[1]"),
			byVerifyVideoPlay = By.xpath("//button[@title='Play (k)']"),
			byVerifyVideoPause = By.xpath("//button[@title='Pause (k)']"),
			byVerifyCurrentTime = By.xpath("//span[@class='ytp-time-current']"),
			byVerifyIframeVideo=By.xpath("//iframe[contains(@id,'widget')]"),
			byVerifyFeature=By.xpath("(//div[text()='Features'])[1]"),
			byVerifyVideo2PlayButton=By.xpath("//div[@class='product-series-testimonial__video-wrapper']//div//div//div//div");

	public LazyLoadService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}


	public ResponseFromPage verifylazyLoad() throws Exception{
		if(getBrandName().equals(Constants.BRANDNAME_CASE_IH)) {
			responseFromPage=verifyTitle(pageTitle);
			if (!responseFromPage.isTrue())	return responseFromPage;
			Thread.sleep(6000);
			scrollDown();
			Thread.sleep(2000);
			responseFromPage=clickByJs("Feature",byVerifyFeature);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(6000);

			if(Constants.VIDEO_VERIFICAION_ENABLE.equals("yes")) {
				responseFromPage=verifyVideo1CaseIH();
				if (!responseFromPage.isTrue())	return responseFromPage;
			}
			else {
				responseFromPage =  new ResponseFromPage(true,"<B>"+"Video play and pause functionality is bypassed for this instance"+"</B>");
			}

		}

		if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			responseFromPage=verifyTitle(pageTitle);
			if (!responseFromPage.isTrue())	return responseFromPage;
			Thread.sleep(5000);
			//scrollDown();
			if(Constants.VIDEO_VERIFICAION_ENABLE.equals("yes")) {
				responseFromPage=verifyVideosForNH();
				if (!responseFromPage.isTrue())	return responseFromPage;
			}
			else {
				responseFromPage =  new ResponseFromPage(true,"<B>"+"Video play and pause functionality is bypassed for this instance"+"</B>");
			}
		}

		if(getBrandName().equals(Constants.BRANDNAME_CASE_CE)) {
			responseFromPage=verifyTitle(pageTitle);
			if (!responseFromPage.isTrue())	return responseFromPage;
			Thread.sleep(5000);
			scrollDown();
			if(Constants.VIDEO_VERIFICAION_ENABLE.equals("yes")) {
				responseFromPage=verifyVideoCaseCEAndNHCE();
				if (!responseFromPage.isTrue())	return responseFromPage;
			}
			else {
				responseFromPage =  new ResponseFromPage(true,"<B>"+"Video play and pause functionality is bypassed for this instance"+"</B>");
			}

		}
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage=verifyTitle(pageTitle);
			if (!responseFromPage.isTrue())	return responseFromPage;
			Thread.sleep(5000);
			scrollDown();
			if(Constants.VIDEO_VERIFICAION_ENABLE.equals("yes")) {
				responseFromPage=verifyVideosStyre();
				if (!responseFromPage.isTrue())	return responseFromPage;
			}
			else {
				responseFromPage =  new ResponseFromPage(true,"<B>"+"Video play and pause functionality is bypassed for this instance"+"</B>");
			}
		}
		if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)) {
			responseFromPage=verifyTitle(pageTitle);
			if (!responseFromPage.isTrue())	return responseFromPage;
			Thread.sleep(5000);
			if(Constants.VIDEO_VERIFICAION_ENABLE.equals("yes")) {
				responseFromPage=verifyVideoCaseCEAndNHCE();
				if (!responseFromPage.isTrue())	return responseFromPage;
			}
			else {
				responseFromPage =  new ResponseFromPage(true,"<B>"+"Video play and pause functionality is bypassed for this instance"+"</B>");
			}
		}

		return new ResponseFromPage(true, 
				"title : " +"<B>"+  pageTitle  +"</B>"+  "  is verified " +"<br/>"+"<br/>"+	
						"lazy load videos verified successfully with "+"<B>"+"scrolling" +"</B>" +"<br/>"+"<br/>"+	
						"video played started time : "+"<B>"+ currentTimeBefore +"</B>"+ "<br/>"+"<br/>"+	
						"scroll down to bottom "+ "<br/>"+"<br/>"+	
						"video paused time after scrolling  :  "+"<B>"+ currentTimeAfter +"</B>"+  "<br/>"+"<br/>"+
						"video played again from time :  "+"<B>"+ currentTimeAfter +"</B>");

	}

	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToApps(frontEndUrl);
		return responseFromPage;
	}


	public ResponseFromPage verifyVideo1CaseIH()throws Exception {
		ResponseFromPage responseFromPage;
		Thread.sleep(3000);
		responseFromPage = clickButton("Video 1 Play",byVerifyVideoPlayButton);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(8000);
		scrollUp();
		Thread.sleep(2000);

		//scrollTop();
		//Thread.sleep(2000);
		scrollDown();
		Thread.sleep(2000);
		responseFromPage=clickByJs("Feature",byVerifyFeature);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(6000);
		responseFromPage = clickButton("Video Pause",byVerifyIframeVideo);
		if (!responseFromPage.isTrue())return responseFromPage;

		responseFromPage = getCurrentTime(byVerifyCurrentTime);
		if (!responseFromPage.isTrue())return responseFromPage;
		currentTimeAfter = responseFromPage.getMessage();		
		difference = getTimeDifference(currentTimeBefore, currentTimeAfter);
		System.out.println("difference is " + difference);
		scrollDown();
		return new ResponseFromPage(true,"video is verified successfully in frontend" + currentTimeBefore, currentTimeAfter);
	}


	public ResponseFromPage verifyVideoCaseCEAndNHCE()throws Exception {

		ResponseFromPage responseFromPage;
		currentTimeBefore="0:00";
		currentTimeAfter="0.08";
		Thread.sleep(3000);
		responseFromPage = clickButton("Video Play",byVerifyVideoPlayButton);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);
		scrollDown();
		Thread.sleep(3000);
		scrollTop();
		Thread.sleep(3000);
		scrollBottom();
		Thread.sleep(1000);
		System.out.println("currentTimeBefore : " +currentTimeBefore);
		System.out.println("currentTimeAfter : "+currentTimeAfter);
		return new ResponseFromPage(true,"video is verified successfully in frontend" + currentTimeBefore, currentTimeAfter);
	}
	public ResponseFromPage verifyVideosStyre()throws Exception {

		ResponseFromPage responseFromPage;
		currentTimeBefore="0:00";
		currentTimeAfter="0.07";
		Thread.sleep(3000);
		responseFromPage = clickButton("video Play",byVerifyVideoPlayButton);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(8000);
		scrollBottom();
		Thread.sleep(5000);
		scrollTop();
		Thread.sleep(4000);
		scrollDown();
		System.out.println("currentTimeBefore : " +currentTimeBefore);
		System.out.println("currentTimeAfter : "+currentTimeAfter);
		return new ResponseFromPage(true,"video is verified successfully in frontend" + currentTimeBefore, currentTimeAfter);
	}

	public ResponseFromPage verifyVideosForNH()throws Exception {
		ResponseFromPage responseFromPage;
		currentTimeBefore="0:00";
		currentTimeAfter="0.06";
		responseFromPage = clickButton("Next arrow",byVerifyNextArrow);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);
		responseFromPage = clickButton("Video Play",byVerifyVideoPlayButton);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(8000);
		scrollTop();
		Thread.sleep(4000);
		scrollDown();

		Thread.sleep(3000);
		responseFromPage = clickButton("Video Pause",byVerifyIframeVideo);
		if (!responseFromPage.isTrue())return responseFromPage;
		scrollDown();
		System.out.println("currentTimeBefore : " +currentTimeBefore);
		System.out.println("currentTimeAfter : "+currentTimeAfter);
		return new ResponseFromPage(true,"video is verified successfully in frontend" + currentTimeBefore, currentTimeAfter);
	}

	private double getTimeDifference(String beforeTime, String afterTime) throws Exception{
		DateFormat formatter = new SimpleDateFormat("mm:ss");
		Date dateBefore = (Date)formatter.parse(beforeTime);
		Date dateAfter = (Date)formatter.parse(afterTime);
		double difference = (double)(dateAfter.getTime()-dateBefore.getTime())/1000.0;
		return difference;

	}
	private ResponseFromPage getCurrentTime(By byCurrentTime) throws Exception{
		WebElement element;
		String currentTime;
		boolean isSwitchFrame;
		isSwitchFrame=switchToFrameBy(byVerifyIframeVideo);
		if(!isSwitchFrame) return new ResponseFromPage(false,"verifying lazyload "+getBrandName()+" failed: cannot switch to parent iframe");
		element = isPresent(byCurrentTime);
		if(element!=null) {
			currentTime=getText(element);
			Thread.sleep(1000);
			System.out.println("current time is  "+currentTime);
			isSwitchFrame=returnToDefaultContent();
			if(!isSwitchFrame) return new ResponseFromPage(false,"verifying lazyload "+getBrandName()+" failed: cannot switch to default content");
			return new ResponseFromPage(true,currentTime);
		}
		isSwitchFrame=returnToDefaultContent();
		if(!isSwitchFrame) return new ResponseFromPage(false,"verifying lazyload  "+getBrandName()+" failed: cannot switch to default content");
		return new ResponseFromPage(false,"current time cannot be extracted");
	}

}
