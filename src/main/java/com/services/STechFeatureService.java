package com.services;





import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;


import com.utils.ResponseFromPage;

public class STechFeatureService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	ResponseFromPage responseFromPage;
	
	
	//local
	String label,cardTitle,discription,
	pageTitleCTA;

	//config
	public  String frontEndUrl ="https://qa103.steyr-traktoren.com/en/agriculture/products/tractors/terrus-cvt",
	pageTitle = "Terrus CVT | Tractor | Agriculture | STEYR Traktoren | Steyr";
	
	
	//byLocators
	By byVerifycloseBtn=By.xpath("//button[text()='REJECT ALL']"),
	byVerifyCardTitle=By.xpath("(//h3[@class='content-card-carousel-card__title content-card-carousel-card__margin-left-ul rich-text'])[5]"),
	byVerifyLabel=By.xpath("(//div[@class='content-card-carousel-card__label'])[5]"),
	byVerifyDiscription=By.xpath("(//div[@class='content-card-carousel-card__body-text content-card-carousel-card__margin-left-ul rich-text'])[5]"),
	byVerifyForward=By.xpath("(//button[@class='carousel-button__arrow'])[2]"),
	byVerifyBackward=By.xpath("(//button[@class='carousel-button__arrow'])[1]"),
	byVerifyCardLink=By.xpath("(//a[@class='button button--p-red '])[7]"),
	byVerifyImage=By.xpath("(//picture//img[@class='content-card-carousel-card__image'])[8]");
	
	public STechFeatureService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	public ResponseFromPage verifySTechFeature() throws Exception{
		clickOnCloseButton();
		Thread.sleep(3000);
		responseFromPage=verifyTitle(pageTitle);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(5000);
		
		scrollDown();
		
		responseFromPage=verifyLabel("Label name" ,byVerifyLabel);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(5000);
		
		responseFromPage=verifyDiscription("Discription" ,byVerifyDiscription);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(5000);
		scrollDown();
		responseFromPage=verifyCardTitle("card Title" ,byVerifyCardTitle);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(5000);
		scrollDown();
		responseFromPage=verifyImageIsBroken(byVerifyImage);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(5000);
		
		refresh();
		Thread.sleep(5000);
		refresh();

		responseFromPage=clickButton("Backward arrow" ,byVerifyBackward);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(5000);
		responseFromPage=clickButton("Forward arrow" ,byVerifyForward);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(5000);
		responseFromPage = clickLinkCTA("Link CTA",byVerifyCardLink);    
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		
		 return new ResponseFromPage(true, 
				 "title : "+"<B>"+ pageTitle +"</B>"+ "  is verified  " +"<br/>"+"<br/>"+
						 "Label : "+"<B>"+ label +"</B>"+ "  is verified  " +"<br/>"+"<br/>"+
						 "Card Title : "+"<B>"+ cardTitle +"</B>"+ "  is verified  " +"<br/>"+"<br/>"+
						 "Discription : "+ "<B>"+ discription +"</B>" +"<br/>"+"<br/>"+
						 "CTA  page title : "+"<B>"+  pageTitleCTA +"</B>" +"<br/>"+"<br/>"+
						 "<B>"+"Forward arrow "+"</B>"+ " clicked and verified  " +"<br/>"+"<br/>"+
						 "<B>"+"Backward arrow "+"</B>"+ "   clicked and verified  " +"<br/>"+"<br/>" 
						 +"image is present and verified "+"<br/>"+"<br/>");
	        		
	}
	private void clickOnCloseButton()throws Exception{
		WebElement rejectAll = isVisible(byVerifycloseBtn);
		if(rejectAll!=null) {
			click(rejectAll);
		}
	}
	
public ResponseFromPage clickLinkCTA(String key,By by) throws Exception {
		
		WebElement element = isClickable(by);
		if(element!=null){
			scrollToElement(element);
			responseFromPage=clickByJs("CTA", element);
			if (!responseFromPage.isTrue())	return responseFromPage;
			Thread.sleep(3000);
			 pageTitleCTA = getPageTitle();
		    return new ResponseFromPage(true,key+" button is clicked" + pageTitleCTA);
	   }else {
		   return new ResponseFromPage(true,key+" button is not clicked");
	   }
		
		
	}
    public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToApps(frontEndUrl);
		return responseFromPage;
	}
   
    public ResponseFromPage verifyLabel(String name,By byVerifyText)throws Exception{
		WebElement bylabel = isPresent(byVerifyText);
		if(bylabel!=null) {
			label =bylabel.getText();
			 return new ResponseFromPage(true, "Label is present");    		
		}
		else {
			 return new ResponseFromPage(false, "Label is not present"); 
		}
		
	}
 	
    public ResponseFromPage verifyCardTitle(String name,By byVerifyText)throws Exception{
		WebElement byTitle = isPresent(byVerifyText);
		if(byTitle!=null) {
			cardTitle =byTitle.getText();
			 return new ResponseFromPage(true, "card title is present");    		
		}
		else {
			 return new ResponseFromPage(false, "card title is not present"); 
		}
	}
    public ResponseFromPage verifyDiscription(String name,By byVerifyText)throws Exception{
		WebElement byDiscription = isPresent(byVerifyText);
		if(byDiscription!=null) {
			discription =byDiscription.getText();
			 return new ResponseFromPage(true, "discription is present");    		
		}
		else {
			 return new ResponseFromPage(false, "discription is not present"); 
		}
	}
}
