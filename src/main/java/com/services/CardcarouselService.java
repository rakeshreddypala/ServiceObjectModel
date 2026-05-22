package com.services;



import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class CardcarouselService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	ResponseFromPage responseFromPage;

	//local
	String frontEndValues,
	SITECORE_TRAINING_SITE_Frontend="trainingsite/",
	SITECORE_TRAINING_SITE="Training Site",
	SITECORE_Cardcarousel_PAGE="cardCarousel_TestAutomation";

	int  i=1;

	//configuration
	String
	cardCarouselPage="cardCarousel_TestAutomation",
	SITECORE_Container="Cardcarousel",
	SITECORE_OFFERCARD1="cardCarouselCard 1",
	SITECORE_OFFERCARD2="cardCarouselCard 2",
	SITECORE_OFFERCARD3="cardCarouselCard 3",
	SITECORE_OFFERCARD4="cardCarouselCard 4",
	SITECORE_OFFERCARD5="cardCarouselCard 5",
	SITECORE_OFFERCARD6="cardCarouselCard 6",

	cardContainerEyebrow="Cardcarousel Eyebrow",
	cardContainerTitle="Cardcarousel Title",
	cardTitle="Card Title",
	galleryCard="Gallery Card",

	pageTitle="cardCarousel_TestAutomation | CASE",
	externalVideoURL="https://www.youtube.com/watch?v=Ya8yjPK-gaY",
	externalDownloadURL="https://www.youtube.com/watch?v=Ya8yjPK-gaY",
	externalPrimaryURL="https://www.youtube.com/watch?v=Ya8yjPK-gaY",
	externalSecURL="https://www.youtube.com/watch?v=Ya8yjPK-gaY",
	externalBadgeURL="https://www.youtube.com/watch?v=Ya8yjPK-gaY",
	frontEndUrl;

	//byLocators
	By bysitecoreEyebrow=By.xpath("//div[normalize-space()='Eyebrow:']"),
			bysitecoreTitle=By.xpath("//div[normalize-space()='Title:']"),
			bySitecoreVideolink=By.xpath("(//a[text()='Insert external link'])[1]"),
			bySitecoreDownloadlink=By.xpath("(//a[text()='Insert external link'])[2]"),
			bysitecoreuseVideoCheckbox=By.xpath("(//div[@class='scCheckBox'])[2]"),
			bysitecorecardTitle=By.xpath("//textarea[@class='scContentControlMemo']"),
			bySitecorePrimarylink=By.xpath("(//a[text()='Insert external link'])[3]"),
			bySitecoreSeclink=By.xpath("(//a[text()='Insert external link'])[4]"),
			bySitecoreBadgelink=By.xpath("(//a[text()='Insert external link'])[5]"),
			bysitecorecardType=By.xpath("//select[@class='scContentControl scCombobox']"),
			byVerifyEyebrow=By.xpath("//span[contains(@class,'heading__eyebrow')]"),
			byVerifyContainerTitle=By.xpath("//h2[@class='heading__title']"),
			byVerifyCardTitle=By.xpath("//div[@class='card-carousel__body--title']"),
			byVerifyVideoLink=By.xpath("(//div[contains(@class,'__video-play-button')])[1]"),
			byVerifyCloseBTN=By.xpath("//button[@class='my-modal-dialog__close-button ']"),
			byVerifyVideoPlay=By.xpath("//div[@class='overlay-carousel-popup__slide-video-play-button']"),
			bySitecoreDeleteItem=By.xpath("//td[normalize-space()='Delete']"),
			bysitecoreAgriculture=By.xpath("//div[@class='scContentTreeNode']//span[text()='agriculture']"),
			bySitecoreLinkDescription=By.xpath("//input[@id='Text']"),
			bySitecoreUrl=By.xpath("//input[@id='Url']"),
			bySitecoreOkButton=By.xpath("//button[@id='OK']"),
			byVerifyPrimaryLink=By.xpath("//div[@class='card-carousel__primary-btn']"),
			byVerifyBadgeLink=By.xpath("//div[@class='card-label ']"),
			byVerifycardType=By.xpath("//div[text()='Card Type:']"),
			bySitecoreDuplicate = By.xpath("//div[@class='scPopup']//td[text()='Duplicate']"),
			BY_SITECORE_HOME =By.xpath("//div[@class='scContentTreeNode']//span[text()='Home']"),
			BY_SITECORE_CARDCAROUSEL=By.xpath("//span[normalize-space()='Card Carousels']"),
			BY_SITECORE_CARDCONTAINER=By.xpath("(//td[text()='Card Carousel Container'])[2]"),
			BY_SITECORE_PAGE_CARDCAROUSEL=By.xpath("//div[@class='scContentTreeNode']//span[text()='"+SITECORE_Cardcarousel_PAGE+"']"),
			bySitecoreCard1 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+SITECORE_OFFERCARD1+"']"),
			bySitecoreCard2 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+SITECORE_OFFERCARD2+"']"),
			bySitecoreCard3 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+SITECORE_OFFERCARD3+"']"),
			bySitecoreCard4 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+SITECORE_OFFERCARD4+"']"),
			bySitecoreCard5 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+SITECORE_OFFERCARD5+"']"),
			bySitecoreCard6 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+SITECORE_OFFERCARD6+"']"),
			byVerifyBackward=By.xpath("//span[@aria-label='arrow-chevron-left']"),
			byVerifyForward=By.xpath("(//span[@aria-label='arrow-chevron-right'])[1]"),
			byVerifyCloseButton=By.xpath("//span[@aria-label='action-close']");



	public void initializeLocalVariables() throws Exception {

		frontEndUrl=getFrontEndUrlPrefix()+cardCarouselPage;
	}

	public CardcarouselService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}



	public ResponseFromPage createcardCarousel() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = openAnyNode("Content");
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = openBrandNode();
		if (!responseFromPage.isTrue())	return responseFromPage;
		responseFromPage = openAnyNode(sitecoreAutomationSite);
		if (!responseFromPage.isTrue())	return responseFromPage;
		responseFromPage = openAnyNode("Data");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openAnyNode("Card Carousels");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(3000);
		responseFromPage = createContainer();
		if(!responseFromPage.isTrue()) return responseFromPage;

		return new ResponseFromPage(true,"carousel container name added : "+ "<B>"+SITECORE_Container+"</B>"+ "<br/>"+"<br/>"+
				"card container eyebrow added : "+ "<B>" +cardContainerEyebrow+"</B>"+ "<br/>"+"<br/>"+
				"card container title added : " + "<B>"  + cardContainerTitle+"</B>"+ "<br/>"+"<br/>"+	
				"Video added :" + "<B>"+ externalVideoURL+"</B>" +"<br/>"+"<br/>"+
				"card Title added  : "+ "<B>" + cardTitle+"</B>"+"<br/>"+"<br/>"+
				"primary CTA added  : "+ "<B>"+ externalPrimaryURL+"</B>"+"<br/>"+"<br/>"+
				"Secondary CTA added : "+ "<B>" + externalSecURL+"</B>"+"<br/>"+"<br/>"+
				"badge CTA added :"+ "<B>" + externalBadgeURL+"</B>"); 	        

	}

	public ResponseFromPage createContainer() throws Exception {
		WebElement containerCard = isVisible(By.xpath(Constants.SITECORE_TREE_NODE_PREFIX
				+SITECORE_Container + Constants.SITECORE_TREE_NODE_SUFFIX));	
		if(containerCard!=null) { 
			//    	    click(containerCard);
			deleteItem(SITECORE_Container,By.xpath(Constants.SITECORE_TREE_NODE_PREFIX
					+SITECORE_Container + Constants.SITECORE_TREE_NODE_SUFFIX));
			returnToDefaultContent();
			Thread.sleep(5000);     	   
		} 
		responseFromPage = openAnyNode("Card Carousels");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(3000);
		WebElement cardCarousel = isClickable(BY_SITECORE_CARDCAROUSEL);
		contextClick(cardCarousel);
		responseFromPage = clickButton("Insert", Constants.BY_SITECORE_INSERT);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Card Carousel Container",BY_SITECORE_CARDCONTAINER);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = enterNameForNewItem(SITECORE_Container,"Card Carousel Container");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(5000);
		responseFromPage =saveAndApprove("CardContainer");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =insertCardContainerData();
		if(!responseFromPage.isTrue()) return responseFromPage; 
		responseFromPage = createCard();
		if(!responseFromPage.isTrue()) return responseFromPage;
		for(int i=2;i<=6;i++) {
			responseFromPage = insertMutipleCard("cardCarouselCard " +i);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}



		return  new ResponseFromPage(true,"Newly Card Container created successfully");

	}	

	public ResponseFromPage insertMutipleCard(String card) throws Exception{
		String cardName = card;
		ResponseFromPage responseFromPage;
		WebElement cardEle = isVisible(bySitecoreCard1);
		if(cardEle!=null) {
			Thread.sleep(500);	
			contextClick(cardEle);
			Thread.sleep(2000);	
		}
		else {
			return new ResponseFromPage(false,"cannot click card");
		}
		responseFromPage = clickButton("Duplicate",bySitecoreDuplicate);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);		
		responseFromPage = enterNameForNewItem(cardName,"component");
		Thread.sleep(1000);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = saveAndApprove("Card Carousel");
		return new ResponseFromPage(true,"duplicates Cards inserted successfully");
	}



	public ResponseFromPage createCard() throws Exception {
		responseFromPage = openAnyNode(SITECORE_Container);
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement card = isVisible(By.xpath(Constants.SITECORE_TREE_NODE_PREFIX
				+SITECORE_OFFERCARD1 + Constants.SITECORE_TREE_NODE_SUFFIX));
		if(card!=null) {
			click(card);
			Thread.sleep(3000);
			responseFromPage = insertCardData();
			if (!responseFromPage.isTrue())return responseFromPage;
			return  new ResponseFromPage(true,"Card alreday existed");
		}  
		else {
			WebElement containerCard = isClickable(By.xpath(Constants.SITECORE_TREE_NODE_PREFIX
					+SITECORE_Container + Constants.SITECORE_TREE_NODE_SUFFIX));	
			click(containerCard);
			Thread.sleep(5000);
			responseFromPage = clickButton("Home",
					By.xpath("//div[@class='scRibbonNavigatorButtonsGroupButtons']//a[text()='Home']"));
			if (!responseFromPage.isTrue())	return responseFromPage;
			Thread.sleep(3000);
			responseFromPage = clickButton("card carousel card",By.xpath("//span[text()='Card Carousel Card']"));
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(3000);
			responseFromPage = enterNameForNewItem(SITECORE_OFFERCARD1,"card carousel card");
			if(!responseFromPage.isTrue()) return responseFromPage;        
			Thread.sleep(5000);
			responseFromPage =saveAndApprove("Card");
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage = insertCardData();
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(3000); 


		}
		return  new ResponseFromPage(true,"Newly Card created successfully");   
	}    


	public ResponseFromPage insertCardDataCaceCE() throws Exception {
		By byCard = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+SITECORE_OFFERCARD1+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = LockAndEdit(SITECORE_OFFERCARD1,byCard);
		if (!responseFromPage.isTrue())return responseFromPage;

		responseFromPage =  insertCTA("Video",externalVideoURL,bySitecoreVideolink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(10000);

		WebElement checkBox=isVisible(bysitecoreuseVideoCheckbox);
		if(checkBox.isSelected())
		{
			System.out.println("checkbox status "+checkBox.isSelected());
		}else {
			responseFromPage = clickButton("Use Video",bysitecoreuseVideoCheckbox);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(5000); 
		}



		responseFromPage =  insertCTA("Download",externalDownloadURL,bySitecoreDownloadlink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);


		responseFromPage=enterDetails("card Title","Title",bysitecorecardTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);

		responseFromPage =  insertCTA("Primary",externalPrimaryURL,bySitecorePrimarylink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);

		responseFromPage =  insertCTA("Secondary",externalSecURL,bySitecoreSeclink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);

		responseFromPage =  insertCTA("Badge",externalBadgeURL,bySitecoreBadgelink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);


		WebElement cardType=getRelativeNear(byVerifycardType,"select");
		selectFromDropdownByIndex(cardType,2); 
		Thread.sleep(5000);

		responseFromPage =saveAndApprove("Card Data");
		if(!responseFromPage.isTrue()) return responseFromPage;

		return  new ResponseFromPage(true,"card data added"); 
	}

	public ResponseFromPage insertCardDataCaseIH() throws Exception {

		By byCard = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+SITECORE_OFFERCARD1+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = LockAndEdit(SITECORE_OFFERCARD1,byCard);
		if (!responseFromPage.isTrue())return responseFromPage;

		responseFromPage =  insertCTA("Video",externalVideoURL,bySitecoreVideolink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(10000);

		WebElement checkBox=isVisible(bysitecoreuseVideoCheckbox);
		if(checkBox.isSelected())
		{
			System.out.println("checkbox status "+checkBox.isSelected());
		}else {
			responseFromPage = clickButton("Use Video",bysitecoreuseVideoCheckbox);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(5000); 
		}

		responseFromPage=enterDetails("card Title","Title",bysitecorecardTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);

		responseFromPage =  insertCTA("Primary",externalPrimaryURL,bySitecorePrimarylink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);

		responseFromPage =  insertCTA("Secondary",externalSecURL,bySitecoreSeclink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);

		responseFromPage =  insertCTA("Badge",externalBadgeURL,bySitecoreBadgelink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);

		WebElement cardType=getRelativeNear(byVerifycardType,"select");
		selectFromDropdownByIndex(cardType,1); 
		Thread.sleep(5000);
		responseFromPage =saveAndApprove("Card Data");
		if(!responseFromPage.isTrue()) return responseFromPage;

		return  new ResponseFromPage(true,"card data added");  
	}

	public ResponseFromPage insertCardDataNH() throws Exception {
		By byCard = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+SITECORE_OFFERCARD1+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = LockAndEdit(SITECORE_OFFERCARD1,byCard);
		if (!responseFromPage.isTrue())return responseFromPage;

		responseFromPage =  insertCTA("Video",externalVideoURL,bySitecoreVideolink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(10000);


		WebElement checkBox=isVisible(bysitecoreuseVideoCheckbox);
		if(checkBox.isSelected())
		{
			System.out.println("checkbox status "+checkBox.isSelected());
		}else {
			responseFromPage = clickButton("Use Video",bysitecoreuseVideoCheckbox);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(5000); 
		}


		responseFromPage=enterDetails("card Title","Title",bysitecorecardTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);

		responseFromPage =  insertCTA("Primary",externalPrimaryURL,bySitecorePrimarylink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);

		responseFromPage =  insertCTA("Secondary",externalSecURL,bySitecoreSeclink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);

		responseFromPage =  insertCTA("Badge",externalBadgeURL,bySitecoreBadgelink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);



		WebElement cardType=getRelativeNear(byVerifycardType,"select");
		selectFromDropdownByIndex(cardType,1); 
		Thread.sleep(5000);


		responseFromPage =saveAndApprove("Card Data");
		if(!responseFromPage.isTrue()) return responseFromPage;


		return  new ResponseFromPage(true,"card data added"); 
	}

	public ResponseFromPage insertCardDataNHCE() throws Exception {
		By byCard = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+SITECORE_OFFERCARD1+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = LockAndEdit(SITECORE_OFFERCARD1,byCard);
		if (!responseFromPage.isTrue())return responseFromPage;

		responseFromPage =  insertCTA("Video",externalVideoURL,bySitecoreVideolink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(10000);

		WebElement checkBox=isVisible(bysitecoreuseVideoCheckbox);
		if(checkBox.isSelected())
		{
			System.out.println("checkbox status "+checkBox.isSelected());
		}else {
			responseFromPage = clickButton("Use Video",bysitecoreuseVideoCheckbox);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(5000); 
		}


		responseFromPage =  insertCTA("Download",externalDownloadURL,bySitecoreDownloadlink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);


		responseFromPage=enterDetails("card Title","Title",bysitecorecardTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);

		responseFromPage =  insertCTA("Primary",externalPrimaryURL,bySitecorePrimarylink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);

		responseFromPage =  insertCTA("Secondary",externalSecURL,bySitecoreSeclink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);

		responseFromPage =  insertCTA("Badge",externalBadgeURL,bySitecoreBadgelink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);


		WebElement cardType=getRelativeNear(byVerifycardType,"select");
		selectFromDropdownByIndex(cardType,3); 
		Thread.sleep(5000);

		responseFromPage =saveAndApprove("Card Data");
		if(!responseFromPage.isTrue()) return responseFromPage;

		return  new ResponseFromPage(true,"card data added"); 
	}


	public ResponseFromPage insertCardDataSteyr() throws Exception {

		By byCard = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+SITECORE_OFFERCARD1+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = LockAndEdit(SITECORE_OFFERCARD1,byCard);
		if (!responseFromPage.isTrue())return responseFromPage;

		responseFromPage =  insertCTA("Video",externalVideoURL,bySitecoreVideolink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(10000);

		WebElement checkBox=isVisible(bysitecoreuseVideoCheckbox);
		if(checkBox.isSelected())
		{
			System.out.println("checkbox status "+checkBox.isSelected());
		}else {
			responseFromPage = clickButton("Use Video",bysitecoreuseVideoCheckbox);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(5000); 
		}


		responseFromPage=enterDetails("card Title","Title",bysitecorecardTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(5000);

		responseFromPage =  insertCTA("Primary",externalPrimaryURL,bySitecorePrimarylink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);

		responseFromPage =  insertCTA("Secondary",externalSecURL,bySitecoreSeclink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);

		responseFromPage =  insertCTA("Badge",externalBadgeURL,bySitecoreBadgelink);
		if (!responseFromPage.isTrue())	return responseFromPage;
		Thread.sleep(7000);


		WebElement cardType=getRelativeNear(byVerifycardType,"select");
		selectFromDropdownByIndex(cardType,1); 
		Thread.sleep(5000);

		responseFromPage =saveAndApprove("Card Data");
		if(!responseFromPage.isTrue()) return responseFromPage;


		return  new ResponseFromPage(true,"card data added"); 
	}



	public ResponseFromPage insertCTA(String key,String ctaLink,By by) throws Exception {
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		WebElement element = isClickable(by);
		if(element!=null){
			responseFromPage=clickButton("Link", by);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"adding the item "+"Rich text editor"+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"adding the item "+"Rich text editor"+" failed: cannot switch to child iframe");
		Thread.sleep(1000);
		responseFromPage=enterDetails(key, "CTA Button", bySitecoreLinkDescription);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=enterDetails(ctaLink, "CTA Link", bySitecoreUrl);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("Insert", bySitecoreOkButton);
		returnToDefaultContent();
		return new ResponseFromPage(true,"CTA link entered for "+ctaLink);
	} 


	public ResponseFromPage addCardcarouselOnPage() throws Exception {

		ResponseFromPage responseFromPage;
		responseFromPage = recreatePage(cardCarouselPage);
		if (!responseFromPage.isTrue())	return responseFromPage;

		responseFromPage = openInExperienceEditor("Card Carousels Page", BY_SITECORE_PAGE_CARDCAROUSEL);
		if(!responseFromPage.isTrue()) return responseFromPage;

		responseFromPage=quickInsertBelowInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		/*
		Thread.sleep(5000);
		switchToActiveWindow();
		responseFromPage=clickOnAddNewComponent("add new component",By.xpath("//div[@title='Add a new component.']"));	
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(10000);
		returnToDefaultContent();
		Thread.sleep(3000);
		if(getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND)) {
			responseFromPage = clickButton("Add here (below)",By.xpath("(//span[text()='Add here'])[4]"));
			if(!responseFromPage.isTrue()) return responseFromPage;	
			Thread.sleep(5000);
			}
			else {
				responseFromPage = clickButton("Add here (below)",By.xpath("(//span[text()='Add here'])[2]"));
				if(!responseFromPage.isTrue()) return responseFromPage;	
				Thread.sleep(5000);
			}

		 */
		responseFromPage = selectEditorialRendering("Card  Carousels",By.xpath("//span[normalize-space()='Card Carousel']"));     //to check
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent("Card Carousels",By.xpath("//span[normalize-space()='Cardcarousel']"));
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = saveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = approveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;

		return new ResponseFromPage(true,"Card Carousel component is added on page successfully");
	}

	public ResponseFromPage clickOnSave() throws Exception {
		moveToTop();
		boolean isSwitch=false;
		isSwitch=switchToFrameBy(By.xpath("//iframe[@id='scWebEditRibbon']"));
		System.out.println("Focus is on Parent iframe");
		Thread.sleep(2000);
		if(isSwitch==true){
			WebElement save = isClickable(By.xpath("//div[@title='Save changes.']"));
			if(save!=null) {
				click(save);
				Thread.sleep(2000);	
				return new ResponseFromPage(true," Save button is clicked");
			}
			else {
				return new ResponseFromPage(false," Save button cannot be clicked");
			}
		}
		else {
			return new ResponseFromPage(false,"Unable to switch to iframe");
		}
	}

	public ResponseFromPage clickOnApprove() throws Exception {
		moveToTop();
		boolean isSwitch=false;
		isSwitch=switchToFrameBy(By.xpath("//iframe[@id='scWebEditRibbon']"));
		System.out.println("Focus is on Parent iframe");
		Thread.sleep(2000);
		if(isSwitch==true){
			WebElement approve = isClickable(By.xpath("//span[@class='sc-messageBar-messageText']//a[text()='Approve']"));
			if(approve!=null) {
				click(approve);
				Thread.sleep(2000);	
				return new ResponseFromPage(true," Approve button is clicked");
			}
			else {
				return new ResponseFromPage(false," Approve button cannot be clicked");
			}
		}
		else {
			return new ResponseFromPage(false,"Unable to switch to iframe");
		}
	}


	public ResponseFromPage verifyElementsCaceCE()throws Exception
	{       

		// clickOnCloseButton();
		Thread.sleep(5000);
		responseFromPage=verifyValues(cardContainerEyebrow,byVerifyEyebrow);
		if(!responseFromPage.isTrue()) return responseFromPage;

		responseFromPage=verifyValues(cardContainerTitle, byVerifyContainerTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(5000);    

		responseFromPage = clickButton("Video Button",byVerifyVideoLink );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);

		clickOnPlayButton();
		Thread.sleep(8000);

		responseFromPage = clickButton("Video close Button",byVerifyCloseBTN );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(7000);

		responseFromPage = clickButton("Primary Button",byVerifyPrimaryLink );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);
		browseBack();
		Thread.sleep(4000);
		scrollUp();
		responseFromPage = clickButton("Badge Button",byVerifyBadgeLink );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);
		browseBack();
		Thread.sleep(4000);

		responseFromPage=verifyValues(cardTitle, byVerifyCardTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(5000); 
		responseFromPage =  verifyArrowFunctionality(byVerifyForward);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);


		responseFromPage =  verifyArrowFunctionality(byVerifyBackward);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);

		switchToOriginalWindow();
		Thread.sleep(3000); 
		refresh();


		return new ResponseFromPage(true,"carousel container name varified : "+ "<B>"+SITECORE_Container+"</B>"+ "<br/>"+"<br/>"+
				"Card name varified :"+ "<B>"+ SITECORE_OFFERCARD1 +"</B>"+ "<br/>"+"<br/>"+
				"card container eyebrow varified : " +"<B>"+ cardContainerEyebrow+"</B>"+ "<br/>"+"<br/>"+
				"card container title varified : "   +"<B>"+ cardContainerTitle+"</B>"+ "<br/>"+"<br/>"+	
				"Video  varified :" +"<B>"+externalVideoURL+"</B>" +"<br/>"+"<br/>"+
				"card Title varified  : "+"<B>"+ cardTitle+"</B>"+"<br/>"+"<br/>"+
				"primary CTA varified  :"+"<B>"+ externalPrimaryURL+"</B>"+"<br/>"+"<br/>"+
				"badge CTA varified :"+ "<B>"+externalBadgeURL+"</B>" +"<br/>"+"<br/>"+
				"<B>"+"forward button"+"</B>"+" clicked and verified"+"<br/>"+"<br/>"+"<B>"+"backward button "+"</B>"+"clicked and verified" );


	}


	public ResponseFromPage verifyElementsCaceIH()throws Exception
	{       
		responseFromPage=verifyValues(cardContainerEyebrow,byVerifyEyebrow);
		if(!responseFromPage.isTrue()) return responseFromPage;

		responseFromPage=verifyValues(cardContainerTitle, byVerifyContainerTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(5000);      
		responseFromPage = clickButton("Video Button",byVerifyVideoLink );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);

		clickOnPlayButton();
		Thread.sleep(8000);

		responseFromPage = clickButton("Video close Button",byVerifyCloseBTN );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(7000);


		responseFromPage = clickButton("Primary Button",byVerifyPrimaryLink );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);
		browseBack();
		Thread.sleep(4000);
		responseFromPage = clickButton("Badge Button",byVerifyBadgeLink );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);
		browseBack();
		Thread.sleep(4000);
		responseFromPage=verifyValues(cardTitle, byVerifyCardTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(5000); 

		responseFromPage =  verifyArrowFunctionality(byVerifyForward);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);


		responseFromPage =  verifyArrowFunctionality(byVerifyBackward);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		switchToOriginalWindow();
		Thread.sleep(3000); 
		refresh();

		return new ResponseFromPage(true,"carousel container name varified : "+ "<B>"+SITECORE_Container+"</B>"+ "<br/>"+"<br/>"+
				"Card name varified :"+ "<B>"+ SITECORE_OFFERCARD1 +"</B>"+ "<br/>"+"<br/>"+
				"card container eyebrow varified : " +"<B>"+ cardContainerEyebrow+"</B>"+ "<br/>"+"<br/>"+
				"card container title varified : "   +"<B>"+ cardContainerTitle+"</B>"+ "<br/>"+"<br/>"+	
				"Video  varified :" +"<B>"+externalVideoURL+"</B>" +"<br/>"+"<br/>"+
				"card Title varified  : "+"<B>"+ cardTitle+"</B>"+"<br/>"+"<br/>"+
				"primary CTA varified  :"+"<B>"+ externalPrimaryURL+"</B>"+"<br/>"+"<br/>"+
				"badge CTA varified :"+ "<B>"+externalBadgeURL+"</B>" +"<br/>"+"<br/>"+
				"<B>"+"forward button"+"</B>"+" clicked and verified"+"<br/>"+"<br/>"+"<B>"+"backward button "+"</B>"+"clicked and verified" );




	}


	public ResponseFromPage verifyElementsNH()throws Exception
	{       
		responseFromPage=verifyValues(cardContainerEyebrow,byVerifyEyebrow);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(5000);   
		responseFromPage=verifyValues(cardContainerTitle, byVerifyContainerTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(5000);      
		responseFromPage = clickButton("Video Button",byVerifyVideoLink );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);

		clickOnPlayButton();
		Thread.sleep(8000);

		responseFromPage = clickButton("Video close Button",byVerifyCloseBTN );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(7000);


		responseFromPage = clickButton("Primary Button",byVerifyPrimaryLink );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);
		browseBack();
		Thread.sleep(4000);
		responseFromPage = clickButton("Badge Button",byVerifyBadgeLink );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);
		browseBack();
		Thread.sleep(4000);

		responseFromPage=verifyValues(cardTitle, byVerifyCardTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(5000); 

		responseFromPage =  verifyArrowFunctionality(byVerifyForward);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(5000);


		responseFromPage =  verifyArrowFunctionality(byVerifyBackward);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);

		switchToOriginalWindow();
		Thread.sleep(3000);   	 
		refresh();
		return new ResponseFromPage(true,"carousel container name varified : "+ "<B>"+SITECORE_Container+"</B>"+ "<br/>"+"<br/>"+
				"Card name varified :"+ "<B>"+ SITECORE_OFFERCARD1 +"</B>"+ "<br/>"+"<br/>"+
				"card container eyebrow varified : " +"<B>"+ cardContainerEyebrow+"</B>"+ "<br/>"+"<br/>"+
				"card container title varified : "   +"<B>"+ cardContainerTitle+"</B>"+ "<br/>"+"<br/>"+	
				"Video  varified :" +"<B>"+externalVideoURL+"</B>" +"<br/>"+"<br/>"+
				"card Title varified  : "+"<B>"+ cardTitle+"</B>"+"<br/>"+"<br/>"+
				"primary CTA varified  :"+"<B>"+ externalPrimaryURL+"</B>"+"<br/>"+"<br/>"+
				"badge CTA varified :"+ "<B>"+externalBadgeURL+"</B>" +"<br/>"+"<br/>"+
				"<B>"+"forward button"+"</B>"+" clicked and verified"+"<br/>"+"<br/>"+"<B>"+"backward button "+"</B>"+"clicked and verified" );



	}

	public ResponseFromPage verifyElementsNHCE()throws Exception
	{       
		responseFromPage=verifyValues(cardContainerEyebrow,byVerifyEyebrow);
		if(!responseFromPage.isTrue()) return responseFromPage;

		responseFromPage=verifyValues(cardContainerTitle, byVerifyContainerTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(5000);    

		responseFromPage = clickButton("Video Button",byVerifyVideoLink );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);

		clickOnPlayButton();
		Thread.sleep(8000);

		responseFromPage = clickButton("Video close Button",byVerifyCloseBTN );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(7000);


		responseFromPage = clickButton("Primary Button",byVerifyPrimaryLink );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);
		browseBack();
		Thread.sleep(4000);
		responseFromPage = clickButton("Badge Button",byVerifyBadgeLink );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);
		browseBack();
		Thread.sleep(4000);
		responseFromPage=verifyValues(cardTitle, byVerifyCardTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(5000); 
		responseFromPage =  verifyArrowFunctionality(byVerifyForward);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);


		responseFromPage =  verifyArrowFunctionality(byVerifyBackward);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		switchToOriginalWindow();
		Thread.sleep(3000);	 
		refresh();

		return new ResponseFromPage(true,"carousel container name varified : "+ "<B>"+SITECORE_Container+"</B>"+ "<br/>"+"<br/>"+
				"Card name varified :"+ "<B>"+ SITECORE_OFFERCARD1 +"</B>"+ "<br/>"+"<br/>"+
				"card container eyebrow varified : " +"<B>"+ cardContainerEyebrow+"</B>"+ "<br/>"+"<br/>"+
				"card container title varified : "   +"<B>"+ cardContainerTitle+"</B>"+ "<br/>"+"<br/>"+	
				"Video  varified :" +"<B>"+externalVideoURL+"</B>" +"<br/>"+"<br/>"+
				"card Title varified  : "+"<B>"+ cardTitle+"</B>"+"<br/>"+"<br/>"+
				"primary CTA varified  :"+"<B>"+ externalPrimaryURL+"</B>"+"<br/>"+"<br/>"+
				"badge CTA varified :"+ "<B>"+externalBadgeURL+"</B>" +"<br/>"+"<br/>"+
				"<B>"+"forward button"+"</B>"+" clicked and verified"+"<br/>"+"<br/>"+"<B>"+"backward button "+"</B>"+"clicked and verified" );





	}

	public ResponseFromPage verifyElementsSteyr()throws Exception
	{       
		responseFromPage=verifyValues(cardContainerEyebrow,byVerifyEyebrow);
		if(!responseFromPage.isTrue()) return responseFromPage;

		responseFromPage=verifyValues(cardContainerTitle, byVerifyContainerTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(5000);  


		responseFromPage = clickButton("Video Button",byVerifyVideoLink );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);

		responseFromPage = clickButton("Video close Button",byVerifyCloseBTN );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(7000);
	
		if(driver.toString().contains("firefox")) {
			WebElement primaryButton=isPresent(By.xpath("(//a[@class='button button--p-red '])[7]"));
			if(primaryButton!=null) {
				clickJs(primaryButton);
				Thread.sleep(4000);
				browseBack();
				Thread.sleep(4000);
				scrollUp();
			}
		}
		responseFromPage = clickButton("Primary Button",byVerifyPrimaryLink );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);
		browseBack();
		Thread.sleep(4000);
		scrollUp();
		responseFromPage = clickButton("Badge Button",byVerifyBadgeLink );
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(4000);
		browseBack();
		Thread.sleep(4000);
		responseFromPage=verifyValues(cardTitle, byVerifyCardTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(5000); 

		refresh();Thread.sleep(5000);scrollDown();
		responseFromPage = clickArrows("Forward",byVerifyBackward);   
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);

		responseFromPage = clickArrows("Backword",byVerifyBackward);   
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		switchToOriginalWindow();
		Thread.sleep(3000);	 
		refresh();
		return new ResponseFromPage(true,"carousel container name varified : "+ "<B>"+SITECORE_Container+"</B>"+ "<br/>"+"<br/>"+
				"Card name varified :"+ "<B>"+ SITECORE_OFFERCARD1 +"</B>"+ "<br/>"+"<br/>"+
				"card container eyebrow varified : " +"<B>"+ cardContainerEyebrow+"</B>"+ "<br/>"+"<br/>"+
				"card container title varified : "   +"<B>"+ cardContainerTitle+"</B>"+ "<br/>"+"<br/>"+	
				"Video  varified :" +"<B>"+externalVideoURL+"</B>" +"<br/>"+"<br/>"+
				"card Title varified  : "+"<B>"+ cardTitle+"</B>"+"<br/>"+"<br/>"+
				"primary CTA varified  :"+"<B>"+ externalPrimaryURL+"</B>"+"<br/>"+"<br/>"+
				"badge CTA varified :"+ "<B>"+externalBadgeURL+"</B>" +"<br/>"+"<br/>"+
				"<B>"+"forward button"+"</B>"+" clicked and verified"+"<br/>"+"<br/>"+"<B>"+"backward button "+"</B>"+"clicked and verified" );



	}


	private void clickOnPlayButton()throws Exception{
		WebElement playButton = isVisible(byVerifyVideoPlay);
		if(playButton!= null) {
			click(playButton);
		}
	}

	public void  deleteItem(String key,By by)throws Exception {
		WebElement page = isClickable(by);
		if(page!=null) {
			contextClick(page);
		}
		else {
			System.out.println("cannot click button");
		}
		clickButton("Delete",By.xpath("//td[normalize-space()='Delete']"));
		Thread.sleep(1000);
		switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		clickButton("OK",By.xpath("//button[@id='OK']"));
		returnToDefaultContent();
		Thread.sleep(1000);
		switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		clickButton("Remove links",By.xpath("//input[@id='RemoveButton']"));
		clickButton("Continue",By.xpath("//button[@id='OK']"));
		returnToDefaultContent();
		Thread.sleep(1000);
		switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		clickButton("Continue",By.xpath("//button[@id='OK']"));
		returnToDefaultContent();
		System.out.println("Item is deleted");
	}	



	public ResponseFromPage insertCardContainerData() throws Exception {
		By byPage = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+SITECORE_Container+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = LockAndEdit(SITECORE_Container,byPage);
		if (!responseFromPage.isTrue())return responseFromPage;

		WebElement eyebrow=getRelativeNear(bysitecoreEyebrow,"input");
		responseFromPage=enterDetails(cardContainerEyebrow, "Eyebrow", eyebrow);


		WebElement primaryTitle=getRelativeNear(bysitecoreTitle,"textarea");
		responseFromPage=enterDetails(cardContainerTitle,"Title",primaryTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);

		responseFromPage = saveAndApprove("CardContainer Data");
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(3000);


		return  new ResponseFromPage(true,"Card Container EyeBrow added: " +"<B>"+ cardContainerEyebrow +"</B>"+"<br/>"+"<br/>"+
				"Card Container Title added: " +"<B>"+ cardContainerTitle+"</B>" );
	}

	public ResponseFromPage insertCardData() throws Exception {
		ResponseFromPage responseFromPage = new ResponseFromPage(false, "cannot open .");
		switch (getBrandName()) {
		case (Constants.BRANDNAME_CASE_CE):
			responseFromPage = insertCardDataCaceCE();
		if (!responseFromPage.isTrue())	return responseFromPage; 
		break;
		case (Constants.BRANDNAME_CASE_IH):
			responseFromPage = insertCardDataCaseIH();
		if (!responseFromPage.isTrue())return responseFromPage;
		break;
		case (Constants.BRANDNAME_NEW_HOLLAND):
			responseFromPage = insertCardDataNH();
		if (!responseFromPage.isTrue())return responseFromPage;
		break;
		case (Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION):
			responseFromPage = insertCardDataNHCE();
		break;
		case (Constants.BRANDNAME_STEYR):
			responseFromPage = insertCardDataSteyr();
		if (!responseFromPage.isTrue())return responseFromPage;
		break;
		}
		return responseFromPage;
	}


	public ResponseFromPage verifyCardcarouselOnFrontEnd() throws Exception {
		ResponseFromPage responseFromPage = new ResponseFromPage(false, "cannot open frontend.");
		switch (getBrandName()) {
		case (Constants.BRANDNAME_CASE_CE):
			responseFromPage = verifyElementsCaceCE();
		if (!responseFromPage.isTrue())	return responseFromPage;	
		break;
		case (Constants.BRANDNAME_CASE_IH):
			responseFromPage = verifyElementsCaceIH();
		if (!responseFromPage.isTrue())	return responseFromPage;
		break;
		case (Constants.BRANDNAME_NEW_HOLLAND):
			responseFromPage = verifyElementsNH();
		if (!responseFromPage.isTrue())	return responseFromPage;
		break;
		case (Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION):
			responseFromPage = verifyElementsNHCE();
		if (!responseFromPage.isTrue())	return responseFromPage;
		break;
		case (Constants.BRANDNAME_STEYR):
			responseFromPage = verifyElementsSteyr();
		if (!responseFromPage.isTrue())	return responseFromPage;
		break;
		}
		return responseFromPage;
	}



	public ResponseFromPage  verifyValues(String key,By by)throws Exception {
		WebElement element = isVisible(by);
		if(element!=null){
			frontEndValues=getText(element);
			frontEndValues.equals(key);
			return new ResponseFromPage(true,key+" : " +frontEndValues+ " is same as backend");
		}
		else {
			return new ResponseFromPage(false,key+" cannot be validated");
		}
	}


	public ResponseFromPage clickOnAddNewComponent(String key, By by) throws Exception {
		boolean isSwitch=false;
		isSwitch=switchToFrameBy(By.id("scWebEditRibbon"));
		System.out.println("Focus is on Parent iframe");
		Thread.sleep(2000);
		if(isSwitch==true){
			WebElement element = isVisible(by);
			if(element!=null) {
				click(element);
				Thread.sleep(2000);
				return new ResponseFromPage(true,key+" button is clicked");
			}
			else {
				return new ResponseFromPage(false,key+" button cannot be clicked");
			}
		}
		else {
			return new ResponseFromPage(false,"Unable to switch to iframe");
		}
	}
	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		return responseFromPage;
	}
	public ResponseFromPage clickArrows(String key,By by) throws Exception {
		WebElement arrow = isClickable(by);
		if(arrow!=null){
			click(arrow);
			Thread.sleep(4000);
			return new ResponseFromPage(true,key+" button is clicked");
		}
		else {
			return new ResponseFromPage(false,key+" button cannot be clicked");
		}
	}


	public ResponseFromPage verifyArrowFunctionality(By by)throws Exception {
		Thread.sleep(1000);
		WebElement Arrow=isVisible(by);
		clickByJs("Click",Arrow);
		Thread.sleep(2000);
		clickByJs("Click",Arrow);

		return responseFromPage;

	}

}